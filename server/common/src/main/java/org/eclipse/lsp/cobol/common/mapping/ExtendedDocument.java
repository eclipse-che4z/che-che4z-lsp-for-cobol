/*
 * Copyright (c) 2023 Broadcom.
 * The term "Broadcom" refers to Broadcom Inc. and/or its subsidiaries.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *    Broadcom - initial API and implementation
 *
 */
package org.eclipse.lsp.cobol.common.mapping;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.Getter;
import org.eclipse.lsp.cobol.common.model.Locality;
import org.eclipse.lsp4j.Location;
import org.eclipse.lsp4j.Position;
import org.eclipse.lsp4j.Range;

/** Extended document class */
public class ExtendedDocument {
  @Getter private final String originalText;
  private final ExtendedText baseText;
  @Getter private final ExtendedText currentText;
  @Getter private boolean dirty;

  public ExtendedDocument(String text, String uri) {
    originalText = text;
    baseText = new ExtendedText("", uri);
    currentText = new ExtendedText(text, uri);
    dirty = true;
    commitTransformations();
  }

  public ExtendedDocument(ExtendedText extendedText, String originalText) {
    this.originalText = originalText;
    baseText = new ExtendedText("", extendedText.getUri());
    currentText = extendedText;
    dirty = true;
    commitTransformations();
  }

  public String getUri() {
    return baseText.getUri();
  }

  /**
   * Returns original text, situated between the start and the end lines from the locality range
   *
   * @param locality - the text locality
   * @return string value that represents a text from the original document
   */
  public String getBaseText(Locality locality) {
    int startLine = locality.getRange().getStart().getLine();
    int endLine = locality.getRange().getEnd().getLine();
    ;

    if (!baseText.getUri().equals(locality.getUri()) || baseText.getLines().size() <= endLine) {
      return "";
    }
    StringBuilder sb = new StringBuilder();
    for (int i = startLine; i <= endLine; i++) {
      sb.append(baseText.getLines().get(i).toString());
      if (i != endLine) {
        sb.append("\r\n");
      }
    }
    return sb.toString();
  }

  public String getBaseText(int startLine, int endLine) {
    endLine = Math.min(endLine, baseText.getLines().size() - 1);
    int estimatedSize = 0;
    for (int i = startLine; i <= endLine; i++) {
      estimatedSize += baseText.getLines().get(i).size() + 1;
    }
    StringBuilder sb = new StringBuilder(estimatedSize);
    for (int i = startLine; i <= endLine; i++) {
      baseText.getLines().get(i).appendString(sb);
      if (i != endLine) {
        sb.append('\n');
      }
    }
    return sb.toString();
  }

  /** Commit changes */
  public void commitTransformations() {
    if (isDirty()) {
      baseText.clear();
      for (ExtendedTextLine line : currentText.getLines()) {
        baseText.add(line.shadowCopy());
      }
      dirty = false;
    }
  }

  /**
   * Map a range in an extended to its original location
   *
   * @param range in the extended document
   * @return a location of original source
   */
  public Location mapLocation(Range range) {
    return baseText.mapLocation(range);
  }

  /**
   * Substitutes copybook statement range with a copybook extended text
   *
   * @param copyStatementRange - a copybook statement range
   * @param copybook - a copybook extended text
   */
  public void insertCopybook(Range copyStatementRange, ExtendedText copybook) {
    copyStatementRange = updateRangeDueToChanges(copyStatementRange);
    currentText.insert(copyStatementRange, copybook);
    dirty = true;
  }

  /**
   * Substitutes copybook statement range with a copybook extended text with respect to spaces
   *
   * @param copyStatementRange - a copybook statement range
   * @param copybook - a copybook extended text
   */
  public void insertCopybookWithPadding(Range copyStatementRange, ExtendedText copybook) {
    copyStatementRange = updateRangeDueToChanges(copyStatementRange);
    currentText.insertWithPadding(copyStatementRange, copybook);
    dirty = true;
  }

  /**
   * Inserts a copybook extended text to the given line number
   *
   * @param line - a line number
   * @param copybook - a copybook extended text
   */
  public void insertCopybook(int line, ExtendedText copybook) {
    int updatedLine = updateLineDueToChanges(line);
    currentText.insert(
        updatedLine,
        copybook,
        new Location(
            currentText.getUri(), new Range(new Position(line, 0), new Position(line, 0))));
    dirty = true;
  }

  /**
   * Replaces given range of text with a new text
   *
   * @param range - range of text to replace
   * @param newText - a new text
   */
  public void replace(Range range, String newText) {
    Range updatedRange = updateRangeDueToChanges(range);
    currentText.replace(updatedRange, newText, mapLocation(range));
    dirty = true;
  }

  /**
   * Replaces given range of text with a new text using replacement map
   *
   * @param range - range of text to replace
   * @param statementRange - a statement range within the text range
   * @param statementMap - a map of token names and its values and locations from the original text
   * @param replacementMap - a new text replacement map
   * @return a HashMap of mapped tokens
   */
  public Map<String, Token> replace(
      Range range, Range statementRange, Map<String, Token> statementMap, String replacementMap) {
    Range updatedRange = updateRangeDueToChanges(range);
    Range updatedStatementRange = updateRangeDueToChanges(statementRange);

    dirty = true;
    return currentText.replace(
        updatedRange,
        updatedStatementRange,
        updateStatementMapDueToChanges(statementMap),
        replacementMap);
  }

  private Map<String, Token> updateStatementMapDueToChanges(Map<String, Token> statementMap) {
    return statementMap.entrySet().stream()
        .collect(
            Collectors.toMap(
                Map.Entry::getKey,
                e -> {
                  if (e.getValue().getOriginalLocation().getUri().equals(this.getUri())) {
                    e.getValue()
                        .getOriginalLocation()
                        .setRange(
                            updateRangeDueToChanges(e.getValue().getOriginalLocation().getRange()));
                  }
                  return e.getValue();
                }));
  }

  /**
   * Inserts a new block of text at the given line, built from a replacement map, preserving
   * original locations for substituted tokens
   *
   * @param line - a line number to insert
   * @param statementRange - a range in the original text this text logically originates from
   * @param statementMap - a map of token names and its values and locations from the original text
   * @param replacementMap - a new text replacement map
   * @return a HashMap of mapped tokens
   */
  public Map<String, Token> insert(
      int line, Range statementRange, Map<String, Token> statementMap, String replacementMap) {
    int updatedLine = updateLineDueToChanges(line);
    Range updatedStatementRange = updateRangeDueToChanges(statementRange);
    dirty = true;
    return currentText.insertWithMap(
        updatedLine,
        updatedStatementRange,
        updateStatementMapDueToChanges(statementMap),
        replacementMap);
  }

  public void delete(int lineNumber) {
    int deleteLine = updateLineDueToChanges(lineNumber);
    currentText.delete(deleteLine);
    dirty = true;
  }

  /**
   * Replaces given range of text with a new text
   *
   * @param range - range of text to replace
   * @param textLine - a new Extended text
   */
  public void replace(Range range, ExtendedTextLine textLine) {
    Range updatedRange = updateRangeDueToChanges(range);
    currentText.clear(updatedRange);
    currentText.append(updatedRange.getStart().getLine(), textLine);
    dirty = true;
  }

  /**
   * Cleares a range of text
   *
   * @param range - a range of text
   */
  public void clear(Range range) {
    range = updateRangeDueToChanges(range);
    currentText.clear(range);
    dirty = true;
  }

  /**
   * Fill the range with the given character
   *
   * @param range - a range of text
   * @param c - the character
   */
  public void fillArea(Range range, char c) {
    currentText.fillArea(updateRangeDueToChanges(range), c);
    dirty = true;
  }

  @Override
  public String toString() {
    return baseText.toString();
  }

  /**
   * Checks if a line segment can be trimmed to empty string
   *
   * @param lineno line number to investigate
   * @param start start column
   * @param end end column (exclusive)
   * @return segment consists of trimmable characters only
   */
  public boolean isLineEmptyBetweenColumns(int lineno, int start, int end) {
    assert 0 <= lineno;
    assert 0 <= start;
    assert start <= end;
    List<ExtendedTextLine> lines = baseText.getLines();
    if (lineno >= lines.size()) return true;
    List<MappedCharacter> chars = lines.get(lineno).getCharacters();
    for (int i = start; i < chars.size() && i < end; ++i) {
      // emulates behavior of trim function
      if (chars.get(i).getCharacter() > ' ') return false;
    }
    return true;
  }

  private Range updateRangeDueToChanges(Range range) {
    if (isDirty()) {
      if (Objects.equals(range.getStart(), range.getEnd())) {
        range =
            new Range(
                updatePositionDueToChanges(range.getStart()),
                updatePositionDueToChanges(range.getEnd()));
      } else {
        range =
            new Range(
                updatePositionDueToChanges(range.getStart()),
                updateEndPositionDueToChanges(range.getEnd()));
      }
    }
    return range;
  }

  private int updateLineDueToChanges(int lineNumber) {
    int result = lineNumber;
    if (isDirty()) {
      ExtendedTextLine line = baseText.getLines().get(lineNumber);
      if (!line.getCharacters().isEmpty()) {
        ExtendedTextLine parentLine = line.getCharacters().get(0).getParent();
        result = currentText.getLines().indexOf(parentLine);
      }
    }
    return result;
  }

  private Position updatePositionDueToChanges(Position position) {
    int currentLine = updateLineDueToChanges(position.getLine());
    int currentChar = position.getCharacter();

    ExtendedTextLine line = baseText.getLines().get(position.getLine());
    if (position.getCharacter() < line.size()) {
      MappedCharacter character = line.getCharacterAt(position.getCharacter());
      currentChar = currentText.getLines().get(currentLine).getCharacters().indexOf(character);
      if (currentChar < 0) {
        currentChar = position.getCharacter();
      }
    } else if (line.size() > 0) {
      currentChar += currentText.getLines().get(currentLine).size() - line.size();
    }
    return new Position(currentLine, currentChar);
  }

  private Position updateEndPositionDueToChanges(Position position) {
    // Shift position to left to make range end inclusive.
    int linePos = position.getCharacter() == 0 ? position.getLine() - 1 : position.getLine();
    int charPos =
        position.getCharacter() == 0
            ? baseText.getLines().get(position.getLine() - 1).size() - 1
            : position.getCharacter() - 1;

    int currentLine = updateLineDueToChanges(linePos);
    int currentChar = charPos;

    ExtendedTextLine line = baseText.getLines().get(linePos);
    if (charPos < line.size()) {
      MappedCharacter character = line.getCharacterAt(charPos);
      currentChar = currentText.getLines().get(currentLine).getCharacters().indexOf(character);
      if (currentChar < 0) {
        currentChar = charPos;
      }
    }

    // Shift position to right to make range end exclusive.
    return new Position(currentLine, currentChar + 1);
  }
}

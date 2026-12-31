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

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.eclipse.lsp.cobol.common.model.Locality;
import org.eclipse.lsp4j.Location;
import org.eclipse.lsp4j.Position;
import org.eclipse.lsp4j.Range;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Test for ExtendedDocument */
class ExtendedDocumentTest {
  private static final String TEXT =
      "        IDENTIFICATION DIVISION.\n"
          + "        PROGRAM-ID. test1.\n"
          + "        DATA DIVISION.\n"
          + "        WORKING-STORAGE SECTION.\n"
          + "        COPY CPY.\n"
          + "        PROCEDURE DIVISION.";

  private static final String COPYBOOK =
      "        COPYBOOK LINE 0\n"
          + "        COPYBOOK LINE 1\n"
          + "        COPYBOOK LINE 2\n"
          + "        COPYBOOK LINE 3\n";

  private static final String ONE_LINE_COPY = "        COPYBOOK LINE 0";

  private String documentUri;
  private String copybookUri;
  private ExtendedDocument document;
  private ExtendedText copybook;

  @BeforeEach
  void init() {
    documentUri = UUID.randomUUID().toString();
    copybookUri = UUID.randomUUID().toString();
    document = new ExtendedDocument(TEXT, documentUri);
    copybook = new ExtendedText(COPYBOOK, copybookUri);
  }

  @Test
  void testConstructor() {
    assertFalse(document.isDirty());
    assertEquals(TEXT, document.toString());
    assertEquals(TEXT, document.getOriginalText());
    assertEquals(documentUri, document.getUri());
  }

  @Test
  void testOneLineCopybook() {
    copybook = new ExtendedText(ONE_LINE_COPY, copybookUri);

    Range statementRange = new Range(new Position(4, 8), new Position(4, 16));
    document.insertCopybook(statementRange, copybook);
    assertEquals(
        "        IDENTIFICATION DIVISION.\n"
            + "        PROGRAM-ID. test1.\n"
            + "        DATA DIVISION.\n"
            + "        WORKING-STORAGE SECTION.\n"
            + "        \n"
            + "        COPYBOOK LINE 0\n"
            + "        .\n"
            + "        PROCEDURE DIVISION.",
        document.getCurrentText().toString());
  }

  @Test
  void testInsertCopybookFromStatement() {
    Range statementRange = new Range(new Position(4, 8), new Position(4, 15));
    document.insertCopybook(statementRange, copybook);

    assertTrue(document.isDirty());
    document.commitTransformations();
    assertFalse(document.isDirty());

    Location location = document.mapLocation(new Range(new Position(6, 8), new Position(6, 16)));
    assertEquals(
        new Range(new Position(1, 8), new Position(1, 16)).toString(),
        location.getRange().toString());
    assertEquals(copybookUri, location.getUri());

    location = document.mapLocation(new Range(new Position(10, 8), new Position(10, 16)));
    assertEquals(
        new Range(new Position(5, 8), new Position(5, 16)).toString(),
        location.getRange().toString());
    assertEquals(documentUri, location.getUri());
  }

  @Test
  void testInsertCopybookAfterLine() {
    document.insertCopybook(5, copybook);

    assertTrue(document.isDirty());
    document.commitTransformations();
    assertFalse(document.isDirty());

    Location location = document.mapLocation(new Range(new Position(6, 8), new Position(6, 16)));
    assertEquals(
        new Range(new Position(1, 8), new Position(1, 16)).toString(),
        location.getRange().toString());
    assertEquals(copybookUri, location.getUri());

    location = document.mapLocation(new Range(new Position(9, 8), new Position(9, 16)));
    assertEquals(
        new Range(new Position(5, 8), new Position(5, 16)).toString(),
        location.getRange().toString());
    assertEquals(documentUri, location.getUri());
  }

  @Test
  void testIsLineEmptyBetweenColumns() {
    assertTrue(document.isLineEmptyBetweenColumns(0, 0, 8));
    assertFalse(document.isLineEmptyBetweenColumns(0, 7, 100));
    assertTrue(document.isLineEmptyBetweenColumns(1000, 0, 1));
  }

  @Test
  void testGetBaseTextProperUri() {
    document.insertCopybook(5, copybook);
    Locality locality =
        Locality.builder()
            .uri(documentUri)
            .range(new Range(new Position(3, 5), new Position(4, 8)))
            .build();
    String text = document.getBaseText(locality);

    assertEquals("        WORKING-STORAGE SECTION.\r\n" + "        COPY CPY.", text);
  }

  @Test
  void testGetBaseTextEdge() {
    document.insertCopybook(5, copybook);
    Locality locality =
        Locality.builder()
            .uri(documentUri)
            .range(new Range(new Position(3, 5), new Position(5, 1)))
            .build();
    String text = document.getBaseText(locality);

    assertEquals(
        "        WORKING-STORAGE SECTION.\r\n"
            + "        COPY CPY.\r\n"
            + "        PROCEDURE DIVISION.",
        text);
  }

  @Test
  void testGetBaseTextWrongUri() {
    document.insertCopybook(5, copybook);
    Locality locality =
        Locality.builder()
            .uri("wrong")
            .range(new Range(new Position(3, 5), new Position(4, 8)))
            .build();
    String text = document.getBaseText(locality);

    assertEquals("", text);
  }

  @Test
  void testReplaceWithMap() {
    document.insertCopybook(5, copybook);
    Range range = new Range(new Position(5, 8), new Position(5, 26));
    Range statementRange = new Range(new Position(5, 8), new Position(5, 17));
    Range divisionRange = new Range(new Position(5, 18), new Position(5, 26));

    Map<String, Token> statementMap = new HashMap<>();
    statementMap.put("PROC", new Token(new Location(documentUri, statementRange)));
    statementMap.put("DIV", new Token(new Location(documentUri, divisionRange)));
    String replacementMap = "{DIV} {PROC}";
    document.replace(range, statementRange, statementMap, replacementMap);
    document.commitTransformations();

    assertEquals(
        "        IDENTIFICATION DIVISION.\n"
            + "        PROGRAM-ID. test1.\n"
            + "        DATA DIVISION.\n"
            + "        WORKING-STORAGE SECTION.\n"
            + "        COPY CPY.\n"
            + "        COPYBOOK LINE 0\n"
            + "        COPYBOOK LINE 1\n"
            + "        COPYBOOK LINE 2\n"
            + "        COPYBOOK LINE 3\n"
            + "        DIVISION PROCEDURE.",
        document.toString());

    Location location = document.mapLocation(new Range(new Position(9, 8), new Position(9, 15)));
    assertEquals(divisionRange, location.getRange());
  }

  @Test
  void testGeneratedStatementCoversOriginalCode() {
    document =
        new ExtendedDocument(
            "       IDENTIFICATION DIVISION.\n"
                + "       PROGRAM-ID. OPTSAME.\n"
                + "       PROCEDURE DIVISION.\n"
                + "       MAIN-PARA.\n"
                + "           DISPLAY \"START\".\n"
                + "           GOBACK.\n"
                + "       UNUSED-SAME-LINE-PARA.\n"
                + "           OPT DISPLAY \"FIRST\" END-OPT\n"
                + "           OPT DISPLAY \"SECOND\"\n"
                + "               DISPLAY \"THIRD\" END-OPT.",
            documentUri);
    // A dialect converts the last OPT ... END-OPT. to IF ... END-IF.
    document.replace(range(8, 11, 8, 14), "   ");
    document.replace(range(8, 14, 8, 14), "IF RETURN-CODE = 0 ");
    document.replace(range(9, 31, 9, 39), "        ");
    document.replace(range(9, 39, 9, 39), "END-IF.");
    document.commitTransformations();

    assertEquals(range(8, 14, 9, 39), document.mapLocation(range(8, 14, 9, 45)).getRange());
  }

  private static Range range(int startLine, int startChar, int endLine, int endChar) {
    return new Range(new Position(startLine, startChar), new Position(endLine, endChar));
  }
}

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

import java.util.Optional;
import org.eclipse.lsp4j.Location;
import org.eclipse.lsp4j.Range;
import org.eclipse.lsp4j.util.Positions;

/** Provides mapping functionality in case of replacement applied */
class ReplaceMapper implements Mapper {

  @Override
  public boolean canApply(MappedCharacter startCharacter, MappedCharacter endCharacter) {
    if (!startCharacter.getUri().equals(endCharacter.getUri())) {
      endCharacter = startCharacter;
    }
    return startCharacter.getOriginalPosition() == null
        || endCharacter.getOriginalPosition() == null;
  }

  @Override
  public Location apply(MappedCharacter startCharacter, MappedCharacter endCharacter) {
    if (!startCharacter.getUri().equals(endCharacter.getUri())) {
      endCharacter = startCharacter;
    }
    if (startCharacter.getInstantLocation() == null && endCharacter.getInstantLocation() == null) {
      throw new RuntimeException("Cannot find original position");
    }
    if (endCharacter.getOriginalPosition() != null) {
      Range calculatedRange =
          new Range(
              startCharacter.getInstantLocation().getRange().getStart(),
              endCharacter.getOriginalPosition());
      return new Location(startCharacter.getUri(), calculatedRange);
    } else if (startCharacter.getOriginalPosition() != null) {
      Range calculatedRange =
          new Range(
              startCharacter.getOriginalPosition(),
              endCharacter.getInstantLocation().getRange().getEnd());
      return new Location(startCharacter.getUri(), calculatedRange);
    }
    Location end = endCharacter.getInstantLocation();
    Location location = Optional.ofNullable(startCharacter.getInstantLocation()).orElse(end);
    if (end != null && Positions.isBefore(location.getRange().getEnd(), end.getRange().getEnd())) {
      return new Location(
          location.getUri(), new Range(location.getRange().getStart(), end.getRange().getEnd()));
    }
    return location;
  }
}

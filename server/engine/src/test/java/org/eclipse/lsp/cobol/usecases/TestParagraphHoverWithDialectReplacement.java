/*
 * Copyright (c) 2026 Broadcom.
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
package org.eclipse.lsp.cobol.usecases;

import static org.eclipse.lsp.cobol.test.engine.UseCaseUtils.DOCUMENT_URI;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.inject.Injector;
import java.util.concurrent.CompletableFuture;
import org.eclipse.lsp.cobol.common.AnalysisConfig;
import org.eclipse.lsp.cobol.common.AnalysisResult;
import org.eclipse.lsp.cobol.common.DialectRegistryItem;
import org.eclipse.lsp.cobol.common.LanguageEngineFacade;
import org.eclipse.lsp.cobol.common.SqlDecimalComma;
import org.eclipse.lsp.cobol.common.SqlProcessing;
import org.eclipse.lsp.cobol.common.copybook.CopybookProcessingMode;
import org.eclipse.lsp.cobol.common.dialects.CobolLanguageId;
import org.eclipse.lsp.cobol.lsp.SourceUnitGraph;
import org.eclipse.lsp.cobol.lsp.jrpc.*;
import org.eclipse.lsp.cobol.service.CobolDocumentModel;
import org.eclipse.lsp.cobol.service.delegates.hover.DefinedAndUsedStructureHoverProvider;
import org.eclipse.lsp.cobol.test.CobolText;
import org.eclipse.lsp.cobol.test.engine.UseCase;
import org.eclipse.lsp.cobol.test.engine.UseCaseUtils;
import org.eclipse.lsp.cobol.usecases.engine.UseCaseInitializerService;
import org.eclipse.lsp4j.*;
import org.junit.jupiter.api.Test;

/**
 * The "multiple versions exist" hover note must appear only when one source location yields several
 * definitions, not when a dialect replaces a paragraph header line.
 */
class TestParagraphHoverWithDialectReplacement {
  private static final String NOTE = "multiple versions exist";

  @Test
  void noNoteWhenDialectReplacesParagraphHeader() {
    String text =
        "       IDENTIFICATION DIVISION.\n"
            + "       PROGRAM-ID. TEST1.\n"
            + "       PROCEDURE DIVISION.\n"
            + "           PERFORM SUB-PARA.\n"
            + "       HDR  SUB-PARA\n"
            + "           DISPLAY 'SUB'.\n";
    // HDR  SUB-PARA -> SUB-PARA.
    DocumentReplacement replacement =
        new DocumentReplacement(new Range(new Position(4, 7), new Position(4, 20)), "SUB-PARA.");

    String hover = hover(analyzeWithDialect(text, replacement), new Position(3, 20));

    assertTrue(hover.contains("SUB-PARA."), hover);
    assertFalse(hover.contains(NOTE), hover);
  }

  @Test
  void noteWhenCopybookCopiedWithReplacing() {
    String text =
        "       IDENTIFICATION DIVISION.\n"
            + "       PROGRAM-ID. TEST1.\n"
            + "       PROCEDURE DIVISION.\n"
            + "           PERFORM PARAG3.\n"
            + "           COPY CPY1.\n"
            + "           COPY CPY1 REPLACING LEADING ==PARAG2== BY ==PARAG3==.\n";
    AnalysisResult result =
        UseCaseUtils.analyze(
            UseCase.builder()
                .text(text)
                .copybook(new CobolText("CPY1", "       PARAG2.\n           DISPLAY 'P'.\n"))
                .build());

    String hover = hover(result, new Position(3, 20));

    assertTrue(hover.contains("PARAG3."), hover);
    assertTrue(hover.contains(NOTE), hover);
  }

  private static AnalysisResult analyzeWithDialect(String text, DocumentReplacement replacement) {
    Injector injector = new UseCaseInitializerService().createInjector();
    when(injector.getInstance(CobolLanguageClient.class).processDialect(any(), any(), any()))
        .thenReturn(
            CompletableFuture.completedFuture(
                new DialectProcessingResult(
                    new DocumentReplacement[] {replacement},
                    new DocumentReplacementMap[0],
                    new DocumentInsertion[0],
                    new DocumentInsertionMap[0],
                    new DialectCopybookInfo[0],
                    new Diagnostic[0])));
    AnalysisConfig config =
        new AnalysisConfig(
            CopybookProcessingMode.ENABLED,
            ImmutableList.of("V2DIALECT"),
            true,
            false,
            SqlProcessing.ENABLED,
            SqlDecimalComma.DISABLED,
            ImmutableList.of(new DialectRegistryItem("V2DIALECT", 2, null, "", "", null)),
            ImmutableMap.of());
    return injector
        .getInstance(LanguageEngineFacade.class)
        .analyze(DOCUMENT_URI, text, config, CobolLanguageId.COBOL.getId());
  }

  private static String hover(AnalysisResult result, Position position) {
    CobolDocumentModel document = new CobolDocumentModel(DOCUMENT_URI, "", result);
    document.setLanguageId(CobolLanguageId.COBOL.getId());
    return new DefinedAndUsedStructureHoverProvider()
        .getHover(
            document,
            new TextDocumentPositionParams(new TextDocumentIdentifier(DOCUMENT_URI), position),
            mock(SourceUnitGraph.class))
        .getContents()
        .getRight()
        .getValue();
  }
}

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
 *   Broadcom - initial API and implementation
 */

import * as vscode from "vscode";
import { URI } from "vscode-uri";
import { MessageService } from "../../../../engine/services/MessageService";

jest.mock("vscode");

describe("MessageService test", () => {
  const messages = {
    "test.key": "Hello, {0}!",
  };

  const messageService = new MessageService(messages);

  beforeEach(() => {
    jest.clearAllMocks();
  });

  it("should format messages with parameters", () => {
    const result = messageService.get("test.key", "World");
    expect(result).toBe("Hello, World!");
  });

  it("should throw error for missing keys", () => {
    expect(() => messageService.get("unknown.key")).toThrow(
      "Missing message: unknown.key",
    );
  });

  it("should format number instead of message for missing parameter", () => {
    const result = messageService.get("test.key");
    expect(result).toBe("Hello, {0}!");
  });

  describe("createDiagnostic", () => {
    const range = new vscode.Range(
      new vscode.Position(0, 0),
      new vscode.Position(0, 1),
    );

    it("should localize the message and use the key as code", () => {
      const diagnostic = messageService.createDiagnostic(range, {
        key: "test.key",
        args: ["World"],
      });

      expect(diagnostic).toEqual(
        expect.objectContaining({
          range,
          message: "Hello, World!",
          severity: vscode.DiagnosticSeverity.Error,
          code: "test.key",
        }),
      );
    });

    it("should apply severity and code overrides", () => {
      const diagnostic = messageService.createDiagnostic(
        range,
        { key: "test.key" },
        { severity: vscode.DiagnosticSeverity.Warning, code: "custom" },
      );

      expect(diagnostic.severity).toBe(vscode.DiagnosticSeverity.Warning);
      expect(diagnostic.code).toBe("custom");
    });

    it("should fall back to the key when the code override is undefined", () => {
      const diagnostic = messageService.createDiagnostic(
        range,
        { key: "test.key" },
        { code: undefined },
      );

      expect(diagnostic.code).toBe("test.key");
    });

    it("should throw for missing keys", () => {
      expect(() =>
        messageService.createDiagnostic(range, { key: "unknown.key" }),
      ).toThrow("Missing message: unknown.key");
    });
  });

  it("should create MessageService object with correct messages", async () => {
    const context = {
      extensionUri: URI.file("/path/to/extension"),
    } as vscode.ExtensionContext;
    jest
      .spyOn(vscode.workspace.fs, "readFile")
      .mockResolvedValue(Buffer.from(JSON.stringify(messages)));

    const service = await MessageService.create(context);
    expect(service).toBeInstanceOf(MessageService);
  });
});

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

type Messages = Record<string, string>;

/** Key and arguments of a localized message */
export interface MessageTemplate {
  key: string;
  args?: unknown[];
}

/** Optional properties of a diagnostic created by {@link MessageService.createDiagnostic} */
export interface DiagnosticOptions {
  /** Defaults to Error */
  severity?: vscode.DiagnosticSeverity;
  /** Defaults to the message key */
  code?: string;
}

export class MessageService {
  private readonly messages: Messages;

  public constructor(messages: Messages) {
    this.messages = messages;
  }

  public static async create(context: vscode.ExtensionContext) {
    const uri = vscode.Uri.joinPath(
      context.extensionUri,
      "resources",
      "en.json",
    );
    const data = await vscode.workspace.fs.readFile(uri);
    const messages = JSON.parse(Buffer.from(data).toString("utf8"));

    return new MessageService(messages);
  }

  public get(key: string, ...args: unknown[]): string {
    const template = this.messages[key];

    if (!template) {
      throw new Error(`Missing message: ${key}`);
    }

    return this.format(template, args);
  }

  /**
   * Create a diagnostic with a localized message. Its code defaults to the
   * message key, which lets the server recognize the diagnostic, e.g. to
   * suppress it in BASIC analysis mode.
   *
   * @param range range of the diagnostic
   * @param template key and arguments of the message
   * @param options severity and code overrides
   * @returns the diagnostic
   */
  public createDiagnostic(
    range: vscode.Range,
    template: MessageTemplate,
    {
      severity = vscode.DiagnosticSeverity.Error,
      code = template.key,
    }: DiagnosticOptions = {},
  ): vscode.Diagnostic {
    const diagnostic = new vscode.Diagnostic(
      range,
      this.get(template.key, ...(template.args ?? [])),
      severity,
    );
    diagnostic.code = code;
    return diagnostic;
  }

  private format(template: string, args: unknown[]): string {
    return template.replaceAll(/{(\d+)}/g, (_, index) => {
      return args[index] === undefined ? `{${index}}` : String(args[index]);
    });
  }
}

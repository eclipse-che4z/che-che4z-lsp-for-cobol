# Changelog
All notable changes to the COBOL Language Support extension are documented in this file.

## [2.6.0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.5.2...2.6.0) (2026-12-03)

### Bug Fixes
* Adjust dialect types ([#3199](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3199)) ([65c36d6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/65c36d6055d819824ed1ae5c691391c95afc88a2))
* CLI crashes due to an unimplemented method ([#3204](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3204)) ([b86b111](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b86b111ffbd156c85b688c489be096c2b83710ff))

### Features
* External config provider support ([#3185](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/pull/3185)) ([8cc48e9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8cc48e9a41aebcb9bba50b31b99e8827862c4003))

### Reverts
* Revert "Feature/use basic mode for app analyzer (#3082)" (#3200) ([ebf2a1e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ebf2a1e5d889448e966e363c03ac452eb56cac67)), closes [#3082](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3082) [#3200](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3200)

## [2.5.2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.5.1...2.5.2) (2026-11-17)

### Bug Fixes
* Add Toleration to EXCI commands ([#3142](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3142)) ([d9a36df](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d9a36df374b3bb0fa59609c96389516fd73d73ac))
* Align unreachable code severity values ([#3155](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3155)) ([66aa5a4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/66aa5a47ed7fbecd9b9f6252307697a3663323ee))
* Allow unconditional execution of unnumbering command ([#3067](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3067)) ([1e73a05](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1e73a053d579e58eba4a521d82f1d116cfe280c7))
* Bring back changes from #3058 ([8a5118f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8a5118f64b214dd7179997be2dd783de248d17e7))
* Cancel hangup LS message upon encountering exception in analysis ([#3103](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3103)) ([92a8cbe](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/92a8cbe12d9f3ef7ef162b4eb1120f334ce1d4aa))
* Consume content-related LSP events synchronously ([#3157](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3157)) ([d839282](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d83928262a107cd3ed900f26e154e28756411183))
* Create private temp file in CLI ([#3187](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3187)) ([19ffcc8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/19ffcc860154b64f9e8348f14fac51c202cee958))
* Dialects fail to load on Windows ([#3097](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3097)) ([96818ab](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/96818ab80d8f3bbe47e61669d557220c3377b938))
* Don't swallow InterruptedException ([#3125](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3125)) ([5de04f3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5de04f32f475a725b5d2abaa02d10725d8a9a74e))
* Fix cutSnippet if the source document does not exists ([#3149](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3149)) ([2b7ce50](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2b7ce50c7001bb409cbfbbc5f9bef7cc0a56674e))
* Fix DaCo exec statement coloring ([#3058](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3058)) ([485a0a5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/485a0a5baa61bffb80c17749ccd4f32ece3fad8e)), closes [#3041](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3041)
* Fix DaCo toleration for unknown statements and EXEC without dot ([cced42a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cced42ada9916ff5d0c001edc7ade0d53d51c026))
* Fix formating of CLI command [#3015](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3015) ([#3095](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3095)) ([296e9af](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/296e9af20233733dbbdc9a1620a19fc08944ded3))
* Fix native build for API 2 dialects ([766c050](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/766c050dc3544a767003b4bd8e01f12457d7f0c8))
* Fix unbounded recursion in SourceUnitGraph ([#3104](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3104)) ([cf6db29](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cf6db29d60e7823c6bfc34f344d6fca6c269e630))
* Go to definition for sections  ([#3081](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3081)) ([18cf577](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/18cf577dd7adf697d3e7856e19b4a4c3becb212f))
* Hide CDS logs ([#3093](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3093)) ([455de61](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/455de619bc55e243278b8f21b6dc4540cfc5717d))
* IDMS should tolerate missing schema section ([#3054](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3054)) ([87cfdc4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/87cfdc478079c3cb02e549ca75095a6f6f85122a))
* Improve validation of large integers ([#3110](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3110)) ([c90519f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c90519fa88fe0a7c9a5c89f1152b9973e8479523))
* Incorrect regex used during word length validation ([#3126](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3126)) ([702544a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/702544af3eca806c84ef3e3823a4c22ea1c6035c))
* Make SourceUnitGraph accessors synchronized ([#3122](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3122)) ([bb9f45b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bb9f45b4641d338f59d8fe76000740d30e049afe))
* Omit parsing EXEC blocks in IDMS ([#3183](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3183)) ([786ad6f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/786ad6f48f61b4788f3f068716c18e361e838aa6))
* Only raise copybook error with actual errors ([#3073](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3073)) ([1da38ba](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1da38bad5dde7250b9a7a81c76133edb04956d0f))
* Optimise variable usage accumulation ([#3129](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3129)) ([60bac49](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/60bac4965249cd4afc194978db7a6a6aa1d57ac9))
* Optimize position tracking in pre-processor stages ([#3123](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3123)) ([9260c0d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9260c0d7fc0decc61f250c34191b9edbc20d0a9b))
* Prevent ReDoS in multi-line REPLACE pseudo-text matching ([#3118](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3118)) ([f50ffcf](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f50ffcf6ad42b53ae4812e64f19fbb386a3d23ae))
* Reduce time complexity for parse document ([#3101](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3101)) ([85320d7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/85320d71cbb857874179766285730aec0ad8b1e3))
* Restrict java.home setting to machine scope ([#3100](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3100)) ([80ed440](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/80ed440e2cc7d7c0ba9f76a52a316ec753b4115b))
* Stop COPY statement name traversing out of copybook search folders ([#3117](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3117)) ([9b90fb4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9b90fb4264248080b3b97b7a1d725a428ab16ded))
* Switch error to warning for unexpected API version value (DaCo) ([04e42b5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/04e42b5fd3879b2c26787ec30e6367b3e865cfe3))
* Tolerate misaligned CICS directives ([#3150](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3150)) ([e019ebe](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e019ebe84c22521cca268e4697de413f5d6f6638))
* Unexpected keyword highlighting in quoted strings ([#3162](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3162)) ([f61c16a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f61c16ab3f9c13a7dba7dca6850f6fb238843d50))

## [2.5.1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.5.0...2.5.1) (2026-06-30)

### Bug Fixes
* Adjust Help message ([#3044](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3044)) ([ac0035c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ac0035c4fb74e8c4886d13a9c49aecc93e3f9601))
* Clean up dialect loading ([#3045](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3045)) ([57a6e43](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/57a6e43caa4ae6e8184ed842a62cce9d7f71c5df))
* Make sure E4E download path is contained inside the extension global-storage directory ([#3019](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3019)) ([ecb90fa](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ecb90fa145673a82d52b89d20c9e3ce3aef9a936))
* Missing escaping in multiline search pattern ([#3027](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3027)) ([8352f20](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8352f201fad83139813b401587aa27cbb1578b0b))
* Print CLI Analysis command into output channel ([#3021](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3021)) ([e054d20](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e054d205ed51ad40b6e5de0618938737bba78e4b))
* Scheme string comparison ([#3046](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3046)) ([0a505cc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0a505ccb5b46e6eab77d3d43847eea778df8fed5))

### Features
* Millennium language extensions support ([#3022](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3022)) ([dce654e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dce654e98a6954d048b87058b1a2efec2a0b317f))

### Documentation
* Update to README([#3055](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/pull/3055))

## [2.5.0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.4.3...2.5.0) (2026-05-26)

### Bug Fixes
* Allow fullselect as an option after IN keyword ([#3005](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3005)) ([a45578b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a45578bab58823567ff516ab6d1d4b5f57d8a2cb))
* Allow PARAGRAPH as a variable name ([#2909](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2909)) ([e7b938f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e7b938f2570078656b2561bef4e47b0a32cfcd6d))
* Allow SQL expressions prior to LIKE keyword ([#2997](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2997)) ([6dc3008](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6dc30085504e74baf752862bd247c714bbb517e9))
* Apply REPLACE statements after evaluating COPY statements ([#2912](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2912)) ([2f0dd88](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2f0dd884742cf8f57875f78ce957274bc5e3d2bc))
* Avoid document model data race ([1faa667](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1faa667a042e545cb25c6743a7e13064757363c4))
* Better message when field does not exist in structure ([6e11160](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6e1116085d3ed10b4499bbbdf0c9e12364440e32))
* Change notifications do not trigger re-analysis ([#2976](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2976)) ([8bc5d6a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8bc5d6aa2d3756e0706b7a1533f8dae90b49e747))
* CICS web converse & receive commands parsing ([#2864](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2864)) ([ed774f1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ed774f10a76215aeec4b2bd0434f788342c35049))
* Clear copybook resolution cache when Endevor dependency configuration changes ([#2966](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2966)) ([27d3c8a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/27d3c8a64c431cb8752c78fd0bb79438a5e8a406))
* Copybook not found when the hash symbol is in the data set name ([#2951](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2951)) ([cc17306](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cc17306f1b528c360db17621e25897c9144da67c))
* Do not consider string quoted EXEC statement as implicit dialect ([24ceae3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/24ceae3fb1190516f2af5f33e886eaeab1236871))
* Do not show self content of a copybook on hover at location inside a copybook ([126465e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/126465efa2a82e260ae1cc89045eff930180589d))
* Enable checkbox for SQL "None" feature ([#2898](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2898)) ([b973683](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b97368323709da067919caf74705ff795ca0772d))
* False positive unreachable code reported ([#2913](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2913)) ([10e5137](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/10e5137483e57ae4fda640690978b50afa2d061a))
* Fix copybook hover for nested structure [#2886](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2886) ([#2887](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2887)) ([7a4c2f8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7a4c2f8586b671d9ca90f9de0adf864136e9a9e8))
* Fix directive regression ([f382d02](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f382d027a9bea1c3862e7e173b1752f4deb1f26c))
* Fix hover information for FD variables ([#2916](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2916)) ([e595600](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e595600949806eb9ba012499bec5ca88ecceedf0))
* Fix hover information for File Description variable ([#2911](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2911)) ([02d9675](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/02d9675e2d290128b6fba1048d765fed96502797))
* Fix inline perform loop ([#2902](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2902)) ([8dc6f0e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8dc6f0e470bb0e273cad4d00cf96d0c080fab694))
* Fix NPE when comparing nodes ([1b2507e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1b2507eb60a3f4250926d1a6406e78065a3b0c6b))
* Fix reanalysis logic to accommodate analysis mode changes ([#2863](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2863)) ([5050db8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5050db8f6cfe5bd91eaa9bde655e5dc3243dcfd2))
* Fix wrong redirection of procedures ([#3000](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3000)) ([cfc8c9d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cfc8c9dc6b351e4ea23210eefeef0db298d1394e))
* Incorrect preprocessor name ([#2982](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2982)) ([815c378](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/815c378c4d5f31d93bcc33527fb053bfba4a4716))
* Java 8 rejects unrestricted look-behind group in regex ([#2988](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2988)) ([dd11339](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dd1133952579575082914476fa699667b8790e1d))
* Language server should exit when stdin closes ([#2991](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2991)) ([f925fdc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f925fdc52a380c0a3955b469f134ad373c2171b9))
* NPE while parsing invalid picture clause ([#2947](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2947)) ([272e012](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/272e01273b4cf57b54d4551fe3c1874946aab381))
* Out-of-bound access on continuation of almost empty line ([#2908](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2908)) ([4f31bf8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4f31bf86c44a8c6401094f130c65fbd39b205cf1))
* Preprocessor library list should default to the group list ([#2884](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2884)) ([5a5906c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5a5906c994356977dc326591400b15c6cdbabb50))
* Preserve API compatibility with non-VSCode LSP clients ([#2957](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2957)) ([6fc7f37](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6fc7f374a2b7e803bcc84b55244a97ef5ed58cec))
* Proper Java version check and message ([#2923](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2923)) ([8b01628](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8b0162866188f7353ed89f1886303f74984386fb))
* Reduce putBack logging noise ([#2937](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2937)) ([c69b159](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c69b1592242d68e83ff3f86d1b6c9a4ff6aa3101))
* Relax ordering requirements on FETCH FIRST in ROWS and other clauses ([#2995](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2995)) ([44dc82f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/44dc82fa28d583770bd8e5abd0644ffc0c5e5c78))
* Rename preprocessors that originate from Explorer for Endevor ([#2981](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2981)) ([b98f8e0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b98f8e0ebeb4840137b7f2a07e0f1abe70e84710))
* Resource leaks ([#3004](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/3004)) ([d3efb69](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d3efb6917c300836f296222f90bfeb330646e3df))
* Respect workspace settings ([#2999](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2999)) ([ef3a80e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ef3a80e4fe628ff55c110b554bb2948149e3f432))
* Return processor groups if `pgm_conf.json` file is missing or incorrect ([#2872](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2872)) ([b3d073f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b3d073f8c8f13b24d98cf1b85be6880b15cdc332))
* Setting section to use extension name ([#2905](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2905)) ([94d0740](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/94d0740198e800a02fc0254d51e0faf34746c7c6))
* Support CICS condition DSIDERR ([#2992](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2992)) ([07835f6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/07835f6fe5fcee39885ac7c256bfc09f608626bd))
* TERMINAL diagnosed as mandator on CICS SEND statement ([#2948](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2948)) ([a61ee4c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a61ee4c5755241c8bee9e06064af08b72e2fc6ed))
* The completion list contains duplicate snippets ([#2971](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2971)) ([e20addc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e20addc575cdc042ed4308c0673d2c718fcf5c46))
* Unreachable diagnostic is not produced at ERROR level ([#2901](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2901)) ([c62aa93](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c62aa939b4e99a311c8763092162adc468d2a5ee))
* Use correct dialect when loading copybook libs configuration ([#2906](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2906)) ([ea0b863](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ea0b86346da4e53476d6af55d4a41b7d03716e47))
* USS path list in settings is not processed correctly ([#2990](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2990)) ([949d2a2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/949d2a23fbbb20c0d26764f26b3b1e01ef20450b))
* UTF8 PIC clauses not recognized as alphanumeric ([#2953](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2953)) ([70ac588](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/70ac58872742326dfc7cf113f5836bd92bbc3706))

### Features
* Add hover information to paragraphs ([#2860](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2860)) ([e89aeb0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e89aeb0527f04f4e7a6ac027e23ac09510a4dc78))
* Add telemetry event for CCF ([#2855](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2855)) ([4839921](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4839921da507435ec6b8ed5bfe36b5b34ee888c0))
* Allow LIMIT SQL clause ([#2910](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2910)) ([8ac875a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8ac875a52808bb2af5322c55193c08567164e7a8))
* Allow to specify Java location ([#2915](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2915)) ([e0a35a4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e0a35a49c8da87f9c7bc85a91e123877db5de462))
* Analysis activity indicator ([#2961](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2961)) ([d3fa4b5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d3fa4b56e6e62a56617019e25bd6b650877354dc))
* Bulk copybook prefetching ([#2922](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2922)) ([63a0260](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/63a0260e6a87bb7c5cc3b8870f2124a70a216afb))
* CICS DFHVALUE and DFHRESP functions parsing ([#2853](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2853)) ([80b368a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/80b368a0c40e671530161a31201f75c46f1a7d55))
* Create configuration files command ([#2888](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2888)) ([50812ac](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/50812ac8203aa6fcde53036ac1dc19843c37e767))
* Defer control flow analysis if unreachable code detection is off ([#2983](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2983)) ([3430215](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/343021559c9e507041012698c3beda900bba51fe))
* Display version in the cli ([#2956](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2956)) ([efcd720](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/efcd720a6ff78aaaf3ef2af9f06fe849132ea429))
* Enable `Insert Snippet` native command ([#2917](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2917)) ([6551a0c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6551a0c9e31a71bbf248ec6c18e980a59463ef17))
* Enable java-free 3rd party dialects ([#2835](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2835)) ([9372133](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9372133562813e8e7713b84e7e5d34f1402983aa))
* Implement an option to enables syntactic validation of SQL statements inside EXEC SQL blocks ([#2851](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2851)) ([b467f7e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b467f7ebda161bcef5de0578102f9d66608b8381))
* Improve mapping functionality ([#2949](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2949)) ([70ca7e2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/70ca7e237a2d471266dfd028a57bbad9afcc29e4))
* Introduce setting that enables use of comma as a decimal marker in SQL statements ([#2996](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2996)) ([bb5cdea](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bb5cdeaebaf3bd49d64afd74d68486c19af8be41))
* Java compiler directives ([#2747](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2747)) ([7d9ee15](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7d9ee150d67fa1ae04001ab72d8395cf5182b2a3))
* Log Java version ([#2936](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2936)) ([cf26761](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cf267619db8d553a42e8267cfb9e44a415bf49df))
* Make CICS CBL processing logic closer to IBM compiler ([9ea6947](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9ea6947d12c8733193a13b62e2050020ce612d7a))
* Provide coloring to Endevor print ([#2920](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2920)) ([ec3adc0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ec3adc042de0334a223f990b144435df1946fbde))
* Re-introduce zowe cache ([#2984](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2984)) ([a14d336](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a14d3360edd713652a4c9649a2b72f840d875884))
* Renumber and unnumber columns commands ([#2892](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2892)) ([b9b9213](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b9b9213bb6b43e9d27528345b5780453940dcf91))
* Report analysis worker crashes ([#2965](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2965)) ([26ea1d7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/26ea1d7c85742edd21096ad7480fa4b1d183014a))
* Resolve copybooks synchronously ([#2806](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2806)) ([bc7b3ea](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bc7b3ea630575ffaf0549798e9ee351437e6e743))
* Share incomplete analysis reason in API result ([#2970](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2970)) ([214dca2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/214dca2a4eeb22dfef248266b980ce1edcbdc7d2))
* Support British Pound sign ([#2952](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2952)) ([f38e8d5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f38e8d5b409cf2ae95074a279c0e8ef42713ece5))
* Support copybooks in TAR files ([#2945](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2945)) ([0cbf7b4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0cbf7b443a34e08f8d6bd4311f68029509bda2c3))
* Tolerate IDMS Erase & Modify & Store LR statements ([#2894](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2894)) ([70f2186](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/70f2186cd0a893ffb5655286c22b958e1451a8ac))
* Tolerate IDMS OBTAIN LR statement ([#2893](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2893)) ([f7c3d67](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f7c3d676b1489090a370b29054131ab84c431b99))
* Tolerate IDMS ON Clause  ([#2896](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2896)) ([2a4792f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2a4792f80fa2fcb274f4f99df3331c1239fb68cb))
* Tolerate unknown EXEC blocks ([#2950](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2950)) ([889e7ed](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/889e7edb08aa4359402dc230e66833291ecc424c))
* Unused variables ([#2919](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2919)) ([bcadd4a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bcadd4ae76854437005e84636044c24de97cd09f))
* Update Dialect API - add support for variable and procedure names ([#2962](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2962)) ([218d944](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/218d94453eb8a8c828951e4fa6bb400c81c84d8c))
* Update java-free dialect API ([#2890](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2890)) ([f5537d5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f5537d5d46e5a883250b74054270b09e29261917))
* Use processor groups as the dependency model ([#2862](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2862)) ([01437b1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/01437b1bee09ccf2571abbc40c9e2e7975f55437))
* Zowe request throttling ([#2959](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2959)) ([21f2b2a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/21f2b2ac4717c150b2ed54596ca8868200e6316b))

### Performance Improvements
* Improve replacing performance ([#2903](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2903)) ([2663e6a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2663e6a06e40af72f11835bb98d012a298e77144))

### Reverts
* Revert "Test build (#2940)" ([a2ecd79](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a2ecd79e558dd56f1593089b6be53fc6e8c55654)), closes [#2940](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2940)

## [2.4.3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.4.2...2.4.3) (2025-07-23)

### Documentation
* Updates to README([cec5ca2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cec5ca292a6178912c1de27ceed3a247204e5f3f))

## [2.4.2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.4.1...2.4.2) (2025-07-23)

### Documentation
* Updates to README([cec5ca2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cec5ca292a6178912c1de27ceed3a247204e5f3f))


## [2.4.1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.4.0...2.4.1) (2025-07-02)

### Bug Fixes
* 2nd pass usage resolution in usecase engine ([ce402db](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ce402db7a124813cecbbef47ad771f43405be473))
* Added missing keywords ([#2823](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2823)) ([44cf851](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/44cf851209d1c08c6efd3faa165eada7358a048a))
* Avoid dangling rejected promises in control flow analysis ([#2788](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2788)) ([6976b3d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6976b3dcc84b65ed94fed17c6774f2b3d72fcad3))
* Bring missing tests back to build ([ccc60ed](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ccc60edf1121cb61c7a20fd7bbe777c13dfa9eab))
* CICS checkers are sharing state between compilations ([#2833](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2833)) ([3f395da](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3f395da3f95dd2945aa9d61bc714ee55790d2c84))
* CICS Translator directives grammar ([#2818](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2818)) ([bbafe7b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bbafe7bff82b76b343715cd9bfdbb59e2fa577ec))
* DaCo NPE ([963de7b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/963de7be184cfb20bb4a95cfe6118db86c7e8783))
* Do not check Zowe profile if no remote copybooks location is configured ([#2767](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2767)) ([30274f9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/30274f95398d92b2d9ae10ff02bbfac8f1df54b4))
* END ID coloring for HP COBOL ([#2825](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2825)) ([76a415b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/76a415bb817a35da3d3c6722731c36fba72389d5))
* Fix copybook replacing [#2819](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2819) ([#2827](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2827)) ([f16217e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f16217ecaac487d3a4ff68938eedf2cc10bf7f21))
* Fix evaluate statement ([c2ba1be](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c2ba1be4f6b6c7f9043632e2f4ffe19c25794653))
* Fix Go To Definition ([0b38d48](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0b38d4871e290532f4f35fe988b50d4d11d7553a))
* Fix infinite logging loop ([#2858](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2858)) ([5f838a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5f838a18215848c455332f0166e07a7fe47becba))
* Fix reference from copybooks ([#2857](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/pull/2857))([4017bd5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4017bd528103142c7276d5a7e3a5b3dedb1c12e3))
* Fix snippet generation for small copybooks ([#2817](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2817)) ([f814905](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f814905f862736ddf4f4472df3b4e4556f155757))
* Fix unwrapping variables if same copybook is placed multiple times ([fdb43b1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/fdb43b1eebdb0007f5226838f4ae87bec4d499e1))
* Fix wrong identification of floating comment [#2837](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2837) ([1581dd2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1581dd2807145eafcef7348ad1f9a3b44f936f70))
* IDMS nested copybooks ([dfbc749](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dfbc749daf61d00d24d5427fd8fbe80fbd3740d2))
* Ignore didChangeConfiguration events which do not impact the analysis ([#2850](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2850)) ([c6b617e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c6b617ea7e3a4cd87bc197199e617c44037761c8))
* Infinite loop on Endevor configuration retrieval failure ([#2834](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2834)) ([459fc63](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/459fc632db07327ebf92aad7caeed4fe3d8e3585))
* Insert COBOL Snippets now returns correct entry when there are duplicate prefixes ([#2808](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2808)) ([d19a017](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d19a0171e3c8339472a6374f4beab37677d715c0))
* Prevent zowe profile popup for local only programs ([#2771](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2771)) ([536c941](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/536c941b799539d19529bf8b9df0a44d7e37711a))
* Propagate replace to the nested copybooks ([#2849](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/pull/2849))([7efad16be](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7efad16be8ac8b9c31e818ecf4399637fd88ce30))
* Procedure division and declaratives ens in multitokens for usecase engine ([e446c7e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e446c7e2f133fa361cf1b923fc4d9c8717f88fe9))
* Reduce false positive diagnostics ([#2802](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2802)) ([6d95551](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6d95551aceecf674a98427cf21231ec5dfc0c71c))
* Remove possible section check in usecase engine ([7fe024e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7fe024e0dd53b84e45d07524dd050b8bf65a7b7f))
* Remove server copybooks completions ([#2768](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2768)) ([42359a0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/42359a071cec53871423084ce777e1319e4083b7))
* Support diagnostics in paragraph usages ([57a6e13](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/57a6e136facbf4161292e459b758b7521a67c46c))
* Toggle comment commmand should ignore extra line in the selection ([#2760](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2760)) ([b755512](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b755512b636f146b05a47c9c874dcb435b3ab25f))
* Tolerate both types of CICS literals without configuration ([#2847](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2847)) ([1ad78ff](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1ad78ff2eba85038707dd771d5001b6d89237cb8))
* Update grammar for create and alter db2 index ([#2751](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2751)) ([00d7253](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/00d72531be42940a7fa08844abde76c957d84863))
* Use default dialect name for SQL dialect ([#2770](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2770)) ([2f8bc28](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2f8bc2865eb5ec667e28a67015a3770ec2c1abcc))
* Use real copybook location from configuration to check credentials ([#2593](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2593)) ([0d8d11f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0d8d11f233b37dbf8241838c0ef9dab7963e767a))
* Usecase grammar issues ([6556178](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6556178f113b425cc5814070fa8cc50291667c02))
* Use TextDecoder instead of Buffer module for decoding base64 string ([00f7a70](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/00f7a70ef5f4c383003b56098c3eaa99d0b49ed9))
* Variable unwrap ([8ef5cd2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8ef5cd21655b48c8c76df9c991eb252c817d52fa))

### Features
* Add missing abbreviations for CICS translator options ([#2801](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2801)) ([37699cd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/37699cd427adbb0c86634a8cfaec54545a4b574d))
* CICS NOLENGTH compiler option ([#2822](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2822)) ([10774b0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/10774b07ef64896f50881326dd0a280bac1857dd))
* CICS translator directives APOST and QUOTE ([#2840](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2840)) ([5410fe7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5410fe7abd80f05b970ef4ad0a9b6e8c1abaecb6))
* Code snippets A-C ([#2757](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2757)) ([0ae2598](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0ae259824914fb01f9aac5eb1b6108c6352fcdae))
* Code snippets D-F ([#2794](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2794)) ([13ec3ed](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/13ec3ed51dfa1bb1f09794a15df87a20114b30d5))
* Code snippets G-O ([#2824](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2824)) ([bad7fca](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bad7fcaf0a9f653be3e350d16d1f9b7820b91cbe))
* Code snippets P-R ([#2832](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2832)) ([95481f5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/95481f590f0e328c6ce9169ca0d974a5a8707ce2))
* Code snippets S-Z ([#2842](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2842)) ([b5f74bb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b5f74bb2a576205d4aa8fc142d03d14e96e22b3a))
* Enable remote copybook definitions in processor groups ([#2758](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2758)) ([0f925e3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0f925e3b6f36ca92865df1c8d079c30c93f93e8c))
* Filter diagnostics ([#2789](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/pull/2789))([8e1907a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8e1907a727142c045cb273ae0360750414e725a9))
* Find references from copybooks ([#2826](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2826)) ([c3b74f8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c3b74f898dc375905ab7bd6f17e5e8bd966fc1cb))
* Go to definition from copybooks ([#2830](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2830)) ([b8c824d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b8c824d6cb431c2125f9c24345c90b5249bbcfbf))
* Remote copybooks completions ([#2693](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2693)) ([ca49689](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ca4968985a4a6031e69b21f62135e46eb3a70ff9))
* Support IN/OF for procedures in TestCaseEngine grammar ([d6e51df](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d6e51dfe38340168334e43bf17ac940a24d5e282))
* Support remote copybook definitions in preprocessors ([#2775](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2775)) ([00677e7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/00677e7ba98de1f20d6a510d6169b60fc227fe86))

### Performance Improvements
* Don't clone arrays for CodeBlockUsageNode ([75ca192](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/75ca19240b15dc6c016c497eeb86a9c8d043d70a))
* One pass reference resolution for usecase engine ([ea077a4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ea077a4aea711aa5cf5a366215c1b8ee585934b4))

### Reverts
* Revert "chore: make unwrap variables simpler" ([7bece12](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7bece12c83182e18d60fbf972e828b8ccf3f9ce7))
* Revert "chore: remove unrelated changes and some optimisations" ([8fe10e7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8fe10e7baa3a6e04e0498079a7f88e67f861eae1))

## [2.4.0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.3.0...2.4.0) (2025-02-25)

### Bug Fixes
* Accept SSRange without parentheses ([d280854](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d280854d6efb26947921a61624f82e75b1bf3fd5))
* Add missing keyword to suggestions ([#2653](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2653)) ([c0fb617](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c0fb61736175812305787428bc1b92467777ba60))
* Add missing suggestions of CICS Assign Command keywords ([#2591](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2591)) ([b8f5d1f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b8f5d1fff34862f971cd60277ff6757bdc3ae172))
* Added check when SYSID is used ([#2723](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2723)) ([ee91f71](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ee91f710024da0b45c67ec4219a7d41f9917d36c))
* Address some multithreading issues ([adc9a8a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/adc9a8ab103ebce466148fb0fc99498c262bcdae))
* Blob size parsing ([5dc3e7b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5dc3e7baacd948eb7f01f46bfe1ba5a3cfa75c55))
* CFAST snippets generation ([cac42ff](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cac42ff7ca127568b65fcb21e9c50bb1e1caadcd))
* CICS command defects ([#2692](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2692)) ([8e51929](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8e5192996172dc8b3c0ec0ce23cbfbb05ba5d7ef)), ([#2694](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2694)) ([b17ae54](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b17ae541312a1ad4f4f34a500ccd3558f1ddc099)), ([9c2a4a4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9c2a4a4af9fa1a97d5fdfd98299bff244481f7de))
* CICS CONVERSE command ([#2541](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2541)) ([719e72f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/719e72f4223a5c46b96da21152fbb02a382cccbc))
* CICS CREATE SYSTEM Command: Discard & Complete ([#2684](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2684)) ([66cfc73](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/66cfc7333dd91d999836dbb2edc46c637b5a018a))
* CICS CSD Command Defects ([#2712](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2712)) ([3aec8db](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3aec8db96fdfc899b8d64336f33d82ce508ff465))
* CICS ENTER TRACENUM Command ([#2587](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2587)) ([94881bd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/94881bd4d1e98332c26bc80a68f6d0d904781774))
* CICS FORCE TIMER Command ([#2590](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2590)) ([55292ed](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/55292edd15dca9386f85de42d2eba772158cb273))
* CICS FORMATTIME Command ([#2599](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2599)) ([21370fc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/21370fcc2d308f2568d0f126578084ff45fd5811))
* CICS FREEMAIN Command ([#2617](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2617)) ([8088553](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/808855358cfc1e43c2d8b7fcdba83ea92bdbaa42))
* CICS HANDLE Ignore conditions defect ([#2714](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2714)) ([12c713d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/12c713d71c2742972659b7c63fd338154f8c87e3))
* CICS INQUIRE command ([#2604](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2604)) ([2b97c07](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2b97c071bc7ec1efdf7a10bb38f2604043e213c9))
* CICS keywords ([#2741](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2741)) ([19a0714](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/19a0714cfa4da445ca4707edb02acd52ad0f450a))
* CICS MOVE command ([#2603](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2603)) ([55985a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/55985a1ceabc1d70daa46eef1423ccc6bac2214a))
* CICS PERFORM Statistics Record conflicting options ([#2708](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2708)) ([da4ba6e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/da4ba6e0e94e569cad9681070e7f06822aa08bae))
* CICS PERFORM System Command mandatory options  ([#2709](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2709)) ([c4acd84](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c4acd8418a3a4577b319c617f3bcbe0146082693))
* CICS QUERY command flexibility ([#2594](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2594)) ([577ffef](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/577ffef19984e80bb440b10474bf0c5e807e374e))
* CICS READQ TD LENGTH mandatory check ([#2654](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2654)) ([9ecfc9a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9ecfc9aad798aaeb5bbac633c179c47a2a6a52ac))
* CICS RECEIVE defects ([#2696](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2696)) ([45f2050](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/45f20503b27bd9b18b3b0843bd44e48e9f5db737))
* CICS RUN command ([#2597](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2597)) ([4ce6c08](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4ce6c08e71e52376a3929f3a5740eb5ba2c61e10))
* CICS SEND defects ([#2711](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2711)) ([2717172](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/271717233e7e78710448399a0bec290a1c17d17f))
* CICS SET defects ([#2732](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2732)) ([a44319b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a44319b4ed495f1e8052cf0aaffeff70dc32da49))
* CICS START defects ([#2725](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2725)) ([b857e3f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b857e3ffbce284db9bddc7987c808248c5a5a9ce))
* CICS SUSPEND improvements ([#2655](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2655)) ([d81854d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d81854df6a8e8b1c908d7ec6a83dc6ea008d92ce))
* CICS TRANSFORM defects ([#2722](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2722)) ([14265a8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/14265a8628c68f4e99440825d8d39ecb89c767b8))
* CICS WEB command ([#2469](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2469)) ([e00aaad](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e00aaad3cb4993fd6ff3c038886aa44564b9acc7))
* CICS WEB defect ([#2734](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2734)) ([5d516c5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5d516c563214964bfbea88e97c4686de61ddee63))
* Clear copybook cache command should not fail if cache directory does not exist ([#2585](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2585)) ([4171259](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4171259d05c80be086e9eed217a4e98eebbf36ba))
* Commands only available in Assembly ([#2731](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2731)) ([2b6292d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2b6292dd839d459f04c5b3a79268b9fb169789a9))
* Copybooks are not resolved after downloaded from Endevor ([#2641](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2641)) ([a3a0266](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a3a0266f8bbe2d6bb05f5fb6e702d30cc0dbee06))
* Correct grammar to align with IBM compiler ([8483bc2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8483bc2cd8d53bdedd9295fa2a1e028ebf114546))
* DB2 decimal "1." case support ([9debfba](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9debfbafac15a21986029035522101ea4b464691))
* Decode file name for analysis process notification ([3c6157c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3c6157cc822d62ee50b1e0f61c323c821b08b8e1))
* Defects found in CICS INQUIRE ([#2661](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2661)) ([a9c3d1d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a9c3d1d27f12febd2e35474a9b7dc70e87c6fb64))
* Disable program bugs ([#2710](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2710)) ([b0631d1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b0631d131a759261814e78bbff8c54f484d63ce4))
* Do not show previous benchmark logs for an uri ([9cc80b7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9cc80b70dd06716ed5ed4e0d3cc12cb8cac71f37))
* Don't search copybooks if no paths are specified ([79be346](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/79be3468b0c135fc52a9c7a4ebcfa2e712a2d938))
* ENDBR defects DE621202 & DE621201 ([#2596](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2596)) ([4baefd0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4baefd0be6c24ad0fbbd9be7c1e0e457b0841b80))
* Fix CFAST json representation ([#2691](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2691)) ([ce9cdc4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ce9cdc464dd167ac4a6325e9d34ddd2300f3b6c5))
* Fix document model synchronization ([#2563](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2563)) ([3df7e16](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3df7e16ef787be65dc0f5d157763a3718a870234))
* Fix Inline Perform CFAST node generation ([#2682](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2682)) ([d40dc9f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d40dc9f12cbcc14c970470be3e4196aa896c27e1))
* Fix SET statement error for non table variables ([#2572](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2572)) ([b98d37f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b98d37fc51fe081104f0c10eeefa229f440480ab))
* Get file desc from sym table instead of looking for it all the time. ([2244b46](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2244b46c7d07766c1b78f348f2d420157fa754ae))
* Global variable search ([bc32fa7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bc32fa7099231942e32d100ebe10c49fcae88e61))
* Inquire defects ([#2673](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2673)) ([0cfb0ad](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0cfb0adbd46e84c06ee77fbd70886282e559df58))
* Issue misspelled warning only when it makes sense ([#2698](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2698)) ([367a412](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/367a4123e5b052a7754e76c2d7fc5910048fa66e))
* Keep original error message ([f19a08b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f19a08b1a0ae3e4f7649a00dea508d5dc871dfca))
* LASTSECDTIME recognition and EXCI option ([#2681](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2681)) ([ca6c69b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ca6c69b8f32cdff5b45de9b25e27fe485e02ca59))
* Missing copybooks suggestions inside copybooks ([43ab946](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/43ab9465ae09b4d686dc9486418e87d5bce864cd))
* Moved setTrace method to correct class ([#2571](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2571)) ([0990458](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/09904583f977e076cd5c1e04c8a5a7dcfbfb2ee1))
* Nested program search ([8d31e4b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8d31e4b522438cf11042b2ab39405340d69bd674))
* Node traverse order and cleanups ([6d65da4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6d65da412f3dc39e3b38afe09a6369db79915d89))
* Remove argument from DBCONN and MQCONN ([#2686](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2686)) ([d1aa802](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d1aa802ef1bdf37eac0c4c96281cc2b90c9ff61c))
* Remove grammar for create/alter compiled SQL scalar function ([#2738](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2738)) ([23c5880](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/23c5880c7a8f2b90f25bd616600eb8c01ae8f627))
* Remove INTO/SET requirement for CONVERSE ([#2739](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2739)) ([ffc5ad8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ffc5ad8bde034037855d371dc840ea1fe5b4236c))
* Return inheritance support to ast processor ([1ea941f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1ea941f30809881bf6631dfafe33eebd12254670))
* ROUTE grammar for TIME token ([#2721](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2721)) ([d58c6f9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d58c6f9741a76d0544e345982bc9e4b3ce8e2f0f))
* SQL DB2 declare rule ([d9de51f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d9de51ff17e0e3fadba7cc055406ebceec4f24a7))
* STARTBROWSE ([#2733](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2733)) ([b01f5cf](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b01f5cf265e1a0d1ed01bb5d2e1830b42be98250))
* Subroutine resolving ([#2638](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2638)) ([c7821f9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c7821f969be8004ceb3d86ff4bd60169a197ee8b))
* Support BYTE-LENGTH clause for utf-8 pic clause [#2558](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2558) ([f8606ae](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f8606ae940d96842fb4da78a13d8641b7946ea51))
* TEST EVENT options ([#2624](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2624)) ([dd31a84](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dd31a847c8cac88900d74a798c3da5d8584ac7b5))
* UNLOCK options ([#2618](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2618)) ([a6ac6cb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a6ac6cb8cb6ccb37bf20c2dcdaa23bf482f86291))
* Unsynchronize userDefinedFunctions in SymbolAccumulator ([1a57e97](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1a57e97b8ac49e8bfbbbc2b2c8e1b5931cb96780))
* Update alter table grammar ([#2727](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2727)) ([21b144b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/21b144bc3d99fca446f3e7c4c84803d38274651c))
* Update create tablespace as per documentation ([#2750](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2750)) ([2915096](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2915096fd6f21755af60dcc3af70b5218bd5773a))
* Update dependencies so we can use java 23 to build the project ([ba49ff0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ba49ff0d45637c4637ea1ff0c845ed618c19c0f9))
* Use default local copybooks path only if no remote path is set ([#2674](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2674)) ([97b0181](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/97b0181dff45d5d395833b43fa853a2b3bc57938))
* Use start as end token range for incomplete contexts ([64beaca](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/64beaca834c6bb1881d893f1c1ea166c8a45319e))
* Using parent context ([#2660](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2660)) ([c938544](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c938544708ee880f7f8d961479e249fa0da33cf4))
* WAITCICS options ([#2621](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2621)) ([828f2f6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/828f2f6cd9e476883d7cc8a7de53445c515fc86b))
* WSAEPR options ([#2627](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2627)) ([73b7a57](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/73b7a57cfd873e1619f591cae09aa16f81024254))

### Features
* Add semantic checks for the variables used in procedure division header ([f8be5ea](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f8be5ea66b8e4661ff1827886bc02869232036c1))
* Add support for CICS RETURN for CCF ([#2713](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2713)) ([505152a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/505152a65ff7cb14f0f959b8c5f0486adc4034a2))
* Add support for EXIT PERFORM statement for CCF ([#2647](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2647)) ([0e3e529](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0e3e529161621dc25ad6e26f97a594e45c562379))
* Add support for telemetry to web version ([7be4914](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7be49143e5240bd2d80cac3061d50587f11493d6))
* Add UNTIL EXIT clause information to the Inline Perform CFAST node ([#2675](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2675)) ([af04f7c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/af04f7c0d3e7b8ade13554c7ecae88894ac4dd74))
* CICS Collect Statistics System Command ([#2706](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2706)) ([504defc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/504defc1e4b519e441554fcdcfd4d630f5231086))
* CICS CREATE SYSTEM Command ([#2666](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2666)) ([540b61f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/540b61f833b3026f393c136813b9f1736074ab26))
* CICS CSD Command  ([#2703](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2703)) ([c95316d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c95316dddefb72cce4ebfab6691128379ac1764a))
* CICS DISCARD statement ([#2657](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2657)) ([05406fe](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/05406fefeddbf0acb9858184d50d2c7b3ff9cf6f))
* CICS FREE Improvements ([#2715](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2715)) ([a7832ae](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a7832ae307b02b0d27d487a099125d9734f7e372))
* CICS GDS commands only available in Assembly ([#2736](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2736)) ([96d0e35](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/96d0e35d8a700be7089b542edd3ffc96fa33c10b))
* CICS GET64 container improvements ([#2695](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2695)) ([48699dc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/48699dcad183e4ddd6dec972d159c9115c799a87))
* CICS GETMAIN64 improvements ([#2644](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2644)) ([66c1938](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/66c1938841eeeeb2e71b4ef0b371353b4559cc1a))
* CICS GETNEXT improvements ([#2664](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2664)) ([d553119](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d5531197b8ebfba5c814986fcc7b903f6f1e6cdd))
* CICS PERFORM System Command ([#2699](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2699)) ([fdadefb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/fdadefbb1bff9453b93f031489f959d3850b6375))
* CICS PUT CONTAINER improvements ([#2598](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2598)) ([4df8c23](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4df8c2398e46dcc5a70e6ca1b4959908b1bbbc70))
* CICS READ improvements ([#2576](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2576)) ([fa11a65](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/fa11a655e820f3b1d644b44525f4741e24e6e787))
* CICS REQUEST improvements ([#2602](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2602)) ([d0f7b67](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d0f7b67ca78cdfbf2ab325ae5ef588465329e087))
* CICS RESUME improvements ([#2622](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2622)) ([918996f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/918996f875d37f3a13cdebe29754ab914f935335))
* CICS RESYNC Entryname Sp command  ([#2705](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2705)) ([43c0ddc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/43c0ddc24451b060f20e6b104c655978692c27ec))
* CICS RETURN improvements ([#2623](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2623)) ([c4f103a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c4f103a9f7a243b06310c4574fb6a32ae53dc9a7))
* CICS REWIND COUNTER Command ([#2669](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2669)) ([4343ff6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4343ff6eef3bfb1eb8ddab7c278389f8bb8224c8))
* CICS REWRITE improvements ([#2625](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2625)) ([f708c57](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f708c57296922183aa2d8688b9bfc985bbfb98f2))
* CICS ROUTE improvements ([#2626](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2626)) ([ecb4754](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ecb4754daa53995d21ba6e4a1e57c7493f12a45e))
* CICS SIGNON improvements ([#2607](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2607)) ([03c6de0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/03c6de03baa491e373b57549c3bae702fe71cb97))
* CICS SOAPFAULT improvements ([#2589](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2589)) ([1f308b2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1f308b23f8ceee5c402163ffee1c3d8d856b6ac7))
* CICS SP Enable and Disable Program ([#2685](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2685)) ([2415d6c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2415d6cd7233be4a4893f1d6c3ddb39f1ac7599c))
* CICS START improvements ([#2704](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2704)) ([4bd8372](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4bd83729dcb619bcf0f6e32069ec058bc96a700a))
* CICS STARTBROWSE improvements ([#2501](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2501)) ([e5000ee](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e5000eee2adac0bfe3a8d11ff39092849bff25a6))
* CICS system extract ([#2656](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2656)) ([6748067](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/67480673b62baed515e0f5ef51b3e88ec51792c9))
* CICS System SET command ([#2680](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2680)) ([7ad2d20](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7ad2d209f3e242d8ade09c98bebd6d50011829a9))
* CICS TRANSFORM improvements ([#2549](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2549)) ([5278f6d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5278f6d8a161c48bb7112744c95ee56e6dd3f524))
* CICS WEB statement rewrite ([#2702](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2702)) ([ed23ce2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ed23ce23f6d86d020723451be10f69d99561c139))
* Clean up create and alter Db2 grammar ([38d9c8f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/38d9c8f24a63d1d0462c98d0207cd07403786b06))
* Disable telemetry if there is no telemetry key provided. ([6ce090f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6ce090f4adff123734c71dc14f5102509cab25f8))
* Enable smart-tab command in web extension ([#2560](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2560)) ([ec70024](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ec70024f7860445e8b30f077b93c2831afb599d3))
* Expect a telemetry key in the file ([3e2588a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3e2588a8df039347b79c9d142f0c07b57f9bc625))
* Implementation of DOCUMENT statement in CICS ([#2687](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2687)) ([0de1e39](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0de1e3991ed1239de23445bffbfe393ee3744db4))
* Implementation of FETCH statement in CICS ([#2689](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2689)) ([2aa2a80](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2aa2a806b6e79e841bc71012c4b1ef2804c3f74f))
* Implementation of HANDLE statement in CICS ([#2592](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2592)) ([813fa65](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/813fa6519ac1a45da5eaf5cab343f2e4d908be63))
* Implementation of IGNORE statement in CICS ([#2612](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2612)) ([8beccfe](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8beccfee1f3d567de04131b7b92c2c83c20b79bf))
* Implementation of LOAD statement in CICS ([#2613](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2613)) ([f8b5da0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f8b5da0b82fb866fdb29722868f88edc65037247))
* Implementation of MONITOR statement in CICS ([#2614](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2614)) ([1d0a09c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1d0a09c81efe9ee50bc5547a6ff09e4b455d7434))
* Implementation of POINT statement in CICS ([#2615](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2615)) ([2b4c4d1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2b4c4d1877c4131c307c813fcbf85993a87b2255))
* Implementation of POP HANDLE statement in CICS ([#2616](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2616)) ([533e2cc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/533e2ccda34dece18e417777e6aace10b7b5cdc5))
* Implementation of POST statement in CICS ([#2619](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2619)) ([4b82226](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4b822263462d4f3c8566abc4becf7806247c037d))
* Implementation of RELEASE statement in CICS ([#2620](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2620)) ([b255aa3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b255aa3fa8001aa42c3eff522c9fe69bbe3a4720))
* Implementation of REMOVE statement in CICS ([#2629](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2629)) ([300d00e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/300d00e2f7a5ff185f5c79f9207277c8db8c5db4))
* Implementation of RESET statement in CICS ([#2606](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2606)) ([3e79fec](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3e79fec19c2ff78eaf7c1be528e9fe0fe752b72e))
* Implementation of RESETBR statement in CICS ([#2670](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2670)) ([68bc6b7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/68bc6b7ae04beedc0b7797d1f182ae9b1fd79c84))
* Implementation of SIGNAL statement in CICS ([#2628](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2628)) ([151a44f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/151a44ff33b762d1c4937a8034779bc8f9184992))
* Implementation of SPOOLCLOSE statement in CICS ([#2630](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2630)) ([bbafd83](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bbafd83323efc9d358773c89fe14410d5cf56869))
* Implementation of SPOOLOPEN statement in CICS ([#2608](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2608)) ([5906354](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/590635436d9df5f52f7452edd3c3855846d34509))
* Implementation of SPOOLREAD statement in CICS ([#2631](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2631)) ([5a5a6a9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5a5a6a9f079c0de03889af4a774b470212c3c4f8))
* Implementation of SPOOLWRITE statement in CICS ([#2632](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2632)) ([bcde7a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bcde7a132bdaf9adeb0c59700e169fa2d4c7f6ea))
* Implementation of STARTBR statement in CICS ([#2633](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2633)) ([89dbb59](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/89dbb59ccf244d2968af547d12fd683c942f0770))
* Implementation of SYNCPONT statement in CICS ([#2634](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2634)) ([206be3d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/206be3dfb74aa4a92692b9447ae0c75c063d52b1))
* Implementation of UPDATE statement in CICS ([#2635](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2635)) ([7896fb0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7896fb0e20cdbe78d55c16b4348b9aaeb46ef7a0))
* Implementation of VERIFY statement in CICS ([#2583](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2583)) ([4fc9456](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4fc94561f76c30bda8d98122990810627b305c30))
* Implementation of WSACONTEXT statement in CICS ([#2688](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2688)) ([efacc42](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/efacc42e7ede320bebc37cef004a29dc29d80af3))
* More accurate recovery from END_EXEC error in Db2Sql parser ([39a10e6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/39a10e66afac6bf10a6bfd804df30e78b2f376ac))
* Provide LSPConfig overrides ([#2578](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2578)) ([02e41e1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/02e41e1bb860ee6d62dfa7f8b5e98d73c14b8d3a))
* Resolve local copybooks automatically if no configuration is provided ([#2665](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2665)) ([d312a49](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d312a49afa5ad413313fd24fcc07a8bed7cd5af2))
* Support CICS ACQUIRE TERMINAL command ([#2677](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2677)) ([ff1b476](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ff1b47620de68510c089d73645861fe4c86448bc))
* Uppercase/Lowercase All Non-literal Tokens With Formatting ([#2553](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2553)) ([5f71288](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5f712889f57e34f6e82ebf922230ae8be54b7f0a))
* Use latest  github action for graalvm setup ([f854a48](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f854a486c1be068aba2399abb46051e6f2d54f29))
* Better support for repository ([#2060](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2060))([b561cbb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b561cbb794fd5b5322ac9a3ada141869c820a84a))
* Support COBOL functions (#2444) ([092e919](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/092e91928c0f5f9389f3e16e480ccf9619146aea)), closes [#1926](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/1926)

### Performance Improvements
* Accumulate the changes in shapeSectionsAndParagraphs method ([9ff8d31](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9ff8d3121d43fc147f54c5552af746c0831174c5))
* Avoid repeated regex compilation ([347969f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/347969f763d079b427a7135f36c46e033594272a))
* Binary_host_variable_type rule optimization ([a048ece](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a048ecea48eacf4e6bb0a31f47e35213b0fd1070))
* CopybookId lookup from uri ([eaab02b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/eaab02bba8266f705dd42180c860b2e07fc0bbd0))
* Enhance PERFORM statement ([acf381e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/acf381ecee5867c965f5bc44a2ec5c5538e03493))
* Improve calculateDistance for keywords logic ([e99ea43](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e99ea430228bf844084b0ac079748c9dec3b6d2e))
* Improve tree transformation stage performance ([1ce290a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1ce290a8d0826d936c6c6cf7ce97e3716ba3ee48))
* Make sqlCode greedy ([b09b570](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b09b570cdeec4736abb759e387b2ed090be1c3b2))
* Optimize variable usage lookup ([bb33bba](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bb33bbae8b73c1e10b7411f6cdc9de3cef6597fa))
* Remove experimental parser ([ce3cfe0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ce3cfe05072ad8b9fc51ad41a18621e243293c76))
* Remove quadratic node check ([8fe79ad](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8fe79ad7f19ba957eb38dc293d0e0e9aae451b29))
* Restrict ELSE processing ([3f7406c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3f7406c07b596929911add5224bf0eb4681ac239))
* Track current program for tree processors ([213832e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/213832e515f9036e82a260422e4059874ded1d54))

## [2.3.0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.2.0...2.3.0) (2024-10-24)

### Bug Fixes
* Add missing CopyBookDTO to native configuration ([05b7288](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/05b7288d8bf4a04ff5421a4960bf3368bcf7d791))
* Adjust copy node at right location in the parent's child list structure ([17dd137](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/17dd1377d938505a267a54d9c1c669589d70d228)), closes [PR#2439](https://github.com/PR/issues/2439)
* Align TS types with json schema ([533fccb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/533fccbe37024e3da3467332c061a105862d43ad))
* Allow SQL object names with unicode char not limited to [A-Z0-9] ([cfef9b9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cfef9b91af22dca017856fd6a24d562d3e066a2e))
* Avoid token typos ([#2520](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2520)) ([f6d1527](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f6d1527458dceab45db0bacb7dd025631e5ee105))
* CICS Allocate ([#2454](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2454)) ([d4de416](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d4de4163e6416f41dcc8faddf408a38dbe217f3b))
* CICS defects found during release testing ([#2508](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2508)) ([d0f8314](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d0f83148150cd63171af565f189bc0c4e2aaee85))
* CICS ISSUE WAIT command defect ([#2534](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2534)) ([3f8c6be](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3f8c6bee5eeb42b80c3dcfc31ac4db2c8565656f))
* CICS preprocessor parsing error handling ([#2462](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2462)) ([b789163](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b7891633fc831bf089e4d378e3a7f7cb1a8aed7e))
* CICS Receive Commands ([#2431](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2431)) ([00f17fb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/00f17fbbc00b1edceb3da7bbbebaaaf2bb011bc2))
* DaCo dot handling ([7f2af07](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7f2af07ac877a84a6af2dc3ad7e8425095ad9386))
* Don't hide commands in web UI and show path to CP folder if we can't open it. ([d8c4b5c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d8c4b5cb15f5fe65ef76772be7ae5cdc4134ec18))
* Error message in test ([f661d79](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f661d797f6569ea624b285dc90c5365c4e78ec2f))
* Fix colon for WHENEVER statement ([#2509](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2509)) ([f9a15a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f9a15a1c766eb505c3027c817fafe8310f84d1bd))
* Fix copybook text insertion for multiline statements ([#2538](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2538)) ([2455ff9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2455ff9250e044aeb0e9440fdb17007b6074f510))
* Fix issue while fecthing zowe profile ([98506bc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/98506bce478bd501392dceea041b26782e58dda3))
* Fix name range determination ([#2540](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2540)) ([e5b98c8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e5b98c8826f6fbfb54833e4a6c05a547c1b37e1a))
* Fix snippet text for sections and paragraphs ([#2533](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2533)) ([39b0337](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/39b0337904bef9d5a00f95fd980ccaba7b39d4fd))
* Fix tests ([00d36a4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/00d36a427e3294be5ca83a95ccbc7f077348e4bd))
* Incline with the diagnostics level generated by IBM COBOL compiler for deprecated diagnostics ([b04be46](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b04be46f72caf8cbfb021a212e503c3159d3dfb9))
* Incline with the diagnostics level generated by IBM compiler ([383d2de](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/383d2deba1c89e9162e161ffbff734cb3e51564c))
* Incline with the IBM COBOL compiler which allows "BIT", "CONDITION" and "CURSOR" as variable names ([6e0ab7c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6e0ab7c7075037d9ed327be87bbb896b306192fe))
* Procedure division return variable support ([be145a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/be145a1150180fae524966ef80bc8c53ff70e47c))
* Provide unknown node name for document symbol without name ([dc3bab5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dc3bab53a9ba91fe5cd627a3bdf7274bd97edc7f))
* Remove expcobol language id ([7b02e0b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7b02e0b7fd6b1bc38f55cba012b537cec7f41437))
* Remove Java 9 function call ([#2461](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2461)) ([c52021b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c52021b3223e2d9c179e97ef66acb6443dc1335f))
* Timestamp specification not allowed in the DECLARE TABLE statement ([#2468](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2468)) ([08ba90e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/08ba90ec37b6bdb50f812c5d8d9257e74bc8d9d7))
* Update reflection config for native build ([348b036](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/348b036186373411b58131b390eb7b53ceab9adf))
* Use VSCode API to read processor groups files ([ec80188](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ec801883ee4ad479f9d8df9772b0d9e6ab522b77))
* Volume checking flow ([db47d00](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/db47d00882d3371111dfaba5c42980d2576c87d2))

### Features
* Add CICS Acquire statement  ([#2483](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2483)) ([f7cfa0d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f7cfa0dca51176a52d03040ed0a9ab5070b34383))
* Allow repeating analysis in CLI ([#2476](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2476)) ([e5255b0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e5255b0b220fdc045ea6293049d4ff6168438792))
* Bridge for git initial support ([92365c4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/92365c45c00286df281b8806dd832100a90099b5))
* Enhance CICS WAIT command support ([#2478](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2478)) ([028c94c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/028c94c8c29fcdc8655252d5e0c61cd4046959c8))
* Filter CFAST programs based on the selection ([cc5e7f5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cc5e7f5daba9ce4bf3a5f1044081c0a3d99803a0))
* Improve CICS CONVERSE command support ([#2433](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2433)) ([8695e5b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8695e5b3f071c42cd2f7f52b5103e76f6a5b9bf2))
* Support for CICS DEFINE statement ([#2459](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2459)) ([956871c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/956871c90bb0ded16b6b8f20d54d096d7927321c))
* Support for CICS EXTRACT statement ([#2463](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2463)) ([2494159](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/24941590026012037a2995a282bb036eb8a7718c))
* Support relative paths from the current file ([#2417](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2417)) ([9f4d605](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9f4d605728d233cc8f61b4f5346f347c23043565))

### Performance Improvements
* Avoid creating lists ([#2491](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2491)) ([2f6b492](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2f6b492cd4c5a4c9677cdf50dd6cf8e874617635))
* Avoid stringifying extended document ([#2480](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2480)) ([4635126](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/463512687adfdaabdc44e088315f832a96344ef6))
* Defer map allocation ([#2492](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2492)) ([47c2d87](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/47c2d873182d231ef6e3a23885f815d07cde9065))
* Do not keep history of all tokens ever encountered ([#2487](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2487)) ([cc93b51](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cc93b51300f4d42b8b044d88226d9212ac3e7b3c))
* Do not reinvent identity ([#2493](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2493)) ([32ede60](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/32ede600944b1736eabc79149e1ab01019d56a07))
* Keyword suggestions ([#2479](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2479)) ([4a2b2ca](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4a2b2ca5631905d1455f335faf7dc8d85a5b9096))
* Pptimize preprocessor parser ([28111b9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/28111b9eb012987bb92487c91533e66e46741fc3))
* Preprocessor grammar optimization ([f878205](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f8782056a1dc028bcd6265ec95e17a1d6bde5243))
* Remove unnecessary rules from preprocessor grammar ([654e1e2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/654e1e2a297e45f95a5e5e3fb5cad37cc73288df))
* Simpler area checking ([#2494](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2494)) ([e935c20](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e935c201be695c80af94f587ba597c9949f8207f))
* Stricter END-EVALUATE requirements ([#2490](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2490)) ([595c788](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/595c7886fbd50242d2d46584858999c22ac08f2b))

### Reverts
* Revert "chore: update vscode test package" ([64271f8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/64271f80c5bc20dfca352125f345824c4481f3e1))
* Revert "chore: add debug logger" ([ef2c2bd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ef2c2bdaf6eb296529119a66f85e0b7a8f637346))
* Revert "feat: Support COBOL functions (#2444)" ([092e919](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/092e91928c0f5f9389f3e16e480ccf9619146aea)), closes [#2444](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2444)

## [2.2.0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.1.2...2.2.0) (2024-08-19)

### Bug Fixes
* Add language element to the CLI analysis response in case of crash ([1f87a10](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1f87a103c3af6a9694f5fcbc164132fba80ef25e))
* Alter go to support in experimental parser ([#2306](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2306)) ([aa7ba71](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/aa7ba711a37c23cda45e38ef66f5395180df6cdb))
* Comment toggle when region includes empty lines ([#2386](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2386)) ([0997bc2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0997bc28bcf3e473595f455d613152ed8dce88e5))
* Do not allow COBOL keywords as identifiers ([803e08d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/803e08d7d90544053538608a7b2d3f2732f937ba))
* Do not invalidate implicit copybook cache on re-analysis ([f473617](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f4736177f2a2eccb1999b19572354ac85a47f9e1))
* EXP-COBOL not selected by default ([89d963a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/89d963ad641fb6f15f3135781eecbbe55a9d8e81))
* Experimental parser ID division adoption ([c92ac96](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c92ac965784deabb35caff9976eb0fc49f70cc7b))
* Fix cache invalidation introduced by commit f473617 ([7e02db9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7e02db9ae531c389d8d13382b306fce62123248d))
* Fix CICS assign command to take parameters in any order ([4767165](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/476716549862c866a70c8127959e38a1f339c257))
* Fix copybook download from USS and DSN in case of concurrent requests ([681d597](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/681d597f04ea66f57f016caf06e91a41ad0d3bf5))
* Fix experimental parser enablement ([#2296](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2296)) ([6675670](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/66756709f6cb779a892f4541528414808c70882c))
* Fix implicit dialect node position ([#2369](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2369)) ([c41c755](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c41c755fe6ad05ad75556ef872eeb298838d4a19))
* Fix NPE ([a6babe9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a6babe93b1ecc0aaac456d86d67cb56bf91d58f3))
* Fix right insertion of dialect copy node ([7fd1d07](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7fd1d07cb56aa48a888bab7e6dadd9c1a4f8dc29))
* Fix SQL double dash comment and coloring ([402dc2a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/402dc2a4aa2424db4f2fa31caaad2d1885c412a1))
* Fix SQL WHENEVER for NOT FOUND condition ([#2374](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2374)) ([d71dbe3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d71dbe3c505ea957047166907e6c31eed51ac439))
* Fix support for CCF - SQL Whenever ([#2355](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2355)) ([5dd3965](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5dd3965fffa27fe3eff66fd99fcf5abc0d49011f))
* Fix support for EXEC SQL node for CCF ([#2371](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2371)) ([57bd79b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/57bd79b0a3c6af2e0cf037a391c7e6292eebfba1))
* Handle probable error scenario ([761576c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/761576cd378fbcaf6623e73f239e285cac9b2bef))
* No editor rulers for HP COBOL ([#2382](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2382)) ([a48ca83](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a48ca83878eea784036e6d1caf828479c2cb4f27))
* Support floating comments in the toggle command ([#2384](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2384)) ([79bdbd8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/79bdbd8331a73f417c92a92f97fc2325e5d34c17))
* Support section priority in experimental parser ([#2305](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2305)) ([71881e2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/71881e294c28fb7b13738b77f1ddd5b65adc0001))
* Tokens are back in HW pipeline ([d101472](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d101472bb2813c09fa91777b3b2bedeeb315bcd0))
* Tolerate missing dot_fs ([820f21c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/820f21c8ce57212777613cecf45593f83e791f4e))
* allow standalone node without pic clause for the supported usage clause ([bf85ebd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bf85ebd2b3c0a8a6c10db114e937d4ff2296e7e7))
* Avoid redundant rebuilds ([#2416](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2416)) ([86da47a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/86da47ab36a7c8fc47116a2364ca8a0754d46d11))
* check string quote semantics on extended document ([#2421](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2421)) ([cd11624](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cd116249b020eb027916927edf365e7d4d74c627))
* detect downloaded copybooks as COBOL ([#2407](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2407)) ([16e5c3e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/16e5c3e57af18073f9e5dbfdf2f16c5e1e914c2a))
* Encoding error during copybook download ([#2402](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2402)) ([70eafd1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/70eafd13c7b5d9808ea8e82114af46c23f29d656))
* fix dimension validation of lob_xml_host_variables ([6501db3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6501db33a964420e844f2cdef9de1aae355b0f76))
* Fix PERFORM node position ([#2425](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2425)) ([7c00c92](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7c00c92f4b34589dcc5153764816a62d245d23ab))
* fix variable definitions inside embedded copybooks ([4a97756](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4a977564a1914f0f5ac7b3a99e914456f128fbbc))
* fix wrong variable reference in a continued line [#2360](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2360) ([61085eb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/61085ebf94b4c55f5f7dc9e7fc180b3888f4cee5))
* minor fixes for db2 host variable ([e8331a7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e8331a724902c47011147e469a15159080b424c1))
* remove decoder service ([08a55a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/08a55a1b44d234268cfd44636dd15b4def4defac))

### Features
* Add CLI command to generate cfast representation for COBOL programs in the specified folder ([#2377](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2377)) ([f0bf273](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f0bf273c851653109257e04bf25022c2feb92528))
* Add GC stats and memory to CLI runner ([af0acd2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/af0acd234513cfa025dd786bdbc9ec7e269ff963))
* Add list sources action ([2f33bef](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2f33befb885efbe9a864d98d6955f50dc30f2081))
* Add option to list sources with absolute path ([ca6fb05](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ca6fb0510f321d514ea9e433c0613e0db5ebe8d7))
* Add processors groups support to CLI ([dbf9771](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dbf9771b108582f14ac0716bf5c24ada67c45f78))
* Add support for selecting language ID in COBOL LS CLI ([2c0b20f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2c0b20fa249da679d33ac4fd9e5279dc1fd5eab4))
* Add support for shared drive URI resolution ([bb8f938](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bb8f9385cf8b14c1d76a8721fdca6774c88512e7))
* Add support for table locator Db2 host variable ([#2380](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/pull/2380))([cd8dce6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cd8dce63a22cfe3e1b6aedca77e79ee9222fcb36))
* Add web extension support for syntax highlighting ([#2323](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2323)) ([351d725](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/351d725521927a24c6337e6cfcfcb62e7d3a05a6))
* CLI analysis improvements ([#2379](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2379)) ([e83e997](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e83e997d79a0c142a21a59cf5ecd3d9acf72b604))
* Create command to run analysis of VS Code command via CLI/terminal ([#2368](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2368)) ([eb2ae64](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/eb2ae645521b7c39ab9f1908e312ffe1fefd472e))
* Enable experimental parser ([71a5bb6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/71a5bb684cc378c06160ce3abc3ee58f1d36560e))
* Improve support for CCF - CICS Handle Abend ([#2347](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2347)) ([460158a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/460158aea1d6ed2605a98a282527847a22e389a2))
* Improve support for CCF - SQL Whenever ([#2353](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2353)) ([6d0cccc](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6d0cccc270262169bbab45344641a52a75fee332))
* Modify ANTLR sync strategy to bring it closer to COBOL compiler ([ff084dd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ff084dda10f111f6109cf6fdbba543da8b8110f6))
* Move copybook download folder into global storage ([#2265](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2265)) ([b3b4d33](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b3b4d33201f38144bd875943d34a0028e48ea236))
* Provide an option to enable Explorer for Endevor copybook integration ([7959cad](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7959cada356b574abd811326e7d6c2e81e1000eb))
* Remove optional dot for file description entry clauses ([2398ae3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2398ae361fbd44883fdcd2dd030d091f5fb4c217))
* Support 'window/workDoneProgress/cancel' LSP event ([f986eca](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f986eca84e8b9468ec5ad124dc5c6329244db885))
* Support downloading copybooks from Endevor ([#2302](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2302)) ([f513a14](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f513a142541dbd19f161eb07b8b1747b20398bfc))
* Support implicit SQL varbinary variables ([d44f5bd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d44f5bd347869780fbdebeff6aa7356caed51c81))
* Support for result set locator Db2 SQL host variable ([#2329](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2329)) ([53c16fa](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/53c16faac605cc46c151ec1c1a6c572dd408b630)), closes [cobol-host-variables-in#db2z_hostvariablecobol__title__20](https://github.com/cobol-host-variables-in/issues/db2z_hostvariablecobol__title__20)
* XML data host and file reference variables ([#2390](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2390)) ([a99147e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a99147e131e01ddb466f307e7f91d926e57c6a07))
* Add support for Binary Host Variable Arrays ([#2394](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2394)) ([4db32ac](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4db32acdcd285bd7c4ee3f9a4001cc62f406eac3)), closes [#2399](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2399) [#2402](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2402)
* XML host file reference variable array support ([#2406](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2406)) ([0d28f1b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0d28f1bf5cc49cb956ad21e5fa8cd28650671c66))
* Support regular cobol statement for CCF processing ([#2422](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2422)) ([485806e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/485806e404cf6651ac53cf5eab31762510276d4b))


## [2.1.2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.1.1...2.2.0) (2024-04-03)

### Bug Fixes
* Add benchmark service ([a313cc2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a313cc20340e819a6b4d079740b123f1ac65eb74))
* Apply matching threshold while parsing different divisions of COBOL code ([4f20ce9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4f20ce9c11661321ad33058f01bbb0af658d7ac0))
* Fix folding for evaluate block ([70a752d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/70a752de324b560277af9ea4fa45aa04615bb8d0))
* Fix folding when IfNode has a copynode child ([0c9717d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0c9717d161dd7c3c7f595c35c0a8b2be6e533aca))
* Hardware parser tests ([cb98e83](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cb98e83740c60fe48a41663b098d47896d9feca9))
* Update CICS delay statement as per doc ([3aed670](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3aed670a8ff661d3e958c6b30ad0f3288ae3643c))
* Update new keywords introduced by CICS EXCI grammar ([f9a8e91](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f9a8e91e16b3b4624acdbb1147c79d32016c30fd))

### Features
* Add CCF support for CICS RETURN statement ([#2229](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2229)) ([cbcd098](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cbcd09873b34b3e841efc72b29ece7aaefcc3196))
* Add CCF support for not supported statements ([#2242](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2242)) ([dcb5de5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dcb5de5483e3740e193de818bee870241d85e51c))
* Add CCF support for the 'XML PARSE' statement ([#2237](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2237)) ([3c09a11](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3c09a11fda5bd1f1ffabfc21e8d14e45a3748381))
* Allow floating comments in DaCo COPY MAID statements ([deb5811](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/deb581168bd5c6c05ef9c791b1a8ca2ff73cd5c9))
* Make COBOL code layout configurable ([26b3388](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/26b3388a9237b46f9fd8b62e831380c8317827fb))
* Support EXCI command in CICS ([3dcd0f5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3dcd0f5a80f26d8de88cc07992d481916194c0ca))

## [2.1.1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.1.0...2.1.1) (2024-01-30)
### Bug Fixes
* Add grammar for the CICS INQUIRE URIMAP statement ([f45d384](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f45d38410a5f08d785ee8a9ddc2dd6fde8862846))
* Allow Db2 DECLARE statement in the working-storage and linkage sections ([c4e7f64](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c4e7f6424d5dd6e667cba1912ac6138ccb445599))
* Do not invalidate cache during a running analysis ([b60e5c7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b60e5c7b6f4fcf64422f611df51428a09e0cb746))
* Exception on analysis of some programs in CLI mode ([d6831fa](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d6831faaf5cbc3f43126fa6558d2fb67f0588e7e))
* Fix definition and references URI for virtual documents ([4960389](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4960389068eea87ae721091cd1a28a40fed89662))
* Fix popup message for copybook downloads ([34fcd98](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/34fcd98928909223341b8085ccff22e45aa6587b))
* Improve folding ([721a498](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/721a4983114af4de2c9ac15f3910d6a7a76d4e15))
* Remove COBOL control keyword from IDMS dialect ([a696efd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a696efd052254399ea5ee11234caeb993dd2778c))
* Remove COBOL control keywords common to COBOL and dialect ([02ef1ad](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/02ef1adc11bfbc6fa7bbef5195578d8a8b3f9c36))
* Remove COBOL keywords from DaCo dialect which are common for DaCo dialect and COBOL ([bcdf624](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bcdf62413e6f458624b9f751f1fe53312d3f1c02))
* Remove unused coloring rule ([22c9508](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/22c9508a891542cb380e3a7046b5bdb3f27a44ba))
* Send same diagnostics URI as the one received from the client ([513229c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/513229cd2e99b8bc5ab73283e6a5decde3eb522a))
* Smart tab completion not showing up ([f06e3f9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f06e3f932360cf9be27929667393f722715d3fb7))

## [2.1.0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.0.3...2.1.0) (2023-12-20)
### Bug Fixes
* Adopt changes from PR[#2081](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2081) ([f096df7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f096df79c3073ab298ec05819c674529a3c40585))
* Fix 'PERFORM THRU' node ([#2093](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2093)) ([403ef77](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/403ef773f601db0c6639a5b633aae2007f5b7c49))
* Fix CICS coloring ([467988c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/467988ca7bd09fd300d21e7e2778bd6eb67c45c4))
* Fix CICS web receive grammar ([2d8e6a1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2d8e6a19e268659664dd1278242d17518015ea56))
* Fix completion for file without a workspace ([f6d117b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f6d117bbb7f11524b6921011eba03f62d96567e4))
* Fix copybook detection based on a content ([#2100](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2100)) ([3b8003d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3b8003da3f5e2e0a18d9d3222d7657417458c30c))
* Fix joined query grammar ([de572c2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/de572c26a6628afdbcc5775bfb3f12716475a8d9))
* Fix NPE and add a message for retrieving analysis result for a copybook ([#2111](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2111)) ([21b9b09](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/21b9b096348d1db7d5c3bfd4343c8dc7874985a7))
* Fix variable usage rule for CICS ([6b2985a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6b2985a71b3c885e2016c0fb73cb264f313a2d67))
* Fix wrong diagnostics error ([b715bda](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b715bdaa830f01ffa2df94b7b6e2dc8862a41670))
* Include Db2 keywords in the SQL coloring ([6892b2d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6892b2d7b709de42abfd996c236a2e028032b695))
* Propagate preprocess error in copybook to the cobol source ([706bbe6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/706bbe61eaa883811654ee6c731fcb785e67b89f))
* Test code coverage publication ([8c71071](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8c7107129a12a11f5c296d7b8c814c9df545eef8))
* Update Db2 insert grammar ([a2a65f9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a2a65f93f7804955fbdd4e3a4c4d6f4fa6f03294))
* Update Db2 select grammar as per doc ([3f88299](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3f882991435e1f10667a8c37f542667c3f6d0979))
* Update divide statement syntax ([3ebe72a](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3ebe72a06c22c5f65e3e06bb894e0978860e9476))
* Update message for input mismatch error while parsing ([e549426](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e549426b5245468636580cf24e3813d07fcb68d8))
* Fix: Filter outdate diagnostics ([5021fe9d2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5021fe9d2))
* Fix: Add location to all CFAST nodes ([4aa980b49](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4aa980b49ce47b1fa956deb2a5427067a06cb235))
* Fix: Textmate grammar ([729a308](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/729a308b4652c39e82a925412ccf88a0253074ca))
* Fix: Outline display ([dd85b1d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/dd85b1df5ae859cdb34c833f049c642bb9ba87d7))
* Tests/automation: Support for replacing and mapping statement ([fa15459](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/fa15459e8e7ab28d423253f5b064edcc9f78fda2))
* Fix: Outline sometimes missing with copy statement change ([ed5b623](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ed5b623addfd4979121f5fbc8be8b55453f7ff93))
* Refactor: Extract Db2 embedded code as a dialect ([e68c658](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/e68c658f48742b2645a3f232f50d4c4e0e9b8209))
* Refactor: Remove CopybookConfig.java ([b688d8f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b688d8f582526f513fd665fb417c07027db1d0e3))
* Fix wrong analysis for sql code inside a copybook ([6dd0a7f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6dd0a7fb29503a3a387d0c1bcf85e3d98b9e15b5))
* Fix: Expect analysisResult could be null ([642896d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/642896d02b3349a0ecdb3a8a2084813d213d6f43))
* CI: Run independent steps concurrently ([5f839c1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5f839c1cf84e84fcaa9d0949b7cdb70cc6129dd3))
* Chore: Change dialect API version ([715d209](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/715d209d5dbfd50ac378f70c5d8edb59ca67fc2b))
* Fix: Completion ([7fd3fe4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7fd3fe4402827a070a767de6894622cc3e25234e))
* Fix: author.name support ([f7c1d68](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f7c1d68f2a4b5cd399ad107e689afa36041d9d1d))
* Fix reanalysis of opened programs ([f15a12d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/f15a12dc2e93b1ca73b075fca25ac966b739e970))
* Fix: Tolerate unexpected comma char in string statement ([c58e544](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/c58e544621118ee4f46d66ff73d707146baa5e11))
* Fix: Allow LEADING / TRAILING as a function argument ([#2139](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2139)) ([13c0d31](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/13c0d31fea58901590810439d74eae493a26e06b))
* Build: bump ch.qos.logback:logback-classic to 1.2.13 ([aa85a13](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/aa85a132e192256c2c784654999bb0847f91b5e5))
* Fix/reanalysis for open prgms ([67d30f9](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/67d30f95fc7f869050f87a4e1105df26743c3ad8))
* Fix outline for a partially analyzed document ([8906c40](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8906c40f05cd19b6dbb911aa9afe1a90d7dfc2bc))
* Test: Enable back positive tests ([47ec3bf](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/47ec3bfee823166554011de0f17d8b1819c14b09))
* Fix: Outline display on first analysis ([443a04e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/443a04edf1d5d656c3d9019eb533702c3975caf2))

### Features
* Serialize LSP request to better control of request processing ([d2fbd56](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d2fbd56f05ddc0495033b9b5733d6843903c97c8))
* Add an interface for a parser to unbind from ANTLR implementation ([d29b8ab](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d29b8ab0c801572e4f1f930665a800c7a693e006))

## [2.0.3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.0.2...2.0.3) (2023-09-20)
### Bug Fixes
* Allow WHENEVER in data division ([be50acf](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/be50acfc63c76da3b388c7eb831e02a33f47fbab)), ([be50acfc6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/be50acfc6))
* Update DB2 SELECT grammar as per doc ([47a48696c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/47a48696c))
* Tolerate CICS format time syntax when TIMESEP and TIME are not present is a fixed order ([222d558a6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/222d558a6))
* Fix wrong diagnostic location for embedded code present inside a copybook ([9a99e14ae](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/9a99e14ae))
* Add support for 'PERFORM THRU' CCF node ([#2064](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/#2064)) ([99d51ef16](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/99d51ef16))
* Unbounded OCCURS support added ([1a0bb2f06](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/1a0bb2f06))
* Fix issues with inline comment. ([ccda2be9d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ccda2be9d))
* Server initialization when file is opened without workspace ([3571332a3](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/3571332a3))
* Fix CCF extended API call ([#2054](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/#2054)) ([4e1df638f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/4e1df638f))
* Inline comments shouldn't be analyzed while preprocessing ([481688f03](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/481688f03))
* Update CICS rules for sent text and asktime ([fe6123dc0](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/fe6123dc0))
* Add semantics check for file IO operations ([ad9e331e6](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/ad9e331e6))
* Change scope of WAIT to be used same as NOHANDLE ([082059219](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/082059219))
* Update DB2 SELECT clause ([45f70183c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/45f70183c))
* Add inline exception handle for EXEC CICS commands ([2ca8ae648](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2ca8ae648))
* All tokens are passed and matched for embedded language (CICS and SQL) ([274ce6d87](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/274ce6d87))
* DB2 predefined variables ([7ceda1a56](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7ceda1a56))
* Error out the usage of deprecated cobol 5 compiler directives ([b34bebf06](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/b34bebf06))
* Validate variable name length ([6fdae199d](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6fdae199d))
* Remove area A warning for EXEC SQL block ([aefe2f646](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/aefe2f646))
* Allow CLOSE as paragraph name ([5af11159e](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5af11159e))
* Allow EXEC SQL in LOCAL STORAGE ([bea2ec5b4](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bea2ec5b4))
* Allow SYMBOL as variable name ([7fc0bcc13](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/7fc0bcc13))
* Allow fetch into variable ([0e5532ea5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/0e5532ea5))
* Expect a mandatory END-EXEC for EXEC block ([5550bd76b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5550bd76b))
* Show no error for inline comment with just comment tag ([478f377db](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/478f377db))

# [2.0.2](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.0.1...2.0.2) (2023-08-15)
### Bug Fixes
* Fix pop-up error for completion requests ([658f6cb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/658f6cb86bc5993c2f8f0624cd523ccc8eba4104))
* Add default compiler directives while processing when no compiler directive configuration present ([06769fa](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/06769faa256d34f1d6114f9f603a1cbfacdc666c))
* Allow defining CICS condition names as variables ([2682568](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2682568ef07f713b626babbd8a24995454d56317))
* Allow hex token with lowercase alphabets ([54ff8c8](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/54ff8c8645a5c75844f8302b5566286d2d4f34c9))
* Recognize COBOL language ID if a compiler directive is specified in the first 7 columns of the first line ([83dfd27](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/83dfd27abfb80571daec41a2cc6fdf69b2761226))
* Fetch copybook for dialect from the dialect configured settings ([a9765f5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/a9765f537b08fb10da165b0dfb48719c5fbddee5))
* Fix coloring for EXEC block ([fab389c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/fab389c36783411eb1e4ad81cdf6cbb39768c916))
* Fix copybook content substitution [#1961](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/1961) ([2a0f605](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/2a0f6053599580fbba4ddaa9d030df893bb9739d))
* Fix group variables for SQL statements ([#2001](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/2001)) ([6db4f0b](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/6db4f0ba761519b911088c76e21db0d24ece549a))
* Fix runtime copybook watchers ([d24ce81](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/d24ce8122d4e71be5f27f4787d9eeefebd80dffc))
* Handle 77 level as first level ([091d1b5](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/091d1b59d2cd4d7ebe6faa920458c034a56d9e13))
* Handle implicit registers introduced by CICS translator ([703aa60](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/703aa601c3d2db52aaea64e6a5adf26368430a64))
* Maintain mapping for embedded code ([bcde14c](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/bcde14cd1bb32bfa92ebbabd65e6d17e5d488232))
* Maintain mapping for multiple instances of embedded code ([449dfba](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/449dfbaddf73faa45ee1548adaae69df6310a352))
* Respect processor group configuration for copybookName autocompletion ([8f2f1cd](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/8f2f1cd765dc4b3c8a6d3472ed27813deadaa1f2))
* Skip analysis for not used copybook ([#1996](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/1996)) ([cee3b08](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cee3b08d6f8fb707d8093823a2bca0fb52561ebe))
* Tolerate CICS LINK EXCI statement ([70bcbcb](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/70bcbcb69d9d972f4dcfbe79f070fcf634c5eab6))
* Tolerate FD data record mismatch clause as per IBM doc ([5fff092](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/5fff0922abef1390489a44bad3de162fa7db32f3))
* Update copybook extended text position ([813703f](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/813703f41621c35997af446964ba73cc9e06c2e2))
* Update grammar to restrict only reserved word for COBOL identifiers [#1761](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/1761) ([17d12b1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/17d12b1e0232e8ff4ebc752f2b94321c587dd2cc))
### Features
* Show diagnostic only for opened documents ([#1965](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/1965)) ([28631ab](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/28631abe14878b99cb49782b51daa21a76fedbd3))
* Log Server messages to VS Code output panel([#1949](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/issues/1949)) ([cab35d7](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/commit/cab35d71cc0b2301c6a044450add422f77b37196))

## [2.0.1](https://github.com/eclipse-che4z/che-che4z-lsp-for-cobol/compare/2.0.0...2.0.1) (2023-06-29)

### Bug Fixes
* Call + using statement
* Coloring for quoted string
* Disable indent lines for cobol
* Expose analysis API
* Fix copybook error processing
* Fix copybookName completion list in case of glob patterns
* Fix dialect copybook downloading
* Fix mapping for multiple copybooks processing
* Handle settings value coming as null
* Improve cobol file recognition
* Tolerate cobol5 compiler directives
* Tolerate FD label records mismatch clause as per IBM doc

## [2.0.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/1.2.1...2.0.0) (2023-06-02)

### Bug Fixes
* Clear diagnostics when the changed content is not analysed
* Issues with proc_grps json schema
* Broken SSQ CASE statement grammar
* Same copybook used more than once within a program shows error if copybook refers to another copybook #1833
* Support repository paragraph
* Tolerate json syntax
* Enable ** match for .folders
* DaCo extensionDependencies as per new naming convention.
* Support SUPPRESS keyword in the copy statement #1816
* SQL special words recognition
* programId paragraph syntax as per docs
* Completions for untitled files
* Completion error when working with un-analyzed file
* Close analysis and log message when exception encountered while analysing document
* Mapping for SQL statements
* Use file path instead file names
* Do not show diagnostics of closed files
* Dialect copybook diagnostic propagation
* Copybook names duplication in suggestions
* Do not show loading in the outline for a copybook
* Show progress notification on actual analysis start up
* Resolve program name variables in autocompletion
* Broken smart tab #1740
* Data record definition is optional #1636
* Variable in copybook resolution and windows paths in processor group

### Features
* Support JSON parse statement #1746
* Allow user defined dialect order
* Allow to setup SQL backend in processor groups

## [1.2.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/1.1.1...1.2.1) (2022-12-22)

### Bug Fixes
* Fix copybook download and clear ([44dff94](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/44dff946fabb0089b3c61e95cb6b1464c0167db5))

## [1.1.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/1.1.0...1.1.1) (2022-12-07)

### Bug Fixes
* Add Exit node for EXEC CICS RETURN statement ([#1603](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1603)) ([ac8e757](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ac8e757ade3ae52832075824cb1d6a6e7b4ed8e4))
* Allow SPACE and literal in DaCo ROW ADD stmt ([80778fe](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/80778fe1efa36857a96e6e2a47eaf202f38a5858))
* Create symbolic accumulator on stack ([c939afd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c939afda23ccb6483a777154d3d2a8aafab36ff5))
* Exclude DaCo from test coverage ([7487839](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7487839288102dc549b9f4446792a548cac61989))
* Exclude DaCo from test coverage ([872583a](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/872583abc4ad9f2a7d59ce76cbb8a62624f84b09))
* Fix dialect's interface ([03ab46b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/03ab46b912d96894b2813076b80b964f2df2f0c0))
* Fix lost changes after formatting document ([#1634](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1634)) ([9acede8](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9acede80871abf9a2f874221ef25a9b7fe025d10))
* Fix module coverage ([6743043](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/67430430fb13686c46d548d2b9253464986af2e3))
* Increase product version ([6b8701e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6b8701ea5cd531f1ee7997671f5006ef61780ac7))
* Increase test coverage ([cf65107](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/cf65107d4d89eba633fab1468e29c4e9bd0c06d3))
* Move logic from code block and section name node classes ([9a77df6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9a77df6467bd30b15c7fd9ed83583da516738cfc))
* Store symbols in a repository ([466a6df](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/466a6df64f4c5d59eca9a2c77e1583d307d2f5c4))
* Support AT END for CFAST graph ([#1613](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1613)) ([c325bf9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c325bf99041e1d4b940f30882344a75fb4011c6d))
* Update copybook identification regex to support  all use cases ([#1618](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1618)) ([49d74aa](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/49d74aa85799e7f4d68bae09b3ff33491fa3f586))

### Features
* Add 'textDocument/diagnostic' support to LS ([583479b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/583479bb6f89a67e2df865c729ed7a0cb47f5df2))
* Automatic Cobol Detection ([00954df](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/00954df4ab450ca0a9235baddbc172d8f1e1639f))
* Normalize model classes ([22fb5b3](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/22fb5b31c7f29ca98e2d37b18721900a8c154e94))
* Update grammar ([baad971](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/baad971e4feb670a67a9e85deb03bdcbfc817978))

## [1.1.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/1.0.0...1.1.0) (2022-11-03)

### Bug Fixes

* Add exit section CFAST node. ([2ae8b60](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/2ae8b6068b392da8211eee7c86034eccf0847eb9))
* Add XML-EVENT to special registers ([e0b9973](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e0b9973a7f3c0502bd0ff36803f14fc8b1f1d8c6))
* Allow comma separator for COBOL statements. ([3747d2b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3747d2b2f2e96955f86b57c942414c280510e924))
* Allow DATA keyword in the optional paragraphs of Identification division. ([5279c23](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/5279c2364d764e60918e082243beddb198f43a15))
* Allow elementary items with only usage index clause. ([3ecbca1](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3ecbca153def72698671bb614d714341e21c45de))
* Allow global FD variable usage inside nested programs. ([ff168c2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ff168c288bfc4d9913e269e4027d525537d6189e))
* Allow level 77 variable to be used for setting fields. ([57253e8](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/57253e80279cba961f87ed762ee195e3a14f5f7a))
* Allow MAX as allowed intrinsic function name. ([6aec5a3](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6aec5a3125707303825a1301b193b897d702ed37))
* Allow multiple assignment names for a file control entry assign clause. ([03694be](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/03694bef05ee49e09c9942b5bee18c09c4f93222))
* Allow qualified names for level 66 variables. ([0e9cdb2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0e9cdb210c51cb2306ce36a5548c8c14bd613875))
* Allow semicolon separator to grammars. ([d41bd53](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d41bd53fb6c3b853ec85e3c98c9eedc1b5f6a52e))
* Allow set field to be set to any integer elementary variable. ([8a78937](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8a78937cd7e29eed11671ccfc0c8288f570561e6))
* Allow timestamp as a column name. ([c27b44d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c27b44d6870b9e5c6ca1933a90f6f3ffc020dff7))
* Apply mapping for IDMS copy nodes after line concatination. ([85871e5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/85871e516c6539fc57428b27886993c8cf867730))
* Change strategy for copybook identification. ([7497ec3](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7497ec3c25fc6478c66d427cd79acb765db8c585))
* Fix continuous lines processing. ([093bb12](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/093bb12c03b82361eca6f7864b56618a51cfb72c))
* Copybook navigation with name collision fix. ([dc42857](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/dc4285787eba246733146136339535c805f9e055))
* Copybook unwrapping order fix. ([9896dde](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9896ddeff811e49ff505ddc4d106f9a9d60005fb))
* Copybooks mismatch in cache. [#1328](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1328) ([d75b531](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d75b5310579cf278faf9c68a6a50fdc8182d8e78))
* Cut multiline dialects fix. ([9a63479](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9a63479411657b9a551a2a0c913e61931df49acf))
* Don't include Record description entries within FD entry. ([e657cb9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e657cb99046e220b0a9b4f43313f1fb82f18246f))
* Download copybooks in parallel and support extensions. ([b8447cb](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b8447cbb9c14639699cb359bdf2b81082bf3f7aa))
* Fix copybook download functionality. ([0374670](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0374670d2d9b580235c00b2c511f47a337c11897))
* Enable navigation for DATA RECORD variable ([12fb957](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/12fb9572e62e8f15d94cfd782feb366014c52f5e))
* Fix ambiguous reference detection ([2ea5471](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/2ea54714d23257d20b0c3e2d333b48c88d064cca))
* Fix broken mapping for improper data clause. ([dce7774](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/dce77741f5b96c48c6f4f1e5c34fe3f0269198eb)) ([1a39aa7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/1a39aa73e29eaed9bf13990bc037bcb98e24b2dd))
* Fix CFAST `exit program` node ([4327880](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/432788004717ef7f596e21eabda5e4b3fdeedb85))
* Fix CFAST exit and stop nodes ([8ee2f1e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8ee2f1e6290053c9f57e4dd727a04227a441109b))
* Fix CFAST graph generation ([0923955](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0923955dc4f392810f13cb42a08e2da67cb33237))
* Fix DB2 grammar for expressions, column names and host names ([246e3e2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/246e3e2adfd383c4e162b320559e0378aa17a673)) ([f282be7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f282be73a414920638fcf1048c375f1fd6bdf5f7)) ([8ff6052](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8ff6052a64f7ae272ba2a9258ca3c2fe554f85be)) ([62e31b9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/62e31b96f9357caf3efdbbd715ba998b0a78ed49)) ([6ca07be](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6ca07be784654844390be6c133387a2e6ddb3c4a))
* Fix DB2 host variable references. ([b19e119](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b19e1198b38917a09d5874d143769c55249b1b56))
* Snippet-related fixes. ([8122b26](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8122b264167a547c845ce462d35532b519025a29))
* Fix EXEC statement parsing. ([32630a4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/32630a457517fa053960380909f48b4cb50ce42b))
* Fix missed copybook report line number. ([6f8ce1a](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6f8ce1aa081d472032a54a29a02e641365b24c0e))
* Fix multiline variable definition mapping. ([44cec9e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/44cec9e77aa0c9b8099fa1480f762ff24c164624))
* Fix multithreading issues. ([aaff27c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/aaff27ca1a2aac0289bbc1686d97c0b308c525c0))
* Fix nested copybook resolution with program name in path. ([48ef33d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/48ef33db4d4dba1a94e06144d7bdf4a2707a6048))
* Fix smart-tab schema. ([30f28bb](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/30f28bb278dc118896ece2f1508186b3bb4d1a18))
* Fix the snippets suggestion for the unsaved file. ([9f0e40b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9f0e40b9e8a181e3da8dc19c321c797947a4d4ce))
* Fix go to definition for variable with predefined copybooks. ([bdfec37](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bdfec375e61007f91ed6e8decc38541c66b2c33e))
* Identify different literal when continuation line started by 2 quotes. ([239425e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/239425ed614132d2e27550bc11bc3f9675a60eca))
* IF condition can consist of dialects. ([3c5bb74](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3c5bb74056a013bb74257f555f826c7834375e22))
* Implement waiting for config before first analysis. ([a62e0b4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a62e0b42e36edd53c5ffcdcba274982b85644e64))
* Make replacement in copybook when a partial text is replaced by literal. ([76f086e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/76f086e4967eb56e5c0851960b3232f25f304437))
* Minor fix for IDMS grammar ([62e217b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/62e217bc0f5424876518827b61870dc363a9a6b6))
* Navigation to sections fix. ([65141a1](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/65141a1769f869c329ecd6edb15bef0471c87dca))
* Populate the suggestions for unsaved file. ([7dc4a37](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7dc4a37ea3facad57e13ea39a5bd4716f98687f9))
* Provide default features list when no features are set in settings. ([d1834bd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d1834bd0e8e710e5f04c667220bd777b6edc7593))
* Reanalyze on copybook changes. ([c43e4ab](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c43e4abc71ba65022cdb62694728acdaf579dd97))
* Recognize copybook if *copybook* is in path. ([c6f6702](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c6f6702b93f06d4512f182cc5961a65a22788ffb))
* Rectify CICS security query parsing errors. ([b3c5bdd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b3c5bddd5f372ec0ae39b37efa8d94ae00bf5bcb))
* Remove unused keyword and commands. ([ee3bc9c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ee3bc9cfecdf5ba4b669c67603f305f64a290669)) ([3048eb6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3048eb64e7a7136b1cc3b8b1090e3b023549a612))
* Remove unnecessary COBOL document preprocess cleanup in copybooks cache. ([67a7b3e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/67a7b3e9e7be6c384bd4795100205af648a17c95))
* Report about missed IDMS copybooks. ([f10ac3b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f10ac3be1479b0056a6d113ea90e0ef13b0f9fb9))
* Resolve downloaded copybooks. ([5d7e5d0](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/5d7e5d00d492a2e282ff873aa163833bff6e0534))
* Show duplication error for predefined section ([c68b5ee](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c68b5ee278fce4f57b45a635fd603f50163bf666))
* Stop processing infinite idms copybooks loop ([b0abbc9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b0abbc9732fe8d529c6bcaaa4abd40ae70f775a2))
* Support exit section statement. ([7261c56](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7261c56754beb0f1e25c64803a81d9b0fbbc49d9))
* Support figurative constant in variable usage. ([7446bbd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7446bbdfc524250cff978bbc00a21688683817e8))
* Support for path variables in watchers ([814a032](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/814a0327b6e84b4ec7d255f9e04303167d30b2c1))
* Support IS after PICTURE keyword in dataPictureClause. ([3735424](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/373542402bfa0d7bd22b4f47ee2493ece11977d2))
* Support use of declarative section in the cobol document. ([30961ef](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/30961ef4234a1dae9f886018dc0940a495d8b814))
* Tolerate conditional compiler directives. ([e4ebfc9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e4ebfc9f649503f2d4294b35b0778d6843f7eb6b))
* Update File Description grammar as per docs. ([26c8435](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/26c8435db0c1dd17f8e3534e8c6d3ba0dff741d4))
* Update ruler settings for copybook. ([13d1625](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/13d162524b8f570b2d3555084ed1344df9b70f58))
* Update the missing copybook text. ([98347c4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/98347c463dcf609715c2715420ac4e0e8dbe62bb))
* Update the ON clause to handle the NEXT SENTENCE. ([7318333](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7318333ae36dad81e1d4414d448c2877dc5d3b21))
* Update the rulers configuration for copybooks. ([3c2fab8](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3c2fab83253c665cbc6b9c45dc769cf750e69b89))
* Update try-catch with resource. ([d91dc70](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d91dc704b8a9e98ae1fee0fd2e65cd21b68e889c))
* Update version of LSP4J. ([3735c92](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3735c92c3f36c77cb7f0399fade9bff9973d249e))
* Variable declaration hover converts hyphens to underscores. ([09a016c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/09a016cb18ce28a66f29395f0d9ef806c5547e52)), closes [#1319](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1319)
* Watch folders specified using fileBasenameNoExtension variable. ([bb9ac58](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bb9ac58de6651f47e74c486b6c2c8b3447e75a1d))
* Fix missing IDMS variables mapping ([8440dd4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8440dd4f0fd987f24116919d182201e11fb906d0))
* Fix missing IDMS copybook error processing ([fc70701](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/fc70701c146b64181d37110b2b21fd18c7a3541b))
* Fix copybook definition statement location ([b9e22f6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b9e22f6b951f31be5d98a2423704b8834e72ab0b))

### Features

* Add error source in the generation. ([069e3bf](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/069e3bf92721babd719a9a9f2e7fee9f834c7596))
* Allow nested IDMS copybooks. ([a705f5c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a705f5c0021eda7dc603a76ca6f184a4efb72867))
* Allow parallel analysis. ([e8915b2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e8915b284fbbe3aefbd24d4f9fd043b7aabb2dec))
* Analyse the subroutines only when settings is defined. ([11b3ccf](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/11b3ccff340f80f9221485e72e28be52853bb05a))
* Compare LS engine analysis against compiler SYSPRINT for positive tests. ([76e8408](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/76e8408b771e4bddc751c746b2b7a2d61f3a9162))
* Configurable CICS translator. ([b083c55](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b083c55cae9b283a558150b568fc7af2ead7d748))
* Convert language ID from "COBOL" to "cobol" [#1508](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/1508)
* Support different smart tabs settings for different divisions. ([e2d5c28](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e2d5c28dafdd46d5e20ffee361b7dabb38a47e29)) ([15dd23e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/15dd23ed4f989a304b9862eb19d095a2d05b8c31))
* Process IDMS Records. ([87794d1](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/87794d1b00fd7d2cfe59f8b3baca24a72e8f68bf)) ([29d6574](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/29d657488ff6182b81ad440878b20cb90868ed9f))
* Separate IDMS copybook lexer and parser. ([3e0a3f0](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3e0a3f074230a5b146d8e2587db78f5e5464d1e1))
* Separate IDMS copybook processing to a separate service. ([bd90ff7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bd90ff7cf8568036d4cc04ebd6606fa4162be98f))
* Source code folding support . [#1164](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1164) ([d6d8972](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d6d89724c6c5fc1a46b19972cc246546a3a83582))
* Support NEXT SENTENCE for IDMS SNAP and ABEND statement ([05b1e44](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/05b1e44b2279f938a722160ea1faf1f138e992a9))
* Update diagnostics when copybook are updated ([0c5b8f2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0c5b8f2abd508b06f5df4294a4c37e43f88829c7))

## [1.0.2](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/1.0.1...1.0.2) (2022-06-29)

### Documentation
- Updates to README([85543b4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/85543b4b4aee89953c1db841abe76473b42e7d5b))

## [1.0.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/1.0.0...1.0.1) (2022-04-05)

### Bug Fixes
* Provide default features list when no features are set in settings ([d1834bd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d1834bd0e8e710e5f04c667220bd777b6edc7593))

## [1.0.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.21.0...1.0.0) (2022-03-31)

### Bug Fixes
* Add .copy as supported copybook extension ([444b31d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/444b31d13837351d2ddd41ec935524c6e9d8e757))
* Allow redefining when data names have the same level [#1211](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1211). ([3888bc5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3888bc5242b4501f3eb3333d56a916fa894c19ee))
* Download copybook even with IBM Z Open Editor ([82cbd50](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/82cbd502362717f8713d4d2ad3d0c79372780f98))
* Fix copybook definition lookup ([d3f7089](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d3f7089a9f762077648092d49a3bfc92ae859684))
* Fix exception on typing EXEC SQL [#1125](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1125) ([d422c18](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d422c1849d39245a7b1719c6afe653c0df8a8548))
* Fix IDMS entity length error locations [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([#1146](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1146)) ([2890740](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/28907406a4020b454752eeb53fe63194ae1068a5))
* Fix resolving SQLCA from workspace [#1189](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1189) ([f2d2972](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f2d29723945f771989664becd76bbd910fde3314))
* Fix server freeze on EXEC statement ([befd48d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/befd48d347c2e9858bad6d5da4cef310ae51bfc6)), closes [#1122](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1122)
* Fix tab key for suggestions ([ecc7c13](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ecc7c13bce8f45fb543b0c081d0a510a8d8ae623))
* Give option to download Zowe Explorer ([bf9bded](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bf9bded5bbf38bf9a26388d71cc21e447a306583))
* Make dot optional after END-IF ([db9b292](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/db9b292aebd9f45a11a598094bc6d3d3c4723c14))
* Fix quoted string replacement ([fe15cb0](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/fe15cb041df1a0d8b5539847727305cbed486c81))
* Fix ClassCastException while analysis for CCF ([032c469](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/032c46930db0da982bf8dc25496b77045609de9f))
* Prompt proper error message for copybook download ([4eed5b1](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/4eed5b1491aefc39e273ccc3b9bce4d3ae7c7b83))
* Provide a setting to define encoding for USS files ([62edeaf](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/62edeaf97bb4061d6c84340c08d306ae6059a744))
* Remove confusing tokens from error messages ([3f2eefb](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3f2eefb32188d065a7ae644604183f797e82b258))
* Remove identifier tokens from error messages ([e343ebb](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e343ebb92a5aefc74c9eb4aa99dbc8cd203f6cdf))
* Remove technical tokens from error messages ([41434fd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/41434fde94ec4d095e6fbf36726ff4b1e27756bf))
* Remove unnecessary requests to Zowe ([6f7ffb2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6f7ffb225c8dae55d3fc5ed30729a4f866f69891)), closes [#1132](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1132)

### Features
* Add an ability to enable/disable analysis features ([d55dd09](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d55dd09c8df188437bb836d19223cc7488f8f579))
* Add the enable/disable dialects feature ([8972150](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/897215099eed0de262832713403b324510935d9f))
* Add line commenting ability ([f4083a3](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f4083a3576ca066545929993b51593dd2d40d08c))
* Add IDMS snippets [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([af98cbc](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/af98cbcacccd9b7a89a3d4da1da3c64b4af62776))
* Adjust level numbers for COPY IDMS ([3757275](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/375727583dd559ecf216bed5d3e065953b8a354f))
* Allow paths for different types of copybooks ([47a88f7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/47a88f72249b7721e43759f810a25fff55f251a6))
* Evaluate variables for the path in the settings ([a33f0fb](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a33f0fb09704d17e99f15e8594f4e122f4d9ca0b))
* Resolve local copybook names for autocompletion ([6f6f942](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6f6f942fb1c1d88cb680a07f5515c95d3963f788))
* Support ++INCLUDE statement for copybooks [#20](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/20) ([#1142](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1142)) ([a833604](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a833604cf70a6d94aba70a2563c2f95a3cfbe00a))
* Support compiler directives for COBOL 6.3 ([d36f2af](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d36f2af794f94a9b13c8f48d416b55cec8d3e39f)), closes [#1210](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1210)
* Support USS file download for copybooks ([5cdbc45](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/5cdbc457bc48ea9a53cb3fd99ff5dd7c117a48dc))

### Performance Improvements
* Remove memory leak in AST ([3f9dca9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3f9dca932c550b5f13b58a3e04c45a758cf4ff77))
* Simplify replacing of special tokens in errors ([ed36da3](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ed36da3ac571c934e002c2c5985f1fc87cdb45e6))

## [0.21.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.20.0...0.21.0) (2021-09-09)

### Bug Fixes
* Fix consuming of extra tokens by statements ([c81c25d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c81c25d724fb5337ba758f9f11eee71c072d87b9)), closes [#1020](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1020)
* Fix an exception on EXEC variable name ([f684dc5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f684dc5c34d7d2b8cb00d529c2ee6ee88ae515fd)), closes [#1077](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1077)
* Fix an exception on OCCURS clause ([fcbeaf2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/fcbeaf250145123b676d82ed9d5209a5930d5047)), closes [#1071](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1071)
* Fix an exception on incomplete 88 definition ([5486dbf](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/5486dbfac49da55eae4064f22981898576d288af)), closes [#1070](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1070)
* Fix an exception on empty USAGE clause ([24abd6f](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/24abd6f4d41bbb9ef51755f2046e1cd4af5d8d28)), closes [#1074](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1074)
* Fix an exception on END token ([35ab62c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/35ab62c18f950254e2cf6aadd447c474daa23916)), closes [#1072](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1072) [#1075](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1075)
* Fix an exception on incomplete EXEC statement ([02ab9fa](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/02ab9fa8f4caba04ce96a8b9d07b654e0d7c7d56)), closes [#1076](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1076)
* Fix an exception on incomplete OCCURS TO clause ([4f09357](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/4f09357f4face1580b048c2d20dcef709e83a183))
* Fix an exception on incomplete SET UP statement ([a88d0f4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a88d0f41f3c4635bc2ab812a33ec957f05ea1631)), closes [#1093](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1093)
* Fix an exception on SNAP TITLE statement [#1011](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1011) ([a3581ad](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a3581ad4be78734d50168550d53ec9a499a64a67))
* Fix an exception on empty continuation line ([d96b2f7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d96b2f77500ba4f01c2191b94ef8e4cceb7e2bd5)), closes [#1078](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1078)
* Fix an exception on incomplete DECLARATIVES Section ([574cdd4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/574cdd4d1cb3cdccc059856b55ec8657f7606c3e)), closes [#1095](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1095)
* Fix an exception on incomplete COPY REPLACING statement [#1080](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1080) ([9935151](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9935151ae6f8ac070be3ece61aa4745ef8e555be))
* Fix an exception on incomplete variable definition ([00ec825](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/00ec8252633350bf9ea225945fd826ba7faf2b7e)), closes [#1079](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1079)
* Fix incorrect error message on EXEC CICS [#965](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/965) ([0333af6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0333af6ca777b53d55588c7ca3a063043ab13480))
* Fix server freeze on typos in MAP SECTION ([e54f322](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e54f322a0b55b67f62882324667af8a325107138)), closes [#1035](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1035)
* Fix syntax check for missing END-PERFORM ([c28f5c7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c28f5c7d4caee82becf9ce514965c65fa28a47cf))

### Features
* Support coloring for floating comment ([7d27b66](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7d27b6640227ca609fe764fbf34bbab95abe9e77)), closes [#1039](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1039)
* Support FD and SD definitions ([8c8109f](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8c8109f91a0c7e7d4859cfd8726f1c77d460f80b))

### Performance Improvements
* Avoid recursion in position lookup ([9232d47](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9232d4793239b295639cf970dfe7d17fd655f4f8))
* Optimize identifier rule in CobolParser([494dc1d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/494dc1ddfd6523be717a06078a82f33cd57fc223))
* Optimize identifier rules in CICSParser ([994e195](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/994e1957f8cfa0e20515a4d69e0e59f5cb473646))
* Optimize PERFORM statement ([bd9dedd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bd9deddb3f21dac309d646152258f8df96c78130))
* Remove ambiguities in CONFIGURATION section ([ef954f2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ef954f266eef8de0ac47c7d70bbce228d1360eb8))
* Remove ambiguity in GO TO statement ([75da39c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/75da39c8ad844dae1c903942d0d14fca5d910d4d))
* Remove context dependency on EXEC statements ([72ecfa0](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/72ecfa0504b3d2d6978b515bedb766108010027a))
* Simplify condition rules ([7aaa3c9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7aaa3c9591a52e4024dc2d650894b07013ca1126))
* Simplify DISPLAY statement grammar ([b0b8568](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b0b8568791bd1cd8ada2f50e83563b6475ec2c4a))
* Simplify table calls to decrease ambiguity ([bd7e921](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bd7e921bd1badb855f547f8668dfd38a7783a443))
* Simplify WRITE statements ([63b4bbc](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/63b4bbc451b8386d9169585486abb66995d48f29))

## [0.20.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.19.1...0.20.0) (2021-07-22)

### Bug Fixes
* Allow semicolons as statement terminators ([127d7b8](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/127d7b8f76bd4152dfdfffaf43a17be1127a164e)), closes [#998](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/998)
* Allow TOP as an identifier [#1004](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1004) ([95d02be](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/95d02be8584a0284f336513645b70b347e5ffef7))
* Fix syntax analysis with misplaced indicators ([52aced7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/52aced7016da3e9b517e264a0c81f222e5bf6728)), closes [#1013](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/1013)
* Maintain string length while replacing [#974](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/974) ([4d2ae8b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/4d2ae8b6f7b5cdfbf6132473b9be957b31b856e8))

### Features
* Add support for IDMS COPY statements [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([fbbc52f](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/fbbc52f7b9b6facb7df7465af75169ccda8db48c))
* Add support for COPY MAID statements [#986](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/986) ([ab29eb5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ab29eb5cfab4f5d5f4124ad9044c4e2f6b387838))
* Add variable support in IDMS statements [#963](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/963) ([b1b04c6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b1b04c669da5926d15aebaf46cbca1bfd45a8de5))
* Show condition names in variable description ([d9049d7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d9049d728da3af36ec5739c28bcd5e6093603ede)), closes [#994](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/994)

## [0.19.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.19.0...0.19.1) (2021-06-25)

### Bug Fixes
* Allow IDMS statements in conditional blocks [#952](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/952) ([5b2ea84](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/5b2ea84f9b3368c56a82062d49767755426ba39b))
* Clarify error message for invalid definition ([4918a18](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/4918a18ae5682242b1328075fe2a84eee9089156)), closes [#979](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/979)
* Fix access to undefined element error in no workspace case [#957](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/957) ([0554b52](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0554b5229f3144d5471e5c89f46232f2c480871b))
* Fix error on multiline optional paragraphs ([77b562e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/77b562e6e2974497366847bbb4d62b15809b3a85)), closes [#953](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/953)
* Fix hover for group items [#970](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/970) ([1894fc5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/1894fc5aeb3d72a648140c4f1ec2b07298f17db0))
* Fix incorrect IF statement parsing [#828](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/828) ([04484d7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/04484d72b3a6d7925f3794c6e8d44718d39b2f5a))
* Fix loading copybooks with any encoding [#956](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/956) ([b6f00e8](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/b6f00e832246439e4aa5d27e92496cf10cccc1ae))
* Make analyse exceptions propagate to Extended API responses [#960](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/960) ([91fae1b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/91fae1b5fea4983e7a9a9d4dad9ca08fdde5d238))
* Add new node type to CFAST to fix the conditional stop issue ([9894793](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9894793608b93fbf61edf810ebb190743dd4d301))

## [0.19.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.18.0...0.19.0) (2021-06-10)

### Bug Fixes
* Fix coloring for one-char keywords ([bb2040d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bb2040d9e8f34293039e6c069bc56947dbdf2298)), closes [#815](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/815)
* Fix coloring for string literal in continuation line ([58dc321](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/58dc3218446801ee1fad96564b44a1abb8d6b14b))
* Fix error positions for compiler directives ([ebae2dd](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ebae2dd76c4188af998cee8b8c2e7bada49bce23)), closes [#116](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/116)
* Fix syntax analysis for compiler directives ([bb392a0](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/bb392a0882461a0388834965f99d46caad443b43))
* Fix incorrect documentation for some tokens ([cff6848](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/cff684818feb7fd9cb79af637aec6ad18cb281c5)), closes [#916](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/916)
* Fix nested program parsing ([86b8784](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/86b87842777b2893c060b9ba997e0b971e97d2a6)), closes [#730](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/730) [#596](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/596)
* Fix REPLACE clause when replacing or replaced text contains "BY" [#900](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/900) ([7d88dc7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/7d88dc70c5a32f4116fc7dac302722c21ed93e44))
* Fix syntax error on READY/RESET TRACE ([5871b0b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/5871b0bc161e2c1d8a834c6ee4f07784fe396977))
* Fix integration with Explorer for Endevor [#922](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/922) ([398dc49](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/398dc49447219603c4bc5119e972ab8265313f24))
* Fix the bug with two COPY REPLACING statements in a row ([035b661](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/035b661fb0d0f0dcad41a50c4837cf99a5380b51))
* Fix color scheme ([3a383be](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3a383be7f96ece655637b8c212be8a30069f9790))
* Fix performance issues

### Features
* Add integration with COBOL Control Flow extension [#801](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/801) ([1d9a2e6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/1d9a2e66f7f0c6af9b28f2fbf14d1371dd21be8f))
* Add global variable support ([91e9b59](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/91e9b5957ebc59b51507d6473577b81293e011d9)), closes [#730](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/730)
* Add IDMS DML starting keyword descriptions [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([45baa15](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/45baa1527ed578662602368d012bee5547e83605))
* Expand support for IDMS DML commands [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([e908c8f](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e908c8f1466b0497fd8b238cdb193ad2d5947577)) ([286c42e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/286c42ef50eb91da4aa826aba07a93158b1026df))  ([ca0cf91](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ca0cf9120128f29892a226d2e587c0a098e31e74)) ([91646a4](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/91646a441ce94104c29c4a64820ef021f3d58072)) ([f55cdfc](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f55cdfc059b4834c9e7a5c163e00a09947341827)) ([05020f9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/05020f9d0b2558024fb8ce07885b6f5902aaf4f8))
* Add support for Datacom SQLDA and SQLCA implicit fields [#885](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/885) ([e6944d3](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/e6944d3340e65fa9f93a154c8f86ff92854c54e8)) ([90a78fd](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/937))
* Customize TAB button action [#841](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/841) ([29cdaed](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/29cdaedc213cc71e179a9c6d4e55e4aabd7ef603))
* Add "Go to Definition" support for SQL hosted variables [#714](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/714) ([95c4b34](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/95c4b347f875245ac08fc933bde35857d08be050))
* Show variable definition as documentation ([284ea9a](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/284ea9a193f2cf8d702bddf9891f11538995481d))
* Support REDEFINES clause [#867](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/867) ([561ba66](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/561ba66be8a4401b77f3922f6efd6cb55ac15ca6))
* Support REPLACE statements [#116](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/116) ([cf71f2a](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/cf71f2ad9f575a03c148fce8d9e4ea76d835a33d))
* Support compiler directive statements [#116](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/116) ([c89d65b](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c89d65b07a65e6754c67875cafa512b5f13260ca)) ([6baec08](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/6baec08918c4a623c231cc9d19432b7389564675))
* Validate variable types in SET statements [#373](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/373) ([3802683](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/3802683fc52ad6a50b686b532f706326122867e0))
* Allow analysis regardless file extension ([f3b8051](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f3b80513d53084093f859f76c5f80d99dbf07828)), closes [#832](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/832)

## [0.18.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.17.1...0.18.0) (2021-03-12)

### Bug Fixes
* Add color to hover message ([f15e867](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f15e867c0d3af03f75012b40ca6c83360e04f35e))
* Add coloring for divisions ([988fd45](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/988fd457fe447b7c84846301e423648485314fca)), closes [#796](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/796)
* Fix misspelled keyword warning shown on a correct token [#760](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/760) ([8958921](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8958921e2073847ab1cccb344556e491cf502c34))
* Fix terminating SKIP compiler directive with a period ([ef52f7e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/ef52f7e07ae5a7bdf8cdd9e93c9eb2782649f991))
* Fix autocomplete for identifiers separated with dashes  ([37213a7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/37213a7ae6dd26b8367e3f5cc4a26d9bf3392928)), closes [#798](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/798)

### Features
* Add IDMS DML support for DB statements [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([#790](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/790)) ([08574f7](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/08574f7b53728e20b49cf2c9aedb10d7e75d0b5d))
* Add support for IDMS DML commands [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([f8ca612](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f8ca61261fe9a737bcdd7289c094040e0aa5b6bb))
* Make hovering over a variable show its hierarchy definition ([d7084ec](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d7084ec5a227f09e8a6e99592ce2af71569088be)), closes [#757](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/757)
* Support copybooks outside the current workspace [#755](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/755) ([0d3baa6](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0d3baa6376674234012a816bc594c3635c281a2d))

## [0.17.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.17.0...0.17.1) (2021-02-10)

### Features
* Add COPY IDMS support [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([9911e95](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9911e95d672a57f27c7f3303e68e65c1e6ab0bf2))
* Add NPM scripts ([316e7e5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/316e7e51721a65d5a85e4cb89119b05b7fbb6dea))
* Initial commit for the UI regression suite ([9869f97](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/9869f976a7a67e45082154c9ff3ebc0d5e457e2f))

### Bug Fixes
* Fix false-positive syntax error on SQL keywords used as variables [#766](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/766)

## [0.17.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.16.1...0.17.0) (2021-02-02)

### Bug Fixes
* Fix semantic analysis stop after XML query ([d26b848](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d26b8481111bb3ade6eb40f89e8282383583aea3)), closes [#706](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/706)
* Fix semantic error on structure calls [#504](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/504) ([896ec1f](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/896ec1f558f4071e4cc46a3572274f779c867233))
* Fix variable recognition fail on ambguity ([86b1423](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/86b1423107ec0cfc948d9fd6bf48fb24c3926b1e)), closes [#496](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/496)
* Fix variable usages in conditions [#729](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/729) ([8f76b70](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/8f76b707c1047bc6b16fd19e4abd1d9e48af65dc))
* Fix MAPFAIL semantic error in HANDLE CONDITION [#668](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/668)

### Features
* Add IDMS DML support for IDMS-CONTROL section [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([a23722a](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a23722a89a83f987cdcf3d1a27f178b528447115))
* Add IDMS DML support for SCHEMA and MAP sections [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([1b69d49](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/1b69d49810d5a757601a3ee4bfb229a85cf6dc8f))
* Add mnemonic name definition support [#627](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/627) ([c8faa4d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c8faa4dc203d81752eff539ee484f587918c7923))
* Add support for 5 IDMS DML commands [#704](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/704) ([0aa5281](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/0aa52818d8f57086198138de65c9c4688663b220))
* Adjust Generated Error Messages ([86b63a5](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/86b63a591a9738f13c40b8a164c5e80d7f098958))
* Add DB2 SQL Variable Length check [#723](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/723) ([91c857d](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/91c857d958174303b930666d8e682a38fecc1955))
* Extend the grammar to contain all the SQL keywords [#568](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/568) ([cbfe74f](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/cbfe74fd895f98736718b9e87c37d766c674bf21))
* Extend DB2 SQL build-in-function Keywords [#722](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/722) ([f8e8178](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/f8e81787b5ec2f1708900e70c5ca65cb685729b8))
* Improve semantic analysis for variables ([d41083e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/d41083e501ba203282daa25f2c62b8b43b015e43)), closes [#717](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/717)
* Make it run for Java 8 ([1bc3598](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/1bc3598ed471719297ab5ef65b506f2562036700))
* Refactor the references support ([cb5d3a2](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/cb5d3a24846bf9a050ee03ae6cab0f92a604eff8)), closes [#702](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/702)
* Remove prepopulating of settings.json with empty parameters for copybooks support ([c67e75e](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/c67e75ea035c6cc9ad8904448ff3863f33944498)), closes [#701](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/701)
* Support variable references in FILE-CONTROL ([805bf71](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/805bf7185d5fa0178a07eb1db9c5ce40d1c911d5)), closes [#718](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/718)

### Performance Improvements
* Improve hierarchical variable search ([513322c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/513322c6d4460ff31e03631d22a5fc451e4642b1))
* Memorize usage format names ([dfc6103](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/dfc61038bc2651785492ac072a0dbde7bb5902d8))

## [0.16.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.16.0...0.16.1) (2020-12-04)

### Bug Fixes
* Fix analysis termination on handled client exceptions [#643](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/643)
* Fix a syntax error on HANDLE AID CLEAR() [#670](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/670)

## [0.16.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.15.0...0.16.0) (2020-11-27)

### Bug Fixes
* Fix syntax error on copybook name in quotes [#620](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/620)
* Fix analysis stop on a client exception [#643](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/643)
* Fix exception logging after analysis [#546](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/546)
* Fix exception on not formatted line [#605](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/605)
* Fix exposing semantic errors from copybooks to the document [#652](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/652)
* Fix syntax error on ERASE in CICS SEND statement [#617](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/617)
* Fix syntax error on SKIP directives [#630](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/630)
* Fix syntax error on VALUE 77 definition [#611](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/611)
* Fix table call variable recognition [#543](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/543)
* Fix syntax error on TITLE statement [#595](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/595)
* Fix variable usage recognition in the call statement [#550](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/550)
* Add missing RES compiler options [#631](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/631)
* Allow "CICS" to be a variable name [#597](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/597)
* Allow FILLER for all level definitions [#673](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/673)
* Move unsupported file notification into "Problems" console [#173](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/173)
* Remove deprecated COMMUNICATION SECTION support [#589](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/589)
* Remove deprecated sections support [#614](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/614)

### Features
* Introduce support for locally present subroutines [#582](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/582)
* Support INCLUDE in EXEC SQL for copybooks [#480](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/480)
* Add language features support for sections [#502](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/502)
* Improve semantic analysis for paragraphs [#526](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/526)
* Introduce predefined EIB variables support [#527](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/527)
* Add "Go To Definition" and "References" for the predefined variables [#527](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/527)
* Make copybook coloring work without analysis [#654](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/654)
* Introduce completion suggestions for predefined variables [#527](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/527)
* Interrupt the document analysis on closing request [#546](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/546)
* Introduce index variable definition support [#358](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/358)
* Introduce setting log level for the server from the client [#10](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/10)
* Introduce termination requests support [#590](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/590)
* Add code snippets for EXEC SQL INCLUDE and EXEC CICS [#584](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/584)
* Add JNIENVPTR special register support [#479](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/479)
* Add JSON special register support [#479](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/479)
* Add XML special registers [#479](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/479)

## [0.15.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.14.0...0.15.0) (2020-09-30)

### Bug Fixes
* Correct coloring for CICS statements [#469](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/469)
* Disable the spellchecker for variables [#478](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/478)

### Features
* Add syntax analysis for CICS statements [#469](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/469)
* Introduce telemetry events recording [#472](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/472)
* Lock copybook download queue in case of wrong mainframe credentials [#488](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/488)
* Show missing copybook status only on demand [#489](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/489)
* Add CICS variable support [#520](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/520)

## [0.14.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.13.0...0.14.0) (2020-09-10)

### Bug Fixes
* Allow multi-line errors underscoring GH-486 [#486](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/486)
* Fix a typo in DIVIDE-REMAINDER code snippets
* Fix checking program ID with quotes [#477](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/477)
* Fix incorrect indicator area error message [#494](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/494)
* Fix syntax analysis termination with unexpected copy statements GH-464 [#464](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/464)

### Features
* Outline view support [#481](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/481)
* Breadcrumb support [#487](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/487)
* Provide default COBOL code snippets [#484](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/484)
* Underscore the copy statement if it contains a syntax error [#450](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/450) 

## [0.13.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.12.0...0.13.0) (2020-08-18)

### Bug Fixes

* Dispose diagnostic messages when user closes the document #434
* Allow keywords as copybook names #304
* Remove technical tokens from completion suggestion for keywords #348

### Features

* Disable copybook analysis for extended documents #448
* Add support for Area A&B #437
* Add margin A check for FD and SD level indicators #440
* Performance improvement #425
* Syntax coloring support #423
* Add REPLACING support for COPY statements #335
* Add syntax analysis for copybooks #220
* Show syntax and semantic errors in the appropriate files #351
* Underline the entire incorrect variable structure #321
* Add 'Go to Definition' support for copybook names to open the files #387
* Java 11 migration #422

## [0.12.0](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.11.1...0.12.0) (2020-07-07)

### Bug Fixes

* Avoid many error messages for copybook downloading #384 (8f3ab6f)
* Change log archive path pattern to relate on the user directory #307 (9c6c882)
* Create a .gitignore file if it doesn't exist #329 (40ca9f7)
* Fix glob pattern for dynamic registration #355 (7117683)
* Fix issue related to copybook with extensions that were not recognized as valid URIs GH-355 (39169e2), closes #355
* Fix issue with indirect overwrite settings conf for dsn paths (1afe039)
* Fix representation of settings.json in Theia #393 (b4cd52b)
* Hide 'no errors found' message GH-312 (6f19c9b), closes #312
* Remove popup message, track event in log file #318 (ba33f88)
* Unexpected Java 8 expected error message #333 (#396) (9c224a6)
* Update activation event #331 (ac65f46)
* Use sync APIs to create folder and write to file to avoid unexpected behavior (17b8908)

### Features

* Adjust the info message about missing copybooks #391 (54a3386)
* Fetch copybooks without .dep files GH-327 (098f4bc), closes #327
* Inform user about wrong credentials and stop sending other MF requests (0dc0548), closes #237
* Introduce dynamic registration for watchers GH-355 (0358b95), closes #355
* Retrieve local copybooks if they exist GH-327 (7d3a068), closes #327

## [0.11.1](https://github.com/eclipse/che-che4z-lsp-for-cobol/compare/0.11.0...0.11.1) (2020-04-23)

#### Bug Fixes

* "Change profile" in Quick fix menu when multiple profiles ([#298](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/298)) ([a0e44f9](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/a0e44f914e0bd3c9e0a63274e3d830e4c9db0f45))
* Inform user that the copybook may be nested if downloading faile… ([#303](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/303)) ([666d774](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/666d7744f59dd1e0d0989687c5c087782471091b)), closes [#301](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/301)
* Special characters are causing grammatical errors [#273](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/273) ([#302](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/302)) ([49cdd6c](https://github.com/eclipse/che-che4z-lsp-for-cobol/commit/49cdd6c782cb10ead702151cd9bb8e4562697b97))
* Nested copybook failed to be retrieved at didOpen moment [#285](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/285)
* Remove error message when settings for copybooks are not defined [#289](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/289)

## [0.11.0] - 2020-04-09

#### Added
- Automatic copybook retrieval via Zowe connection
- Downloading of nested copybooks
- Copybooks can be downloaded using a quick fix

#### Changed
- Updates to README

#### Fixed
- Copybook extension check
- Address StackOverflow exception during build
- Make document extension check case-insensitive

## [0.10.1] - 2020-02-12

- Add maximum Java heap size argument to `extension.ts` [#194](https://github.com/eclipse/che-che4z-lsp-for-cobol/issues/194) Thanks @[sergiuilie](https://github.com/sergiuilie)

## [0.10.0] - 2020-01-28

- Increase code coverage for `lsp-core-domain` module to 76.8% [#111](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/111) Thanks @[zacanbrcom](https://github.com/zacanbrcom)
- Make preprocessor parts stateless to simplify dependency injection [#153](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/153) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Add file system watcher for copybooks to invalidate the cache and run the syntax and semantic analysis for all the registered documents if there are any changes in the copybook files or the directory. [#152](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/152) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Remove unused parser params in order to simplify the dependencies, remove logic duplication. [#136](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/136) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Remove unused imports and add constants where math operations are in place [#135](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/135) Thanks @[sergiuilie](https://github.com/sergiuilie)
- Update dev dependency [#134](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/134) Thanks @[ishche](https://github.com/ishche)
- Add SKIP statement [#133](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/133) and [#138](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/138) Thanks @[sergiuilie](https://github.com/sergiuilie)
- Add Mockito library [#130](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/130) Thanks @[sergiuilie](https://github.com/sergiuilie)
- Replace compiler directives removal with moving it to the content area. Change transformation order not to remove syntax errors of not fitting the fixed format. [#131](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/131) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Provide binding for occurrence delegate [#127](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/127) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Improve performance of syntax and semantic checks by optimizing grammar [#121](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/121) Thanks @[sergiuilie](https://github.com/sergiuilie)
- Provide bindings for service module and partially for the core module. Refactoring the service including the server bootstrap. [#127](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/127) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Remove a circular dependency in the service module [#124](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/124) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Add uncaught exception handling for async operations [#120](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/120) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Add new notification message to make error reporting more precise [#123](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/123) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Add check for line correctness in order to prevent StringIndexOutOfBoundsException [#119](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/119) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Make Analysis synchronized in order to avoid ConcurrentModificationException [#115](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/115) Thanks @[strekoz-zka](https://github.com/strekoz-zka)
- Remove unused imports and unnecessary comment [#114](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/114) Thanks @[temanbrcom](https://github.com/temanbrcom)
- Make final field static [#108](https://github.com/eclipse/che-che4z-lsp-for-cobol/pull/108) Thanks @[temanbrcom](https://github.com/temanbrcom)

## [0.9.1] - 2019-12-09

#### Added
- JaCoCo in SonarCloud for code measurement

#### Fixed
- Copybook invocation case insensitive
- GIFs in README file

#### Changed
- Updates to README

## [0.9.0] - 2019-11-27

#### Added
- Support for copybooks added to the COBOL Language Support Engine
- Enhanced completion suggestions for variables and paragraphs defined in copybooks
- Enhanced ```find all references``` and ```go to definition``` features within copybooks definition
- Performance improvement:
    - Cache layer running with LRU algorithm
    - Grammar optimization
- Added source type information in the diagnostic object

#### Changed
- Updates to README

## [0.8.3] - 2019-10-16

#### Added
- Syntax highlighting for variables and paragraphs in COBOL file enabled

#### Fixed
- Java automatic check now recognizes all supported JRE/JDK java implementations

## [0.8.2] - 2019-10-09

#### Changed
- Updates to README

## [0.8.1] - 2019-10-02

#### Added
- Automatic check for Java added before launching the LSP server

#### Changed
- Extension name updated

## [0.8.0] - 2019-09-19

- Initial release

## [1.26.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.26.0-rc.1...v1.26.0-rc.2) (2026-12-30)

### Features

* **cicd:** pinned hashes for github actions ([944c54a](https://github.com/agridata-ch/backend/commit/944c54aa7f57ad4d8793d08764ed744c76a73ccc)), closes [DIGIB2-2010](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-2010)

## [1.26.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.25.1-rc.2...v1.26.0-rc.1) (2026-12-22)

### Features

* **cicd:** adjust reusable__deploy.yml to avoid multiple approvals ([13f92e2](https://github.com/agridata-ch/backend/commit/13f92e2569a80c7dbdb96d4223d536b2495e6310))

## [1.25.1-rc.2](https://github.com/agridata-ch/backend/compare/v1.25.1-rc.1...v1.25.1-rc.2) (2026-12-22)

### Bug Fixes

* **data-transfer:** make uid-consent-check only uid-based ([afab797](https://github.com/agridata-ch/backend/commit/afab7976d47064506bb919bfd3b8f21add6c2230)), closes [DIGIB2-1986](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1986)
* **farm-overview:** remove admin permission ([a8f8a93](https://github.com/agridata-ch/backend/commit/a8f8a93808903835dc7449a1f279f159d1ef1209)), closes [DIGIB2-1996](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1996)

## [1.25.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.25.0...v1.25.1-rc.1) (2026-12-21)

### Bug Fixes

* **data-request:** release humanFriendlyId once data-request are deleted ([76b6da3](https://github.com/agridata-ch/backend/commit/76b6da38c7c6ed559b02f84a155cdf41761a13c0)), closes [DIGIB2-1980](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1980)

## [1.25.0](https://github.com/agridata-ch/backend/compare/v1.24.0...v1.25.0) (2026-12-17)

### Features

* **agreement:** update testing data ([a6a1f33](https://github.com/agridata-ch/backend/commit/a6a1f33e68fc26451548ec617b66d21e760f9ded)), closes [DIGIB2-1746](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1746)
* **cicd:** security hardening ([9efab2e](https://github.com/agridata-ch/backend/commit/9efab2ec837d209e6b776ebe0319639a24bd8d2a))
* **config:** harmonize config keys and remove feature ([6c44657](https://github.com/agridata-ch/backend/commit/6c4465794653e0b181cd7800c54f91d63b653b91)), closes [DIGIB2-1922](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1922)
* **consent-request:** allow reopening of consent-request ([59a0f0d](https://github.com/agridata-ch/backend/commit/59a0f0d2693362bb654d581c82fde7fa7e5e0620)), closes [DIGIB2-1918](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1918)
* **data-request:** hide terminated data- and linked consent-requests from producer ([fe492b4](https://github.com/agridata-ch/backend/commit/fe492b4840ea163b30936093ec7cf55701311fe8)), closes [DIGIB2-336](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-336)
* **user:** update phone prefix, add mobile to test data,add mobile sorting/filtering ([5cf75f7](https://github.com/agridata-ch/backend/commit/5cf75f781f7bf4a1cac30fa066a9d47e23f43767)), closes [DIGIB2-1470](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1470)

### Bug Fixes

* **agreement:** strengthen logo-upload-security ([dd849cb](https://github.com/agridata-ch/backend/commit/dd849cb4da3fb4bef9f404a9f6c6f208a2b6fb22)), closes [DIGIB2-1990](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1990) [DIGIB2-1974](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1974)
* **cicd:** fix occasional 429 in ci ([3f13695](https://github.com/agridata-ch/backend/commit/3f13695886c03752a160c244049268a5ae146e99)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)
* **datatransfer:** add FilterRequestParametersTask ([9cb1bbe](https://github.com/agridata-ch/backend/commit/9cb1bbef3a19c3fc21a677dda21fd9952389d82c)), closes [DIGIB2-1970](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1970) [DIGIB2-1977](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1977)
* **deps:** update dependencies ([9ce57d1](https://github.com/agridata-ch/backend/commit/9ce57d1bfc2639cc8bb5e537a036ea9d20c169ef)), closes [DIGIB2-1934](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1934)
* **trivy:** fix trivy vulnerabilities ([35c31f2](https://github.com/agridata-ch/backend/commit/35c31f285fd6797e37319866682d8cda15119557))

## [1.25.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.7...v1.25.0-rc.8) (2026-12-16)

### Bug Fixes

* **datatransfer:** add FilterRequestParametersTask ([9cb1bbe](https://github.com/agridata-ch/backend/commit/9cb1bbef3a19c3fc21a677dda21fd9952389d82c)), closes [DIGIB2-1970](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1970) [DIGIB2-1977](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1977)

## [1.25.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.6...v1.25.0-rc.7) (2026-12-16)

### Bug Fixes

* **agreement:** strengthen logo-upload-security ([dd849cb](https://github.com/agridata-ch/backend/commit/dd849cb4da3fb4bef9f404a9f6c6f208a2b6fb22)), closes [DIGIB2-1990](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1990) [DIGIB2-1974](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1974)

## [1.25.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.5...v1.25.0-rc.6) (2026-12-16)

### Features

* **data-request:** hide terminated data- and linked consent-requests from producer ([fe492b4](https://github.com/agridata-ch/backend/commit/fe492b4840ea163b30936093ec7cf55701311fe8)), closes [DIGIB2-336](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-336)

### Bug Fixes

* **cicd:** fix occasional 429 in ci ([3f13695](https://github.com/agridata-ch/backend/commit/3f13695886c03752a160c244049268a5ae146e99)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)
* **deps:** update dependencies ([9ce57d1](https://github.com/agridata-ch/backend/commit/9ce57d1bfc2639cc8bb5e537a036ea9d20c169ef)), closes [DIGIB2-1934](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1934)

## [1.25.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.4...v1.25.0-rc.5) (2026-12-15)

### Features

* **consent-request:** allow reopening of consent-request ([59a0f0d](https://github.com/agridata-ch/backend/commit/59a0f0d2693362bb654d581c82fde7fa7e5e0620)), closes [DIGIB2-1918](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1918)

## [1.25.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.3...v1.25.0-rc.4) (2026-12-12)

### Features

* **cicd:** security hardening ([9efab2e](https://github.com/agridata-ch/backend/commit/9efab2ec837d209e6b776ebe0319639a24bd8d2a))

## [1.25.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.2...v1.25.0-rc.3) (2026-12-10)

### Features

* **config:** harmonize config keys and remove feature ([6c44657](https://github.com/agridata-ch/backend/commit/6c4465794653e0b181cd7800c54f91d63b653b91)), closes [DIGIB2-1922](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1922)

## [1.25.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.25.0-rc.1...v1.25.0-rc.2) (2026-12-08)

### Features

* **user:** update phone prefix, add mobile to test data,add mobile sorting/filtering ([5cf75f7](https://github.com/agridata-ch/backend/commit/5cf75f781f7bf4a1cac30fa066a9d47e23f43767)), closes [DIGIB2-1470](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1470)

## [1.25.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.24.1-rc.1...v1.25.0-rc.1) (2026-12-07)

### Features

* **agreement:** update testing data ([a6a1f33](https://github.com/agridata-ch/backend/commit/a6a1f33e68fc26451548ec617b66d21e760f9ded)), closes [DIGIB2-1746](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1746)

## [1.24.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.24.0...v1.24.1-rc.1) (2026-12-07)

### Bug Fixes

* **trivy:** fix trivy vulnerabilities ([35c31f2](https://github.com/agridata-ch/backend/commit/35c31f285fd6797e37319866682d8cda15119557))

## [1.24.0](https://github.com/agridata-ch/backend/compare/v1.23.0...v1.24.0) (2026-12-03)

### Features

* **agreement:** add versioning for contract-template ([9bda23a](https://github.com/agridata-ch/backend/commit/9bda23a3d635c02ebe80195e5e059271dcb1648e)), closes [DIGIB2-1857](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1857)
* **bur-authorization:** consider all KT_ID_P of a UID when resolving authorized BURs ([69ec83f](https://github.com/agridata-ch/backend/commit/69ec83f22937fee7546a9bf0aaf9531ef6f90ef0)), closes [DIGIB2-1908](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1908)
* **contract-revision:** add contract template version to DataRequestDto and ContractRevisionDto ([a5b6665](https://github.com/agridata-ch/backend/commit/a5b6665107d10d32b840718b686b46d849a99db4)), closes [DIGIB2-1859](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1859)
* **contract-template:** add endpoint to access contract template versions ([f40d930](https://github.com/agridata-ch/backend/commit/f40d930a46d05ce293afc39bc7cd94d4123eb71e)), closes [DIGIB2-1858](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1858)
* **data-request:** termination pending state no longer stops cr creation ([be22a28](https://github.com/agridata-ch/backend/commit/be22a2807aec16a49af7ac0b0e4ffa16d6ce65ef)), closes [DIGIB2-1835](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1835)
* **farm-overview:** add farm-overview request ([14c9d90](https://github.com/agridata-ch/backend/commit/14c9d90d8a2654bd58438665b297462c3d27c83b)), closes [DIGIB2-1827](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1827)

### Bug Fixes

* **product:** allow consumer to get product information ([d9f1fed](https://github.com/agridata-ch/backend/commit/d9f1fed18eae08aabd902691c6db075c8fd0a403)), closes [DIGIB2-1838](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1838)
* **product:** allow consumer to list and download documents of data-products ([ea199b9](https://github.com/agridata-ch/backend/commit/ea199b9bfd831cd2e0d8f5b67a83e7be2682f9b9)), closes [DIGIB2-1838](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1838)
* **trivy:** fix trivy vulnerabilities ([71636cd](https://github.com/agridata-ch/backend/commit/71636cd92975c892241df7f333f8235d46bfdb7d))

## [1.24.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.8...v1.24.0-rc.9) (2026-12-03)

### Bug Fixes

* **product:** allow consumer to list and download documents of data-products ([ea199b9](https://github.com/agridata-ch/backend/commit/ea199b9bfd831cd2e0d8f5b67a83e7be2682f9b9)), closes [DIGIB2-1838](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1838)

## [1.24.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.7...v1.24.0-rc.8) (2026-12-02)

### Bug Fixes

* **product:** allow consumer to get product information ([d9f1fed](https://github.com/agridata-ch/backend/commit/d9f1fed18eae08aabd902691c6db075c8fd0a403)), closes [DIGIB2-1838](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1838)

## [1.24.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.6...v1.24.0-rc.7) (2026-12-02)

### Features

* **bur-authorization:** consider all KT_ID_P of a UID when resolving authorized BURs ([69ec83f](https://github.com/agridata-ch/backend/commit/69ec83f22937fee7546a9bf0aaf9531ef6f90ef0)), closes [DIGIB2-1908](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1908)

## [1.24.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.5...v1.24.0-rc.6) (2026-12-02)

### Bug Fixes

* **trivy:** fix trivy vulnerabilities ([71636cd](https://github.com/agridata-ch/backend/commit/71636cd92975c892241df7f333f8235d46bfdb7d))

## [1.24.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.4...v1.24.0-rc.5) (2026-12-01)

### Features

* **contract-revision:** add contract template version to DataRequestDto and ContractRevisionDto ([a5b6665](https://github.com/agridata-ch/backend/commit/a5b6665107d10d32b840718b686b46d849a99db4)), closes [DIGIB2-1859](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1859)

## [1.24.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.3...v1.24.0-rc.4) (2026-11-25)

### Features

* **data-request:** termination pending state no longer stops cr creation ([be22a28](https://github.com/agridata-ch/backend/commit/be22a2807aec16a49af7ac0b0e4ffa16d6ce65ef)), closes [DIGIB2-1835](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1835)

## [1.24.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.2...v1.24.0-rc.3) (2026-11-25)

### Features

* **farm-overview:** add farm-overview request ([14c9d90](https://github.com/agridata-ch/backend/commit/14c9d90d8a2654bd58438665b297462c3d27c83b)), closes [DIGIB2-1827](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1827)

## [1.24.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.24.0-rc.1...v1.24.0-rc.2) (2026-11-24)

### Features

* **contract-template:** add endpoint to access contract template versions ([f40d930](https://github.com/agridata-ch/backend/commit/f40d930a46d05ce293afc39bc7cd94d4123eb71e)), closes [DIGIB2-1858](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1858)

## [1.24.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.23.0...v1.24.0-rc.1) (2026-11-23)

### Features

* **agreement:** add versioning for contract-template ([9bda23a](https://github.com/agridata-ch/backend/commit/9bda23a3d635c02ebe80195e5e059271dcb1648e)), closes [DIGIB2-1857](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1857)

## [1.23.0](https://github.com/agridata-ch/backend/compare/v1.22.0...v1.23.0) (2026-11-19)

### Features

* **agb-revision:** add validation annotations for AGB text and version fields ([c04115d](https://github.com/agridata-ch/backend/commit/c04115d1b7018f92cbf8592fa403e6dec29479d6)), closes [DIGIB2-1532](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1532)
* **architecture:** implement logging strategy, add BackgroundTaskRunner ([9008c44](https://github.com/agridata-ch/backend/commit/9008c448053d030c3863c46d0deaa8fb66adaa5d)), closes [DIGIB2-1824](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1824)
* **data-request:** add terminate data-requests after pending period jobs ([cecebc5](https://github.com/agridata-ch/backend/commit/cecebc5075b5a653e565d893524cfdf1e474420b)), closes [DIGIB2-1692](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1692)
* **user:** add bur_to_uid to wiremock ([14d3d0d](https://github.com/agridata-ch/backend/commit/14d3d0de08f8d0eb6bbb947fc0964436cbfff855)), closes [DIGIB2-1828](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1828)
* **user:** add endpoint to retrieve UID by BUR ([31f650a](https://github.com/agridata-ch/backend/commit/31f650aee234f6d1a0f251ba4ab4472f6ba2a595)), closes [DIGIB2-1828](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1828)

### Bug Fixes

* **agreement:** show BUR for individual consent requests of consent request aggregation ([89fcce8](https://github.com/agridata-ch/backend/commit/89fcce892d5cb90ea7aef054f2fbd6e295ab87f7)), closes [DIGIB2-1851](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1851)
* **validation:** restrict allowed html-tags for wysiwyg-fields ([cc8678e](https://github.com/agridata-ch/backend/commit/cc8678ec9bb71e16cdff4ba2e376edcefde5edfd)), closes [DIGIB2-1732](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1732)

## [1.23.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.23.0-rc.6...v1.23.0-rc.7) (2026-11-18)

### Bug Fixes

* **agreement:** show BUR for individual consent requests of consent request aggregation ([89fcce8](https://github.com/agridata-ch/backend/commit/89fcce892d5cb90ea7aef054f2fbd6e295ab87f7)), closes [DIGIB2-1851](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1851)

## [1.23.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.23.0-rc.5...v1.23.0-rc.6) (2026-11-18)

### Features

* **data-request:** add terminate data-requests after pending period jobs ([cecebc5](https://github.com/agridata-ch/backend/commit/cecebc5075b5a653e565d893524cfdf1e474420b)), closes [DIGIB2-1692](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1692)

## [1.23.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.23.0-rc.4...v1.23.0-rc.5) (2026-11-17)

### Bug Fixes

* **validation:** restrict allowed html-tags for wysiwyg-fields ([cc8678e](https://github.com/agridata-ch/backend/commit/cc8678ec9bb71e16cdff4ba2e376edcefde5edfd)), closes [DIGIB2-1732](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1732)

## [1.23.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.23.0-rc.3...v1.23.0-rc.4) (2026-11-16)

### Features

* **architecture:** implement logging strategy, add BackgroundTaskRunner ([9008c44](https://github.com/agridata-ch/backend/commit/9008c448053d030c3863c46d0deaa8fb66adaa5d)), closes [DIGIB2-1824](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1824)

## [1.23.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.23.0-rc.2...v1.23.0-rc.3) (2026-11-13)

### Features

* **agb-revision:** add validation annotations for AGB text and version fields ([c04115d](https://github.com/agridata-ch/backend/commit/c04115d1b7018f92cbf8592fa403e6dec29479d6)), closes [DIGIB2-1532](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1532)

## [1.23.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.23.0-rc.1...v1.23.0-rc.2) (2026-11-12)

### Features

* **user:** add bur_to_uid to wiremock ([14d3d0d](https://github.com/agridata-ch/backend/commit/14d3d0de08f8d0eb6bbb947fc0964436cbfff855)), closes [DIGIB2-1828](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1828)

## [1.23.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.22.0...v1.23.0-rc.1) (2026-11-10)

### Features

* **user:** add endpoint to retrieve UID by BUR ([31f650a](https://github.com/agridata-ch/backend/commit/31f650aee234f6d1a0f251ba4ab4472f6ba2a595)), closes [DIGIB2-1828](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1828)

## [1.22.0](https://github.com/agridata-ch/backend/compare/v1.21.0...v1.22.0) (2026-11-05)

### Features

* **agb:** add creating agb revision, get single agb ([da50625](https://github.com/agridata-ch/backend/commit/da5062592af04a654f8f694797013e291c5527ab)), closes [DIGIB2-1532](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1532)
* **burweb:** replace uid-register references with bur-register and update related documentation ([acd0c0d](https://github.com/agridata-ch/backend/commit/acd0c0d37aee07b7d94727b4a38c6be88e7fa17e)), closes [DIGIB2-621](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-621)
* **data-request:** add technical info to public data catalog ([06af5de](https://github.com/agridata-ch/backend/commit/06af5ded9259766216bbca85cefed5e78b5ca72a)), closes [DIGIB2-1717](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1717)
* **data-request:** add terminating data-requests ([56854bb](https://github.com/agridata-ch/backend/commit/56854bb120c38e36ccbe8e193eb82a9c4ab4e038)), closes [DIGIB2-329](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-329)
* **datatransfer:** remove consumer uid mechanism ([8395711](https://github.com/agridata-ch/backend/commit/83957115aa5207c6e0f995376b84804e9c65bcc1)), closes [DIGIB2-1582](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1582)
* **deps:** update guava ([8aa31c5](https://github.com/agridata-ch/backend/commit/8aa31c560fcfc4bfd13f38abda7de175a935ded2)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)
* **health:** add zo-api health probe and add system code to dto ([5a06aad](https://github.com/agridata-ch/backend/commit/5a06aadeac369b206c11833502a383a0d40af76f)), closes [DIGIB2-1711](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1711)
* **health:** use authorization token for ZO-API ([915e7a1](https://github.com/agridata-ch/backend/commit/915e7a1a9c36b05a96398291eafb59e3ecbd2646)), closes [DIGIB2-1711](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1711)
* **product:** Consolidate data-product-update permission-checks and allow PATCH on dataproducts in state DRAFT ([5740e49](https://github.com/agridata-ch/backend/commit/5740e499fefed720c008bd6c8e3ff7d2b26af6ed)), closes [DIGIB2-1712](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1712)
* **product:** Consolidate data-product-update permission-checks and allow PATCH on dataproducts in state DRAFT ([22236f4](https://github.com/agridata-ch/backend/commit/22236f4298129f8df68d505d1d6c0997d33f946f)), closes [DIGIB2-1712](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1712)
* **user:** Add getAgbAcceptances-endpoint ([22da163](https://github.com/agridata-ch/backend/commit/22da163d85e9f5c628c61d5cce6502b4a8bf6adc)), closes [DIGIB2-1531](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1531)
* **user:** fix search with more words than fields ([66e9f54](https://github.com/agridata-ch/backend/commit/66e9f54cf021fc56cb7e5831d3f1e1c491504edc)), closes [DIGIB2-1531](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1531)

### Bug Fixes

* **cicd:** Disable provenance for docker build. ([df31c3c](https://github.com/agridata-ch/backend/commit/df31c3ce611de147e2b6a384a0ec90001fb73167)), closes [DIGIB2-1818](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1818)
* **deps:** fix trivy findings ([228d1ed](https://github.com/agridata-ch/backend/commit/228d1ed1adfc67107a78ffad634b669e5cc03c80))
* **deps:** update dependencies ([aaef1ab](https://github.com/agridata-ch/backend/commit/aaef1ab881e552927f58a4eec3c4d39a0f5bd1ff)), closes [DIGIB2-1814](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1814)
* **deps:** update quarkus ([07e8824](https://github.com/agridata-ch/backend/commit/07e88246601efe6eb8a2fc6b6d34156a9df8c8bd)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)

## [1.22.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.14...v1.22.0-rc.15) (2026-11-03)

### Features

* **burweb:** replace uid-register references with bur-register and update related documentation ([acd0c0d](https://github.com/agridata-ch/backend/commit/acd0c0d37aee07b7d94727b4a38c6be88e7fa17e)), closes [DIGIB2-621](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-621)

## [1.22.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.13...v1.22.0-rc.14) (2026-11-02)

### Features

* **agb:** add creating agb revision, get single agb ([da50625](https://github.com/agridata-ch/backend/commit/da5062592af04a654f8f694797013e291c5527ab)), closes [DIGIB2-1532](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1532)

## [1.22.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.12...v1.22.0-rc.13) (2026-11-02)

### Bug Fixes

* **deps:** update dependencies ([aaef1ab](https://github.com/agridata-ch/backend/commit/aaef1ab881e552927f58a4eec3c4d39a0f5bd1ff)), closes [DIGIB2-1814](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1814)

## [1.22.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.11...v1.22.0-rc.12) (2026-10-30)

### Bug Fixes

* **cicd:** Disable provenance for docker build. ([df31c3c](https://github.com/agridata-ch/backend/commit/df31c3ce611de147e2b6a384a0ec90001fb73167)), closes [DIGIB2-1818](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1818)

## [1.22.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.10...v1.22.0-rc.11) (2026-10-29)

### Features

* **product:** Consolidate data-product-update permission-checks and allow PATCH on dataproducts in state DRAFT ([5740e49](https://github.com/agridata-ch/backend/commit/5740e499fefed720c008bd6c8e3ff7d2b26af6ed)), closes [DIGIB2-1712](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1712)

## [1.22.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.9...v1.22.0-rc.10) (2026-10-29)

### Features

* **product:** Consolidate data-product-update permission-checks and allow PATCH on dataproducts in state DRAFT ([22236f4](https://github.com/agridata-ch/backend/commit/22236f4298129f8df68d505d1d6c0997d33f946f)), closes [DIGIB2-1712](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1712)

## [1.22.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.8...v1.22.0-rc.9) (2026-10-28)

### Features

* **deps:** update guava ([8aa31c5](https://github.com/agridata-ch/backend/commit/8aa31c560fcfc4bfd13f38abda7de175a935ded2)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)

## [1.22.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.7...v1.22.0-rc.8) (2026-10-27)

### Features

* **health:** use authorization token for ZO-API ([915e7a1](https://github.com/agridata-ch/backend/commit/915e7a1a9c36b05a96398291eafb59e3ecbd2646)), closes [DIGIB2-1711](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1711)

## [1.22.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.6...v1.22.0-rc.7) (2026-10-27)

### Features

* **data-request:** add technical info to public data catalog ([06af5de](https://github.com/agridata-ch/backend/commit/06af5ded9259766216bbca85cefed5e78b5ca72a)), closes [DIGIB2-1717](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1717)

## [1.22.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.5...v1.22.0-rc.6) (2026-10-27)

### Features

* **health:** add zo-api health probe and add system code to dto ([5a06aad](https://github.com/agridata-ch/backend/commit/5a06aadeac369b206c11833502a383a0d40af76f)), closes [DIGIB2-1711](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1711)

## [1.22.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.4...v1.22.0-rc.5) (2026-10-26)

### Features

* **user:** fix search with more words than fields ([66e9f54](https://github.com/agridata-ch/backend/commit/66e9f54cf021fc56cb7e5831d3f1e1c491504edc)), closes [DIGIB2-1531](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1531)

## [1.22.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.3...v1.22.0-rc.4) (2026-10-26)

### Features

* **user:** Add getAgbAcceptances-endpoint ([22da163](https://github.com/agridata-ch/backend/commit/22da163d85e9f5c628c61d5cce6502b4a8bf6adc)), closes [DIGIB2-1531](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1531)

## [1.22.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.2...v1.22.0-rc.3) (2026-10-26)

### Features

* **datatransfer:** remove consumer uid mechanism ([8395711](https://github.com/agridata-ch/backend/commit/83957115aa5207c6e0f995376b84804e9c65bcc1)), closes [DIGIB2-1582](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1582)

## [1.22.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.22.0-rc.1...v1.22.0-rc.2) (2026-10-26)

### Bug Fixes

* **deps:** update quarkus ([07e8824](https://github.com/agridata-ch/backend/commit/07e88246601efe6eb8a2fc6b6d34156a9df8c8bd)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)

## [1.22.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.21.1-rc.1...v1.22.0-rc.1) (2026-10-21)

### Features

* **data-request:** add terminating data-requests ([56854bb](https://github.com/agridata-ch/backend/commit/56854bb120c38e36ccbe8e193eb82a9c4ab4e038)), closes [DIGIB2-329](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-329)

## [1.21.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.21.0...v1.21.1-rc.1) (2026-10-20)

### Bug Fixes

* **deps:** fix trivy findings ([228d1ed](https://github.com/agridata-ch/backend/commit/228d1ed1adfc67107a78ffad634b669e5cc03c80))

## [1.21.0](https://github.com/agridata-ch/backend/compare/v1.20.0...v1.21.0) (2026-10-19)

### Features

* **agbs:** implement admin controller and service for paginated agb revisions ([aa70dab](https://github.com/agridata-ch/backend/commit/aa70dab23d5a392c298b3e25650ed9194159e138)), closes [DIGIB2-1520](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1520)
* **agreement:** allow consent-request-export for paused data requests ([ff4f871](https://github.com/agridata-ch/backend/commit/ff4f871b88c73f5450772d4513e2451d5511a23c)), closes [DIGIB2-546](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-546)
* **agreement:** allow consumer to export consent requests of a data request as csv ([9dbf10f](https://github.com/agridata-ch/backend/commit/9dbf10f6d35bb07792003c478172a1611ef7137d)), closes [DIGIB2-546](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-546)
* **agreement:** allow producers to download relevant contracts ([a44e7fc](https://github.com/agridata-ch/backend/commit/a44e7fc40491916a49d028aa21ee38ca7bfe8361)), closes [DIGIB2-1749](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1749)
* **agreement:** loosen format expectations for bur ([4fa6984](https://github.com/agridata-ch/backend/commit/4fa69849aa7ac051713c5153754e89ef9590e8f5)), closes [DIGIB2-1310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1310)
* **agreement:** updated ApiSubset annotation ([1aeabce](https://github.com/agridata-ch/backend/commit/1aeabce8d2580aa61a3936a901fedf80e08979de)), closes [DIGIB2-1310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1310)
* **api:** updated ApiSubset annotation ([8f55c01](https://github.com/agridata-ch/backend/commit/8f55c01b2babadeba3106ff06c31464ffa3db0d6))
* **burregister:** add connection to bur register api ([596d5cd](https://github.com/agridata-ch/backend/commit/596d5cddb90560a96ecf23890312c15a8c89367d)), closes [DIGIB2-1258](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1258)
* **consent-request:** Show product details as modal ([16641b3](https://github.com/agridata-ch/backend/commit/16641b30e500cf782aabae9dfefe9c05f6ea18ec)), closes [DIGIB2-1751](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1751)

### Bug Fixes

* **security:** allow service accounts without openid scope ([aa40a8c](https://github.com/agridata-ch/backend/commit/aa40a8cde8090a29a954f3477c8e0a1b612d33b3)), closes [DIGIB2-1758](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1758)

## [1.21.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.8...v1.21.0-rc.9) (2026-10-19)

### Features

* **agreement:** allow consent-request-export for paused data requests ([ff4f871](https://github.com/agridata-ch/backend/commit/ff4f871b88c73f5450772d4513e2451d5511a23c)), closes [DIGIB2-546](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-546)

## [1.21.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.7...v1.21.0-rc.8) (2026-10-16)

### Features

* **agreement:** loosen format expectations for bur ([4fa6984](https://github.com/agridata-ch/backend/commit/4fa69849aa7ac051713c5153754e89ef9590e8f5)), closes [DIGIB2-1310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1310)

## [1.21.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.6...v1.21.0-rc.7) (2026-10-15)

### Features

* **agreement:** updated ApiSubset annotation ([1aeabce](https://github.com/agridata-ch/backend/commit/1aeabce8d2580aa61a3936a901fedf80e08979de)), closes [DIGIB2-1310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1310)

## [1.21.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.5...v1.21.0-rc.6) (2026-10-15)

### Features

* **agreement:** allow producers to download relevant contracts ([a44e7fc](https://github.com/agridata-ch/backend/commit/a44e7fc40491916a49d028aa21ee38ca7bfe8361)), closes [DIGIB2-1749](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1749)

## [1.21.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.4...v1.21.0-rc.5) (2026-10-14)

### Features

* **api:** updated ApiSubset annotation ([8f55c01](https://github.com/agridata-ch/backend/commit/8f55c01b2babadeba3106ff06c31464ffa3db0d6))

## [1.21.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.3...v1.21.0-rc.4) (2026-10-14)

### Features

* **agreement:** allow consumer to export consent requests of a data request as csv ([9dbf10f](https://github.com/agridata-ch/backend/commit/9dbf10f6d35bb07792003c478172a1611ef7137d)), closes [DIGIB2-546](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-546)

## [1.21.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.2...v1.21.0-rc.3) (2026-10-13)

### Features

* **consent-request:** Show product details as modal ([16641b3](https://github.com/agridata-ch/backend/commit/16641b30e500cf782aabae9dfefe9c05f6ea18ec)), closes [DIGIB2-1751](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1751)

## [1.21.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.21.0-rc.1...v1.21.0-rc.2) (2026-10-13)

### Features

* **agbs:** implement admin controller and service for paginated agb revisions ([aa70dab](https://github.com/agridata-ch/backend/commit/aa70dab23d5a392c298b3e25650ed9194159e138)), closes [DIGIB2-1520](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1520)

## [1.21.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.20.1-rc.1...v1.21.0-rc.1) (2026-10-12)

### Features

* **burregister:** add connection to bur register api ([596d5cd](https://github.com/agridata-ch/backend/commit/596d5cddb90560a96ecf23890312c15a8c89367d)), closes [DIGIB2-1258](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1258)

## [1.20.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.20.0...v1.20.1-rc.1) (2026-10-09)

### Bug Fixes

* **security:** allow service accounts without openid scope ([aa40a8c](https://github.com/agridata-ch/backend/commit/aa40a8cde8090a29a954f3477c8e0a1b612d33b3)), closes [DIGIB2-1758](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1758)

## [1.20.0](https://github.com/agridata-ch/backend/compare/v1.19.0...v1.20.0) (2026-10-08)

### Features

* **agreement:** allow consumer to add specific consent-requests ([119a7fe](https://github.com/agridata-ch/backend/commit/119a7feec8cf59bf48e57b594151a2a919e897b4)), closes [DIGIB2-1708](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1708)
* **agreement:** allow consumer to withdraw consent requests ([79fa9ae](https://github.com/agridata-ch/backend/commit/79fa9ae7582fa3bcf4fcee904e8519fcde005aaf)), closes [DIGIB2-618](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-618)
* **agreement:** allow producer to reopen withdrawn consent requests ([763b3c1](https://github.com/agridata-ch/backend/commit/763b3c162c405ab7e7f269270f40e639e30da3ad)), closes [DIGIB2-1562](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1562)
* **agreement:** hide withdrawn consent requests from producers ([fab1cd8](https://github.com/agridata-ch/backend/commit/fab1cd8f4bd04b96bbe6dff29f7a257526918535)), closes [DIGIB2-1563](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1563)
* **cicd:** add cloudfront cache invalidation ([da30b12](https://github.com/agridata-ch/backend/commit/da30b125608cddad530f5147cdf59b69cba86a34)), closes [DIGIB2-1682](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1682)
* **data-request:** Add pausing data requests as admin ([db65c4d](https://github.com/agridata-ch/backend/commit/db65c4dacbd3a9ce1385ff8c9b76a9710091c08f)), closes [DIGIB2-1689](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1689)
* **data-request:** Add reactivating paused data requests as admin ([fa64870](https://github.com/agridata-ch/backend/commit/fa64870523bf44997180ed4501dd0d627159a41e)), closes [DIGIB2-1691](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1691)
* **docu:** update publiccode.yml for open source catalog ([84913f4](https://github.com/agridata-ch/backend/commit/84913f43a375b475ffda560ac835e4e34cf02c0e))
* **migration:** add migratedFromMaf and Tvd to consentRequest ([75fcd11](https://github.com/agridata-ch/backend/commit/75fcd11d9a70c32c6c8b7f77b82c82d3b00bdcdf)), closes [DIGIB2-1444](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1444)
* **product:** limit concurrent requests and read timeout for data providers ([af22a8e](https://github.com/agridata-ch/backend/commit/af22a8eabc41076e5d4134cf4086ef326178dd32)), closes [DIGIB2-1740](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1740)
* **test-data:** get data products from production ([6e71761](https://github.com/agridata-ch/backend/commit/6e717613af78223250dd2136b3891f72206e0633)), closes [DIGIB2-1733](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1733)

### Bug Fixes

* **datatransfer:** treat legally permitted consent requests as granted ([fecc205](https://github.com/agridata-ch/backend/commit/fecc205ac2acb6d1ca681e9cf1b929870d2eda4f))
* **datatransferv2:** measure data transfer timing from request arrival to end of response streaming ([d3f1ada](https://github.com/agridata-ch/backend/commit/d3f1ada6b02ce6f10f0f493b3df98ff0e9a4f0f4))
* **deps:** update dependencies ([20b8567](https://github.com/agridata-ch/backend/commit/20b8567791e6f3ad5130af4f9b730e4f8c9a0609)), closes [DIGIB2-1714](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1714)
* **envs:** remove envs that are overridden by external config ([5071bdd](https://github.com/agridata-ch/backend/commit/5071bdd53dfd76b3f2168006c410455c2cb88d70))
* **sms:** support two leading zeros as mobile number ([729ebf6](https://github.com/agridata-ch/backend/commit/729ebf6478cb807494a97e5598a1f5fed88d1262)), closes [DIGIB2-1747](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1747)

## [1.20.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.15...v1.20.0-rc.16) (2026-10-08)

### Features

* **agreement:** allow producer to reopen withdrawn consent requests ([763b3c1](https://github.com/agridata-ch/backend/commit/763b3c162c405ab7e7f269270f40e639e30da3ad)), closes [DIGIB2-1562](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1562)

## [1.20.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.14...v1.20.0-rc.15) (2026-10-07)

### Bug Fixes

* **datatransferv2:** measure data transfer timing from request arrival to end of response streaming ([d3f1ada](https://github.com/agridata-ch/backend/commit/d3f1ada6b02ce6f10f0f493b3df98ff0e9a4f0f4))

## [1.20.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.13...v1.20.0-rc.14) (2026-10-07)

### Features

* **product:** limit concurrent requests and read timeout for data providers ([af22a8e](https://github.com/agridata-ch/backend/commit/af22a8eabc41076e5d4134cf4086ef326178dd32)), closes [DIGIB2-1740](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1740)

## [1.20.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.12...v1.20.0-rc.13) (2026-10-06)

### Bug Fixes

* **datatransfer:** treat legally permitted consent requests as granted ([fecc205](https://github.com/agridata-ch/backend/commit/fecc205ac2acb6d1ca681e9cf1b929870d2eda4f))

## [1.20.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.11...v1.20.0-rc.12) (2026-10-05)

### Features

* **agreement:** hide withdrawn consent requests from producers ([fab1cd8](https://github.com/agridata-ch/backend/commit/fab1cd8f4bd04b96bbe6dff29f7a257526918535)), closes [DIGIB2-1563](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1563)

## [1.20.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.10...v1.20.0-rc.11) (2026-10-05)

### Features

* **data-request:** Add reactivating paused data requests as admin ([fa64870](https://github.com/agridata-ch/backend/commit/fa64870523bf44997180ed4501dd0d627159a41e)), closes [DIGIB2-1691](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1691)

## [1.20.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.9...v1.20.0-rc.10) (2026-10-05)

### Bug Fixes

* **envs:** remove envs that are overridden by external config ([5071bdd](https://github.com/agridata-ch/backend/commit/5071bdd53dfd76b3f2168006c410455c2cb88d70))

## [1.20.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.8...v1.20.0-rc.9) (2026-10-05)

### Features

* **agreement:** allow consumer to withdraw consent requests ([79fa9ae](https://github.com/agridata-ch/backend/commit/79fa9ae7582fa3bcf4fcee904e8519fcde005aaf)), closes [DIGIB2-618](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-618)

## [1.20.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.7...v1.20.0-rc.8) (2026-10-05)

### Bug Fixes

* **sms:** support two leading zeros as mobile number ([729ebf6](https://github.com/agridata-ch/backend/commit/729ebf6478cb807494a97e5598a1f5fed88d1262)), closes [DIGIB2-1747](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1747)

## [1.20.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.6...v1.20.0-rc.7) (2026-10-02)

### Features

* **cicd:** add cloudfront cache invalidation ([da30b12](https://github.com/agridata-ch/backend/commit/da30b125608cddad530f5147cdf59b69cba86a34)), closes [DIGIB2-1682](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1682)

## [1.20.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.5...v1.20.0-rc.6) (2026-10-01)

### Features

* **docu:** update publiccode.yml for open source catalog ([84913f4](https://github.com/agridata-ch/backend/commit/84913f43a375b475ffda560ac835e4e34cf02c0e))

## [1.20.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.4...v1.20.0-rc.5) (2026-10-01)

### Features

* **test-data:** get data products from production ([6e71761](https://github.com/agridata-ch/backend/commit/6e717613af78223250dd2136b3891f72206e0633)), closes [DIGIB2-1733](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1733)

## [1.20.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.3...v1.20.0-rc.4) (2026-10-01)

### Bug Fixes

* **deps:** update dependencies ([20b8567](https://github.com/agridata-ch/backend/commit/20b8567791e6f3ad5130af4f9b730e4f8c9a0609)), closes [DIGIB2-1714](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1714)

## [1.20.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.2...v1.20.0-rc.3) (2026-10-01)

### Features

* **data-request:** Add pausing data requests as admin ([db65c4d](https://github.com/agridata-ch/backend/commit/db65c4dacbd3a9ce1385ff8c9b76a9710091c08f)), closes [DIGIB2-1689](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1689)

## [1.20.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.20.0-rc.1...v1.20.0-rc.2) (2026-09-30)

### Features

* **agreement:** allow consumer to add specific consent-requests ([119a7fe](https://github.com/agridata-ch/backend/commit/119a7feec8cf59bf48e57b594151a2a919e897b4)), closes [DIGIB2-1708](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1708)

## [1.20.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.19.0...v1.20.0-rc.1) (2026-09-29)

### Features

* **migration:** add migratedFromMaf and Tvd to consentRequest ([75fcd11](https://github.com/agridata-ch/backend/commit/75fcd11d9a70c32c6c8b7f77b82c82d3b00bdcdf)), closes [DIGIB2-1444](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1444)

## [1.19.0](https://github.com/agridata-ch/backend/compare/v1.18.0...v1.19.0) (2026-09-25)

### Features

* **agis:** update register data API path to version 2 ([a27abe9](https://github.com/agridata-ch/backend/commit/a27abe92210aae7cb3731184330c58a6334fef6c)), closes [DIGIB2-1316](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1316)
* **agreement:** allow consumer to identify relevant burs related to a data request and producer ([dda5171](https://github.com/agridata-ch/backend/commit/dda5171f9de9b13f66fc05897815661d726f65e7)), closes [DIGIB2-1223](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1223)
* **agreement:** support formatting for the purpose field in the contract pdf ([a4f1bcf](https://github.com/agridata-ch/backend/commit/a4f1bcf0c98f1048b02e504fb5b71f5afa557fdb)), closes [DIGIB2-1731](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1731)
* **test-data:** Synchronize the test data documentation, local and dev ([cfbc3a6](https://github.com/agridata-ch/backend/commit/cfbc3a6823ffcecb3b95dd48d9a16a01b0744219)), closes [DIGIB2-1318](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1318)

### Bug Fixes

* **agreement:** Align consent-request sort field with DTO name and hide consent requests with expired bur relation. ([f5b7f02](https://github.com/agridata-ch/backend/commit/f5b7f02a31bd532fa76a934f5859acf46c16f070)), closes [DIGIB2-617](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-617)
* **agreement:** allow consumer to paste word documents into purpose field ([16b2163](https://github.com/agridata-ch/backend/commit/16b2163dfcfb5def2131a87c6fa5cafab24fda32)), closes [DIGIB2-1708](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1708)

## [1.19.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.19.0-rc.5...v1.19.0-rc.6) (2026-09-25)

### Bug Fixes

* **agreement:** allow consumer to paste word documents into purpose field ([16b2163](https://github.com/agridata-ch/backend/commit/16b2163dfcfb5def2131a87c6fa5cafab24fda32)), closes [DIGIB2-1708](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1708)

## [1.19.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.19.0-rc.4...v1.19.0-rc.5) (2026-09-24)

### Features

* **agreement:** support formatting for the purpose field in the contract pdf ([a4f1bcf](https://github.com/agridata-ch/backend/commit/a4f1bcf0c98f1048b02e504fb5b71f5afa557fdb)), closes [DIGIB2-1731](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1731)

## [1.19.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.19.0-rc.3...v1.19.0-rc.4) (2026-09-23)

### Features

* **agreement:** allow consumer to identify relevant burs related to a data request and producer ([dda5171](https://github.com/agridata-ch/backend/commit/dda5171f9de9b13f66fc05897815661d726f65e7)), closes [DIGIB2-1223](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1223)

## [1.19.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.19.0-rc.2...v1.19.0-rc.3) (2026-09-23)

### Bug Fixes

* **agreement:** Align consent-request sort field with DTO name and hide consent requests with expired bur relation. ([f5b7f02](https://github.com/agridata-ch/backend/commit/f5b7f02a31bd532fa76a934f5859acf46c16f070)), closes [DIGIB2-617](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-617)

## [1.19.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.19.0-rc.1...v1.19.0-rc.2) (2026-09-22)

### Features

* **agis:** update register data API path to version 2 ([a27abe9](https://github.com/agridata-ch/backend/commit/a27abe92210aae7cb3731184330c58a6334fef6c)), closes [DIGIB2-1316](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1316)

## [1.19.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.18.0...v1.19.0-rc.1) (2026-09-22)

### Features

* **test-data:** Synchronize the test data documentation, local and dev ([cfbc3a6](https://github.com/agridata-ch/backend/commit/cfbc3a6823ffcecb3b95dd48d9a16a01b0744219)), closes [DIGIB2-1318](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1318)

## [1.18.0](https://github.com/agridata-ch/backend/compare/v1.17.0...v1.18.0) (2026-09-21)

### Features

* **agreement:** make dataRequest consumerDisplayText multilangual ([0177fc2](https://github.com/agridata-ch/backend/commit/0177fc27d4987c074674788f12576d4214cb7705)), closes [DIGIB2-1698](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1698)
* **data-request:** Add data requests kpi summary ([5883012](https://github.com/agridata-ch/backend/commit/588301236198495b89ea9633c99f53fbb4fb6eb3)), closes [DIGIB2-1683](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1683)
* **data-request:** Increase size limits for DataRequestPurposeDto and TranslationDto fields ([f716d08](https://github.com/agridata-ch/backend/commit/f716d089ea29384f5c4d3d5f8f591d02cb414513)), closes [DIGIB2-1706](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1706)
* **data-request:** Validate country codes in the backend ([1bc8c1c](https://github.com/agridata-ch/backend/commit/1bc8c1ce75af348e424d256e19ed0e679d376ff7)), closes [DIGIB2-1707](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1707)
* **product:** Add column based filtering ([07040e0](https://github.com/agridata-ch/backend/commit/07040e0f0b72caa7ccda05cc9ffc173c09fb1398)), closes [DIGIB2-1673](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1673)

### Bug Fixes

* **product:** Tighten data product validation ([21fefd1](https://github.com/agridata-ch/backend/commit/21fefd1dea62ed62356bc38347e5cedfbcbe02de)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)
* **test-data:** prefix test burs with 'A' ([5883523](https://github.com/agridata-ch/backend/commit/5883523e0574794e19afed8c9ef2d6a22a3d50e6))

## [1.18.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.18.0-rc.4...v1.18.0-rc.5) (2026-09-18)

### Features

* **agreement:** make dataRequest consumerDisplayText multilangual ([0177fc2](https://github.com/agridata-ch/backend/commit/0177fc27d4987c074674788f12576d4214cb7705)), closes [DIGIB2-1698](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1698)

## [1.18.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.18.0-rc.3...v1.18.0-rc.4) (2026-09-16)

### Features

* **data-request:** Increase size limits for DataRequestPurposeDto and TranslationDto fields ([f716d08](https://github.com/agridata-ch/backend/commit/f716d089ea29384f5c4d3d5f8f591d02cb414513)), closes [DIGIB2-1706](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1706)

## [1.18.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.18.0-rc.2...v1.18.0-rc.3) (2026-09-16)

### Features

* **product:** Add column based filtering ([07040e0](https://github.com/agridata-ch/backend/commit/07040e0f0b72caa7ccda05cc9ffc173c09fb1398)), closes [DIGIB2-1673](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1673)

## [1.18.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.18.0-rc.1...v1.18.0-rc.2) (2026-09-16)

### Features

* **data-request:** Validate country codes in the backend ([1bc8c1c](https://github.com/agridata-ch/backend/commit/1bc8c1ce75af348e424d256e19ed0e679d376ff7)), closes [DIGIB2-1707](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1707)

## [1.18.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.17.1-rc.2...v1.18.0-rc.1) (2026-09-15)

### Features

* **data-request:** Add data requests kpi summary ([5883012](https://github.com/agridata-ch/backend/commit/588301236198495b89ea9633c99f53fbb4fb6eb3)), closes [DIGIB2-1683](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1683)

## [1.17.1-rc.2](https://github.com/agridata-ch/backend/compare/v1.17.1-rc.1...v1.17.1-rc.2) (2026-09-14)

### Bug Fixes

* **test-data:** prefix test burs with 'A' ([5883523](https://github.com/agridata-ch/backend/commit/5883523e0574794e19afed8c9ef2d6a22a3d50e6))

## [1.17.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.17.0...v1.17.1-rc.1) (2026-09-14)

### Bug Fixes

* **product:** Tighten data product validation ([21fefd1](https://github.com/agridata-ch/backend/commit/21fefd1dea62ed62356bc38347e5cedfbcbe02de)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)

## [1.17.0](https://github.com/agridata-ch/backend/compare/v1.16.0...v1.17.0) (2026-09-11)

### Features

* **agbs:** Rework agb control to be BE based with UserEntity field ([8907260](https://github.com/agridata-ch/backend/commit/890726093d413d54dbcc9d5b37a2b213247a5452)), closes [DIGIB2-1285](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1285)
* **agreement:** Add burPresent-Field to data request ([05ee3db](https://github.com/agridata-ch/backend/commit/05ee3db59914b452512101ecdbeb561f6eb52128)), closes [DIGIB2-617](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-617)
* **authorization:** Add farm change bridge period for uid authorization validSince ([3780bde](https://github.com/agridata-ch/backend/commit/3780bde0dfc2aa6eac47178f59faf6bbdf3a6baf)), closes [DIGIB2-1650](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1650)
* **consent-requests:** Add manual admin trigger for consent-request cleanup job ([dac57e0](https://github.com/agridata-ch/backend/commit/dac57e0572721778afa351bf4a2a660d517a7436)), closes [DIGIB2-1263](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1263)
* **data-product:** add payment requirement and pricing basis fields to data product ([7d87093](https://github.com/agridata-ch/backend/commit/7d87093332d3b300e9e3bdadf7cd8010068958e2)), closes [DIGIB2-1604](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1604)
* **datatransfer:** create legally permitted consent requests automatically ([32cb2b5](https://github.com/agridata-ch/backend/commit/32cb2b54d1ba2724705a48bc6709a59e369f3340)), closes [DIGIB2-1649](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1649)
* **persistence:** Require TranslationPersistenceDto size validation with ArchUnitTest ([a3a1ef8](https://github.com/agridata-ch/backend/commit/a3a1ef8b1055ac2b4b9a8ae463a7583134255e25)), closes [DIGIB2-1675](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1675)
* **product:** Add public endpoint for retrieval of a single data product ([9b51dc4](https://github.com/agridata-ch/backend/commit/9b51dc4f410641156f4db21c26ed4441bc6222fb)), closes [DIGIB2-1443](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1443)
* **product:** Allow consumers to fetch all consent requests for a given data request ([3ffc606](https://github.com/agridata-ch/backend/commit/3ffc60681f7b7fe42581a5bbdacd990be0acf150)), closes [DIGIB2-1668](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1668)
* **product:** Make all technical fields optional ([29488b2](https://github.com/agridata-ch/backend/commit/29488b2a09aba228eff4c7e3130057784c83063e)), closes [DIGIB2-1680](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1680)
* **products:** expose public single-document download endpoint ([164407a](https://github.com/agridata-ch/backend/commit/164407aad2818415b33968d698afd87af00d1b9f)), closes [DIGIB2-1682](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1682)

### Bug Fixes

* **contract:** minor adjustment in contract ([d5b7261](https://github.com/agridata-ch/backend/commit/d5b7261091005727823a3ef8e6eaad2f86fe34ab)), closes [DIGIB2-1696](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1696)
* **deps:** set DautoUpdate=false for owasp check. Was temporarily true because of dependency update ([4451e60](https://github.com/agridata-ch/backend/commit/4451e60dcf20653ecce9e835fe8385422b866a73)), closes [DIGIB2-1607](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1607)
* **deps:** update quarkus ([936430a](https://github.com/agridata-ch/backend/commit/936430ab7f1892577953b617858b1da548cec116))
* **products:** add null check ([d444873](https://github.com/agridata-ch/backend/commit/d4448739e95ad81d5bf6649fdbf039aaf1bf6461))
* **test-data:** minor adjustment in test data ([2561d65](https://github.com/agridata-ch/backend/commit/2561d65a8c23eccea294016e22177fc8eede4d58)), closes [DIGIB2-1649](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1649)

## [1.17.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.15...v1.17.0-rc.16) (2026-09-11)

### Bug Fixes

* **products:** add null check ([d444873](https://github.com/agridata-ch/backend/commit/d4448739e95ad81d5bf6649fdbf039aaf1bf6461))

## [1.17.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.14...v1.17.0-rc.15) (2026-09-11)

### Features

* **agreement:** Add burPresent-Field to data request ([05ee3db](https://github.com/agridata-ch/backend/commit/05ee3db59914b452512101ecdbeb561f6eb52128)), closes [DIGIB2-617](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-617)

## [1.17.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.13...v1.17.0-rc.14) (2026-09-10)

### Features

* **product:** Make all technical fields optional ([29488b2](https://github.com/agridata-ch/backend/commit/29488b2a09aba228eff4c7e3130057784c83063e)), closes [DIGIB2-1680](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1680)

## [1.17.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.12...v1.17.0-rc.13) (2026-09-09)

### Features

* **agbs:** Rework agb control to be BE based with UserEntity field ([8907260](https://github.com/agridata-ch/backend/commit/890726093d413d54dbcc9d5b37a2b213247a5452)), closes [DIGIB2-1285](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1285)

## [1.17.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.11...v1.17.0-rc.12) (2026-09-09)

### Bug Fixes

* **contract:** minor adjustment in contract ([d5b7261](https://github.com/agridata-ch/backend/commit/d5b7261091005727823a3ef8e6eaad2f86fe34ab)), closes [DIGIB2-1696](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1696)

## [1.17.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.10...v1.17.0-rc.11) (2026-09-09)

### Features

* **data-product:** add payment requirement and pricing basis fields to data product ([7d87093](https://github.com/agridata-ch/backend/commit/7d87093332d3b300e9e3bdadf7cd8010068958e2)), closes [DIGIB2-1604](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1604)

## [1.17.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.9...v1.17.0-rc.10) (2026-09-09)

### Features

* **products:** expose public single-document download endpoint ([164407a](https://github.com/agridata-ch/backend/commit/164407aad2818415b33968d698afd87af00d1b9f)), closes [DIGIB2-1682](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1682)

## [1.17.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.8...v1.17.0-rc.9) (2026-09-09)

### Bug Fixes

* **deps:** update quarkus ([936430a](https://github.com/agridata-ch/backend/commit/936430ab7f1892577953b617858b1da548cec116))

## [1.17.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.7...v1.17.0-rc.8) (2026-09-08)

### Features

* **consent-requests:** Add manual admin trigger for consent-request cleanup job ([dac57e0](https://github.com/agridata-ch/backend/commit/dac57e0572721778afa351bf4a2a660d517a7436)), closes [DIGIB2-1263](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1263)

## [1.17.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.6...v1.17.0-rc.7) (2026-09-08)

### Bug Fixes

* **test-data:** minor adjustment in test data ([2561d65](https://github.com/agridata-ch/backend/commit/2561d65a8c23eccea294016e22177fc8eede4d58)), closes [DIGIB2-1649](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1649)

## [1.17.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.5...v1.17.0-rc.6) (2026-09-07)

### Bug Fixes

* **deps:** set DautoUpdate=false for owasp check. Was temporarily true because of dependency update ([4451e60](https://github.com/agridata-ch/backend/commit/4451e60dcf20653ecce9e835fe8385422b866a73)), closes [DIGIB2-1607](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1607)

## [1.17.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.4...v1.17.0-rc.5) (2026-09-04)

### Features

* **datatransfer:** create legally permitted consent requests automatically ([32cb2b5](https://github.com/agridata-ch/backend/commit/32cb2b54d1ba2724705a48bc6709a59e369f3340)), closes [DIGIB2-1649](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1649)

## [1.17.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.3...v1.17.0-rc.4) (2026-09-04)

### Features

* **product:** Allow consumers to fetch all consent requests for a given data request ([3ffc606](https://github.com/agridata-ch/backend/commit/3ffc60681f7b7fe42581a5bbdacd990be0acf150)), closes [DIGIB2-1668](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1668)

## [1.17.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.2...v1.17.0-rc.3) (2026-09-03)

### Features

* **persistence:** Require TranslationPersistenceDto size validation with ArchUnitTest ([a3a1ef8](https://github.com/agridata-ch/backend/commit/a3a1ef8b1055ac2b4b9a8ae463a7583134255e25)), closes [DIGIB2-1675](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1675)

## [1.17.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.17.0-rc.1...v1.17.0-rc.2) (2026-09-03)

### Features

* **product:** Add public endpoint for retrieval of a single data product ([9b51dc4](https://github.com/agridata-ch/backend/commit/9b51dc4f410641156f4db21c26ed4441bc6222fb)), closes [DIGIB2-1443](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1443)

## [1.17.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.16.0...v1.17.0-rc.1) (2026-09-03)

### Features

* **authorization:** Add farm change bridge period for uid authorization validSince ([3780bde](https://github.com/agridata-ch/backend/commit/3780bde0dfc2aa6eac47178f59faf6bbdf3a6baf)), closes [DIGIB2-1650](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1650)

## [1.16.0](https://github.com/agridata-ch/backend/compare/v1.15.1...v1.16.0) (2026-09-03)

### Features

* **agreement:** add consent requirement validation for data products ([166a9b6](https://github.com/agridata-ch/backend/commit/166a9b6a66469687411b61316a941556bd26ff39)), closes [DIGIB2-1554](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1554)
* **agreement:** introduce legally permitted consents ([ced0c0f](https://github.com/agridata-ch/backend/commit/ced0c0ffe8a027ab27efc390e98b9ead15b7ad6c)), closes [DIGIB2-1555](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1555)
* **bit:** remove deprecated bit seal api ([3bdd791](https://github.com/agridata-ch/backend/commit/3bdd7912ecb9a5738af8bb82b0d8d2faa7730658)), closes [DIGIB2-1578](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1578)
* **bur:** Connect UID consentRequest to BUR consentRequest state on BUR products ([1e5f7d1](https://github.com/agridata-ch/backend/commit/1e5f7d18c506d04db817084c5d791a2db2fdaf9b))
* **data-product:** Move data products from BLV to BLW ([5dfd350](https://github.com/agridata-ch/backend/commit/5dfd35040707b01098dc6b9df5e14598fe08f812)), closes [DIGIB2-1651](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1651)
* **deps:** Update owaspignore. ([f725707](https://github.com/agridata-ch/backend/commit/f7257076d78a374f53d6e1db591ef0c3a6c3e44a)), closes [DIGIB2-XXXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXXX)
* **product:** Add legally permitted state to consent aggregate ([1e49a13](https://github.com/agridata-ch/backend/commit/1e49a130a3543817e5a7e4906f71c53bc7811624)), closes [DIGIB2-1557](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1557)
* **product:** Increase allowed size for extended product description to 10'000. ([d444cc6](https://github.com/agridata-ch/backend/commit/d444cc6347eef50ee36e95c333c90e77861faf9a)), closes [DIGIB2-1644](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1644)

### Bug Fixes

* **bur:** update bur authorization service ([1e99088](https://github.com/agridata-ch/backend/commit/1e9908883845fa32676bb50bfe53ffca56a406cd)), closes [DIGIB2-1648](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1648)
* **datatransfer:** allow datetime for data transfer ([4533186](https://github.com/agridata-ch/backend/commit/45331860d33aec93887c73ab4564f865c93c0b78))
* **deps:** update dependencies ([5de14a0](https://github.com/agridata-ch/backend/commit/5de14a03bf8dbe90f981a4d18dc172c026be460d)), closes [DIGIB2-1607](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1607)
* **notifications:** Update email html lang attribute based on language ([b1cd33d](https://github.com/agridata-ch/backend/commit/b1cd33df03b80bb71e027d5f4ec5c0a3f1d2f626))

## [1.16.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.11...v1.16.0-rc.12) (2026-09-01)

### Features

* **data-product:** Move data products from BLV to BLW ([5dfd350](https://github.com/agridata-ch/backend/commit/5dfd35040707b01098dc6b9df5e14598fe08f812)), closes [DIGIB2-1651](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1651)

## [1.16.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.10...v1.16.0-rc.11) (2026-09-01)

### Bug Fixes

* **notifications:** Update email html lang attribute based on language ([b1cd33d](https://github.com/agridata-ch/backend/commit/b1cd33df03b80bb71e027d5f4ec5c0a3f1d2f626))

## [1.16.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.9...v1.16.0-rc.10) (2026-09-01)

### Bug Fixes

* **bur:** update bur authorization service ([1e99088](https://github.com/agridata-ch/backend/commit/1e9908883845fa32676bb50bfe53ffca56a406cd)), closes [DIGIB2-1648](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1648)

## [1.16.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.8...v1.16.0-rc.9) (2026-08-31)

### Features

* **product:** Add legally permitted state to consent aggregate ([1e49a13](https://github.com/agridata-ch/backend/commit/1e49a130a3543817e5a7e4906f71c53bc7811624)), closes [DIGIB2-1557](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1557)

## [1.16.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.7...v1.16.0-rc.8) (2026-08-31)

### Features

* **deps:** Update owaspignore. ([f725707](https://github.com/agridata-ch/backend/commit/f7257076d78a374f53d6e1db591ef0c3a6c3e44a)), closes [DIGIB2-XXXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXXX)

## [1.16.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.6...v1.16.0-rc.7) (2026-08-27)

### Features

* **product:** Increase allowed size for extended product description to 10'000. ([d444cc6](https://github.com/agridata-ch/backend/commit/d444cc6347eef50ee36e95c333c90e77861faf9a)), closes [DIGIB2-1644](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1644)

## [1.16.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.5...v1.16.0-rc.6) (2026-08-26)

### Features

* **agreement:** introduce legally permitted consents ([ced0c0f](https://github.com/agridata-ch/backend/commit/ced0c0ffe8a027ab27efc390e98b9ead15b7ad6c)), closes [DIGIB2-1555](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1555)

## [1.16.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.4...v1.16.0-rc.5) (2026-08-26)

### Bug Fixes

* **datatransfer:** allow datetime for data transfer ([4533186](https://github.com/agridata-ch/backend/commit/45331860d33aec93887c73ab4564f865c93c0b78))

## [1.16.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.3...v1.16.0-rc.4) (2026-08-26)

### Bug Fixes

* **deps:** update dependencies ([5de14a0](https://github.com/agridata-ch/backend/commit/5de14a03bf8dbe90f981a4d18dc172c026be460d)), closes [DIGIB2-1607](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1607)

## [1.16.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.2...v1.16.0-rc.3) (2026-08-24)

### Features

* **agreement:** add consent requirement validation for data products ([166a9b6](https://github.com/agridata-ch/backend/commit/166a9b6a66469687411b61316a941556bd26ff39)), closes [DIGIB2-1554](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1554)

## [1.16.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.16.0-rc.1...v1.16.0-rc.2) (2026-08-21)

### Features

* **bur:** Connect UID consentRequest to BUR consentRequest state on BUR products ([1e5f7d1](https://github.com/agridata-ch/backend/commit/1e5f7d18c506d04db817084c5d791a2db2fdaf9b))

## [1.16.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.15.1...v1.16.0-rc.1) (2026-08-21)

### Features

* **bit:** remove deprecated bit seal api ([3bdd791](https://github.com/agridata-ch/backend/commit/3bdd7912ecb9a5738af8bb82b0d8d2faa7730658)), closes [DIGIB2-1578](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1578)

## [1.15.1](https://github.com/agridata-ch/backend/compare/v1.15.0...v1.15.1) (2026-08-20)

### Bug Fixes

* **product:** make restClientRequestTemplate optional ([970cda7](https://github.com/agridata-ch/backend/commit/970cda7918472c9634293e9b515a8f88f8a4a3ac))

## [1.15.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.15.0...v1.15.1-rc.1) (2026-08-20)

### Bug Fixes

* **product:** make restClientRequestTemplate optional ([970cda7](https://github.com/agridata-ch/backend/commit/970cda7918472c9634293e9b515a8f88f8a4a3ac))

## [1.15.0](https://github.com/agridata-ch/backend/compare/v1.14.0...v1.15.0) (2026-08-20)

### Features

* **agreement:** add PDF/A-2a conformity and fix swapped party labels ([dae0cb3](https://github.com/agridata-ch/backend/commit/dae0cb305333b3870e3a56e531b0170f58c943e6)), closes [DIGIB2-1512](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1512)
* **agreement:** update contract and agb ([378a207](https://github.com/agridata-ch/backend/commit/378a20765946212abc64541e19d10872dd72487c)), closes [DIGIB2-1594](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1594)
* **bur:** Add BURs to consent request creation ([09b53ae](https://github.com/agridata-ch/backend/commit/09b53aed7cb085d6c43df6bf8a1b327df9ed9b49))
* **bur:** Get BUR from AGIS ([07bc150](https://github.com/agridata-ch/backend/commit/07bc150cbbf2c640e0c5c7e73463ec5b38782d09)), closes [DIGIB2-1574](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1574)
* **bur:** Split consent request aggregate endpoint into summary-list and details ([7d615a9](https://github.com/agridata-ch/backend/commit/7d615a912fb89e94daf717285b1ca4142761b818)), closes [DIGIB2-1600](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1600)
* **cicd:** separate backend services ([37338bc](https://github.com/agridata-ch/backend/commit/37338bc2cf055eafac95429de971a05941334a49)), closes [DIGIB2-1586](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1586)
* **data-product:** Add public endpoints for fetching all active data products. ([e60a218](https://github.com/agridata-ch/backend/commit/e60a21843b6e9c0a2a71df489042fff61681de67)), closes [DIGIB2-1585](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1585)
* **datatransfer:** remove deprecated endpoints ([0118c81](https://github.com/agridata-ch/backend/commit/0118c817dadb2056ca91bb70abc92353271760ac))
* **health:** add public health endpoint ([1509f04](https://github.com/agridata-ch/backend/commit/1509f049148149ffb1fba7427738b3c9dc400ab5)), closes [DIGIB2-1533](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1533)
* **notification:** Fix email templates for data request notifications ([caf3064](https://github.com/agridata-ch/backend/commit/caf30642426825c1a2ee721f90a96a97752c4c28))
* **product:** add consentRequired flag ([014ceb8](https://github.com/agridata-ch/backend/commit/014ceb8ed1ddfc1679ba0ebb9ee53c4e382ff050)), closes [DIGIB2-1553](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1553)

### Bug Fixes

* **datatransfer:** improve performance of datatransfer ([2597265](https://github.com/agridata-ch/backend/commit/2597265b95357bf06d46a616b6dbc25d63e824e9)), closes [DIGIB2-1537](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1537)
* **datatransfer:** introduce ConsentRequestFundamentalViewEntity to speed up data transfers ([391dcc0](https://github.com/agridata-ch/backend/commit/391dcc06cf7c5c9791300970ed5bd71399b07527)), closes [DIGIB2-1537](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1537)
* **health:** improve openapi description ([4c0df08](https://github.com/agridata-ch/backend/commit/4c0df085422e0bcef7edccf9e1fac65fd1c12357)), closes [DIGIB2-1533](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1533)
* **health:** increase timeout because of identitas health check response latency ([69a1e8d](https://github.com/agridata-ch/backend/commit/69a1e8d776685a02ce9dba23822f67b24dcbdcb4)), closes [DIGIB2-1533](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1533)
* **logging:** add logging for public routes ([ec2cf48](https://github.com/agridata-ch/backend/commit/ec2cf481e18765d5ac87a86b9046f09d36db2a5c)), closes [DIGIB2-1586](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1586)
* **mdc:** fix userid mdc field ([12e378b](https://github.com/agridata-ch/backend/commit/12e378b8a8f97beb70210aeb4b2d4eb83b426440))
* **pom:** Fix language for maven test runs ([a99a313](https://github.com/agridata-ch/backend/commit/a99a31384e0499f108bec84e62a89c54a127ee34))
* **product:** refactor DataProductMutationService ([8c81151](https://github.com/agridata-ch/backend/commit/8c8115160cc2565afb1e3872633a52ae6e83768c)), closes [DIGIB2-1606](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1606)
* **test-data:** fix uid of BLW ([7f84c5c](https://github.com/agridata-ch/backend/commit/7f84c5c898e8c2285c5f25830e5b60b07c92bb17)), closes [DIGIB2-1634](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1634)

## [1.15.0-rc.18](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.17...v1.15.0-rc.18) (2026-08-19)

### Features

* **datatransfer:** remove deprecated endpoints ([0118c81](https://github.com/agridata-ch/backend/commit/0118c817dadb2056ca91bb70abc92353271760ac))

## [1.15.0-rc.17](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.16...v1.15.0-rc.17) (2026-08-19)

### Features

* **agreement:** update contract and agb ([378a207](https://github.com/agridata-ch/backend/commit/378a20765946212abc64541e19d10872dd72487c)), closes [DIGIB2-1594](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1594)

### Bug Fixes

* **test-data:** fix uid of BLW ([7f84c5c](https://github.com/agridata-ch/backend/commit/7f84c5c898e8c2285c5f25830e5b60b07c92bb17)), closes [DIGIB2-1634](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1634)

## [1.15.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.15...v1.15.0-rc.16) (2026-08-18)

### Features

* **bur:** Add BURs to consent request creation ([09b53ae](https://github.com/agridata-ch/backend/commit/09b53aed7cb085d6c43df6bf8a1b327df9ed9b49))

## [1.15.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.14...v1.15.0-rc.15) (2026-08-18)

### Features

* **notification:** Fix email templates for data request notifications ([caf3064](https://github.com/agridata-ch/backend/commit/caf30642426825c1a2ee721f90a96a97752c4c28))

### Bug Fixes

* **product:** refactor DataProductMutationService ([8c81151](https://github.com/agridata-ch/backend/commit/8c8115160cc2565afb1e3872633a52ae6e83768c)), closes [DIGIB2-1606](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1606)

## [1.15.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.13...v1.15.0-rc.14) (2026-08-18)

### Features

* **bur:** Split consent request aggregate endpoint into summary-list and details ([7d615a9](https://github.com/agridata-ch/backend/commit/7d615a912fb89e94daf717285b1ca4142761b818)), closes [DIGIB2-1600](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1600)

## [1.15.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.12...v1.15.0-rc.13) (2026-08-14)

### Bug Fixes

* **datatransfer:** introduce ConsentRequestFundamentalViewEntity to speed up data transfers ([391dcc0](https://github.com/agridata-ch/backend/commit/391dcc06cf7c5c9791300970ed5bd71399b07527)), closes [DIGIB2-1537](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1537)

## [1.15.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.11...v1.15.0-rc.12) (2026-08-14)

### Bug Fixes

* **datatransfer:** improve performance of datatransfer ([2597265](https://github.com/agridata-ch/backend/commit/2597265b95357bf06d46a616b6dbc25d63e824e9)), closes [DIGIB2-1537](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1537)

## [1.15.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.10...v1.15.0-rc.11) (2026-08-13)

### Bug Fixes

* **mdc:** fix userid mdc field ([12e378b](https://github.com/agridata-ch/backend/commit/12e378b8a8f97beb70210aeb4b2d4eb83b426440))

## [1.15.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.9...v1.15.0-rc.10) (2026-08-13)

### Bug Fixes

* **pom:** Fix language for maven test runs ([a99a313](https://github.com/agridata-ch/backend/commit/a99a31384e0499f108bec84e62a89c54a127ee34))

## [1.15.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.8...v1.15.0-rc.9) (2026-08-12)

### Features

* **product:** add consentRequired flag ([014ceb8](https://github.com/agridata-ch/backend/commit/014ceb8ed1ddfc1679ba0ebb9ee53c4e382ff050)), closes [DIGIB2-1553](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1553)

## [1.15.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.7...v1.15.0-rc.8) (2026-08-12)

### Bug Fixes

* **health:** increase timeout because of identitas health check response latency ([69a1e8d](https://github.com/agridata-ch/backend/commit/69a1e8d776685a02ce9dba23822f67b24dcbdcb4)), closes [DIGIB2-1533](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1533)

## [1.15.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.6...v1.15.0-rc.7) (2026-08-12)

### Bug Fixes

* **health:** improve openapi description ([4c0df08](https://github.com/agridata-ch/backend/commit/4c0df085422e0bcef7edccf9e1fac65fd1c12357)), closes [DIGIB2-1533](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1533)

## [1.15.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.5...v1.15.0-rc.6) (2026-08-12)

### Features

* **health:** add public health endpoint ([1509f04](https://github.com/agridata-ch/backend/commit/1509f049148149ffb1fba7427738b3c9dc400ab5)), closes [DIGIB2-1533](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1533)

## [1.15.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.4...v1.15.0-rc.5) (2026-08-11)

### Features

* **bur:** Get BUR from AGIS ([07bc150](https://github.com/agridata-ch/backend/commit/07bc150cbbf2c640e0c5c7e73463ec5b38782d09)), closes [DIGIB2-1574](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1574)

## [1.15.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.3...v1.15.0-rc.4) (2026-08-10)

### Features

* **agreement:** add PDF/A-2a conformity and fix swapped party labels ([dae0cb3](https://github.com/agridata-ch/backend/commit/dae0cb305333b3870e3a56e531b0170f58c943e6)), closes [DIGIB2-1512](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1512)

## [1.15.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.2...v1.15.0-rc.3) (2026-08-10)

### Features

* **cicd:** separate backend services ([37338bc](https://github.com/agridata-ch/backend/commit/37338bc2cf055eafac95429de971a05941334a49)), closes [DIGIB2-1586](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1586)

## [1.15.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.15.0-rc.1...v1.15.0-rc.2) (2026-08-07)

### Bug Fixes

* **logging:** add logging for public routes ([ec2cf48](https://github.com/agridata-ch/backend/commit/ec2cf481e18765d5ac87a86b9046f09d36db2a5c)), closes [DIGIB2-1586](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1586)

## [1.15.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.14.0...v1.15.0-rc.1) (2026-08-07)

### Features

* **data-product:** Add public endpoints for fetching all active data products. ([e60a218](https://github.com/agridata-ch/backend/commit/e60a21843b6e9c0a2a71df489042fff61681de67)), closes [DIGIB2-1585](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1585)

## [1.14.0](https://github.com/agridata-ch/backend/compare/v1.13.0...v1.14.0) (2026-08-06)

### Features

* **agbs:** add AGB acceptance functionality and related fields ([f6b1e8f](https://github.com/agridata-ch/backend/commit/f6b1e8fd541322176a469bd851b06470c8a488bd)), closes [DIGIB2-1241](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1241)
* **bit:** add more debug logging statements for seal api ([2b65bad](https://github.com/agridata-ch/backend/commit/2b65bad4e727ffcbc1e4a8dfbb129082da07be15)), closes [DIGIB2-1535](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1535)
* **contract-revision:** add legal basis fields to contract revision and data source system ([9d272ad](https://github.com/agridata-ch/backend/commit/9d272adb657ac42733ca04dc5528bc408fc1dc5b)), closes [DIGIB2-1510](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1510)
* **contract:** Add countries to addresses. ([a37b39c](https://github.com/agridata-ch/backend/commit/a37b39cf7720dc64bb502f8f15fa86354b511a54)), closes [DIGIB2-1564](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1564)
* **contract:** Add new agb revision. ([e1f42f2](https://github.com/agridata-ch/backend/commit/e1f42f20839093d2e063cf0aedb43674a291b0a7)), closes [DIGIB2-1573](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1573)
* **contract:** Update contract layout. ([33367a7](https://github.com/agridata-ch/backend/commit/33367a771528799d36df93e05ba766b3aa9905d9)), closes [DIGIB2-1509](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1509)
* **data-product:** delete functionality for draft data products ([c033474](https://github.com/agridata-ch/backend/commit/c033474559bcffd8b94c23e255658160f3f542a0)), closes [DIGIB2-1452](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1452)
* **data-product:** make extended descrption optional ([9ba4fff](https://github.com/agridata-ch/backend/commit/9ba4fffb046cc6a9f30ca1a79c0ffd8ff9fa76b8)), closes [DIGIB2-1352](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1352)
* **datatransferv2:** map consumer UID to TVD dummy LegalUnit on non-prod ([fc1c4a5](https://github.com/agridata-ch/backend/commit/fc1c4a5fe83a0284d8b7fd397599a90f6734de4d)), closes [DIGIB2-1581](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1581)
* **datatransferv2:** minor refactoring to reduce code duplicates ([2e78397](https://github.com/agridata-ch/backend/commit/2e78397fde6136562c8fddef46bee3f895e4925a))
* **datatransferv2:** split unbound flow into two separate flows ([82a54f1](https://github.com/agridata-ch/backend/commit/82a54f11aa82976605bdb5856e7ff726a7dad3b2)), closes [DIGIB2-1570](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1570)
* **image:** empty commit to trigger build image ([be604be](https://github.com/agridata-ch/backend/commit/be604be8d699ed510603cdcf3ab5298b4ce76445))
* **logging:** improve logging structure ([f538655](https://github.com/agridata-ch/backend/commit/f538655c32e381c8af8599789b85509f1ccd1ea8)), closes [DIGIB2-1537](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1537)
* **persistence:** Add BUR to ConsentRequestProducerViewDto ([7c6cccf](https://github.com/agridata-ch/backend/commit/7c6cccf489899d3a97f28bc49f3f7c7dc2354730)), closes [DIGIB2-1576](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1576)
* **persistence:** Multiple language search/sort generic solution ([5f85fcd](https://github.com/agridata-ch/backend/commit/5f85fcd3b53eeac6ce7ec1009be82603c550fb04)), closes [DIGIB2-1529](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1529)
* **user:** Allow providers and administrators to patch released data products. ([b225f14](https://github.com/agridata-ch/backend/commit/b225f14dc5497f07d8d1f4285fc3d202e9211016)), closes [DIGIB2-1354](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1354)

### Bug Fixes

* **cicd:** add cicd job to check commit message ([503933a](https://github.com/agridata-ch/backend/commit/503933ace3a737e2b4bb42be114fc2147fe7649c))
* **cicd:** fix pipeline ([064e493](https://github.com/agridata-ch/backend/commit/064e493dad79ae42e0992bb26b2cc9c2661be796))
* **deps:** update dependencies ([35f83e9](https://github.com/agridata-ch/backend/commit/35f83e96019aa61dc0ce015bcd6bbc9ad5229c1a))
* **deps:** update dependencies ([542e675](https://github.com/agridata-ch/backend/commit/542e675ff0cc4ebb3e907e4e5c9fb82aaa504bd3)), closes [DIGIB2-1542](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1542)
* **pipeline:** empty commit ([fc51384](https://github.com/agridata-ch/backend/commit/fc51384c22c2a407201d69770bfb6054451f45fe))

## [1.14.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.15...v1.14.0-rc.16) (2026-08-06)

### Features

* **contract:** Add new agb revision. ([e1f42f2](https://github.com/agridata-ch/backend/commit/e1f42f20839093d2e063cf0aedb43674a291b0a7)), closes [DIGIB2-1573](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1573)

## [1.14.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.14...v1.14.0-rc.15) (2026-08-04)

### Features

* **datatransferv2:** minor refactoring to reduce code duplicates ([2e78397](https://github.com/agridata-ch/backend/commit/2e78397fde6136562c8fddef46bee3f895e4925a))

## [1.14.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.13...v1.14.0-rc.14) (2026-08-04)

### Features

* **logging:** improve logging structure ([f538655](https://github.com/agridata-ch/backend/commit/f538655c32e381c8af8599789b85509f1ccd1ea8)), closes [DIGIB2-1537](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1537)

## [1.14.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.12...v1.14.0-rc.13) (2026-08-04)

### Features

* **persistence:** Add BUR to ConsentRequestProducerViewDto ([7c6cccf](https://github.com/agridata-ch/backend/commit/7c6cccf489899d3a97f28bc49f3f7c7dc2354730)), closes [DIGIB2-1576](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1576)

### Bug Fixes

* **cicd:** add cicd job to check commit message ([503933a](https://github.com/agridata-ch/backend/commit/503933ace3a737e2b4bb42be114fc2147fe7649c))
* **cicd:** fix pipeline ([064e493](https://github.com/agridata-ch/backend/commit/064e493dad79ae42e0992bb26b2cc9c2661be796))

## [1.14.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.11...v1.14.0-rc.12) (2026-08-03)

### Features

* **data-product:** delete functionality for draft data products ([c033474](https://github.com/agridata-ch/backend/commit/c033474559bcffd8b94c23e255658160f3f542a0)), closes [DIGIB2-1452](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1452)

## [1.14.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.10...v1.14.0-rc.11) (2026-08-03)

### Features

* **datatransferv2:** map consumer UID to TVD dummy LegalUnit on non-prod ([fc1c4a5](https://github.com/agridata-ch/backend/commit/fc1c4a5fe83a0284d8b7fd397599a90f6734de4d)), closes [DIGIB2-1581](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1581)

## [1.14.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.9...v1.14.0-rc.10) (2026-08-03)

### Bug Fixes

* **deps:** update dependencies ([35f83e9](https://github.com/agridata-ch/backend/commit/35f83e96019aa61dc0ce015bcd6bbc9ad5229c1a))

## [1.14.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.8...v1.14.0-rc.9) (2026-07-30)

### Features

* **contract:** Add countries to addresses. ([a37b39c](https://github.com/agridata-ch/backend/commit/a37b39cf7720dc64bb502f8f15fa86354b511a54)), closes [DIGIB2-1564](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1564)

## [1.14.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.7...v1.14.0-rc.8) (2026-07-30)

### Features

* **contract-revision:** add legal basis fields to contract revision and data source system ([9d272ad](https://github.com/agridata-ch/backend/commit/9d272adb657ac42733ca04dc5528bc408fc1dc5b)), closes [DIGIB2-1510](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1510)

## [1.14.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.6...v1.14.0-rc.7) (2026-07-30)

### Features

* **contract:** Update contract layout. ([33367a7](https://github.com/agridata-ch/backend/commit/33367a771528799d36df93e05ba766b3aa9905d9)), closes [DIGIB2-1509](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1509)

## [1.14.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.5...v1.14.0-rc.6) (2026-07-29)

### Features

* **datatransferv2:** split unbound flow into two separate flows ([82a54f1](https://github.com/agridata-ch/backend/commit/82a54f11aa82976605bdb5856e7ff726a7dad3b2)), closes [DIGIB2-1570](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1570)

### Bug Fixes

* **pipeline:** empty commit ([fc51384](https://github.com/agridata-ch/backend/commit/fc51384c22c2a407201d69770bfb6054451f45fe))

## [1.14.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.4...v1.14.0-rc.5) (2026-07-28)

### Features

* **image:** empty commit to trigger build image ([be604be](https://github.com/agridata-ch/backend/commit/be604be8d699ed510603cdcf3ab5298b4ce76445))
* **persistence:** Multiple language search/sort generic solution ([5f85fcd](https://github.com/agridata-ch/backend/commit/5f85fcd3b53eeac6ce7ec1009be82603c550fb04)), closes [DIGIB2-1529](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1529)

## [1.14.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.3...v1.14.0-rc.4) (2026-07-23)

### Features

* **bit:** add more debug logging statements for seal api ([2b65bad](https://github.com/agridata-ch/backend/commit/2b65bad4e727ffcbc1e4a8dfbb129082da07be15)), closes [DIGIB2-1535](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1535)

## [1.14.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.2...v1.14.0-rc.3) (2026-07-23)

### Features

* **data-product:** make extended descrption optional ([9ba4fff](https://github.com/agridata-ch/backend/commit/9ba4fffb046cc6a9f30ca1a79c0ffd8ff9fa76b8)), closes [DIGIB2-1352](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1352)

## [1.14.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.14.0-rc.1...v1.14.0-rc.2) (2026-07-22)

### Features

* **user:** Allow providers and administrators to patch released data products. ([b225f14](https://github.com/agridata-ch/backend/commit/b225f14dc5497f07d8d1f4285fc3d202e9211016)), closes [DIGIB2-1354](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1354)

## [1.14.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.13.1-rc.1...v1.14.0-rc.1) (2026-07-22)

### Features

* **agbs:** add AGB acceptance functionality and related fields ([f6b1e8f](https://github.com/agridata-ch/backend/commit/f6b1e8fd541322176a469bd851b06470c8a488bd)), closes [DIGIB2-1241](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1241)

## [1.13.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.13.0...v1.13.1-rc.1) (2026-07-21)

### Bug Fixes

* **deps:** update dependencies ([542e675](https://github.com/agridata-ch/backend/commit/542e675ff0cc4ebb3e907e4e5c9fb82aaa504bd3)), closes [DIGIB2-1542](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1542)

## [1.13.0](https://github.com/agridata-ch/backend/compare/v1.12.0...v1.13.0) (2026-07-21)

### Features

* **api:** add acontrol connection ([485c948](https://github.com/agridata-ch/backend/commit/485c9486e7c6ac831192f2c0c85347e2423ba47d)), closes [DIGIB2-1429](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1429)
* **contract-revision:** enhance PDF/A compliance by materializing resources for FOP ([8c4cdce](https://github.com/agridata-ch/backend/commit/8c4cdce016afd18e119b874762caca76623faff7)), closes [DIGIB2-1511](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1511)
* **contract-revision:** make contract revision pdfs pdf/a compliant ([366e8de](https://github.com/agridata-ch/backend/commit/366e8deff75de8bbebdc5d6cb01e3c0533966ee1)), closes [DIGIB2-1511](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1511)
* **contract-revision:** make contract revision pdfs pdf/a compliant ([071787b](https://github.com/agridata-ch/backend/commit/071787b346fe898ecee8d7bbb1c3245a40e52996)), closes [DIGIB2-1511](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1511)
* **data-product:** add links and technical description ([6c69b34](https://github.com/agridata-ch/backend/commit/6c69b3465e780134434590f57f80749c28befc92)), closes [DIGIB2-1352](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1352)
* **data-product:** rename technicalDescription to extendedDescription ([68adc94](https://github.com/agridata-ch/backend/commit/68adc9417afff0554032511e896e6229b700fcb8)), closes [DIGIB2-1352](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1352)
* **data-transfer:** allow empty producer headers in UNBOUND flows ([e2a5eff](https://github.com/agridata-ch/backend/commit/e2a5eff454c2e741ec6669cf3cb0f71b4f5e4d8b)), closes [DIGIB2-1534](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1534)
* **pipeline:** Improve build pipeline, add test parallelism and more ([e2471d9](https://github.com/agridata-ch/backend/commit/e2471d99a52323d21072fb3cd029a1dc4cd25491)), closes [DIGIB2-1505](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1505)
* **pipeline:** Revert non working part of pipeline improvement ([c10a69c](https://github.com/agridata-ch/backend/commit/c10a69cabe009c7393d0e4fa66b4d9db7207b602)), closes [DIGIB2-1505](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1505)
* **product:** Add field for url to restClient-Endpoint ([a0807dc](https://github.com/agridata-ch/backend/commit/a0807dcd82097579f1bae1cc277537bc10cec492)), closes [DIGIB2-1466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1466)
* **product:** Add name field to rest client endpoint. ([8b40159](https://github.com/agridata-ch/backend/commit/8b40159af4da0914bcf6cf06e707902a5e33845d)), closes [DIGIB2-1466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1466)
* **product:** Allow providers to add documents to their data products ([b9c9f0e](https://github.com/agridata-ch/backend/commit/b9c9f0e4491e11183599fe4594e6b663c16a6ad5)), closes [DIGIB2-1474](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1474)
* **testing:** stabilize flaky data-request notification assertions ([8a4f2c2](https://github.com/agridata-ch/backend/commit/8a4f2c267f2d81d9a6b881047da60dbc3fa150f8)), closes [DIGIB2-1524](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1524)
* **user:** Add endpoint for fetching current agb revision. ([3c68746](https://github.com/agridata-ch/backend/commit/3c68746aad6617ee52211f6a347af384f4cf7624)), closes [DIGIB2-1526](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1526)

### Bug Fixes

* **cicd:** revert docker build and push to allow vulnerability scanning in AWS ECR ([ed12bf4](https://github.com/agridata-ch/backend/commit/ed12bf4d29735de90ebdcd89b74bbabfeeafd480))
* **deps:** Bump swagger parser to fix vulnerability ([53a8162](https://github.com/agridata-ch/backend/commit/53a8162cca5a6d2c1093b42e0cbdfdcb74032846)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)
* **sealing:** use new bit sealing api ([88b42ec](https://github.com/agridata-ch/backend/commit/88b42ec480d7a5dbc772ad51e166e5641952134f)), closes [DIGIB2-1535](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1535)

## [1.13.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.15...v1.13.0-rc.16) (2026-07-20)

### Features

* **testing:** stabilize flaky data-request notification assertions ([8a4f2c2](https://github.com/agridata-ch/backend/commit/8a4f2c267f2d81d9a6b881047da60dbc3fa150f8)), closes [DIGIB2-1524](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1524)

## [1.13.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.14...v1.13.0-rc.15) (2026-07-17)

### Bug Fixes

* **sealing:** use new bit sealing api ([88b42ec](https://github.com/agridata-ch/backend/commit/88b42ec480d7a5dbc772ad51e166e5641952134f)), closes [DIGIB2-1535](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1535)

## [1.13.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.13...v1.13.0-rc.14) (2026-07-16)

### Features

* **user:** Add endpoint for fetching current agb revision. ([3c68746](https://github.com/agridata-ch/backend/commit/3c68746aad6617ee52211f6a347af384f4cf7624)), closes [DIGIB2-1526](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1526)

## [1.13.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.12...v1.13.0-rc.13) (2026-07-16)

### Features

* **data-transfer:** allow empty producer headers in UNBOUND flows ([e2a5eff](https://github.com/agridata-ch/backend/commit/e2a5eff454c2e741ec6669cf3cb0f71b4f5e4d8b)), closes [DIGIB2-1534](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1534)

## [1.13.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.11...v1.13.0-rc.12) (2026-07-15)

### Features

* **contract-revision:** enhance PDF/A compliance by materializing resources for FOP ([8c4cdce](https://github.com/agridata-ch/backend/commit/8c4cdce016afd18e119b874762caca76623faff7)), closes [DIGIB2-1511](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1511)

## [1.13.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.10...v1.13.0-rc.11) (2026-07-15)

### Features

* **contract-revision:** make contract revision pdfs pdf/a compliant ([366e8de](https://github.com/agridata-ch/backend/commit/366e8deff75de8bbebdc5d6cb01e3c0533966ee1)), closes [DIGIB2-1511](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1511)

## [1.13.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.9...v1.13.0-rc.10) (2026-07-15)

### Bug Fixes

* **cicd:** revert docker build and push to allow vulnerability scanning in AWS ECR ([ed12bf4](https://github.com/agridata-ch/backend/commit/ed12bf4d29735de90ebdcd89b74bbabfeeafd480))

## [1.13.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.8...v1.13.0-rc.9) (2026-07-15)

### Features

* **contract-revision:** make contract revision pdfs pdf/a compliant ([071787b](https://github.com/agridata-ch/backend/commit/071787b346fe898ecee8d7bbb1c3245a40e52996)), closes [DIGIB2-1511](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1511)

## [1.13.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.7...v1.13.0-rc.8) (2026-07-14)

### Features

* **data-product:** rename technicalDescription to extendedDescription ([68adc94](https://github.com/agridata-ch/backend/commit/68adc9417afff0554032511e896e6229b700fcb8)), closes [DIGIB2-1352](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1352)

## [1.13.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.6...v1.13.0-rc.7) (2026-07-13)

### Features

* **product:** Allow providers to add documents to their data products ([b9c9f0e](https://github.com/agridata-ch/backend/commit/b9c9f0e4491e11183599fe4594e6b663c16a6ad5)), closes [DIGIB2-1474](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1474)

## [1.13.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.5...v1.13.0-rc.6) (2026-07-10)

### Features

* **api:** add acontrol connection ([485c948](https://github.com/agridata-ch/backend/commit/485c9486e7c6ac831192f2c0c85347e2423ba47d)), closes [DIGIB2-1429](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1429)

## [1.13.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.4...v1.13.0-rc.5) (2026-07-09)

### Features

* **pipeline:** Revert non working part of pipeline improvement ([c10a69c](https://github.com/agridata-ch/backend/commit/c10a69cabe009c7393d0e4fa66b4d9db7207b602)), closes [DIGIB2-1505](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1505)

### Bug Fixes

* **deps:** Bump swagger parser to fix vulnerability ([53a8162](https://github.com/agridata-ch/backend/commit/53a8162cca5a6d2c1093b42e0cbdfdcb74032846)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)

## [1.13.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.3...v1.13.0-rc.4) (2026-07-08)

### Features

* **pipeline:** Improve build pipeline, add test parallelism and more ([e2471d9](https://github.com/agridata-ch/backend/commit/e2471d99a52323d21072fb3cd029a1dc4cd25491)), closes [DIGIB2-1505](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1505)

## [1.13.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.2...v1.13.0-rc.3) (2026-07-08)

### Features

* **product:** Add name field to rest client endpoint. ([8b40159](https://github.com/agridata-ch/backend/commit/8b40159af4da0914bcf6cf06e707902a5e33845d)), closes [DIGIB2-1466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1466)

## [1.13.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.13.0-rc.1...v1.13.0-rc.2) (2026-07-08)

### Features

* **data-product:** add links and technical description ([6c69b34](https://github.com/agridata-ch/backend/commit/6c69b3465e780134434590f57f80749c28befc92)), closes [DIGIB2-1352](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1352)

## [1.13.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.12.0...v1.13.0-rc.1) (2026-07-08)

### Features

* **product:** Add field for url to restClient-Endpoint ([a0807dc](https://github.com/agridata-ch/backend/commit/a0807dcd82097579f1bae1cc277537bc10cec492)), closes [DIGIB2-1466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1466)

## [1.12.0](https://github.com/agridata-ch/backend/compare/v1.11.0...v1.12.0) (2026-07-08)

### Features

* **contract:** include seal state in dto and read adminglobalid from token ([050ca88](https://github.com/agridata-ch/backend/commit/050ca88b69dc659f23b9dbf1682ce50452fdf8ef)), closes [DIGIB2-311](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-311)
* **deps:** Update trivyignore ([17a059b](https://github.com/agridata-ch/backend/commit/17a059be9b26df61abf77c933580690f3efdfd15)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)
* **notifications:** Add notification data request triggers approve and rejected ([a11d940](https://github.com/agridata-ch/backend/commit/a11d9400bcc38ebca3d501427380f67c60afdd76)), closes [DIGIB2-548](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-548)
* **notifications:** Remove custom notification testdata ([2ed1ec0](https://github.com/agridata-ch/backend/commit/2ed1ec0fae4ebb234877a70a9d09e8c2a5be3e8f)), closes [DIGIB2-1480](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1480)

### Bug Fixes

* **ai:** Cleanup CLAUDE.md context ([1190a08](https://github.com/agridata-ch/backend/commit/1190a0837883d25987f06f94ca76ae7b8912f3e2))
* **contract:** rename adminGlobalID claim to match agate configuration ([d7d9445](https://github.com/agridata-ch/backend/commit/d7d94457102a79d82600b5c80bcddb6825647410)), closes [DIGIB2-311](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-311)
* **deps:** update quarkus ([b56b8c8](https://github.com/agridata-ch/backend/commit/b56b8c89880e8fe68c6802b73a0b768f50983f98))
* **notifications:** Add default descending sort to inbox entries ([f39a47a](https://github.com/agridata-ch/backend/commit/f39a47aca68d88acfdabd9d70d10bd990f4e8361)), closes [DIGIB2-1468](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1468)

## [1.12.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.12.0-rc.5...v1.12.0-rc.6) (2026-07-07)

### Features

* **notifications:** Remove custom notification testdata ([2ed1ec0](https://github.com/agridata-ch/backend/commit/2ed1ec0fae4ebb234877a70a9d09e8c2a5be3e8f)), closes [DIGIB2-1480](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1480)

## [1.12.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.12.0-rc.4...v1.12.0-rc.5) (2026-07-06)

### Features

* **deps:** Update trivyignore ([17a059b](https://github.com/agridata-ch/backend/commit/17a059be9b26df61abf77c933580690f3efdfd15)), closes [DIGIB2-XXX](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-XXX)

## [1.12.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.12.0-rc.3...v1.12.0-rc.4) (2026-07-01)

### Features

* **notifications:** Add notification data request triggers approve and rejected ([a11d940](https://github.com/agridata-ch/backend/commit/a11d9400bcc38ebca3d501427380f67c60afdd76)), closes [DIGIB2-548](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-548)

## [1.12.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.12.0-rc.2...v1.12.0-rc.3) (2026-06-29)

### Bug Fixes

* **contract:** rename adminGlobalID claim to match agate configuration ([d7d9445](https://github.com/agridata-ch/backend/commit/d7d94457102a79d82600b5c80bcddb6825647410)), closes [DIGIB2-311](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-311)

## [1.12.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.12.0-rc.1...v1.12.0-rc.2) (2026-06-29)

### Bug Fixes

* **deps:** update quarkus ([b56b8c8](https://github.com/agridata-ch/backend/commit/b56b8c89880e8fe68c6802b73a0b768f50983f98))

## [1.12.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.11.1-rc.1...v1.12.0-rc.1) (2026-06-29)

### Features

* **contract:** include seal state in dto and read adminglobalid from token ([050ca88](https://github.com/agridata-ch/backend/commit/050ca88b69dc659f23b9dbf1682ce50452fdf8ef)), closes [DIGIB2-311](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-311)

## [1.11.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.11.0...v1.11.1-rc.1) (2026-06-24)

### Bug Fixes

* **ai:** Cleanup CLAUDE.md context ([1190a08](https://github.com/agridata-ch/backend/commit/1190a0837883d25987f06f94ca76ae7b8912f3e2))
* **notifications:** Add default descending sort to inbox entries ([f39a47a](https://github.com/agridata-ch/backend/commit/f39a47aca68d88acfdabd9d70d10bd990f4e8361)), closes [DIGIB2-1468](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1468)

## [1.11.0](https://github.com/agridata-ch/backend/compare/v1.10.0...v1.11.0) (2026-06-23)

### Features

* **agreement:** Allow data collectors to attach a list of incentives/benefits shown to farmers to encourage consent for a data request. ([d5324a2](https://github.com/agridata-ch/backend/commit/d5324a209ecb97a64fc3393bbc15baf8925955a1)), closes [DIGIB2-1460](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1460)
* **common:** Allow the schema generator to correctly map size-constraints for array fields. ([123b4f0](https://github.com/agridata-ch/backend/commit/123b4f0e2ae319fe50fcbd245a7408383cac0cc8)), closes [DIGIB2-1460](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1460)
* **data-request:** enhance withdrawal logging for data request state transitions ([ee8f51e](https://github.com/agridata-ch/backend/commit/ee8f51e5dd89ff7211c8226458d2d63cae57e1a8)), closes [DIGIB2-1416](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1416)
* **notifications:** Add email language to notifications ([7433581](https://github.com/agridata-ch/backend/commit/7433581324cdc3ef50a179676d7d923f0050dcef)), closes [DIGIB2-1398](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1398)
* **notifications:** Add language to saved user information ([703b053](https://github.com/agridata-ch/backend/commit/703b053a940e07ca41e455acf8641f02c38441e0)), closes [DIGIB2-1398](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1398)
* **notifications:** Add notification data request triggers 9: activation and 11: active ([26751ee](https://github.com/agridata-ch/backend/commit/26751ee38c77e660e7bc8a67b89174f85e8526a6)), closes [DIGIB2-314](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-314)
* **notifications:** Add notification trigger 7, ready for provider signing ([3e29018](https://github.com/agridata-ch/backend/commit/3e29018655ecbc02d8cf9554184128c79508e2c4)), closes [DIGIB2-314](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-314)
* **product:** Allow providers to add new data products. ([c66c671](https://github.com/agridata-ch/backend/commit/c66c67186c3da279be0256143c091fd14e51b776)), closes [DIGIB2-1351](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1351)
* **user-attributes:** update phone number references to mobile number ([082920a](https://github.com/agridata-ch/backend/commit/082920aa7227e85d505fe1dab765fae5e5c8d1d8)), closes [DIGIB2-1411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1411)
* **user:** include mobile number for users ([c228dab](https://github.com/agridata-ch/backend/commit/c228dab58b0a931eafdfa56e0fad6f739866f242)), closes [DIGIB2-1465](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1465)

### Bug Fixes

* **datatransfer:** adjust format of data transfer headers ([433b535](https://github.com/agridata-ch/backend/commit/433b535aa8fca79cb4cdfecbfceb85441ffe45d4))
* **deps:** fix CVE-2026-45447 ([3b484e9](https://github.com/agridata-ch/backend/commit/3b484e97ef608d5374df6a1a596ef1ecf61139b6))
* **deps:** remove cxf dependency and freeze uid wsdl ([d2230ad](https://github.com/agridata-ch/backend/commit/d2230ade4c06e3e6f6dff985412a13104d3c7be8))
* **deps:** upgrade quarkus to 3.36.2, edit ignored CVEs ([735be7d](https://github.com/agridata-ch/backend/commit/735be7dfe7fd4f050d6942f5ac1f8c7407cefcbc))
* **pipeline:** fix pipeline ([a291dda](https://github.com/agridata-ch/backend/commit/a291dda016a8bcd8e0820359a3b2972ce5720d0f))

## [1.11.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.13...v1.11.0-rc.14) (2026-06-22)

### Features

* **agreement:** Allow data collectors to attach a list of incentives/benefits shown to farmers to encourage consent for a data request. ([d5324a2](https://github.com/agridata-ch/backend/commit/d5324a209ecb97a64fc3393bbc15baf8925955a1)), closes [DIGIB2-1460](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1460)

## [1.11.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.12...v1.11.0-rc.13) (2026-06-22)

### Features

* **common:** Allow the schema generator to correctly map size-constraints for array fields. ([123b4f0](https://github.com/agridata-ch/backend/commit/123b4f0e2ae319fe50fcbd245a7408383cac0cc8)), closes [DIGIB2-1460](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1460)

## [1.11.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.11...v1.11.0-rc.12) (2026-06-18)

### Bug Fixes

* **datatransfer:** adjust format of data transfer headers ([433b535](https://github.com/agridata-ch/backend/commit/433b535aa8fca79cb4cdfecbfceb85441ffe45d4))

## [1.11.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.10...v1.11.0-rc.11) (2026-06-18)

### Bug Fixes

* **deps:** remove cxf dependency and freeze uid wsdl ([d2230ad](https://github.com/agridata-ch/backend/commit/d2230ade4c06e3e6f6dff985412a13104d3c7be8))

## [1.11.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.9...v1.11.0-rc.10) (2026-06-17)

### Features

* **user:** include mobile number for users ([c228dab](https://github.com/agridata-ch/backend/commit/c228dab58b0a931eafdfa56e0fad6f739866f242)), closes [DIGIB2-1465](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1465)

## [1.11.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.8...v1.11.0-rc.9) (2026-06-16)

### Bug Fixes

* **pipeline:** fix pipeline ([a291dda](https://github.com/agridata-ch/backend/commit/a291dda016a8bcd8e0820359a3b2972ce5720d0f))

## [1.11.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.7...v1.11.0-rc.8) (2026-06-16)

### Features

* **notifications:** Add notification data request triggers 9: activation and 11: active ([26751ee](https://github.com/agridata-ch/backend/commit/26751ee38c77e660e7bc8a67b89174f85e8526a6)), closes [DIGIB2-314](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-314)

## [1.11.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.6...v1.11.0-rc.7) (2026-06-16)

### Features

* **notifications:** Add notification trigger 7, ready for provider signing ([3e29018](https://github.com/agridata-ch/backend/commit/3e29018655ecbc02d8cf9554184128c79508e2c4)), closes [DIGIB2-314](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-314)

## [1.11.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.5...v1.11.0-rc.6) (2026-06-16)

### Features

* **product:** Allow providers to add new data products. ([c66c671](https://github.com/agridata-ch/backend/commit/c66c67186c3da279be0256143c091fd14e51b776)), closes [DIGIB2-1351](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1351)

## [1.11.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.4...v1.11.0-rc.5) (2026-06-15)

### Bug Fixes

* **deps:** upgrade quarkus to 3.36.2, edit ignored CVEs ([735be7d](https://github.com/agridata-ch/backend/commit/735be7dfe7fd4f050d6942f5ac1f8c7407cefcbc))

## [1.11.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.3...v1.11.0-rc.4) (2026-06-15)

### Features

* **user-attributes:** update phone number references to mobile number ([082920a](https://github.com/agridata-ch/backend/commit/082920aa7227e85d505fe1dab765fae5e5c8d1d8)), closes [DIGIB2-1411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1411)

## [1.11.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.2...v1.11.0-rc.3) (2026-06-11)

### Bug Fixes

* **deps:** fix CVE-2026-45447 ([3b484e9](https://github.com/agridata-ch/backend/commit/3b484e97ef608d5374df6a1a596ef1ecf61139b6))

## [1.11.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.11.0-rc.1...v1.11.0-rc.2) (2026-06-10)

### Features

* **data-request:** enhance withdrawal logging for data request state transitions ([ee8f51e](https://github.com/agridata-ch/backend/commit/ee8f51e5dd89ff7211c8226458d2d63cae57e1a8)), closes [DIGIB2-1416](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1416)

## [1.11.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.10.0...v1.11.0-rc.1) (2026-06-09)

### Features

* **notifications:** Add email language to notifications ([7433581](https://github.com/agridata-ch/backend/commit/7433581324cdc3ef50a179676d7d923f0050dcef)), closes [DIGIB2-1398](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1398)
* **notifications:** Add language to saved user information ([703b053](https://github.com/agridata-ch/backend/commit/703b053a940e07ca41e455acf8641f02c38441e0)), closes [DIGIB2-1398](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1398)

## [1.10.0](https://github.com/agridata-ch/backend/compare/v1.9.0...v1.10.0) (2026-06-09)

### Features

* **acontrol-products:** add Acontrol system and register its data products ([557b2aa](https://github.com/agridata-ch/backend/commit/557b2aa3d9ba2736879699053b6544c4804e8008)), closes [DIGIB2-1392](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1392)
* **audit:** audit system-set collective signature ([77bc765](https://github.com/agridata-ch/backend/commit/77bc7655d62eed80aef0011f80fe2409c012e492)), closes [DIGIB2-1413](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1413)
* **datatransfer:** improvements in exception response and header handling ([3b74ac9](https://github.com/agridata-ch/backend/commit/3b74ac97ce7edd6ddf8cfc3fdeb86eb408a9fda3))
* **deps:** update quarkus ([c4c775b](https://github.com/agridata-ch/backend/commit/c4c775b07aad8a760b05c6c2fb4ceb4b14df09f1))
* **notification:** Add endpoint for marking notifications as unread. ([7fa45db](https://github.com/agridata-ch/backend/commit/7fa45dbdc888652bba967027fe5439aefdd49f19)), closes [DIGIB2-315](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-315)
* **notification:** Add type and id of the affected entity to notification items ([697eabe](https://github.com/agridata-ch/backend/commit/697eabe2f91b0a4c5a2f45440103991a87f4b125)), closes [DIGIB2-1399](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1399)
* **notification:** Allow sorting of notification inbox entries. ([83d4aeb](https://github.com/agridata-ch/backend/commit/83d4aeb2298da16748266732f43ec095674931a4)), closes [DIGIB2-315](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-315)
* **notifications:** Add CLAUDE.md, improve README.md and http notification tests ([72c155c](https://github.com/agridata-ch/backend/commit/72c155cf25574be081ac77f781fa99a6a184d3d2)), closes [DIGIB2-1398](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1398)
* **permission:** allow multiple roles per user ([cc1aaac](https://github.com/agridata-ch/backend/commit/cc1aaac9bf84fac57487080f875146f69c48d4ef)), closes [DIGIB2-1214](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1214)
* **product:** Add BLV as provider ([b331fe6](https://github.com/agridata-ch/backend/commit/b331fe63bb55e4f002485c9d1569f77e40d2c1c4)), closes [DIGIB2-1427](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1427)

### Bug Fixes

* **cicd:** improve caching in github actions ([7043128](https://github.com/agridata-ch/backend/commit/7043128a86fdcc8ac127f7a80b5a97a166c29605))
* **deps:** improve pom ([629deed](https://github.com/agridata-ch/backend/commit/629deed72d0054b7afd1087500ab34ac27e30ba4))
* **deps:** suppress owasp findings because there is no fix yet ([eebf9ce](https://github.com/agridata-ch/backend/commit/eebf9cee89aa33254224768265b7813362c3e4b2))

## [1.10.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.11...v1.10.0-rc.12) (2026-06-08)

### Bug Fixes

* **deps:** improve pom ([629deed](https://github.com/agridata-ch/backend/commit/629deed72d0054b7afd1087500ab34ac27e30ba4))

## [1.10.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.10...v1.10.0-rc.11) (2026-06-08)

### Features

* **notifications:** Add CLAUDE.md, improve README.md and http notification tests ([72c155c](https://github.com/agridata-ch/backend/commit/72c155cf25574be081ac77f781fa99a6a184d3d2)), closes [DIGIB2-1398](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1398)

## [1.10.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.9...v1.10.0-rc.10) (2026-06-04)

### Features

* **product:** Add BLV as provider ([b331fe6](https://github.com/agridata-ch/backend/commit/b331fe63bb55e4f002485c9d1569f77e40d2c1c4)), closes [DIGIB2-1427](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1427)

## [1.10.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.8...v1.10.0-rc.9) (2026-06-02)

### Features

* **notification:** Allow sorting of notification inbox entries. ([83d4aeb](https://github.com/agridata-ch/backend/commit/83d4aeb2298da16748266732f43ec095674931a4)), closes [DIGIB2-315](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-315)

## [1.10.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.7...v1.10.0-rc.8) (2026-06-02)

### Features

* **notification:** Add endpoint for marking notifications as unread. ([7fa45db](https://github.com/agridata-ch/backend/commit/7fa45dbdc888652bba967027fe5439aefdd49f19)), closes [DIGIB2-315](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-315)

## [1.10.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.6...v1.10.0-rc.7) (2026-06-02)

### Features

* **audit:** audit system-set collective signature ([77bc765](https://github.com/agridata-ch/backend/commit/77bc7655d62eed80aef0011f80fe2409c012e492)), closes [DIGIB2-1413](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1413)

## [1.10.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.5...v1.10.0-rc.6) (2026-06-02)

### Features

* **permission:** allow multiple roles per user ([cc1aaac](https://github.com/agridata-ch/backend/commit/cc1aaac9bf84fac57487080f875146f69c48d4ef)), closes [DIGIB2-1214](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1214)

## [1.10.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.4...v1.10.0-rc.5) (2026-06-01)

### Bug Fixes

* **cicd:** improve caching in github actions ([7043128](https://github.com/agridata-ch/backend/commit/7043128a86fdcc8ac127f7a80b5a97a166c29605))

## [1.10.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.3...v1.10.0-rc.4) (2026-06-01)

### Features

* **acontrol-products:** add Acontrol system and register its data products ([557b2aa](https://github.com/agridata-ch/backend/commit/557b2aa3d9ba2736879699053b6544c4804e8008)), closes [DIGIB2-1392](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1392)

### Bug Fixes

* **deps:** suppress owasp findings because there is no fix yet ([eebf9ce](https://github.com/agridata-ch/backend/commit/eebf9cee89aa33254224768265b7813362c3e4b2))

## [1.10.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.2...v1.10.0-rc.3) (2026-05-29)

### Features

* **datatransfer:** improvements in exception response and header handling ([3b74ac9](https://github.com/agridata-ch/backend/commit/3b74ac97ce7edd6ddf8cfc3fdeb86eb408a9fda3))

## [1.10.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.10.0-rc.1...v1.10.0-rc.2) (2026-05-28)

### Features

* **deps:** update quarkus ([c4c775b](https://github.com/agridata-ch/backend/commit/c4c775b07aad8a760b05c6c2fb4ceb4b14df09f1))

## [1.10.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.9.0...v1.10.0-rc.1) (2026-05-22)

### Features

* **notification:** Add type and id of the affected entity to notification items ([697eabe](https://github.com/agridata-ch/backend/commit/697eabe2f91b0a4c5a2f45440103991a87f4b125)), closes [DIGIB2-1399](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1399)

## [1.9.0](https://github.com/agridata-ch/backend/compare/v1.8.0...v1.9.0) (2026-05-21)

### Features

* **agreement:** add sms otp validation ([4fb37b2](https://github.com/agridata-ch/backend/commit/4fb37b2d1d9fb39bf085c14c7213a04a141e741c)), closes [DIGIB2-1285](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1285)
* **agreement:** Allow consumer and provider to choose between individual and collective signature ([24b742c](https://github.com/agridata-ch/backend/commit/24b742c716364a9e1fab7034edd19b45d1a04dfe)), closes [DIGIB2-1286](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1286)
* **agreement:** set signature type before generating and uploading pdf ([d437747](https://github.com/agridata-ch/backend/commit/d43774710ff8cfff9eabcbc2cd440eea68d00b66)), closes [DIGIB2-1300](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1300)
* **agreement:** store and retrieve contract PDFs in S3 bucket ([f313743](https://github.com/agridata-ch/backend/commit/f31374352be6cc8d0c1aec96e2f79d396a0d3cdb)), closes [DIGIB2-1300](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1300)
* **auditing:** enhance auditing for data request and contract revision states ([e70614e](https://github.com/agridata-ch/backend/commit/e70614e3a1d6e06601ec4955d2d0d3bb2fdbec2e)), closes [DIGIB2-322](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-322)
* **aws:** add quarkus amazon services for s3 and sns ([5e41606](https://github.com/agridata-ch/backend/commit/5e41606fe7547f10760d8e881e0e62017e78f760)), closes [DIGIB2-1301](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1301)
* **contract:** Give provider and admin access to contract revision PDF endpoint. ([db9627f](https://github.com/agridata-ch/backend/commit/db9627f1ea1b55694babe9eb2252f005ca2f470a)), closes [DIGIB2-1203](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1203)
* **data-products:** add paginated retrieval for data products with ([51af703](https://github.com/agridata-ch/backend/commit/51af7036d909c08e8eaf972ae7137a24326dc707)), closes [DIGIB2-1350](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1350)
* **deps:** Give admin access to contractRevision GET-endpoint ([48c0965](https://github.com/agridata-ch/backend/commit/48c0965ada30031344a3f8031cbea7a74d34102e)), closes [DIGIB2-1203](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1203)
* **deps:** update dependencies ([3e6159b](https://github.com/agridata-ch/backend/commit/3e6159b2373f438b6570cdbae0c625409c36e61b))
* **deps:** Update quarkus to 3.34.6 ([f8b53d0](https://github.com/agridata-ch/backend/commit/f8b53d00116a311a93b877954c4deb6789860f82)), closes [DIGIB2-1203](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1203)
* **deps:** update quarkus version ([bd0ab19](https://github.com/agridata-ch/backend/commit/bd0ab19c1ac5c9f03e4c44abd4f3fa922d145c10))
* **deps:** update trivy github action ([15b57a1](https://github.com/agridata-ch/backend/commit/15b57a1360e874ac8b99976a4c357b95eb9e006b))
* **notifications:** create notification database entities ([0fdbf94](https://github.com/agridata-ch/backend/commit/0fdbf94f92dac556838e46e64055755c9ecbf072)), closes [DIGIB2-1322](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1322)
* **notifications:** create web notification ([0c5fd2a](https://github.com/agridata-ch/backend/commit/0c5fd2ad78459401bdf31ce5c6c5d06dc193fc21)), closes [DIGIB2-323](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-323)
* **notifications:** first email notification trigger ([6e97e12](https://github.com/agridata-ch/backend/commit/6e97e12dc13078a05af33e8158e0751508830265)), closes [DIGIB2-1323](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1323)
* **notifications:** first email notification trigger ([7c95b1c](https://github.com/agridata-ch/backend/commit/7c95b1c8cffa5f6f5396d7d18ba19f340fc37cbd)), closes [DIGIB2-1259](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1259)
* **notifications:** send email proof of concept ([bee81dd](https://github.com/agridata-ch/backend/commit/bee81dd1f4131e9f05d504e6b1fb51e9272465e2)), closes [DIGIB2-1324](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1324)
* **notifications:** web notification text ([a8bf8ba](https://github.com/agridata-ch/backend/commit/a8bf8ba774d030e26a663c18c354daaeed6a59a2)), closes [DIGIB2-323](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-323)
* **notification:** trigger notification job ([919ce6d](https://github.com/agridata-ch/backend/commit/919ce6d8c0ce1f88823626a05a7266307764a025)), closes [DIGIB2-1363](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1363)
* **notification:** update email layout ([1d51758](https://github.com/agridata-ch/backend/commit/1d517587b83e9c689381e6062bd28cb4dbd625aa)), closes [DIGIB2-1259](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1259)
* **product:** remove unnecessary data product ([027b4b4](https://github.com/agridata-ch/backend/commit/027b4b4fdde54aebede94c04f56220c7339416df)), closes [DIGIB2-1400](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1400)
* **product:** update identitas data products ([b5f055f](https://github.com/agridata-ch/backend/commit/b5f055fa54f921832e68db02e55eb7a9c23835d0)), closes [DIGIB2-1400](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1400)
* **vertrag_franz:** fix typo ([f9ce6dd](https://github.com/agridata-ch/backend/commit/f9ce6dd0e62fb3d87aa74fec44670270377458eb)), closes [DIGIB2-361](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-361)
* **vertragsvorlage_franz:** add french contract ([9b1b2a8](https://github.com/agridata-ch/backend/commit/9b1b2a81298f92f4aa9f3c5b62bfdf5d56a33e40)), closes [DIGIB2-316](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-316)

### Bug Fixes

* **cicd:** increase owasp timeout ([f5bb9d2](https://github.com/agridata-ch/backend/commit/f5bb9d2aeb6df9076a548d67d02af989a364b2c3))
* **owasp:** suppress CVE-2026-42154 until next quarkus release ([964bd5c](https://github.com/agridata-ch/backend/commit/964bd5ce6d1b72875789e0b4e57003c94c821408))
* **tests:** No longer expect dto as return from Mockito.verify() ([cf0e329](https://github.com/agridata-ch/backend/commit/cf0e329d7bb9c7481c7cd6c30b126011bee8aa5e)), closes [DIGIB2-1248](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1248)

## [1.9.0-rc.22](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.21...v1.9.0-rc.22) (2026-05-21)

### Bug Fixes

* **owasp:** suppress CVE-2026-42154 until next quarkus release ([964bd5c](https://github.com/agridata-ch/backend/commit/964bd5ce6d1b72875789e0b4e57003c94c821408))

## [1.9.0-rc.21](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.20...v1.9.0-rc.21) (2026-05-20)

### Features

* **product:** remove unnecessary data product ([027b4b4](https://github.com/agridata-ch/backend/commit/027b4b4fdde54aebede94c04f56220c7339416df)), closes [DIGIB2-1400](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1400)

## [1.9.0-rc.20](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.19...v1.9.0-rc.20) (2026-05-20)

### Features

* **product:** update identitas data products ([b5f055f](https://github.com/agridata-ch/backend/commit/b5f055fa54f921832e68db02e55eb7a9c23835d0)), closes [DIGIB2-1400](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1400)

## [1.9.0-rc.19](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.18...v1.9.0-rc.19) (2026-05-19)

### Features

* **notification:** update email layout ([1d51758](https://github.com/agridata-ch/backend/commit/1d517587b83e9c689381e6062bd28cb4dbd625aa)), closes [DIGIB2-1259](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1259)

## [1.9.0-rc.18](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.17...v1.9.0-rc.18) (2026-05-19)

### Features

* **data-products:** add paginated retrieval for data products with ([51af703](https://github.com/agridata-ch/backend/commit/51af7036d909c08e8eaf972ae7137a24326dc707)), closes [DIGIB2-1350](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1350)

## [1.9.0-rc.17](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.16...v1.9.0-rc.17) (2026-05-19)

### Features

* **deps:** update trivy github action ([15b57a1](https://github.com/agridata-ch/backend/commit/15b57a1360e874ac8b99976a4c357b95eb9e006b))

### Bug Fixes

* **tests:** No longer expect dto as return from Mockito.verify() ([cf0e329](https://github.com/agridata-ch/backend/commit/cf0e329d7bb9c7481c7cd6c30b126011bee8aa5e)), closes [DIGIB2-1248](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1248)

## [1.9.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.15...v1.9.0-rc.16) (2026-05-18)

### Features

* **notification:** trigger notification job ([919ce6d](https://github.com/agridata-ch/backend/commit/919ce6d8c0ce1f88823626a05a7266307764a025)), closes [DIGIB2-1363](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1363)

## [1.9.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.14...v1.9.0-rc.15) (2026-05-18)

### Features

* **notifications:** first email notification trigger ([6e97e12](https://github.com/agridata-ch/backend/commit/6e97e12dc13078a05af33e8158e0751508830265)), closes [DIGIB2-1323](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1323)

## [1.9.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.13...v1.9.0-rc.14) (2026-05-18)

### Features

* **deps:** update dependencies ([3e6159b](https://github.com/agridata-ch/backend/commit/3e6159b2373f438b6570cdbae0c625409c36e61b))

## [1.9.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.12...v1.9.0-rc.13) (2026-05-12)

### Features

* **agreement:** add sms otp validation ([4fb37b2](https://github.com/agridata-ch/backend/commit/4fb37b2d1d9fb39bf085c14c7213a04a141e741c)), closes [DIGIB2-1285](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1285)

## [1.9.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.11...v1.9.0-rc.12) (2026-05-12)

### Features

* **notifications:** first email notification trigger ([7c95b1c](https://github.com/agridata-ch/backend/commit/7c95b1c8cffa5f6f5396d7d18ba19f340fc37cbd)), closes [DIGIB2-1259](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1259)

## [1.9.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.10...v1.9.0-rc.11) (2026-05-11)

### Features

* **auditing:** enhance auditing for data request and contract revision states ([e70614e](https://github.com/agridata-ch/backend/commit/e70614e3a1d6e06601ec4955d2d0d3bb2fdbec2e)), closes [DIGIB2-322](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-322)

## [1.9.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.9...v1.9.0-rc.10) (2026-05-11)

### Features

* **notifications:** web notification text ([a8bf8ba](https://github.com/agridata-ch/backend/commit/a8bf8ba774d030e26a663c18c354daaeed6a59a2)), closes [DIGIB2-323](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-323)

## [1.9.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.8...v1.9.0-rc.9) (2026-05-11)

### Features

* **notifications:** create web notification ([0c5fd2a](https://github.com/agridata-ch/backend/commit/0c5fd2ad78459401bdf31ce5c6c5d06dc193fc21)), closes [DIGIB2-323](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-323)
* **notifications:** send email proof of concept ([bee81dd](https://github.com/agridata-ch/backend/commit/bee81dd1f4131e9f05d504e6b1fb51e9272465e2)), closes [DIGIB2-1324](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1324)

### Bug Fixes

* **cicd:** increase owasp timeout ([f5bb9d2](https://github.com/agridata-ch/backend/commit/f5bb9d2aeb6df9076a548d67d02af989a364b2c3))

## [1.9.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.7...v1.9.0-rc.8) (2026-05-05)

### Features

* **agreement:** set signature type before generating and uploading pdf ([d437747](https://github.com/agridata-ch/backend/commit/d43774710ff8cfff9eabcbc2cd440eea68d00b66)), closes [DIGIB2-1300](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1300)

## [1.9.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.6...v1.9.0-rc.7) (2026-05-04)

### Features

* **vertrag_franz:** fix typo ([f9ce6dd](https://github.com/agridata-ch/backend/commit/f9ce6dd0e62fb3d87aa74fec44670270377458eb)), closes [DIGIB2-361](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-361)

## [1.9.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.5...v1.9.0-rc.6) (2026-05-04)

### Features

* **vertragsvorlage_franz:** add french contract ([9b1b2a8](https://github.com/agridata-ch/backend/commit/9b1b2a81298f92f4aa9f3c5b62bfdf5d56a33e40)), closes [DIGIB2-316](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-316)

## [1.9.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.4...v1.9.0-rc.5) (2026-05-04)

### Features

* **agreement:** store and retrieve contract PDFs in S3 bucket ([f313743](https://github.com/agridata-ch/backend/commit/f31374352be6cc8d0c1aec96e2f79d396a0d3cdb)), closes [DIGIB2-1300](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1300)
* **deps:** update quarkus version ([bd0ab19](https://github.com/agridata-ch/backend/commit/bd0ab19c1ac5c9f03e4c44abd4f3fa922d145c10))

## [1.9.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.3...v1.9.0-rc.4) (2026-05-01)

### Features

* **agreement:** Allow consumer and provider to choose between individual and collective signature ([24b742c](https://github.com/agridata-ch/backend/commit/24b742c716364a9e1fab7034edd19b45d1a04dfe)), closes [DIGIB2-1286](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1286)
* **notifications:** create notification database entities ([0fdbf94](https://github.com/agridata-ch/backend/commit/0fdbf94f92dac556838e46e64055755c9ecbf072)), closes [DIGIB2-1322](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1322)

## [1.9.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.2...v1.9.0-rc.3) (2026-04-27)

### Features

* **deps:** Give admin access to contractRevision GET-endpoint ([48c0965](https://github.com/agridata-ch/backend/commit/48c0965ada30031344a3f8031cbea7a74d34102e)), closes [DIGIB2-1203](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1203)

## [1.9.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.9.0-rc.1...v1.9.0-rc.2) (2026-04-24)

### Features

* **contract:** Give provider and admin access to contract revision PDF endpoint. ([db9627f](https://github.com/agridata-ch/backend/commit/db9627f1ea1b55694babe9eb2252f005ca2f470a)), closes [DIGIB2-1203](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1203)
* **deps:** Update quarkus to 3.34.6 ([f8b53d0](https://github.com/agridata-ch/backend/commit/f8b53d00116a311a93b877954c4deb6789860f82)), closes [DIGIB2-1203](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1203)

## [1.9.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.8.0...v1.9.0-rc.1) (2026-04-22)

### Features

* **aws:** add quarkus amazon services for s3 and sns ([5e41606](https://github.com/agridata-ch/backend/commit/5e41606fe7547f10760d8e881e0e62017e78f760)), closes [DIGIB2-1301](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1301)

## [1.8.0](https://github.com/agridata-ch/backend/compare/v1.7.0...v1.8.0) (2026-04-22)

### Features

* **agreement:** Add consumer-city and data consumer logo to contract-revision-response. ([a47ed1c](https://github.com/agridata-ch/backend/commit/a47ed1c6e0313046bc3a94b8eb018838619b064d)), closes [DIGIB2-1275](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1275)
* **agreement:** Add contract revisions. ([777f473](https://github.com/agridata-ch/backend/commit/777f473df8cf5216e8f23aac7b620cf147a7757b)), closes [DIGIB2-1275](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1275)
* **agreement:** add lastModifiedDateTime to ConsentRequestFundamentalViewDto ([ea75052](https://github.com/agridata-ch/backend/commit/ea75052267038371e587abaefe2da88aedf9783e))
* **agreement:** Add userId-field to user-info endpoint. ([733d010](https://github.com/agridata-ch/backend/commit/733d01009c1575ab3ebc637788c17d051e1dea7b)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)
* **agreement:** Allow consumer to sign contract. ([055a462](https://github.com/agridata-ch/backend/commit/055a462e10cf8f8919ec207fbfa4862fec0e91d7)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)
* **agreement:** Allow consumers to release datarequests after signing. ([093fea0](https://github.com/agridata-ch/backend/commit/093fea0723f97d1fa83c7eba86ab40c77be94aa1)), closes [DIGIB2-308](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-308)
* **agreement:** Implement sending out otp via sms ([136e02f](https://github.com/agridata-ch/backend/commit/136e02fc66afb01dbb156eeefffb73b99f9e1b62)), closes [DIGIB2-1276](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1276)
* **agreement:** improve maintainability of DataRequestStateService ([e3a6ad5](https://github.com/agridata-ch/backend/commit/e3a6ad56fe25f502ba74ce13042e5e5c90a1bf4d)), closes [DIGIB2-308](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-308)
* **authentication:** add producer_role for equid owners and security arch unit tests ([179807d](https://github.com/agridata-ch/backend/commit/179807da3b1913a7872e07972aeda115f1386521)), closes [DIGIB2-1267](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1267)
* **contract:** Allow provider to access datarequests in the state TO_BE_ACTIVATED. ([6e25eeb](https://github.com/agridata-ch/backend/commit/6e25eeb762423f57cd9b4fc6a432868c5f9ec021)), closes [DIGIB2-1204](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1204)
* **contract:** exclude unnecessary xml-apis dependency ([4f7595a](https://github.com/agridata-ch/backend/commit/4f7595a265026992b531315a54a4c01dfc968a60)), closes [DIGIB2-305](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-305)
* **contract:** get data provider information from uid register ([e65656d](https://github.com/agridata-ch/backend/commit/e65656d6a2e35c263c920edc3637ede146fa8dd8)), closes [DIGIB2-395](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-395)
* **contract:** implement contract PDF generation ([f1b4237](https://github.com/agridata-ch/backend/commit/f1b42372c078ac8ed7762e48a7058d5be42ff81b)), closes [DIGIB2-305](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-305)
* **contract:** implement provider signatures ([4738f62](https://github.com/agridata-ch/backend/commit/4738f6230798ca6c45d4ac56ac710e5baa67a38a)), closes [DIGIB2-1204](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1204)
* **contract:** Make adjustments to contract revision PDF ([31107a3](https://github.com/agridata-ch/backend/commit/31107a376769f4a2278dcde03bd485f8dc2da1fd)), closes [DIGIB2-305](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-305)
* **contracts:** initial connection to bit signature api ([0a893b4](https://github.com/agridata-ch/backend/commit/0a893b4fdf5f655454084fba07047aaa95baa8dd)), closes [DIGIB2-1330](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1330)
* **contracts:** make signing process async and add poll endpoint ([d215375](https://github.com/agridata-ch/backend/commit/d21537515f76a26607aa7de675ddc9bf3f6238dd)), closes [DIGIB2-1330](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1330)
* **data-products:** add and update identitas data products ([8d8fa82](https://github.com/agridata-ch/backend/commit/8d8fa824bd8e85a84bce48ff07b0b092c75c90f6)), closes [DIGIB2-1335](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1335)
* **data-request:** add edit of redirect uri regex as admin ([150dfa7](https://github.com/agridata-ch/backend/commit/150dfa7c7fa54dd5a425a452f983995e3b8f1c07)), closes [DIGIB2-1252](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1252)
* **data-transfer:** add change detection endpoint returning modified producers since a given date ([6d1de16](https://github.com/agridata-ch/backend/commit/6d1de16f400dbf441f15d54d8e9d92e0a937df51)), closes [DIGIB2-861](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-861)
* **deps:** update dependencies ([b360a04](https://github.com/agridata-ch/backend/commit/b360a0478986572e0d3bc83993ca432307efcbfc)), closes [DIGIB2-1289](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1289)
* **error-message:** improve error messages missing uid person ([1942bd6](https://github.com/agridata-ch/backend/commit/1942bd669bb9e44b752ddb73da691f4616e5c0c5)), closes [DIGIB2-1249](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1249)
* **job:** add scheduled job userId support for auditing in system jobs ([d6be1b8](https://github.com/agridata-ch/backend/commit/d6be1b86caaedac10002830b36c31e307c0fc9ba)), closes [DIGIB2-1261](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1261)
* **products:** add identitas data products and test requests ([147b8d6](https://github.com/agridata-ch/backend/commit/147b8d654a1246bd82fbd065c442d004cc152080)), closes [DIGIB2-1295](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1295)

### Bug Fixes

* **agreement:** Change phoneNumber anonymization, retrieve signatureName through .getString() and improve tests. ([a8131fe](https://github.com/agridata-ch/backend/commit/a8131fe348b5e997e95f456602f9edfe4513d8d5)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)
* **agreement:** Concatenate first- and familyName for signature name. ([aca90d5](https://github.com/agridata-ch/backend/commit/aca90d53bc16ad17d9ae5cdb74b90df0fd5c332b)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)
* **archunit:** fix archunit rules ([9903a2a](https://github.com/agridata-ch/backend/commit/9903a2aaeb6342126dc130f9be20b6a66be633cf))
* **cicd:** increase timeout of owasp dependency check due to update duration ([d23bf39](https://github.com/agridata-ch/backend/commit/d23bf39e73148f7620d4c852f0a3c5c4660f6ecf))
* **deps:** update dependencies to fix vulnerabilities ([2b56fc7](https://github.com/agridata-ch/backend/commit/2b56fc73cd2591bff648e4703807b59bea170260))
* **image:** updated docker image ([b5cb51d](https://github.com/agridata-ch/backend/commit/b5cb51d2500eb3d2712181e71dcca75f39598c23))
* **openapi:** filter unused schemas from API subset documents ([bd56d79](https://github.com/agridata-ch/backend/commit/bd56d7972f6ee709c9db59868df60bf74ed34e2d))
* **owasp:** suppress owasp vulnerability until next quarkus update ([8485625](https://github.com/agridata-ch/backend/commit/8485625dd5b2f040757ab918d790fecae97a084c))
* **security:** update zlib to fix vulnerability ([d4f2b57](https://github.com/agridata-ch/backend/commit/d4f2b572d23c0752d4a0056825512deda41e9cd8)), closes [DIGIB2-1277](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1277)
* **sonarqube:** address minor sonarqube issues ([1fce2f5](https://github.com/agridata-ch/backend/commit/1fce2f5544edd17c0527f20842e7d6eed7f898c9)), closes [DIGIB2-1312](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1312)
* **trivy:** patch vulnerability in image ([87454a4](https://github.com/agridata-ch/backend/commit/87454a43c2f4d743610eefb554d20ab2993da519))

## [1.8.0-rc.33](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.32...v1.8.0-rc.33) (2026-04-22)

### Bug Fixes

* **image:** updated docker image ([b5cb51d](https://github.com/agridata-ch/backend/commit/b5cb51d2500eb3d2712181e71dcca75f39598c23))

## [1.8.0-rc.32](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.31...v1.8.0-rc.32) (2026-04-21)

### Bug Fixes

* **sonarqube:** address minor sonarqube issues ([1fce2f5](https://github.com/agridata-ch/backend/commit/1fce2f5544edd17c0527f20842e7d6eed7f898c9)), closes [DIGIB2-1312](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1312)

## [1.8.0-rc.31](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.30...v1.8.0-rc.31) (2026-04-21)

### Features

* **contract:** Make adjustments to contract revision PDF ([31107a3](https://github.com/agridata-ch/backend/commit/31107a376769f4a2278dcde03bd485f8dc2da1fd)), closes [DIGIB2-305](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-305)

## [1.8.0-rc.30](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.29...v1.8.0-rc.30) (2026-04-21)

### Features

* **contract:** exclude unnecessary xml-apis dependency ([4f7595a](https://github.com/agridata-ch/backend/commit/4f7595a265026992b531315a54a4c01dfc968a60)), closes [DIGIB2-305](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-305)

## [1.8.0-rc.29](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.28...v1.8.0-rc.29) (2026-04-20)

### Features

* **contract:** implement contract PDF generation ([f1b4237](https://github.com/agridata-ch/backend/commit/f1b42372c078ac8ed7762e48a7058d5be42ff81b)), closes [DIGIB2-305](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-305)

## [1.8.0-rc.28](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.27...v1.8.0-rc.28) (2026-04-17)

### Features

* **data-products:** add and update identitas data products ([8d8fa82](https://github.com/agridata-ch/backend/commit/8d8fa824bd8e85a84bce48ff07b0b092c75c90f6)), closes [DIGIB2-1335](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1335)

## [1.8.0-rc.27](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.26...v1.8.0-rc.27) (2026-04-16)

### Features

* **error-message:** improve error messages missing uid person ([1942bd6](https://github.com/agridata-ch/backend/commit/1942bd669bb9e44b752ddb73da691f4616e5c0c5)), closes [DIGIB2-1249](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1249)

## [1.8.0-rc.26](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.25...v1.8.0-rc.26) (2026-04-16)

### Features

* **contracts:** make signing process async and add poll endpoint ([d215375](https://github.com/agridata-ch/backend/commit/d21537515f76a26607aa7de675ddc9bf3f6238dd)), closes [DIGIB2-1330](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1330)

### Bug Fixes

* **cicd:** increase timeout of owasp dependency check due to update duration ([d23bf39](https://github.com/agridata-ch/backend/commit/d23bf39e73148f7620d4c852f0a3c5c4660f6ecf))

## [1.8.0-rc.25](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.24...v1.8.0-rc.25) (2026-04-15)

### Bug Fixes

* **owasp:** suppress owasp vulnerability until next quarkus update ([8485625](https://github.com/agridata-ch/backend/commit/8485625dd5b2f040757ab918d790fecae97a084c))
* **trivy:** patch vulnerability in image ([87454a4](https://github.com/agridata-ch/backend/commit/87454a43c2f4d743610eefb554d20ab2993da519))

## [1.8.0-rc.24](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.23...v1.8.0-rc.24) (2026-04-14)

### Features

* **contract:** Allow provider to access datarequests in the state TO_BE_ACTIVATED. ([6e25eeb](https://github.com/agridata-ch/backend/commit/6e25eeb762423f57cd9b4fc6a432868c5f9ec021)), closes [DIGIB2-1204](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1204)

## [1.8.0-rc.23](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.22...v1.8.0-rc.23) (2026-04-13)

### Features

* **contract:** implement provider signatures ([4738f62](https://github.com/agridata-ch/backend/commit/4738f6230798ca6c45d4ac56ac710e5baa67a38a)), closes [DIGIB2-1204](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1204)

## [1.8.0-rc.22](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.21...v1.8.0-rc.22) (2026-04-13)

### Features

* **contracts:** initial connection to bit signature api ([0a893b4](https://github.com/agridata-ch/backend/commit/0a893b4fdf5f655454084fba07047aaa95baa8dd)), closes [DIGIB2-1330](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1330)

## [1.8.0-rc.21](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.20...v1.8.0-rc.21) (2026-04-13)

### Bug Fixes

* **deps:** update dependencies to fix vulnerabilities ([2b56fc7](https://github.com/agridata-ch/backend/commit/2b56fc73cd2591bff648e4703807b59bea170260))

## [1.8.0-rc.20](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.19...v1.8.0-rc.20) (2026-04-08)

### Features

* **agreement:** Implement sending out otp via sms ([136e02f](https://github.com/agridata-ch/backend/commit/136e02fc66afb01dbb156eeefffb73b99f9e1b62)), closes [DIGIB2-1276](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1276)

## [1.8.0-rc.19](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.18...v1.8.0-rc.19) (2026-04-08)

### Features

* **contract:** get data provider information from uid register ([e65656d](https://github.com/agridata-ch/backend/commit/e65656d6a2e35c263c920edc3637ede146fa8dd8)), closes [DIGIB2-395](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-395)

## [1.8.0-rc.18](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.17...v1.8.0-rc.18) (2026-04-02)

### Bug Fixes

* **archunit:** fix archunit rules ([9903a2a](https://github.com/agridata-ch/backend/commit/9903a2aaeb6342126dc130f9be20b6a66be633cf))

## [1.8.0-rc.17](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.16...v1.8.0-rc.17) (2026-04-02)

### Bug Fixes

* **openapi:** filter unused schemas from API subset documents ([bd56d79](https://github.com/agridata-ch/backend/commit/bd56d7972f6ee709c9db59868df60bf74ed34e2d))

## [1.8.0-rc.16](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.15...v1.8.0-rc.16) (2026-04-02)

### Features

* **job:** add scheduled job userId support for auditing in system jobs ([d6be1b8](https://github.com/agridata-ch/backend/commit/d6be1b86caaedac10002830b36c31e307c0fc9ba)), closes [DIGIB2-1261](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1261)

## [1.8.0-rc.15](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.14...v1.8.0-rc.15) (2026-04-01)

### Features

* **agreement:** improve maintainability of DataRequestStateService ([e3a6ad5](https://github.com/agridata-ch/backend/commit/e3a6ad56fe25f502ba74ce13042e5e5c90a1bf4d)), closes [DIGIB2-308](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-308)

## [1.8.0-rc.14](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.13...v1.8.0-rc.14) (2026-04-01)

### Features

* **agreement:** Allow consumers to release datarequests after signing. ([093fea0](https://github.com/agridata-ch/backend/commit/093fea0723f97d1fa83c7eba86ab40c77be94aa1)), closes [DIGIB2-308](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-308)

## [1.8.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.12...v1.8.0-rc.13) (2026-04-01)

### Features

* **agreement:** add lastModifiedDateTime to ConsentRequestFundamentalViewDto ([ea75052](https://github.com/agridata-ch/backend/commit/ea75052267038371e587abaefe2da88aedf9783e))

## [1.8.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.11...v1.8.0-rc.12) (2026-03-27)

### Features

* **deps:** update dependencies ([b360a04](https://github.com/agridata-ch/backend/commit/b360a0478986572e0d3bc83993ca432307efcbfc)), closes [DIGIB2-1289](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1289)

## [1.8.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.10...v1.8.0-rc.11) (2026-03-27)

### Features

* **products:** add identitas data products and test requests ([147b8d6](https://github.com/agridata-ch/backend/commit/147b8d654a1246bd82fbd065c442d004cc152080)), closes [DIGIB2-1295](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1295)

## [1.8.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.9...v1.8.0-rc.10) (2026-03-26)

### Features

* **data-transfer:** add change detection endpoint returning modified producers since a given date ([6d1de16](https://github.com/agridata-ch/backend/commit/6d1de16f400dbf441f15d54d8e9d92e0a937df51)), closes [DIGIB2-861](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-861)

## [1.8.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.8...v1.8.0-rc.9) (2026-03-25)

### Bug Fixes

* **agreement:** Change phoneNumber anonymization, retrieve signatureName through .getString() and improve tests. ([a8131fe](https://github.com/agridata-ch/backend/commit/a8131fe348b5e997e95f456602f9edfe4513d8d5)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)

## [1.8.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.7...v1.8.0-rc.8) (2026-03-24)

### Bug Fixes

* **agreement:** Concatenate first- and familyName for signature name. ([aca90d5](https://github.com/agridata-ch/backend/commit/aca90d53bc16ad17d9ae5cdb74b90df0fd5c332b)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)

## [1.8.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.6...v1.8.0-rc.7) (2026-03-24)

### Features

* **agreement:** Add userId-field to user-info endpoint. ([733d010](https://github.com/agridata-ch/backend/commit/733d01009c1575ab3ebc637788c17d051e1dea7b)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)

## [1.8.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.5...v1.8.0-rc.6) (2026-03-20)

### Features

* **authentication:** add producer_role for equid owners and security arch unit tests ([179807d](https://github.com/agridata-ch/backend/commit/179807da3b1913a7872e07972aeda115f1386521)), closes [DIGIB2-1267](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1267)

## [1.8.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.4...v1.8.0-rc.5) (2026-03-20)

### Features

* **agreement:** Allow consumer to sign contract. ([055a462](https://github.com/agridata-ch/backend/commit/055a462e10cf8f8919ec207fbfa4862fec0e91d7)), closes [DIGIB2-306](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-306)

## [1.8.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.3...v1.8.0-rc.4) (2026-03-18)

### Features

* **data-request:** add edit of redirect uri regex as admin ([150dfa7](https://github.com/agridata-ch/backend/commit/150dfa7c7fa54dd5a425a452f983995e3b8f1c07)), closes [DIGIB2-1252](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1252)

## [1.8.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.2...v1.8.0-rc.3) (2026-03-17)

### Features

* **agreement:** Add consumer-city and data consumer logo to contract-revision-response. ([a47ed1c](https://github.com/agridata-ch/backend/commit/a47ed1c6e0313046bc3a94b8eb018838619b064d)), closes [DIGIB2-1275](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1275)

## [1.8.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.8.0-rc.1...v1.8.0-rc.2) (2026-03-17)

### Bug Fixes

* **security:** update zlib to fix vulnerability ([d4f2b57](https://github.com/agridata-ch/backend/commit/d4f2b572d23c0752d4a0056825512deda41e9cd8)), closes [DIGIB2-1277](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1277)

## [1.8.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.7.0...v1.8.0-rc.1) (2026-03-17)

### Features

* **agreement:** Add contract revisions. ([777f473](https://github.com/agridata-ch/backend/commit/777f473df8cf5216e8f23aac7b620cf147a7757b)), closes [DIGIB2-1275](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1275)

## [1.7.0](https://github.com/agridata-ch/backend/compare/v1.6.0...v1.7.0) (2026-03-13)

### Features

* **agreement:** Allow the deletion of data requests. ([c9a2a7e](https://github.com/agridata-ch/backend/commit/c9a2a7e07e79c3bb5a1b7bb406f7a2707597c430)), closes [DIGIB2-1188](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1188)
* **agreement:** Allow updating data requests with preexisting deprecated data products. ([db3fbdb](https://github.com/agridata-ch/backend/commit/db3fbdb591dcdc5f7a695f7f006c1d8b8f4cc832)), closes [DIGIB2-1200](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1200)
* **agreement:** Invalidate consent-confirmations when farm changes ownership. ([0b64658](https://github.com/agridata-ch/backend/commit/0b646588121a02b02af17bef85f486f9d09b8ec4)), closes [DIGIB2-1205](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1205)
* **agreement:** restrict data request creation based on requests in draft status ([371fc59](https://github.com/agridata-ch/backend/commit/371fc597d2483b2e67de2fba36d044aa436c7291)), closes [DIGIB2-1187](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1187)
* **auditing:** Audit consent request terminations. ([a9ab505](https://github.com/agridata-ch/backend/commit/a9ab505c8a6e67c9979157c58ac9718f8f909d12)), closes [DIGIB2-1265](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1265)
* **consent-requests:** add endpoint for data provider and adjust consent logic in data transfer ([137484c](https://github.com/agridata-ch/backend/commit/137484cb63b1d395f35240b3f6d5135559dcc50b)), closes [DIGIB2-1137](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1137)
* **data-transfer:** implementation of BurBasedPostValidationFlow for tvd data product ([0d97dca](https://github.com/agridata-ch/backend/commit/0d97dca64d6f71dad4c61a61e7e530c05b4f0aef)), closes [DIGIB2-1178](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1178)
* **data-transfer:** implementation of UidBasedPostValidationFlow for first tvd data product ([6d3024d](https://github.com/agridata-ch/backend/commit/6d3024da9b2c07ec8c2e6500cbdea360ae5943e3))
* **data-transfer:** implementation of UnboundPostValidationFlow for tvd eartag data product ([8ac6c03](https://github.com/agridata-ch/backend/commit/8ac6c03e5c4244efb0f1df8dedb49eebd54de720)), closes [DIGIB2-1179](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1179)
* **openapi:** remove unneeded openapi example ([03c15f2](https://github.com/agridata-ch/backend/commit/03c15f2480d83239bfb12def206efe9470960b42)), closes [DIGIB2-1137](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1137)
* **product:** Add deprecated_since field to data_product table. ([c3f73c9](https://github.com/agridata-ch/backend/commit/c3f73c9bc9e982f71c071f51c7708ee94dd0ffa4)), closes [DIGIB2-1200](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1200)
* **testdata:** Support SQL file upload and restrict execution to non-prod profiles ([fb456a0](https://github.com/agridata-ch/backend/commit/fb456a03c9028e565179d7860c5db3a73a7dd36e)), closes [DIGIB2-1234](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1234)
* **user:** add consent request tour intro flag to user preferences. ([d391b31](https://github.com/agridata-ch/backend/commit/d391b3135e490651fd1e9cbe3267036b71c73e2c)), closes [DIGIB2-524](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-524)

### Bug Fixes

* **test-data:** remove no more needed test data and minor refactoring in data-transfer v2 ([13909fc](https://github.com/agridata-ch/backend/commit/13909fc2e739b0e8efd591e85bbf4e743486b9a1)), closes [DIGIB2-1246](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1246)

## [1.7.0-rc.13](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.12...v1.7.0-rc.13) (2026-03-13)

### Features

* **openapi:** remove unneeded openapi example ([03c15f2](https://github.com/agridata-ch/backend/commit/03c15f2480d83239bfb12def206efe9470960b42)), closes [DIGIB2-1137](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1137)

## [1.7.0-rc.12](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.11...v1.7.0-rc.12) (2026-03-11)

### Features

* **auditing:** Audit consent request terminations. ([a9ab505](https://github.com/agridata-ch/backend/commit/a9ab505c8a6e67c9979157c58ac9718f8f909d12)), closes [DIGIB2-1265](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1265)

## [1.7.0-rc.11](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.10...v1.7.0-rc.11) (2026-03-11)

### Features

* **consent-requests:** add endpoint for data provider and adjust consent logic in data transfer ([137484c](https://github.com/agridata-ch/backend/commit/137484cb63b1d395f35240b3f6d5135559dcc50b)), closes [DIGIB2-1137](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1137)

## [1.7.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.9...v1.7.0-rc.10) (2026-03-11)

### Features

* **agreement:** Allow updating data requests with preexisting deprecated data products. ([db3fbdb](https://github.com/agridata-ch/backend/commit/db3fbdb591dcdc5f7a695f7f006c1d8b8f4cc832)), closes [DIGIB2-1200](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1200)

## [1.7.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.8...v1.7.0-rc.9) (2026-03-10)

### Features

* **product:** Add deprecated_since field to data_product table. ([c3f73c9](https://github.com/agridata-ch/backend/commit/c3f73c9bc9e982f71c071f51c7708ee94dd0ffa4)), closes [DIGIB2-1200](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1200)

## [1.7.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.7...v1.7.0-rc.8) (2026-03-05)

### Features

* **agreement:** Allow the deletion of data requests. ([c9a2a7e](https://github.com/agridata-ch/backend/commit/c9a2a7e07e79c3bb5a1b7bb406f7a2707597c430)), closes [DIGIB2-1188](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1188)

## [1.7.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.6...v1.7.0-rc.7) (2026-03-05)

### Features

* **agreement:** restrict data request creation based on requests in draft status ([371fc59](https://github.com/agridata-ch/backend/commit/371fc597d2483b2e67de2fba36d044aa436c7291)), closes [DIGIB2-1187](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1187)

## [1.7.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.5...v1.7.0-rc.6) (2026-03-03)

### Features

* **user:** add consent request tour intro flag to user preferences. ([d391b31](https://github.com/agridata-ch/backend/commit/d391b3135e490651fd1e9cbe3267036b71c73e2c)), closes [DIGIB2-524](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-524)

## [1.7.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.4...v1.7.0-rc.5) (2026-03-02)

### Features

* **agreement:** Invalidate consent-confirmations when farm changes ownership. ([0b64658](https://github.com/agridata-ch/backend/commit/0b646588121a02b02af17bef85f486f9d09b8ec4)), closes [DIGIB2-1205](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1205)

## [1.7.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.3...v1.7.0-rc.4) (2026-02-27)

### Features

* **data-transfer:** implementation of UnboundPostValidationFlow for tvd eartag data product ([8ac6c03](https://github.com/agridata-ch/backend/commit/8ac6c03e5c4244efb0f1df8dedb49eebd54de720)), closes [DIGIB2-1179](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1179)

## [1.7.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.2...v1.7.0-rc.3) (2026-02-27)

### Features

* **data-transfer:** implementation of BurBasedPostValidationFlow for tvd data product ([0d97dca](https://github.com/agridata-ch/backend/commit/0d97dca64d6f71dad4c61a61e7e530c05b4f0aef)), closes [DIGIB2-1178](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1178)

## [1.7.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.7.0-rc.1...v1.7.0-rc.2) (2026-02-25)

### Features

* **data-transfer:** implementation of UidBasedPostValidationFlow for first tvd data product ([6d3024d](https://github.com/agridata-ch/backend/commit/6d3024da9b2c07ec8c2e6500cbdea360ae5943e3))

## [1.7.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.6.1-rc.1...v1.7.0-rc.1) (2026-02-24)

### Features

* **testdata:** Support SQL file upload and restrict execution to non-prod profiles ([fb456a0](https://github.com/agridata-ch/backend/commit/fb456a03c9028e565179d7860c5db3a73a7dd36e)), closes [DIGIB2-1234](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1234)

## [1.6.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.6.0...v1.6.1-rc.1) (2026-02-23)

### Bug Fixes

* **test-data:** remove no more needed test data and minor refactoring in data-transfer v2 ([13909fc](https://github.com/agridata-ch/backend/commit/13909fc2e739b0e8efd591e85bbf4e743486b9a1)), closes [DIGIB2-1246](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1246)

## [1.6.0](https://github.com/agridata-ch/backend/compare/v1.5.0...v1.6.0) (2026-02-19)

### Features

* **agreement:** Add data_producer_bur column to consent_request and add consent-request-aggregation endpoint. ([e96408e](https://github.com/agridata-ch/backend/commit/e96408ec9f75903ec2dd067b85d2fce70fe15dfd)), closes [DIGIB2-1206](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1206)
* **agreement:** Add datasource-field to data-request endpoint. ([4e72e2c](https://github.com/agridata-ch/backend/commit/4e72e2c0bd59fa53bc41aef1f2af98bd1b9c5a3a)), closes [DIGIB2-466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-466)
* **agreement:** Allow providers to access data requests addressed to them ([1cbd6b4](https://github.com/agridata-ch/backend/commit/1cbd6b4e579206e1edac78a649bf39426e008179)), closes [DIGIB2-466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-466)
* **audit:** Introduce audit-logging of submission, rejection, approval, activation and withdrawal of data requests. ([3dda6bb](https://github.com/agridata-ch/backend/commit/3dda6bbb5cc4085986396e4cb41182bc03c72a44)), closes [DIGIB2-337](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-337)
* **data-transfer:** implementation of first data transfer workflow ([d92b3ec](https://github.com/agridata-ch/backend/commit/d92b3ec14c66132c0cf83aeafb92780feb3a5f70))
* **deps:** update java to v25 and multiple dependencies ([0de3b77](https://github.com/agridata-ch/backend/commit/0de3b7772cbd096154f5217be50c6580db074d0f)), closes [DIGIB2-1233](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1233)
* **docs:** add publiccode.yml ([69b98c7](https://github.com/agridata-ch/backend/commit/69b98c7a24f603ba54941db157fa724ab40f4794))
* **env:** adds new agridata-testing environment ([20b2986](https://github.com/agridata-ch/backend/commit/20b2986b882b3dea272d492003df504b29d3b94f)), closes [DIGIB2-1213](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1213)
* **openapi:** add openapi subsets for different stakeholders ([a9982e5](https://github.com/agridata-ch/backend/commit/a9982e541781b6fb41657fd68379e257132b528b))
* **product:** Adjust DB-Model to include Data Provider and Data Source System. ([4949523](https://github.com/agridata-ch/backend/commit/4949523445ba13bc8ebcfa06091b3af11efc5e68)), closes [DIGIB2-979](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-979)

### Bug Fixes

* **deps:** update image to fix vulnerability ([7346ffa](https://github.com/agridata-ch/backend/commit/7346ffa884ed0bb82778dd67bce366f5eef94e21))
* **security:** Make sure, PreSecurityLogFilter does no longer log the body of image uploads. ([4ce7b2e](https://github.com/agridata-ch/backend/commit/4ce7b2e715dbdb69c9318ab3d4c5cc5fff0220a4)), closes [DIGIB2-1198](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1198)
* **test-users:** sync local test users with dev users ([bf318be](https://github.com/agridata-ch/backend/commit/bf318be52fbdaa73342ebd69b417cfffaf22864e))

## [1.6.0-rc.10](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.9...v1.6.0-rc.10) (2026-02-18)

### Bug Fixes

* **test-users:** sync local test users with dev users ([bf318be](https://github.com/agridata-ch/backend/commit/bf318be52fbdaa73342ebd69b417cfffaf22864e))

## [1.6.0-rc.9](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.8...v1.6.0-rc.9) (2026-02-18)

### Features

* **agreement:** Add datasource-field to data-request endpoint. ([4e72e2c](https://github.com/agridata-ch/backend/commit/4e72e2c0bd59fa53bc41aef1f2af98bd1b9c5a3a)), closes [DIGIB2-466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-466)

## [1.6.0-rc.8](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.7...v1.6.0-rc.8) (2026-02-17)

### Features

* **openapi:** add openapi subsets for different stakeholders ([a9982e5](https://github.com/agridata-ch/backend/commit/a9982e541781b6fb41657fd68379e257132b528b))

## [1.6.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.6...v1.6.0-rc.7) (2026-02-17)

### Features

* **agreement:** Allow providers to access data requests addressed to them ([1cbd6b4](https://github.com/agridata-ch/backend/commit/1cbd6b4e579206e1edac78a649bf39426e008179)), closes [DIGIB2-466](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-466)

## [1.6.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.5...v1.6.0-rc.6) (2026-02-12)

### Features

* **deps:** update java to v25 and multiple dependencies ([0de3b77](https://github.com/agridata-ch/backend/commit/0de3b7772cbd096154f5217be50c6580db074d0f)), closes [DIGIB2-1233](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1233)

## [1.6.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.4...v1.6.0-rc.5) (2026-02-09)

### Features

* **product:** Adjust DB-Model to include Data Provider and Data Source System. ([4949523](https://github.com/agridata-ch/backend/commit/4949523445ba13bc8ebcfa06091b3af11efc5e68)), closes [DIGIB2-979](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-979)

## [1.6.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.3...v1.6.0-rc.4) (2026-02-09)

### Features

* **agreement:** Add data_producer_bur column to consent_request and add consent-request-aggregation endpoint. ([e96408e](https://github.com/agridata-ch/backend/commit/e96408ec9f75903ec2dd067b85d2fce70fe15dfd)), closes [DIGIB2-1206](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1206)
* **data-transfer:** implementation of first data transfer workflow ([d92b3ec](https://github.com/agridata-ch/backend/commit/d92b3ec14c66132c0cf83aeafb92780feb3a5f70))

## [1.6.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.2...v1.6.0-rc.3) (2026-02-06)

### Features

* **env:** adds new agridata-testing environment ([20b2986](https://github.com/agridata-ch/backend/commit/20b2986b882b3dea272d492003df504b29d3b94f)), closes [DIGIB2-1213](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1213)

## [1.6.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.6.0-rc.1...v1.6.0-rc.2) (2026-02-02)

### Bug Fixes

* **security:** Make sure, PreSecurityLogFilter does no longer log the body of image uploads. ([4ce7b2e](https://github.com/agridata-ch/backend/commit/4ce7b2e715dbdb69c9318ab3d4c5cc5fff0220a4)), closes [DIGIB2-1198](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1198)

## [1.6.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.5.1-rc.1...v1.6.0-rc.1) (2026-02-02)

### Features

* **docs:** add publiccode.yml ([69b98c7](https://github.com/agridata-ch/backend/commit/69b98c7a24f603ba54941db157fa724ab40f4794))

## [1.5.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.5.0...v1.5.1-rc.1) (2026-02-02)

### Features

* **audit:** Introduce audit-logging of submission, rejection, approval, activation and withdrawal of data requests. ([3dda6bb](https://github.com/agridata-ch/backend/commit/3dda6bbb5cc4085986396e4cb41182bc03c72a44)), closes [DIGIB2-337](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-337)

### Bug Fixes

* **deps:** update image to fix vulnerability ([7346ffa](https://github.com/agridata-ch/backend/commit/7346ffa884ed0bb82778dd67bce366f5eef94e21))

## [1.5.0](https://github.com/agridata-ch/backend/compare/v1.4.2...v1.5.0) (2026-01-23)

### Features

* **admin:** Only return non-draft datarequests for Admin calling getDataRequest and getDataRequests endpoint. ([40b24a4](https://github.com/agridata-ch/backend/commit/40b24a42e29d464948368c2fef7535e2fb856d4c)), closes [DIGIB2-302](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-302)
* **api:** refactor api paths to align with REST principles ([d336d65](https://github.com/agridata-ch/backend/commit/d336d65ce7b49062ed6b84b0eb85bb8f7083c43b)), closes [DIGIB2-1094](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1094)
* **deps:** Require approval for renovate-bot PRs and update multiple dependencies: ([60e43ce](https://github.com/agridata-ch/backend/commit/60e43ce1af61ed776c81582cfa221e32fa1dda3c)), closes [DIGIB2-1164](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1164)
* **deps:** Updating multiple dependencies: ([7d3a0c4](https://github.com/agridata-ch/backend/commit/7d3a0c48d9d95766bbb7a176b1134c1c9ac81382)), closes [DIGIB2-1164](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1164)
* **equid-owners:** add equid owner uids in dropdown and ensure impersonation can handle this ([13659b8](https://github.com/agridata-ch/backend/commit/13659b820f01f7a67f3484f21bbed7be37b7a8a5)), closes [DIGIB2-1094](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1094)
* **test-users:** add new test users and remove json rewrite ([e601a7c](https://github.com/agridata-ch/backend/commit/e601a7c89f63932e8ce68039a186f9295a9c6eda)), closes [DIGIB2-1075](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1075)

### Bug Fixes

* **dataRequest:** Prevent submission of data requests with non-existent data products ([140ab24](https://github.com/agridata-ch/backend/commit/140ab2434220e14de77f658efca605713ba28614)), closes [DIGIB2-1052](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1052)
* **dataRequest:** Prevent submission of data requests with values that don't adhere to size constraints ([1cf3636](https://github.com/agridata-ch/backend/commit/1cf363607befe27618a6cb47bc5345b0ae02502c)), closes [DIGIB2-1051](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1051)
* **security:** Improve security for logo upload. ([13ac7fc](https://github.com/agridata-ch/backend/commit/13ac7fcb6b0bb717cb6a4aff6dd5947ab271884a)), closes [DIGIB2-556](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-556)

## [1.5.0-rc.7](https://github.com/agridata-ch/backend/compare/v1.5.0-rc.6...v1.5.0-rc.7) (2026-01-21)

### Features

* **api:** refactor api paths to align with REST principles ([d336d65](https://github.com/agridata-ch/backend/commit/d336d65ce7b49062ed6b84b0eb85bb8f7083c43b)), closes [DIGIB2-1094](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1094)

## [1.5.0-rc.6](https://github.com/agridata-ch/backend/compare/v1.5.0-rc.5...v1.5.0-rc.6) (2026-01-20)

### Features

* **equid-owners:** add equid owner uids in dropdown and ensure impersonation can handle this ([13659b8](https://github.com/agridata-ch/backend/commit/13659b820f01f7a67f3484f21bbed7be37b7a8a5)), closes [DIGIB2-1094](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1094)

## [1.5.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.5.0-rc.4...v1.5.0-rc.5) (2026-01-19)

### Bug Fixes

* **security:** Improve security for logo upload. ([13ac7fc](https://github.com/agridata-ch/backend/commit/13ac7fcb6b0bb717cb6a4aff6dd5947ab271884a)), closes [DIGIB2-556](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-556)

## [1.5.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.5.0-rc.3...v1.5.0-rc.4) (2026-01-08)

### Features

* **admin:** Only return non-draft datarequests for Admin calling getDataRequest and getDataRequests endpoint. ([40b24a4](https://github.com/agridata-ch/backend/commit/40b24a42e29d464948368c2fef7535e2fb856d4c)), closes [DIGIB2-302](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-302)

## [1.5.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.5.0-rc.2...v1.5.0-rc.3) (2025-12-18)

### Features

* **deps:** Require approval for renovate-bot PRs and update multiple dependencies: ([60e43ce](https://github.com/agridata-ch/backend/commit/60e43ce1af61ed776c81582cfa221e32fa1dda3c)), closes [DIGIB2-1164](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1164)

## [1.5.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.5.0-rc.1...v1.5.0-rc.2) (2025-12-18)

### Features

* **deps:** Updating multiple dependencies: ([7d3a0c4](https://github.com/agridata-ch/backend/commit/7d3a0c48d9d95766bbb7a176b1134c1c9ac81382)), closes [DIGIB2-1164](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1164)

## [1.5.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.4.3-rc.2...v1.5.0-rc.1) (2025-12-17)

### Features

* **test-users:** add new test users and remove json rewrite ([e601a7c](https://github.com/agridata-ch/backend/commit/e601a7c89f63932e8ce68039a186f9295a9c6eda)), closes [DIGIB2-1075](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1075)

## [1.4.3-rc.2](https://github.com/agridata-ch/backend/compare/v1.4.3-rc.1...v1.4.3-rc.2) (2025-12-16)

### Bug Fixes

* **dataRequest:** Prevent submission of data requests with non-existent data products ([140ab24](https://github.com/agridata-ch/backend/commit/140ab2434220e14de77f658efca605713ba28614)), closes [DIGIB2-1052](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1052)

## [1.4.3-rc.1](https://github.com/agridata-ch/backend/compare/v1.4.2...v1.4.3-rc.1) (2025-12-11)

### Bug Fixes

* **dataRequest:** Prevent submission of data requests with values that don't adhere to size constraints ([1cf3636](https://github.com/agridata-ch/backend/commit/1cf363607befe27618a6cb47bc5345b0ae02502c)), closes [DIGIB2-1051](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1051)

## [1.4.2](https://github.com/agridata-ch/backend/compare/v1.4.1...v1.4.2) (2025-12-10)

### Bug Fixes

* **image:** change image to alpine linux ([1c343ee](https://github.com/agridata-ch/backend/commit/1c343eed7d0217742b87f3bd8caf83551b540e1f)), closes [DIGIB2-1084](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1084)
* **users:** add all user data when creating a new user ([11d6715](https://github.com/agridata-ch/backend/commit/11d6715e92140305107f34006b4c2891787b23be)), closes [DIGIB2-1063](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1063)

## [1.4.2-rc.2](https://github.com/agridata-ch/backend/compare/v1.4.2-rc.1...v1.4.2-rc.2) (2025-12-10)

### Bug Fixes

* **image:** change image to alpine linux ([1c343ee](https://github.com/agridata-ch/backend/commit/1c343eed7d0217742b87f3bd8caf83551b540e1f)), closes [DIGIB2-1084](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1084)

## [1.4.2-rc.1](https://github.com/agridata-ch/backend/compare/v1.4.1...v1.4.2-rc.1) (2025-12-08)

### Bug Fixes

* **users:** add all user data when creating a new user ([11d6715](https://github.com/agridata-ch/backend/commit/11d6715e92140305107f34006b4c2891787b23be)), closes [DIGIB2-1063](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1063)

## [1.4.1](https://github.com/agridata-ch/backend/compare/v1.4.0...v1.4.1) (2025-12-01)

### Bug Fixes

* **agis:** add refresh-token-time-skew for agis api ([8e3c7e6](https://github.com/agridata-ch/backend/commit/8e3c7e674df9e24a814d56a81149e1b428228d3e)), closes [DIGIB2-1071](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1071)

## [1.4.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.4.0...v1.4.1-rc.1) (2025-12-01)

### Bug Fixes

* **agis:** add refresh-token-time-skew for agis api ([8e3c7e6](https://github.com/agridata-ch/backend/commit/8e3c7e674df9e24a814d56a81149e1b428228d3e)), closes [DIGIB2-1071](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1071)

## [1.4.0](https://github.com/agridata-ch/backend/compare/v1.3.0...v1.4.0) (2025-11-27)

### Features

* **user-preferences:** adds user preferences ([4845e53](https://github.com/agridata-ch/backend/commit/4845e5348e499a8845d9e1d0e5f75003f4893574)), closes [DIGIB2-586](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-586)

### Bug Fixes

* **test-controller:** prevents content type errors in frontend on reset. ([0432fee](https://github.com/agridata-ch/backend/commit/0432feeb6908ae133f477b0d8d0086ff1f4ef724))
* **test-data:** fix test data reset ([9058629](https://github.com/agridata-ch/backend/commit/9058629af897b6ff62e32f4547a38b0b80a27d87)), closes [DIGIB2-1069](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1069)

## [1.4.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.4.0-rc.2...v1.4.0-rc.3) (2025-11-27)

### Bug Fixes

* **test-data:** fix test data reset ([9058629](https://github.com/agridata-ch/backend/commit/9058629af897b6ff62e32f4547a38b0b80a27d87)), closes [DIGIB2-1069](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1069)

## [1.4.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.4.0-rc.1...v1.4.0-rc.2) (2025-11-26)

### Bug Fixes

* **test-controller:** prevents content type errors in frontend on reset. ([0432fee](https://github.com/agridata-ch/backend/commit/0432feeb6908ae133f477b0d8d0086ff1f4ef724))

## [1.4.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.3.0...v1.4.0-rc.1) (2025-11-24)

### Features

* **user-preferences:** adds user preferences ([4845e53](https://github.com/agridata-ch/backend/commit/4845e5348e499a8845d9e1d0e5f75003f4893574)), closes [DIGIB2-586](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-586)

## [1.3.0](https://github.com/agridata-ch/backend/compare/v1.2.1...v1.3.0) (2025-11-19)

### Features

* **consent-request:** adds endpoint to get single consent request ([441741f](https://github.com/agridata-ch/backend/commit/441741f82f38bc56abb4ffec8c211f20aee1a58b)), closes [DIGIB2-1020](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1020)
* **deps:** update actions/setup-node action to v6 ([f6a91f8](https://github.com/agridata-ch/backend/commit/f6a91f8f54bb6804d38532b81c5870fd9230edc9))
* **deps:** update amazoncorretto docker tag to v25 ([21946ec](https://github.com/agridata-ch/backend/commit/21946ec55cfcf429dd40c443f88b3349559fd248))
* **deps:** update dependency node to v24 ([0357c8b](https://github.com/agridata-ch/backend/commit/0357c8bbbdee08822313b210a474f4c7ece9f932))
* **deps:** update renovatebot/github-action action to v44 ([5fdbcdd](https://github.com/agridata-ch/backend/commit/5fdbcdd104b9b7c41e6c0de84c9b55c29d34c889))
* **openapi-gernation:** improves api generation at build time ([235f8c5](https://github.com/agridata-ch/backend/commit/235f8c52790747cc8c5a07fe5953006893609620)), closes [DIGIB2-995](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-995)

## [1.3.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.2.1...v1.3.0-rc.1) (2025-11-17)

### Features

* **consent-request:** adds endpoint to get single consent request ([441741f](https://github.com/agridata-ch/backend/commit/441741f82f38bc56abb4ffec8c211f20aee1a58b)), closes [DIGIB2-1020](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1020)
* **deps:** update actions/setup-node action to v6 ([f6a91f8](https://github.com/agridata-ch/backend/commit/f6a91f8f54bb6804d38532b81c5870fd9230edc9))
* **deps:** update amazoncorretto docker tag to v25 ([21946ec](https://github.com/agridata-ch/backend/commit/21946ec55cfcf429dd40c443f88b3349559fd248))
* **deps:** update dependency node to v24 ([0357c8b](https://github.com/agridata-ch/backend/commit/0357c8bbbdee08822313b210a474f4c7ece9f932))
* **deps:** update renovatebot/github-action action to v44 ([5fdbcdd](https://github.com/agridata-ch/backend/commit/5fdbcdd104b9b7c41e6c0de84c9b55c29d34c889))
* **openapi-gernation:** improves api generation at build time ([235f8c5](https://github.com/agridata-ch/backend/commit/235f8c52790747cc8c5a07fe5953006893609620)), closes [DIGIB2-995](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-995)

## [1.2.1](https://github.com/agridata-ch/backend/compare/v1.2.0...v1.2.1) (2025-11-05)

### Bug Fixes

* **product:** change request template of data product ([6f6fdc3](https://github.com/agridata-ch/backend/commit/6f6fdc3db6035e5c11fa4591898362a3f1abce7d)), closes [DIGIB2-1015](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1015)

## [1.2.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.2.0...v1.2.1-rc.1) (2025-11-05)

### Bug Fixes

* **product:** change request template of data product ([6f6fdc3](https://github.com/agridata-ch/backend/commit/6f6fdc3db6035e5c11fa4591898362a3f1abce7d)), closes [DIGIB2-1015](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1015)

## [1.2.0](https://github.com/agridata-ch/backend/compare/v1.1.0...v1.2.0) (2025-10-31)

### Features

* **products:** improve names and description of data products ([7a4a27b](https://github.com/agridata-ch/backend/commit/7a4a27b9cebeca38d01b6fe1d3e374ff0956b821)), closes [DIGIB2-1004](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1004)

### Bug Fixes

* **logo:** disable logo upload functionality temporarily ([3fdcb30](https://github.com/agridata-ch/backend/commit/3fdcb3058be3d35adca1057e3a3e48e3319f066a))

## [1.2.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.2.0-rc.1...v1.2.0-rc.2) (2025-10-31)

### Bug Fixes

* **logo:** disable logo upload functionality temporarily ([3fdcb30](https://github.com/agridata-ch/backend/commit/3fdcb3058be3d35adca1057e3a3e48e3319f066a))

## [1.2.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.1.0...v1.2.0-rc.1) (2025-10-31)

### Features

* **products:** improve names and description of data products ([7a4a27b](https://github.com/agridata-ch/backend/commit/7a4a27b9cebeca38d01b6fe1d3e374ff0956b821)), closes [DIGIB2-1004](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-1004)

## [1.1.0](https://github.com/agridata-ch/backend/compare/v1.0.1...v1.1.0) (2025-10-29)

### Features

* **agis-logs:** add virtual threads, add json logging, improving agis logs ([785ba90](https://github.com/agridata-ch/backend/commit/785ba907d7f3100c2135ecc213ea4c67480f2336)), closes [DIGIB2-914](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-914)
* **consent-request:** rewrites consent request create endpoint to better conform to Rest standards and allow to create consent requests per uid ([39c1c3e](https://github.com/agridata-ch/backend/commit/39c1c3eb94daae506c65fef7ccd7c27589f20b0c)), closes [DIGIB2-887](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-887)
* **indexes:** add database indexes ([8c4b371](https://github.com/agridata-ch/backend/commit/8c4b371936a0ba1c16ed8d5b26c9b5c42b23df76)), closes [DIGIB2-968](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-968)
* **maintenance:** add maintenance mode to ExceptionEnum ([c805375](https://github.com/agridata-ch/backend/commit/c80537545b041c27dc21c4419ccd05948da30d73)), closes [DIGIB2-261](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-261)

### Bug Fixes

* **duration:** fixes case in rest client duration log / migrates to micrometer (as recommended by Quarkus) ([cf82f54](https://github.com/agridata-ch/backend/commit/cf82f54a25c27d68372efff80fe10661a672c78b)), closes [DIGIB2-958](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-958)
* **flakey-test:** increases test timeout ([f42e046](https://github.com/agridata-ch/backend/commit/f42e046d353d5b21624f749120f777f5e821da4b)), closes [DIGIB2-975](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-975)
* **semantic-release:** triggers semenatic release after cleaning invalid tags ([082b1f1](https://github.com/agridata-ch/backend/commit/082b1f19664f06e40adaf7787da8dd47948c14f2)), closes [DIGIB2-914](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-914)

## [1.1.0-rc.5](https://github.com/agridata-ch/backend/compare/v1.1.0-rc.4...v1.1.0-rc.5) (2025-10-29)

### Bug Fixes

* **flakey-test:** increases test timeout ([f42e046](https://github.com/agridata-ch/backend/commit/f42e046d353d5b21624f749120f777f5e821da4b)), closes [DIGIB2-975](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-975)

## [1.1.0-rc.4](https://github.com/agridata-ch/backend/compare/v1.1.0-rc.3...v1.1.0-rc.4) (2025-10-27)

### Features

* **maintenance:** add maintenance mode to ExceptionEnum ([c805375](https://github.com/agridata-ch/backend/commit/c80537545b041c27dc21c4419ccd05948da30d73)), closes [DIGIB2-261](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-261)

## [1.1.0-rc.3](https://github.com/agridata-ch/backend/compare/v1.1.0-rc.2...v1.1.0-rc.3) (2025-10-23)

### Features

* **consent-request:** rewrites consent request create endpoint to better conform to Rest standards and allow to create consent requests per uid ([39c1c3e](https://github.com/agridata-ch/backend/commit/39c1c3eb94daae506c65fef7ccd7c27589f20b0c)), closes [DIGIB2-887](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-887)

## [1.1.0-rc.2](https://github.com/agridata-ch/backend/compare/v1.1.0-rc.1...v1.1.0-rc.2) (2025-10-23)

### Features

* **indexes:** add database indexes ([8c4b371](https://github.com/agridata-ch/backend/commit/8c4b371936a0ba1c16ed8d5b26c9b5c42b23df76)), closes [DIGIB2-968](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-968)

### Bug Fixes

* **duration:** fixes case in rest client duration log / migrates to micrometer (as recommended by Quarkus) ([cf82f54](https://github.com/agridata-ch/backend/commit/cf82f54a25c27d68372efff80fe10661a672c78b)), closes [DIGIB2-958](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-958)

## [1.1.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.0.1...v1.1.0-rc.1) (2025-10-15)

### Features

* **agis-logs:** add virtual threads, add json logging, improving agis logs ([785ba90](https://github.com/agridata-ch/backend/commit/785ba907d7f3100c2135ecc213ea4c67480f2336)), closes [DIGIB2-914](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-914)

### Bug Fixes

* **semantic-release:** triggers semenatic release after cleaning invalid tags ([082b1f1](https://github.com/agridata-ch/backend/commit/082b1f19664f06e40adaf7787da8dd47948c14f2)), closes [DIGIB2-914](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-914)

## [1.1.0-rc.1](https://github.com/agridata-ch/backend/compare/v1.0.1...v1.1.0-rc.1) (2025-10-15)

### Features

* **agis-logs:** add virtual threads, add json logging, improving agis logs ([785ba90](https://github.com/agridata-ch/backend/commit/785ba907d7f3100c2135ecc213ea4c67480f2336)), closes [DIGIB2-914](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-914)

## [1.0.1](https://github.com/agridata-ch/backend/compare/v1.0.0...v1.0.1) (2025-10-15)

### Bug Fixes

* **changelog:** import changelog ([d871576](https://github.com/agridata-ch/backend/commit/d871576e70f086d1b16d35a89d6569cbcb2cc86c))

## [1.0.1-rc.1](https://github.com/agridata-ch/backend/compare/v1.0.0...v1.0.1-rc.1) (2025-10-15)

### Bug Fixes

* **changelog:** import changelog ([d871576](https://github.com/agridata-ch/backend/commit/d871576e70f086d1b16d35a89d6569cbcb2cc86c))

## 1.0.0 (2025-10-15)

### Features

* **agis:** add certificate, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)
* **agis:** add role for endpoints, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)
* **agis:** adds agis api, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)
* **agis:** change path for certificates, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)
* **agis:** update agis api from 2025-00 to 2025-01
* **api:** add data masking configuration for AGIS api, closes [DIGIB2-485](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-485)
* **api:** fix media type, closes [DIGIB2-338](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-338)
* **api:** update consent request, closes [DIGIB2-435](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-435)
* **audit:** add audit log functionality
* **authentication:** add quarkus dev console as valid redirect uri, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)
* **authentication:** add token validation and protect endpoints, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)
* **authentication:** add validation of audience claim, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)
* **authentication:** enable PKCE flow locally, closes [DIGIB2-462](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-462)
* **authentication:** match local access token with agate token, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)
* **authentication:** replace local dummy agate login ids with real ones for test data reliability, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)
* **authentication:** set local keycloak port, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)
* **cicd:** add manual deployment pipeline, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)
* **cicd:** add manual deployment pipeline, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)
* **cicd:** add manuel deployment pipeline, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)
* **cicd:** add renovate bot, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)
* **cicd:** change configuration of renovate bot, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)
* **config:** remove profiles from application.yml to improve readability
* **configuration:** make swagger available on dev, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)
* **consent-status:** add endpoint for data request consent statuses
* **consent:** add query param validation
* **consent:** enable revert to opened state for consent requests, closes [DIGIB2-447](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-447)
* **cors:** configure cors, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)
* **data-products:** adds data products and data request CRUD, closes [DIGIB2-514](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-514)
* **data-request:** add logo upload and contact information, closes [DIGIB2-403](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-403)
* **data-request:** add submissionDate and humanFriendlyId to data request, closes [DIGIB2-307](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-307)
* **data-request:** add title to data request, closes [DIGIB2-423](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-423)
* **data-request:** adds target group / changes submit to status endpoint, closes [DIGIB2-309](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-309)
* **data-request:** adds uid data to data request, closes [DIGIB2-487](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-487)
* **data-transfer:** add tests, closes [DIGIB2-320](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-320)
* **data-transfer:** adds agis data transfer module, closes [DIGIB2-320](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-320)
* **data-transfer:** adds consent request check, closes [DIGIB2-320](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-320)
* **datarequest-products:** simplify products in dataRequest, closes [DIGIB2-310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-310)
* **deps:** update dependencies
* **DIGIB2-411:** add checkstyle, owasp scan and trivy scan, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)
* **DIGIB2-411:** first version of data- and consent-requests, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)
* **DIGIB2-639:** enhanced test data, so all cases can be tested & changed tests respectively, closes [DIGIB2-639](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-639)
* **docu:** add code documentation, closes [DIGIB2-710](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-710)
* **error-handling:** requestId not null, closes [DIGIB2-835](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-835)
* **initialize:** adds info endpoint, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)
* **initialize:** adds security configuration, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)
* **license:** update THIRD_PARTY_LICENSES.md
* **log:** add debug logging to json field rewrite
* **log:** add user id to log context
* **migration:** add migratedFromMafDate, closes [DIGIB2-764](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-764)
* **model:** replace table data_consumer with table participant, closes [DIGIB2-423](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-423)
* **open-source:** move license-check to weekly job, closes [DIGIB2-866](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-866)
* **open-source:** prepare for open-source, closes [DIGIB2-866](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-866)
* **open-source:** update THIRD_PARTY_LICENSES.md to use github dependency graph, closes [DIGIB2-866](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-866)
* **pipeline:** trigger release and deployment, closes [DIGIB2-473](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-473)
* **pipeline:** update main pipeline, closes [DIGIB2-898](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-898)
* **products:** add data products for mvp, closes [DIGIB2-694](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-694)
* **refactoring:** split DataRequestService into three separate services
* **renovate:** add dependency dashboard
* **renovate:** exclude patch versions from renovate bot
* **renovate:** update dependencies
* **setup:** project structure
* **support-page:** adds impersonation, closes [DIGIB2-630](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-630)
* **support-user-table:** adds explicit pageDto to openapi config, closes [DIGIB2-696](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-696)
* **support-user-table:** adds getProducer endpoint, closes [DIGIB2-696](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-696)
* **test-data:** add data-requests, closes [DIGIB2-729](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-729)
* **test-data:** add test data
* **testdata:** add endpoint for resetting test data
* **testdata:** add endpoint for resetting testdata on local, develop, integration
* **testing:** use keycloak devservices, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)
* **test:** move sonar configuration to sonar-project.properties, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)
* **translation-dto:** refactors translated fields into generic dto, closes [DIGIB2-467](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-467)
* **uid-register:** adds uid register api, closes [DIGIB2-544](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-544)
* **uid:** add manual deployment pipeline, closes [DIGIB2-715](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-715)
* **uid:** add uid to user-info, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)
* **uid:** determine authorized uids for data producer, closes [DIGIB2-485](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-485)
* **uid:** make uid of uid register a string, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)
* **uid:** reactivate uid interface
* **user-info:** add user-info endpoint, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)
* **wiremock:** adds wiremock test, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)

### Bug Fixes

* **auth:** disable authentication for api /q/*
* **comments:** improvements for maintainability
* **consumer:** add delta endpoint for consumers, closes [DIGIB2-855](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-855)
* **create-consent-request:** adds api / crud to create a consent request, closes [DIGIB2-338](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-338)
* **datarequest-targetgroup:** adds target group to get dto, closes [DIGIB2-310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-310)
* **deps:** update dependencies
* **javadoc:** adds javadoc as requested by BLW management
* **json-field-rewrite:** rename data masking to json field rename to cover inbound and outbound
* **logo:** add image/jpg as supported file type for the logo
* **redirect:** add redirect_uri regex to data_request
* **refactor:** rename table participant to users
* **swagger-pkce:** tries to fix swagger oauth with agate
* **swagger-pkce:** tries to fix swagger oauth with agate
* **swagger:** attempts to fix swagger / version on develop
* **swagger:** fixes version endpoint
* **test-data:** add db migration script locations to prevent error
* **uid:** disable uid register service because it is not available
* **uid:** fix uid / bur logic, closes [DIGIB2-715](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-715)
* **user-info:** fix user-info endpoint if missing attributes, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)
* **validation:** adjust input validation rules, closes [DIGIB2-343](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-343)

## 1.0.0-rc.99 (2025-10-13)

### Features

* **error-handling:** requestId not null, closes [DIGIB2-835](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-835)
* **pipeline:** fix pipeline

## 1.0.0-rc.98 (2025-10-13)

### Features

* **error-handling:** requestId not null, closes [DIGIB2-835](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-835)

## 1.0.0-rc.97 (2025-10-13)

### Features

* **pipeline:** fix pipeline

## 1.0.0-rc.96 (2025-10-13)

### Features

* **pipeline:** update main pipeline, closes [DIGIB2-898](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-898)

## 1.0.0-rc.95 (2025-10-09)

### Features

* **uid:** reactivate uid interface

## 1.0.0-rc.94 (2025-10-09)

### Features

* **open-source:** update THIRD_PARTY_LICENSES.md to use github dependency graph, closes [DIGIB2-866](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-866)

## 1.0.0-rc.93 (2025-10-06)

### Features

* **license:** update THIRD_PARTY_LICENSES.md

## 1.0.0-rc.92 (2025-10-02)

### Features

* **support-page:** adds impersonation, closes [DIGIB2-630](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-630)

## 1.0.0-rc.91 (2025-10-02)

### Features

* **open-source:** move license-check to weekly job, closes [DIGIB2-866](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-866)

## 1.0.0-rc.90 (2025-10-01)

### Features

* **open-source:** prepare for open-source, closes [DIGIB2-866](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-866)

## 1.0.0-rc.89 (2025-09-30)

### Features

* **migration:** add migratedFromMafDate, closes [DIGIB2-764](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-764)

## 1.0.0-rc.88 (2025-09-30)

### Features

* **support-user-table:** adds explicit pageDto to openapi config, closes [DIGIB2-696](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-696)

## 1.0.0-rc.87 (2025-09-26)

### Bug Fixes

* **redirect:** add redirect_uri regex to data_request

## 1.0.0-rc.86 (2025-09-22)

### Bug Fixes

* **test-data:** add db migration script locations to prevent error

## 1.0.0-rc.85 (2025-09-16)

### Features

* **support-user-table:** adds getProducer endpoint, closes [DIGIB2-696](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-696)

## 1.0.0-rc.84 (2025-09-12)

### Bug Fixes

* **consumer:** add delta endpoint for consumers, closes [DIGIB2-855](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-855)

## 1.0.0-rc.83 (2025-09-08)

### Bug Fixes

* **comments:** improvements for maintainability

## 1.0.0-rc.82 (2025-09-01)

### Features

* **test-data:** add data-requests, closes [DIGIB2-729](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-729)

## 1.0.0-rc.81 (2025-09-01)

### Bug Fixes

* **deps:** update dependencies

## 1.0.0-rc.80 (2025-08-29)

### Features

* **uid:** make uid of uid register a string, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)

## 1.0.0-rc.79 (2025-08-29)

### Features

* **uid:** add uid to user-info, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)

## 1.0.0-rc.78 (2025-08-29)

### Features

* **products:** add data products for mvp, closes [DIGIB2-694](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-694)

## 1.0.0-rc.77 (2025-08-28)

### Bug Fixes

* **auth:** disable authentication for api /q/*

## 1.0.0-rc.76 (2025-08-27)

### Bug Fixes

* **user-info:** fix user-info endpoint if missing attributes, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)

## 1.0.0-rc.75 (2025-08-27)

### Features

* **user-info:** add user-info endpoint, closes [DIGIB2-756](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-756)

## 1.0.0-rc.74 (2025-08-26)

### Features

* **api:** fix media type, closes [DIGIB2-338](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-338)

## 1.0.0-rc.73 (2025-08-25)

### Features

* **renovate:** update dependencies

## 1.0.0-rc.72 (2025-08-25)

### Features

* **renovate:** add dependency dashboard

## 1.0.0-rc.71 (2025-08-25)

### Features

* **renovate:** exclude patch versions from renovate bot

## 1.0.0-rc.70 (2025-08-25)

### Features

* **docu:** add code documentation, closes [DIGIB2-710](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-710)

## 1.0.0-rc.69 (2025-08-21)

### Bug Fixes

* **create-consent-request:** adds api / crud to create a consent request, closes [DIGIB2-338](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-338)

## 1.0.0-rc.68 (2025-08-18)

### Features

* **DIGIB2-639:** enhanced test data, so all cases can be tested & changed tests respectively, closes [DIGIB2-639](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-639)

## 1.0.0-rc.67 (2025-08-18)

### Features

* **cicd:** change configuration of renovate bot, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)

## 1.0.0-rc.66 (2025-08-15)

### Features

* **cicd:** add renovate bot, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)

## 1.0.0-rc.65 (2025-08-15)

### Features

* **deps:** update dependencies

## 1.0.0-rc.64 (2025-08-15)

### Features

* **uid:** add manual deployment pipeline, closes [DIGIB2-715](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-715)

## 1.0.0-rc.63 (2025-08-15)

### Features

* **cicd:** add manual deployment pipeline, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)

## 1.0.0-rc.62 (2025-08-15)

### Features

* **cicd:** add manual deployment pipeline, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)

## 1.0.0-rc.61 (2025-08-15)

### Features

* **cicd:** add manuel deployment pipeline, closes [DIGIB2-709](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-709)

## 1.0.0-rc.60 (2025-08-15)

### Bug Fixes

* **uid:** disable uid register service because it is not available
* **uid:** fix uid / bur logic, closes [DIGIB2-715](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-715)

## 1.0.0-rc.59 (2025-08-13)

### Features

* **data-transfer:** add tests, closes [DIGIB2-320](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-320)

## 1.0.0-rc.58 (2025-08-13)

### Bug Fixes

* **datarequest-targetgroup:** adds target group to get dto, closes [DIGIB2-310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-310)

## 1.0.0-rc.57 (2025-08-12)

### Features

* **datarequest-products:** simplify products in dataRequest, closes [DIGIB2-310](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-310)

## 1.0.0-rc.56 (2025-08-12)

### Features

* **data-transfer:** adds consent request check, closes [DIGIB2-320](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-320)

## 1.0.0-rc.55 (2025-08-11)

### Features

* **refactoring:** split DataRequestService into three separate services

## 1.0.0-rc.54 (2025-08-08)

### Features

* **data-request:** add submissionDate and humanFriendlyId to data request, closes [DIGIB2-307](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-307)

## 1.0.0-rc.53 (2025-08-07)

### Features

* **data-request:** adds target group / changes submit to status endpoint, closes [DIGIB2-309](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-309)

## 1.0.0-rc.52 (2025-08-04)

### Features

* **consent:** add query param validation
* **data-transfer:** adds agis data transfer module, closes [DIGIB2-320](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-320)

## 1.0.0-rc.51 (2025-07-28)

### Features

* **agis:** update agis api from 2025-00 to 2025-01

## 1.0.0-rc.50 (2025-07-28)

### Features

* **log:** add debug logging to json field rewrite

## 1.0.0-rc.49 (2025-07-28)

### Bug Fixes

* **json-field-rewrite:** rename data masking to json field rename to cover inbound and outbound

## 1.0.0-rc.48 (2025-07-25)

### Features

* **test-data:** add test data

## 1.0.0-rc.47 (2025-07-25)

### Features

* **consent-status:** add endpoint for data request consent statuses

## 1.0.0-rc.46 (2025-07-21)

### Features

* **log:** add user id to log context

## 1.0.0-rc.45 (2025-07-21)

### Features

* **config:** remove profiles from application.yml to improve readability

## 1.0.0-rc.44 (2025-07-21)

### Features

* **api:** add data masking configuration for AGIS api, closes [DIGIB2-485](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-485)

## 1.0.0-rc.43 (2025-07-21)

### Features

* **uid:** determine authorized uids for data producer, closes [DIGIB2-485](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-485)

## 1.0.0-rc.42 (2025-07-18)

### Bug Fixes

* **logo:** add image/jpg as supported file type for the logo

## 1.0.0-rc.41 (2025-07-15)

### Bug Fixes

* **refactor:** rename table participant to users

## 1.0.0-rc.40 (2025-07-14)

### Bug Fixes

* **validation:** adjust input validation rules, closes [DIGIB2-343](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-343)

## 1.0.0-rc.39 (2025-07-09)

### Features

* **data-request:** add logo upload and contact information, closes [DIGIB2-403](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-403)

## 1.0.0-rc.38 (2025-07-04)

### Bug Fixes

* **swagger-pkce:** tries to fix swagger oauth with agate

## 1.0.0-rc.37 (2025-07-04)

### Features

* **data-request:** adds uid data to data request, closes [DIGIB2-487](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-487)

## 1.0.0-rc.36 (2025-07-02)

### Bug Fixes

* **swagger-pkce:** tries to fix swagger oauth with agate

## 1.0.0-rc.35 (2025-07-01)

### Features

* **uid-register:** adds uid register api, closes [DIGIB2-544](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-544)

## 1.0.0-rc.34 (2025-07-01)

### Features

* **data-products:** adds data products and data request CRUD, closes [DIGIB2-514](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-514)

## 1.0.0-rc.33 (2025-06-18)

### Bug Fixes

* **javadoc:** adds javadoc as requested by BLW management

## 1.0.0-rc.32 (2025-06-17)

### Features

* **translation-dto:** refactors translated fields into generic dto, closes [DIGIB2-467](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-467)

## 1.0.0-rc.31 (2025-06-16)

### Features

* **wiremock:** adds wiremock test, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)

## 1.0.0-rc.30 (2025-06-13)

### Features

* **agis:** add role for endpoints, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)

## 1.0.0-rc.29 (2025-06-12)

### Bug Fixes

* **swagger:** fixes version endpoint

## 1.0.0-rc.28 (2025-06-11)

### Bug Fixes

* **swagger:** attempts to fix swagger / version on develop

## 1.0.0-rc.27 (2025-06-11)

### Features

* **agis:** adds agis api, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)

## 1.0.0-rc.26 (2025-06-11)

### Features

* **agis:** change path for certificates, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)

## 1.0.0-rc.25 (2025-06-11)

### Features

* **agis:** add certificate, closes [DIGIB2-405](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-405)

## 1.0.0-rc.24 (2025-06-10)

### Features

* **authentication:** add quarkus dev console as valid redirect uri, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)

## 1.0.0-rc.23 (2025-06-06)

### Features

* **authentication:** add validation of audience claim, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)

## 1.0.0-rc.22 (2025-06-05)

### Features

* **cors:** configure cors, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)

## 1.0.0-rc.21 (2025-06-05)

### Features

* **authentication:** replace local dummy agate login ids with real ones for test data reliability, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)

## 1.0.0-rc.20 (2025-06-05)

### Features

* **authentication:** add token validation and protect endpoints, closes [DIGIB2-464](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-464)

## 1.0.0-rc.19 (2025-06-02)

### Features

* **testdata:** add endpoint for resetting testdata on local, develop, integration

## 1.0.0-rc.18 (2025-06-02)

### Features

* **data-request:** add title to data request, closes [DIGIB2-423](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-423)

## 1.0.0-rc.17 (2025-06-02)

### Features

* **pipeline:** trigger release and deployment, closes [DIGIB2-473](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-473)

## 1.0.0-rc.16 (2025-05-30)

### Features

* **audit:** add audit log functionality

## 1.0.0-rc.15 (2025-05-28)

### Features

* **testdata:** add endpoint for resetting test data

## 1.0.0-rc.14 (2025-05-28)

### Features

* **consent:** enable revert to opened state for consent requests, closes [DIGIB2-447](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-447)

## 1.0.0-rc.13 (2025-05-27)

### Features

* **authentication:** enable PKCE flow locally, closes [DIGIB2-462](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-462)

## 1.0.0-rc.12 (2025-05-26)

### Features

* **authentication:** match local access token with agate token, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)

## 1.0.0-rc.11 (2025-05-26)

### Features

* **authentication:** set local keycloak port, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)

## 1.0.0-rc.10 (2025-05-26)

### Features

* **api:** update consent request, closes [DIGIB2-435](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-435)

## 1.0.0-rc.9 (2025-05-26)

### Features

* **testing:** use keycloak devservices, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)

## 1.0.0-rc.8 (2025-05-23)

### Features

* **configuration:** make swagger available on dev, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)

## 1.0.0-rc.7 (2025-05-23)

### Features

* **initialize:** adds security configuration, closes [DIGIB2-371](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-371)

## 1.0.0-rc.6 (2025-05-22)

### Features

* **model:** replace table data_consumer with table participant, closes [DIGIB2-423](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-423)

## 1.0.0-rc.5 (2025-05-21)

### Features

* **initialize:** adds info endpoint, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)

## 1.0.0-rc.4 (2025-05-20)

### Features

* **test:** move sonar configuration to sonar-project.properties, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)

## 1.0.0-rc.3 (2025-05-20)

### Features

* **setup:** project structure

## 1.0.0-rc.2 (2025-05-15)

### Features

* **setup:** add checkstyle, owasp scan and trivy scan, closes [DIGIB2-411](https://blw-ofag-ufag.atlassian.net/browse/DIGIB2-411)

## 1.0.0-rc.1 (2025-05-13)

### Features

* **setup:** first version of data- and consent-requests
* **setup:** initial clean commit

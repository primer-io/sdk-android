# Changelog

All notable changes to `primer-sdk-android` are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## 2.55.1 (2026-12-15)

### Fix

- **webview**: open `intent://` links only as implicit, browsable intents
- **payments-core**: report a failure when a resumed payment cannot continue

## 2.55.0 (2026-12-07)

### Feat

- **klarna**: upgrade bundled Klarna SDK to 2.16.0

### Fix

- **drop-in**: use Android placeholders in the Chinese strings
- **drop-in**: use the iOS Polish texts

## 2.54.0 (2026-10-30)

### Feat

- **bdc**: client requirement probes and declared UI components
- **bdc**: handle client requirements

### Fix

- stop SDK activities from reading Serializable intent extras (ORC-9028)
- **bdc**: probe results and capabilities go to the processor through toJSONObject
- **bdc**: load the state processor and CEL glue from their gzip copies
- **di**: scope registry to container
- **drop-in**: keep leading zeros in saved card last four digits (ORC-8701)

### Refactor

- **bdc**: every probe declares its version

## 2.53.1 (2026-09-28)

### Fix

- cleanup composers on cleanup

## 2.53.0 (2026-08-25)

### Feat

- **bdc**: implement http.request executor

## 2.52.1-alpha.1 (2026-08-11)

### Fix

- **payments-core**: add payment status to the domain model (#1290)

## 2.52.0 (2026-06-25)

### Feat

- **google-pay**: add allowCreditCards and allowPrepaidCards options (#1277)

### Fix

- **bdc**: remove webview title (#1276)

## 2.51.0 (2026-06-03)

### Feat

- **klarna**: upgrade bundled Klarna SDK to 2.11.x (#1267)

## 2.50.2 (2026-06-01)

### Fix

- filter BDC in Manual mode (#1262)
- **theme**: align card surface with iOS in dark mode (#1259)

## 2.50.1 (2026-05-20)

### Fix

- **backend-driven**: inject WebRedirectContainer (#1257)

## 2.50.0 (2026-05-18)

### Feat

- introduce BACKEND_DRIVEN type (#1252)

### Fix

- **theme**: apply textColor and dark mode surfaces (#1253)
- handle JSSandbox errors more gracefully (#1249)

## 2.49.0 (2026-04-24)

### Feat

- BDC redirects (#1223)
- Add cvvLabel to CardNetwork Descriptor (#1239)

## 2.48.0 (2026-02-24)

### Feat

- exposing more information through onBinDataAvailable
- added idempotency key as optional param to continuePaymentCreation in PrimerPaymentCreationDecisionHandler

## 2.47.1 (2026-02-04)

### Fix

- polling for status url retries added (#1175)

## 2.47.0 (2026-01-16)

### Feat

- updated primer-3DS to 1.8.0 (#1157)

### Fix

- **3DS**: handle locale normalization edge cases, removed unused fields from data models (#1156)
- properly set locale in sheet (#1154)

## 2.46.0 (2025-12-02)

### Feat

- Upgrade 3DS SDK to 1.7.0 (#1115)

### Fix

- send appropriate card networks when switching between different co-badge cards corner case (#1114)
- don't blur navigation bar background when edge-to-edge enabled (#1107)
- EFTPOS co-brand should not be selectable by user (#1112)

## 2.45.1 (2025-11-18)

### Fix

- better handling of initial deeplink (#1105)

## 2.45.0 (2025-11-11)

### Feat

- bump com.google.android.gms:play-services-wallet from 19.4.0 to 19.5.0, bump minimum supported version to 23 (#1095)

## 2.44.1 (2025-10-17)

### Fix

- 3ds crashing when activity is recreated (#1082)

### Perf

- improved loading performances (#1086)

## 2.44.0 (2025-10-07)

### Feat

- EFTPOS card network detection (#1071)

### Fix

- update 3DS handling after new intent (#1075)

## 2.43.0 (2025-09-22)

### Feat

- remove legacy API usage and support when communicating with the backend.

### Fix

- improve storing of analytics events (#1058)

## 2.42.2 (2025-09-04)

### Fix

- expand buffer for external events (#1042)
- reset tokenized payment method when new flow is started, cancel … (#1040)

## 2.42.1 (2025-09-02)

### Fix

- expand network calls context with network type, remove network change events (#1034)

## 2.42.0 (2025-08-26)

### Feat

- pick correct Klarna theme, update wrapper to 1.2.0 (#1025)

## 2.41.1 (2025-08-21)

### Fix

- improvements to 3DS flow (#1018)

## 2.41.0 (2025-06-20)

### Feat

- kotlin 1.9.24 -> 2.0.21 (#982)
- update 3DS SDK version to 1.6.2

### Refactor

- use ktx functions (#980)

## 2.40.1 (2025-06-10)

### Fix

- improve edge-to-edge handling (#973)
- improve dependecy container cleanup (#974)

## 2.40.0 (2025-06-03)

### Feat

- upgrade compile and target Sdk versions to 35 (#951)

### Refactor

- **analytics**: remove unnecessary events (#961)

## 2.39.0 (2025-05-14)

### Feat

- override checkout behaviour (#948)
- add new card option (#949)

### Fix

- fix crash with CheckoutExitHandler misuse (#952)

## 2.38.3 (2025-04-29)

### Fix

- fixed crash when destroyed redirect screen is re-opened by deeplink (#946)
- fixed crash when destroyed redirect screen is re-opened by deeplink

## 2.38.2 (2025-04-17)

### Fix

- **3DS**: Handle locale formatting for usecases where language is formed as xx-xx (#924)
- added additional controls on how client session cache can be cleaned up (#922)
- **paypal**: Better handling of custom tabs (#921)

## 2.38.1 (2025-04-14)

### Fix

- **klarna**: update Klarna to 1.1.0 (#919)
- **klarna**: Improved styling support (#918)

## 2.38.0 (2025-03-24)

### Feat

- default to API v2.4 (#904)

## 2.37.2 (2025-03-20)

### Fix

- Finish activites in case killed app was opened from deeplink (#897)

## 2.37.1 (2025-03-19)

### Fix

- **surcharge**: Improved surcharge UI builder (#895)

## 2.37.0 (2025-03-14)

### Feat

- Migrate Adyen iDeal to web redirect (#882)

### Fix

- **3DS**: Fix error propagation, finish flow in case continueRemoteAuthWithException fails (#890)
- Capture error on app url retrieval during 3DS (#886)
- **3DS**: Fixed crash when flow is restarted on config changes, better locale normalization (#888)

## 2.36.3 (2025-02-11)

### Fix

- use 60 seconds instead of 15 seconds of timeout for payment resume
- use 60 seconds instead of 15 seconds of timeout for payments (#866)

## 2.36.2 (2025-02-07)

### Fix

- fixed client session update action, fixed card form behaviour (#864)

## 2.36.1 (2025-02-05)

### Fix

- handle exception when trying to retrieve exit handler in Primer.dismiss() (#861)

## 2.36.0 (2025-02-03)

### Feat

- improve error reporting, support for 3DS CB, enable 2.3.1 protocol version (#858)
- updated 3DS scheme to use specific builder for test environments (#849)
- add missing localizations (#853)

## 2.35.0 (2025-01-23)

### Feat

- API version and timeout updates (#815)
- enhance dismiss mechanism (#766)

### Fix

- **analytics**: fixed serialization and deserialization of analytics evens, removed serialization of PrimerTheme (#845)

### Experimental

- With this version it is possible to opt-in to test API v2.4(Beta). For more information see our [Api Reference](https://primer.io/docs/api/v2.4/introduction/getting-started) and [Migration Guides](https://www.primer.io/docs/changelog/migration-guides/API-2.3-to-2.4)

## 2.34.0 (2025-01-17)

### Feat

- co-badged cards support for drop-in (#802)

### Fix

- fixed expiry date formatting and validation (#824)
- improve expiry date validity check (#817)

### Refactor

- improve analytics data resolution (#826)

## 2.33.1 (2024-12-20)

### Fix

- fixed crash when queueing retry messages. Added PrimerShipping back. Use theme defaults for native views corner radius (#810)

## 2.33.0 (2024-12-12)

### Feat

- **google-pay**: enable data collection options
- modular SDK (#585)

### Fix

- update Stripe wrapper
- align cardholder name validation with backend
- 3DS locale issues

## 2.32.4 (2024-11-26)

### Fix

- Fixed 3DS crashes in case of configuration changes (#781)

## 2.32.3 (2024-11-21)

### Fix

- fixed crash occurring when Headless proxy was called from deeplin… (#776)

## 2.32.2 (2024-11-15)

### Fix

- disable dismiss also when clicking back buttons (#772)

## 2.32.1 (2024-11-13)

### Fix

- Fixed crash for ADYEN_BLIK in standalone mode, removed headless conditions in drop-in (#770)

## 2.32.0 (2024-10-28)

### Feat

- fallback to platform WEB if adyen app is not installed (#749)
- extend PrimerTheme with support for theming icons, dividers
- use generic names for colors and dimens
- support customizing ui elements in Adyen iDeal

### Fix

- disable dialog dismiss when payment is processing (#745)
- using cursorColor from theme (#744)

## 2.31.0 (2024-09-20)

### Feat

- improve Spanish support for Stripe ACH (#656)
- add support for raw strings in Stripe ACH mandates (#709)

## 2.30.1 (2024-09-13)

### Fix

- **ach**: uncomment ACH proguard rules (#700)

## 2.30.0 (2024-08-29)

### Feat
- Stripe ACH Drop-in implementation
- Stripe ACH Headless implementation

## 2.29.0 (2024-08-23)

### Feat

- add more languages (#675)
    - Finnish
    - Korean
    - Lithuanian
    - Catalan
    - Serbian
    - Slovenian
    - Ukranian
    - Hebrew
    - Indonesian

## 2.28.1 (2024-08-16)

### Fix

- **http-client**: Added X-Request-ID header to all requests (#671)
- **analytics**: Added missing ANALYTICS_CONTEXT_TYPE_FIELD to CacheSourceAnalyticsContext (#672)

## 2.28.0 (2024-08-08)

### Feat

- global configuration cache (#645)
- added API calls retry logic (#647)
- Stripe ACH release preparation (#639)
- Stripe ACH (#554)
- **card-components**: Removed card components (#616)

### Fix

- **http-client**: Handle HTTP errros gracefully in case call is not retryable (#658)
- catch IOException only in case when retry config is enabled (#654)
- show success if PENDING and showSuccessCheckoutOnPendingPayment flag is true (#646)
- fixed surcharging for co-badged-cards, updated workflows (#608)

## 2.27.6 (2024-06-25)

### Fix

- Updated 3DS to 1.4.3 (#606)

## 2.27.5 (2024-06-21)

### Fix

- 'expiry date is invalid' when entering current month & year (#528)

## 2.27.4 (2024-06-05)

### Fix

- Align errors (#584)

## 2.27.3 (2024-05-21)

### Fix

- Added support for RN styling and fixed PrimerTheme handling

## 2.27.2 (2024-05-06)

### Fix

- Added missing paypal checkout tokenization params - first and last name (#565)

## 2.27.1 (2024-04-22)

### Fix

- Fixed scoping of NolPay components by taking into account current Headless session (#556)

## 2.27.0 (2024-04-09)

### Feat

- **CVV-recapture**: Adds cvv recapture to drop in (#531)
- **paypal**: Added externalPayerId to tokenization request, exposed externalPayerId, first and last name in payment instrument (#538)
- **google-pay**: hide GooglePay from checkout when no card in the wallet (#529)

## 2.26.1 (2024-04-04)

### Fix

- enable authorization button after Klarna payment view is loaded (#535)
- **proguard**: Added rules to consumer-rules.pro to avoid issues in release mode (#534)
- Klarna drop-in stuck in loading state when SDK returns error (#533)
- **analytics**: Renamed networkCallType -> callType to align with other platforms (#532)
- fixed Nol Pay Vault capability and regression with payment completion (#530)

## 2.26.0 (2024-03-01)

### Feat

- Implement Klarna headless API
- Implement ability to select Klarna payment category in Klarna Drop-in
- Implement support for CHECKOUT payment intents for Klarna Drop-in
- Implement support for Klarna Extra Merchant Data

## 2.25.0 (2024-02-15)

### Feat

- Co-badged DX, updated example app, added card networks and asse… (#460)

### Fix

- Fixed crash in Headless Activity after process death (#517)

## 2.24.0 (2024-02-06)

### Feat

- bumped Primer 3DS to 1.4.0 (#515)
- enable google pay when amount in zero in session token

## 2.23.0 (2024-01-30)

### Feat

- replace gson with org.json in HttpLoggerInterceptor (#502)
- HTTP request/response logging improvements (#483)

### Fix

- Obfuscate blacklisted headers when request is targeting PCI host (#507)
- Fixed wrong platform sent when using Web redirect payment methods (#504)
- mark fees.type as optional string (#505)

## 2.22.0 (2024-01-18)

### Feat

- implement form with redirect payment manager, bank list with web redirect support, update iDeal, DotPay drop-in to use new payment manager (#467)

## 2.21.0 (2023-12-15)

### Feat

- Support for 3DS SDK 1.3.0 version (#485)

## 2.20.0 (2023-12-11)

### Feat

- override PrimerError.context with ErrorContextParams where appropriate
- Removed Apaya integration (#477)

### Fix

- Improved handling of SDK analytics events (#481)
- adds "textNoSuggestions" to the input type of the card form input fields so that the keyboard cache will not be shown when the input field is selected

### Refactor

- ensure events are queued, refactored analytics data sender (#482)

## 2.19.2 (2023-11-14)

### Fix

- fixed empty phone number validation, fixed Nol Pay SDK being req… (#462)

## 2.19.1 (2023-11-07)

### Fix

- bumped Nol Pay version to 1.0.1 (#455)

## 2.19.0 (2023-11-03)

### Feat

- Introduces Nol Pay payment method and PrimerLogging functionalities (#446)

### Fix

- ensures AuthenticationDetails.kt and PrimerValidationError.kt are no longer obscured via proguard
- Fixed 3DS wrapper analytics field name (#447)

## 2.18.0 (2023-10-16)

### Feat

- removes koin third party dependency

## 2.17.3 (2023-09-07)

### Fix

- Fixed iPay88 UI events, updates to example app (#421)
- **PMT-1991**: Fixed 3DS not being triggered for GooglePay

## 2.16.2 (2023-01-20)

## 2.15.1 (2022-11-25)

## 2.13.0 (2022-10-20)

## 2.12.0 (2022-10-06)

## v2.0.0 (2022-06-09)

### Fix

- typo
- improve payment methods init error handling

## v1.0.0-beta.11 (2021-04-01)

## v1.0.0-beta.9 (2021-02-23)

## v1.0.0-beta.8 (2021-02-22)

## v1.0.0-beta.7 (2021-02-07)

## v1.0.0-beta.6 (2021-02-02)

## v1.0.0-beta.5 (2021-02-02)

## v1.0.0-beta.4 (2021-02-01)

## v1.0.0-beta.2 (2021-01-14)

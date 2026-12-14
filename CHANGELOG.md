# git-changelog-plugin changelog

Changelog of git-changelog-plugin.

## git-changelog-3.45.1 (2026-12-14)

### Bug Fixes

-  fix STRING changelog recorder path to resolve issue (#71) (#109) ([74f9c](https://github.com/jenkinsci/git-changelog-plugin/commit/74f9c7937dbd9c2) Flávio Martil)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.45.1**


[18012](https://github.com/jenkinsci/git-changelog-plugin/commit/1801205c1892c9e) Tomas Bjerre *2026-12-14 08:54:03*

**[maven-release-plugin] prepare for next development iteration**


[522b5](https://github.com/jenkinsci/git-changelog-plugin/commit/522b5d732b7ed6e) Tomas Bjerre *2025-03-17 17:26:35*


## git-changelog-3.45 (2025-03-17)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.45**


[319b1](https://github.com/jenkinsci/git-changelog-plugin/commit/319b1f7770e3839) Tomas Bjerre *2025-03-17 17:25:27*

**Merge pull request #94 from strangelookingnerd/mirgate**

* Require Jenkins 2.479.1 or newer and Jakarta EE 9 

[a4848](https://github.com/jenkinsci/git-changelog-plugin/commit/a4848aba31f38b5) Tomas Bjerre *2025-03-17 17:22:38*

**Use Java 17 features and cleanup**


[29186](https://github.com/jenkinsci/git-changelog-plugin/commit/29186d8d520e5df) strangelookingnerd *2025-03-17 10:07:40*

**Require 2.479.1 or newer**


[96d8e](https://github.com/jenkinsci/git-changelog-plugin/commit/96d8ea6109c435e) strangelookingnerd *2025-03-17 10:03:52*

**[maven-release-plugin] prepare for next development iteration**


[ae39d](https://github.com/jenkinsci/git-changelog-plugin/commit/ae39d11e9a43437) Tomas Bjerre *2025-03-16 15:12:45*


## git-changelog-3.44 (2025-03-16)

### Dependency updates

- git-changelog-lib ([a17c4](https://github.com/jenkinsci/git-changelog-plugin/commit/a17c48bf27d360b) Tomas Bjerre)  
### Other changes

**[maven-release-plugin] prepare for next development iteration**


[69c63](https://github.com/jenkinsci/git-changelog-plugin/commit/69c6341747697d3) Tomas Bjerre *2025-01-26 10:26:20*


## git-changelog-3.43 (2025-01-26)

### Bug Fixes

-  reverse order in eachUrlPart ([e2bce](https://github.com/jenkinsci/git-changelog-plugin/commit/e2bce7541d5bf10) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.43**


[5cea3](https://github.com/jenkinsci/git-changelog-plugin/commit/5cea3866e6f60fa) Tomas Bjerre *2025-01-26 10:25:08*

**[maven-release-plugin] prepare for next development iteration**


[c227f](https://github.com/jenkinsci/git-changelog-plugin/commit/c227f4d748970cb) Tomas Bjerre *2025-01-18 08:28:35*


## git-changelog-3.42 (2025-01-18)

### Dependency updates

- git-changelog-maven-plugin 2.2.2 ([893da](https://github.com/jenkinsci/git-changelog-plugin/commit/893daeeb56f7327) Tomas Bjerre)  
### Other changes

**[maven-release-plugin] prepare release git-changelog-3.42**


[15da8](https://github.com/jenkinsci/git-changelog-plugin/commit/15da84cdb6577a1) Tomas Bjerre *2025-01-18 08:27:22*

**Use global MarkupFormatter for changelog summary**


[88dc7](https://github.com/jenkinsci/git-changelog-plugin/commit/88dc75ef6bd45e2) strangelookingnerd *2025-01-18 08:25:20*

**Use `jenkins.baseline` to reduce bom update mistakes**


[f100f](https://github.com/jenkinsci/git-changelog-plugin/commit/f100ffda648c62e) strangelookingnerd *2025-01-18 07:32:18*

**Use `jenkins.baseline` to reduce bom update mistakes**


[10417](https://github.com/jenkinsci/git-changelog-plugin/commit/104171ecd4663c3) strangelookingnerd *2025-01-18 07:32:18*

**Replace unreleased changelog plugin 2.2.1 with 2.2.0**

* Builds on the ci.jenkins.io master branch fail with the message: 
* &gt; Could not find artifact se.bjurr.gitchangelog:git-changelog-maven-plugin:jar:2.2.1 
* https://mvnrepository.com/artifact/se.bjurr.gitchangelog/git-changelog-maven-plugin 
* reports that the most recent release is 2.2.0, not 2.2.1. 
* Switch to 2.2.0 instead of 2.2.1 

[49683](https://github.com/jenkinsci/git-changelog-plugin/commit/496839f64c0e941) Mark Waite *2024-12-25 07:23:22*

**Disable local resolution of parent pom**

* This is part of archetype also : https://github.com/jenkinsci/archetypes/blob/master/hello-world/src/main/resources/archetype-resources/pom.xml#L9 

[0eb55](https://github.com/jenkinsci/git-changelog-plugin/commit/0eb55d51d450a9c) Valentin Delaye *2024-12-10 15:02:17*

**[maven-release-plugin] prepare for next development iteration**


[fe2ce](https://github.com/jenkinsci/git-changelog-plugin/commit/fe2cec230d4427d) Tomas Bjerre *2024-10-20 13:22:50*


## git-changelog-3.41 (2024-10-20)

### Dependency updates

- git-changelog-lib 2.4.1 ([f59a5](https://github.com/jenkinsci/git-changelog-plugin/commit/f59a5098a2debd5) Tomas Bjerre)  
### Other changes

**[maven-release-plugin] prepare release git-changelog-3.41**


[5dbb9](https://github.com/jenkinsci/git-changelog-plugin/commit/5dbb96503b06084) Tomas Bjerre *2024-10-20 13:21:29*

**[maven-release-plugin] prepare for next development iteration**


[6213e](https://github.com/jenkinsci/git-changelog-plugin/commit/6213e8489a5f885) Tomas Bjerre *2024-09-18 15:23:10*


## git-changelog-3.40 (2024-09-18)

### Bug Fixes

-  building for Jenkins 2.463 to show that it requires Java 17 ([2770c](https://github.com/jenkinsci/git-changelog-plugin/commit/2770c46c26bc2da) Tomas Bjerre)  [#88](https://github.com/jenkinsci/git-changelog-plugin/issues/88)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.40**


[450c8](https://github.com/jenkinsci/git-changelog-plugin/commit/450c8e8b6184d15) Tomas Bjerre *2024-09-18 15:22:02*

**[maven-release-plugin] prepare for next development iteration**


[c9c23](https://github.com/jenkinsci/git-changelog-plugin/commit/c9c2372747a1b6c) Tomas Bjerre *2024-09-18 14:50:12*


## git-changelog-3.39 (2024-09-18)

### Bug Fixes

-  using JGit 7 ([e5f3e](https://github.com/jenkinsci/git-changelog-plugin/commit/e5f3e23faad20ae) Tomas Bjerre)  [#88](https://github.com/jenkinsci/git-changelog-plugin/issues/88)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.39**


[6da56](https://github.com/jenkinsci/git-changelog-plugin/commit/6da5659d65da102) Tomas Bjerre *2024-09-18 14:49:03*

**Merge pull request #87 from strangelookingnerd/patch-1**

* Enable Jenkins Security Scan 

[94398](https://github.com/jenkinsci/git-changelog-plugin/commit/943988a64d1705c) Tomas Bjerre *2024-08-09 16:03:34*

**Enable Jenkins Security Scan**


[0f534](https://github.com/jenkinsci/git-changelog-plugin/commit/0f534c38128347a) strangelookingnerd *2024-08-09 07:03:53*

**[maven-release-plugin] prepare for next development iteration**


[542e3](https://github.com/jenkinsci/git-changelog-plugin/commit/542e3a05e5c4ebd) Tomas Bjerre *2024-02-10 07:08:45*


## git-changelog-3.38 (2024-02-10)

### Features

-  **conventional-commits**  allow whitespace, colon and comma as separator in scope ([11f55](https://github.com/jenkinsci/git-changelog-plugin/commit/11f55f1dbe63c26) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.38**


[63e83](https://github.com/jenkinsci/git-changelog-plugin/commit/63e832a2fd6b83a) Tomas Bjerre *2024-02-10 07:07:33*

**[maven-release-plugin] prepare for next development iteration**


[1afef](https://github.com/jenkinsci/git-changelog-plugin/commit/1afef4e676123f9) Tomas Bjerre *2024-01-27 08:59:23*


## git-changelog-3.37 (2024-01-27)

### Breaking changes

-  JGit 6 and Java 11 ([0126c](https://github.com/jenkinsci/git-changelog-plugin/commit/0126c68fa8b0fbd) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.37**


[4ea2e](https://github.com/jenkinsci/git-changelog-plugin/commit/4ea2ed1a98ec6d7) Tomas Bjerre *2024-01-27 08:58:04*

**[maven-release-plugin] prepare for next development iteration**


[96a73](https://github.com/jenkinsci/git-changelog-plugin/commit/96a73197f99f5ad) Tomas Bjerre *2023-12-01 17:35:28*


## git-changelog-3.36 (2023-12-01)

### Bug Fixes

-  mapping commits to lowest possible semantic tag ([5a018](https://github.com/jenkinsci/git-changelog-plugin/commit/5a01837da328ebf) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.36**


[bf211](https://github.com/jenkinsci/git-changelog-plugin/commit/bf2112f744efe45) Tomas Bjerre *2023-12-01 17:34:08*

**[maven-release-plugin] prepare for next development iteration**


[4d3f6](https://github.com/jenkinsci/git-changelog-plugin/commit/4d3f60faee3eb0e) Tomas Bjerre *2023-10-22 06:29:37*


## git-changelog-3.35 (2023-10-22)

### Features

-  test with Java 21, simplify dependencies ([21d25](https://github.com/jenkinsci/git-changelog-plugin/commit/21d253800501252) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.35**


[6dc3e](https://github.com/jenkinsci/git-changelog-plugin/commit/6dc3efe642b6ae7) Tomas Bjerre *2023-10-22 06:28:28*

**Remove use of commons-lang3**


[95301](https://github.com/jenkinsci/git-changelog-plugin/commit/95301a12bb63702) Mark Waite *2023-10-21 02:38:25*

**Use parent pom 4.74**

* Needed for Java 21 test and development 

[f4e7c](https://github.com/jenkinsci/git-changelog-plugin/commit/f4e7c1f8dea65d7) Mark Waite *2023-10-21 02:13:57*

**Test with Java 21**

* Java 21 was released Sep 19, 2023. We want to announce full support 
* for Java 21 in early October and would like the most used plugins to be 
* compiled and tested with Java 21. 
* The acceptance test harness and plugin bill of materials tests are already 
* passing with Java 21. This is a further step to improve plugin readiness 
* for use with Java 21 and for development with Java 21. 
* The change intentionally tests only two Java configurations, Java 17 
* and Java 21 because we believe that the risk of a regression that only 
* affects Java 11 is low. We generate Java 11 byte code with the Java 17 
* and the Java 21 builds, so we&#x27;re already testing Java 11 byte code. 

[c1efc](https://github.com/jenkinsci/git-changelog-plugin/commit/c1efcfe9067e808) Mark Waite *2023-10-21 02:13:57*

**Use the spotify fmt-maven-plugin**

* https://github.com/spotify/fmt-maven-plugin#fmt-maven-plugin notes that 
* as of 2022-02-14 the fmt-maven-plugin has moved from the coveoss GitHub 
* organization to the spotify GitHub organization. 
* Could also consider switching to the automated formatter that is now 
* included in the plugin parent pom. 

[afe0c](https://github.com/jenkinsci/git-changelog-plugin/commit/afe0cb13d4bc428) Mark Waite *2023-10-21 02:13:57*

**Use Maven 3.9.5, not 3.8.1**

* ci.jenkins.io and others use 3.9.5 

[a1637](https://github.com/jenkinsci/git-changelog-plugin/commit/a16374641cc06d6) Mark Waite *2023-10-21 02:13:57*

**Use assertj 3.24.2 (latest release)**


[104fb](https://github.com/jenkinsci/git-changelog-plugin/commit/104fbc336ef4bb0) Mark Waite *2023-10-21 02:13:57*

**Simplify version management of dependencies with plugin BOM**

* Plugin bill of materials provides the versions for many of the plugins 
* that are managed in the BOM. 
* Use API plugins for Jackson, okhttp, and JGit (git client) 
* Reduces the dependencies bundled inside the plugin by relying on the 
* Jenkins API plugins that provide those libraries. 

[0efa9](https://github.com/jenkinsci/git-changelog-plugin/commit/0efa9c7fc8264e3) Mark Waite *2023-10-21 02:13:41*

**Rely on the guava version provided by Jenkins**


[3db6e](https://github.com/jenkinsci/git-changelog-plugin/commit/3db6e4a5f8468f0) Mark Waite *2023-10-21 01:27:07*

**Use https:// instead of git:// protocol for SCM in maven**

* GitHub has stopped supporting the unauthenticated git:// protocol. 

[d52de](https://github.com/jenkinsci/git-changelog-plugin/commit/d52de7caccade19) Mark Waite *2023-10-21 01:26:04*

**Use git-changelog latest release 1.174.2**


[22c55](https://github.com/jenkinsci/git-changelog-plugin/commit/22c554c200164d8) Mark Waite *2023-10-21 01:25:35*

**Remove deprecated properties for java.level and spotbugs**


[8a196](https://github.com/jenkinsci/git-changelog-plugin/commit/8a196c8da3dc23f) Mark Waite *2023-10-21 01:24:40*

**[maven-release-plugin] prepare for next development iteration**


[130b0](https://github.com/jenkinsci/git-changelog-plugin/commit/130b02aa51b5421) Tomas Bjerre *2023-09-11 15:58:37*


## git-changelog-3.34 (2023-09-11)

### Features

-  add filtering for footer tokens ([75340](https://github.com/jenkinsci/git-changelog-plugin/commit/75340dc53aec36e) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.34**


[20b0e](https://github.com/jenkinsci/git-changelog-plugin/commit/20b0e4b85ac8d63) Tomas Bjerre *2023-09-11 15:57:26*

**[maven-release-plugin] prepare for next development iteration**


[75bab](https://github.com/jenkinsci/git-changelog-plugin/commit/75bab57692d194a) Tomas Bjerre *2023-08-31 15:43:33*


## git-changelog-3.33 (2023-08-31)

### Features

-  prioritizing commits semantically when adding to tags ([895a3](https://github.com/jenkinsci/git-changelog-plugin/commit/895a347e036b5b1) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.33**


[26ad0](https://github.com/jenkinsci/git-changelog-plugin/commit/26ad003b46509e6) Tomas Bjerre *2023-08-31 15:42:17*

**[maven-release-plugin] prepare for next development iteration**


[ef412](https://github.com/jenkinsci/git-changelog-plugin/commit/ef412a43feb641b) Tomas Bjerre *2023-07-10 07:40:59*


## git-changelog-3.32 (2023-07-10)

### Bug Fixes

-  stepping dependencies ([c6698](https://github.com/jenkinsci/git-changelog-plugin/commit/c6698ca05accd1e) Tomas Bjerre)  
-  step jackson 2.5.3 to 2.15.2 ([aeb78](https://github.com/jenkinsci/git-changelog-plugin/commit/aeb78f5b7c18709) Tomas Bjerre)  [#80](https://github.com/jenkinsci/git-changelog-plugin/issues/80)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.32**


[11e67](https://github.com/jenkinsci/git-changelog-plugin/commit/11e67837e8bb9ed) Tomas Bjerre *2023-07-10 07:39:38*

**[maven-release-plugin] prepare for next development iteration**


[baacb](https://github.com/jenkinsci/git-changelog-plugin/commit/baacba31120ac19) Tomas Bjerre *2023-07-09 16:16:42*


## git-changelog-3.31 (2023-07-09)

### Features

-  add from/to config to getHighestSemanticVersion step ([72399](https://github.com/jenkinsci/git-changelog-plugin/commit/7239986985ae081) Tomas Bjerre)  [#84](https://github.com/jenkinsci/git-changelog-plugin/issues/84)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.31**


[64d7b](https://github.com/jenkinsci/git-changelog-plugin/commit/64d7bc48f6d98ad) Tomas Bjerre *2023-07-09 16:15:34*

**[maven-release-plugin] prepare for next development iteration**


[145ce](https://github.com/jenkinsci/git-changelog-plugin/commit/145ceb3eb6eaa21) Tomas Bjerre *2023-04-22 11:58:48*


## git-changelog-3.30 (2023-04-22)

### Features

-  stringHelpers ([3d022](https://github.com/jenkinsci/git-changelog-plugin/commit/3d022cd87060e6b) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.30**


[b82a8](https://github.com/jenkinsci/git-changelog-plugin/commit/b82a8e8a3f50e68) Tomas Bjerre *2023-04-22 11:57:40*

**[maven-release-plugin] prepare for next development iteration**


[d2901](https://github.com/jenkinsci/git-changelog-plugin/commit/d2901a64f9c7daf) Tomas Bjerre *2023-03-12 07:03:08*


## git-changelog-3.29 (2023-03-12)

### Bug Fixes

-  avoiding stuck execution ([2df00](https://github.com/jenkinsci/git-changelog-plugin/commit/2df003d69c3c90e) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.29**


[6ddae](https://github.com/jenkinsci/git-changelog-plugin/commit/6ddae607fbde923) Tomas Bjerre *2023-03-12 07:01:57*

**[maven-release-plugin] prepare for next development iteration**


[ec739](https://github.com/jenkinsci/git-changelog-plugin/commit/ec73937250e842d) Tomas Bjerre *2023-02-16 20:26:30*


## git-changelog-3.28 (2023-02-16)

### Bug Fixes

-  parsing newest commits first ([82871](https://github.com/jenkinsci/git-changelog-plugin/commit/828719d28173877) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.28**


[4c1fa](https://github.com/jenkinsci/git-changelog-plugin/commit/4c1fa34c2e1504c) Tomas Bjerre *2023-02-16 20:25:09*

**[maven-release-plugin] prepare for next development iteration**


[6d7e6](https://github.com/jenkinsci/git-changelog-plugin/commit/6d7e63b29003768) Tomas Bjerre *2023-01-04 16:19:25*


## git-changelog-3.27 (2023-01-04)

### Bug Fixes

-  allow space before : in commit message ([0bd57](https://github.com/jenkinsci/git-changelog-plugin/commit/0bd578b18b5d4db) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.27**


[b5397](https://github.com/jenkinsci/git-changelog-plugin/commit/b539705d076677c) Tomas Bjerre *2023-01-04 16:18:12*

**[maven-release-plugin] prepare for next development iteration**


[02d5d](https://github.com/jenkinsci/git-changelog-plugin/commit/02d5d43220679f8) Tomas Bjerre *2022-12-20 08:02:17*


## git-changelog-3.26 (2022-12-20)

### Bug Fixes

-  making semantic version match not greedy ([1ee1e](https://github.com/jenkinsci/git-changelog-plugin/commit/1ee1ef53865e8ea) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.26**


[e8d00](https://github.com/jenkinsci/git-changelog-plugin/commit/e8d0034afa305a4) Tomas Bjerre *2022-12-20 08:00:47*

**[maven-release-plugin] prepare for next development iteration**


[cadf7](https://github.com/jenkinsci/git-changelog-plugin/commit/cadf7bf8fd185b4) Tomas Bjerre *2022-11-13 16:55:24*


## git-changelog-3.25 (2022-11-13)

### Bug Fixes

-  issue integrations not working ([96975](https://github.com/jenkinsci/git-changelog-plugin/commit/96975f15ec5d322) Tomas Bjerre)  [#72](https://github.com/jenkinsci/git-changelog-plugin/issues/72)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.25**


[1437b](https://github.com/jenkinsci/git-changelog-plugin/commit/1437be4f404704a) Tomas Bjerre *2022-11-13 16:54:08*

**[maven-release-plugin] prepare for next development iteration**


[70065](https://github.com/jenkinsci/git-changelog-plugin/commit/700656f17d1dede) Tomas Bjerre *2022-10-24 17:46:04*


## git-changelog-3.24 (2022-10-24)

### Bug Fixes

-  stepping dependencies to fix CVE-2022-42889 ([a7cc0](https://github.com/jenkinsci/git-changelog-plugin/commit/a7cc063f7f5b555) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.24**


[edf8a](https://github.com/jenkinsci/git-changelog-plugin/commit/edf8a2f3ac0fd11) Tomas Bjerre *2022-10-24 17:44:51*

**[maven-release-plugin] prepare for next development iteration**


[c8b07](https://github.com/jenkinsci/git-changelog-plugin/commit/c8b0710b7da34f8) Tomas Bjerre *2022-03-17 19:31:35*


## git-changelog-3.23 (2022-03-17)

### Bug Fixes

-  avoid looking for master if HEAD found ([ddda8](https://github.com/jenkinsci/git-changelog-plugin/commit/ddda80c49116c6b) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.23**


[efde6](https://github.com/jenkinsci/git-changelog-plugin/commit/efde6f1a29c3833) Tomas Bjerre *2022-03-17 19:30:23*

**[maven-release-plugin] prepare for next development iteration**


[8eaae](https://github.com/jenkinsci/git-changelog-plugin/commit/8eaaed896f6ae20) Tomas Bjerre *2022-03-17 19:20:46*


## git-changelog-3.22 (2022-03-17)

### Features

-  fall back on HEAD and MASTER if no toRef is given ([68ab7](https://github.com/jenkinsci/git-changelog-plugin/commit/68ab71f3446fbd9) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.22**


[080eb](https://github.com/jenkinsci/git-changelog-plugin/commit/080eb9fb6312da0) Tomas Bjerre *2022-03-17 19:19:38*

**[maven-release-plugin] prepare for next development iteration**


[aa9c7](https://github.com/jenkinsci/git-changelog-plugin/commit/aa9c79d43d439fa) Tomas Bjerre *2022-02-22 17:12:58*


## git-changelog-3.21 (2022-02-22)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.21**


[fa6d9](https://github.com/jenkinsci/git-changelog-plugin/commit/fa6d96165d7519d) Tomas Bjerre *2022-02-22 17:11:43*

**Merge pull request #69 from MaartenDCrius/feature/add-redmine-integration**

* Feature/add redmine integration 

[85956](https://github.com/jenkinsci/git-changelog-plugin/commit/8595614873eaf99) Tomas Bjerre *2022-02-22 17:06:06*

**Fix for SpotBugs**


[d3c14](https://github.com/jenkinsci/git-changelog-plugin/commit/d3c1493d38985f5) Maarten *2022-02-22 13:41:14*

**Added Redmine integration**


[0a9cb](https://github.com/jenkinsci/git-changelog-plugin/commit/0a9cbd36518b387) Maarten *2022-02-22 11:53:53*

**Added Redmine integration**


[88d23](https://github.com/jenkinsci/git-changelog-plugin/commit/88d232345a0038d) Maarten *2022-02-19 11:18:02*

**[maven-release-plugin] prepare for next development iteration**


[8224a](https://github.com/jenkinsci/git-changelog-plugin/commit/8224a3d64decd27) Tomas Bjerre *2022-02-15 16:47:06*


## git-changelog-3.20 (2022-02-15)

### Bug Fixes

-  include tag on first commit ([5f8e8](https://github.com/jenkinsci/git-changelog-plugin/commit/5f8e833d2979540) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.20**


[78cad](https://github.com/jenkinsci/git-changelog-plugin/commit/78cad8b08a25168) Tomas Bjerre *2022-02-15 16:46:00*

**[maven-release-plugin] prepare for next development iteration**


[5fae3](https://github.com/jenkinsci/git-changelog-plugin/commit/5fae3921623143a) Tomas Bjerre *2022-02-12 06:22:31*


## git-changelog-3.19 (2022-02-12)

### Features

-  getHighestSemanticVersion ([e876d](https://github.com/jenkinsci/git-changelog-plugin/commit/e876d7748dbd25d) Tomas Bjerre)  [#66](https://github.com/jenkinsci/git-changelog-plugin/issues/66)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.19**


[bd44d](https://github.com/jenkinsci/git-changelog-plugin/commit/bd44d7ea3b67199) Tomas Bjerre *2022-02-12 06:21:20*

**[maven-release-plugin] prepare for next development iteration**


[c99f0](https://github.com/jenkinsci/git-changelog-plugin/commit/c99f024d195b1b8) Tomas Bjerre *2022-01-20 15:25:15*


## git-changelog-3.18 (2022-01-20)

### Bug Fixes

-  parsing scopes ([935bf](https://github.com/jenkinsci/git-changelog-plugin/commit/935bfff78608ac7) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.18**


[695ef](https://github.com/jenkinsci/git-changelog-plugin/commit/695efa63e3cd99f) Tomas Bjerre *2022-01-20 15:24:07*

**[maven-release-plugin] prepare for next development iteration**


[8af2a](https://github.com/jenkinsci/git-changelog-plugin/commit/8af2a02c94ced03) Tomas Bjerre *2022-01-17 15:53:43*


## git-changelog-3.17 (2022-01-17)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.17**


[542aa](https://github.com/jenkinsci/git-changelog-plugin/commit/542aadbb18f61c9) Tomas Bjerre *2022-01-17 15:52:33*

**[maven-release-plugin] prepare for next development iteration**


[e086d](https://github.com/jenkinsci/git-changelog-plugin/commit/e086da71d5a8b35) Tomas Bjerre *2022-01-17 15:50:09*


## git-changelog-3.16 (2022-01-17)

### Bug Fixes

-  match first semantic combination ([9c039](https://github.com/jenkinsci/git-changelog-plugin/commit/9c03990b336f99a) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.16**


[fc667](https://github.com/jenkinsci/git-changelog-plugin/commit/fc6675a5fe40cc4) Tomas Bjerre *2022-01-17 15:50:05*

**[maven-release-plugin] prepare for next development iteration**


[205e9](https://github.com/jenkinsci/git-changelog-plugin/commit/205e9d8bc44e1a0) Tomas Bjerre *2022-01-05 15:46:07*


## git-changelog-3.15 (2022-01-05)

### Bug Fixes

-  only parse enabled issues ([6bf43](https://github.com/jenkinsci/git-changelog-plugin/commit/6bf43275ae2285a) Tomas Bjerre)  [#65](https://github.com/jenkinsci/git-changelog-plugin/issues/65)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.15**


[b8c8b](https://github.com/jenkinsci/git-changelog-plugin/commit/b8c8b0f2b8abfe1) Tomas Bjerre *2022-01-05 15:44:52*

**[maven-release-plugin] prepare for next development iteration**


[cfaa4](https://github.com/jenkinsci/git-changelog-plugin/commit/cfaa443397962ac) Tomas Bjerre *2021-12-03 17:37:41*


## git-changelog-3.14 (2021-12-03)

### Features

-  Support bearer authorization to Jira ([65aea](https://github.com/jenkinsci/git-changelog-plugin/commit/65aeab5eb2526ca) Lumír Návrat)  
-  Support bearer authorization to Jira ([72de2](https://github.com/jenkinsci/git-changelog-plugin/commit/72de260b3f68850) Lumír Návrat)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.14**


[8c59c](https://github.com/jenkinsci/git-changelog-plugin/commit/8c59cf2cf08bf01) Tomas Bjerre *2021-12-03 17:36:20*

**stepping lib version**


[66585](https://github.com/jenkinsci/git-changelog-plugin/commit/665850a85c3a0e8) Tomas Bjerre *2021-12-03 17:34:43*

**Merge pull request #64 from rimuln/feature/13**

* feat: Support bearer authorization to Jira 

[834de](https://github.com/jenkinsci/git-changelog-plugin/commit/834defbcaec2582) Tomas Bjerre *2021-12-03 17:31:02*

**[maven-release-plugin] prepare for next development iteration**


[a7ca8](https://github.com/jenkinsci/git-changelog-plugin/commit/a7ca865c7ae7d93) Tomas Bjerre *2021-10-17 15:32:10*


## git-changelog-3.13 (2021-10-17)

### Features

-  only step patch if matching pattern ([a78a0](https://github.com/jenkinsci/git-changelog-plugin/commit/a78a06f23bf6b44) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.13**


[f2cbc](https://github.com/jenkinsci/git-changelog-plugin/commit/f2cbc78f42e010d) Tomas Bjerre *2021-10-17 15:30:55*

**[maven-release-plugin] prepare for next development iteration**


[38f9c](https://github.com/jenkinsci/git-changelog-plugin/commit/38f9c1eb26ac6c0) Tomas Bjerre *2021-10-06 16:14:35*


## git-changelog-3.12 (2021-10-06)

### Bug Fixes

-  NotSerializableException ([c59b6](https://github.com/jenkinsci/git-changelog-plugin/commit/c59b6cc1cbd3fc3) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.12**


[7ad8e](https://github.com/jenkinsci/git-changelog-plugin/commit/7ad8e40e2d83285) Tomas Bjerre *2021-10-06 16:13:17*

**[maven-release-plugin] prepare for next development iteration**


[e6c6f](https://github.com/jenkinsci/git-changelog-plugin/commit/e6c6fc9f79c1d9a) Tomas Bjerre *2021-07-16 07:21:48*


## git-changelog-3.11 (2021-07-16)

### Features

-  getNextSemanticVersionStep ([f7bd0](https://github.com/jenkinsci/git-changelog-plugin/commit/f7bd0dbd91d669f) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.11**


[04570](https://github.com/jenkinsci/git-changelog-plugin/commit/045707c3cde895e) Tomas Bjerre *2021-07-16 07:20:35*

**[maven-release-plugin] prepare for next development iteration**


[a7061](https://github.com/jenkinsci/git-changelog-plugin/commit/a7061d9eac1d14a) Tomas Bjerre *2021-06-17 16:43:48*


## git-changelog-3.10 (2021-06-17)

### Bug Fixes

-  read template from file ([b115c](https://github.com/jenkinsci/git-changelog-plugin/commit/b115c8e51bb7cd5) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.10**


[19ba2](https://github.com/jenkinsci/git-changelog-plugin/commit/19ba27aa1d91016) Tomas Bjerre *2021-06-17 16:42:17*

**[maven-release-plugin] prepare for next development iteration**


[3450b](https://github.com/jenkinsci/git-changelog-plugin/commit/3450b5e76beedd5) Tomas Bjerre *2021-06-16 16:35:40*


## git-changelog-3.9 (2021-06-16)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.9**


[f663c](https://github.com/jenkinsci/git-changelog-plugin/commit/f663cdbcffb3eda) Tomas Bjerre *2021-06-16 16:34:06*

**[maven-release-plugin] prepare for next development iteration**


[dc0ef](https://github.com/jenkinsci/git-changelog-plugin/commit/dc0efc33de319f0) Tomas Bjerre *2021-06-11 18:26:54*


## git-changelog-3.8 (2021-06-11)

### Bug Fixes

-  adding default changelog template jenkinsci/git-changelog-plugin#58 ([b0caf](https://github.com/jenkinsci/git-changelog-plugin/commit/b0caf1bbdda6135) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.8**


[dc858](https://github.com/jenkinsci/git-changelog-plugin/commit/dc8589c9d02ffb2) Tomas Bjerre *2021-06-11 18:25:24*

**[maven-release-plugin] prepare for next development iteration**


[5529e](https://github.com/jenkinsci/git-changelog-plugin/commit/5529edba42d1f9a) Tomas Bjerre *2021-06-09 17:20:56*


## git-changelog-3.7 (2021-06-09)

### Bug Fixes

-  semantic version stepping ([13b94](https://github.com/jenkinsci/git-changelog-plugin/commit/13b944095404eb3) Tomas Bjerre)  
-  semantic version stepping ([bc327](https://github.com/jenkinsci/git-changelog-plugin/commit/bc327d46c5511c2) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.7**


[1e752](https://github.com/jenkinsci/git-changelog-plugin/commit/1e752b59d05b040) Tomas Bjerre *2021-06-09 17:19:24*

**[maven-release-plugin] prepare for next development iteration**


[d41c8](https://github.com/jenkinsci/git-changelog-plugin/commit/d41c80f797df9fa) Tomas Bjerre *2021-06-09 15:01:23*


## git-changelog-3.6 (2021-06-09)

### Bug Fixes

-  NPE when given file has no parent ([de484](https://github.com/jenkinsci/git-changelog-plugin/commit/de484ffbcfb0614) Tomas Bjerre)  
-  NPE when given file has no parent ([38cce](https://github.com/jenkinsci/git-changelog-plugin/commit/38cce00da0b8104) Tomas Bjerre)  
-  when file was in a new folder, it created folder ([80f92](https://github.com/jenkinsci/git-changelog-plugin/commit/80f92d95bbc25b8) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.6**


[a50b0](https://github.com/jenkinsci/git-changelog-plugin/commit/a50b01f871e6a9b) Tomas Bjerre *2021-06-09 14:59:45*

**[maven-release-plugin] prepare for next development iteration**


[57a6c](https://github.com/jenkinsci/git-changelog-plugin/commit/57a6caf3228d4f8) Tomas Bjerre *2021-06-05 04:17:21*


## git-changelog-3.5 (2021-06-05)

### Features

-  more helpers ([11949](https://github.com/jenkinsci/git-changelog-plugin/commit/11949614b228831) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.5**


[1e622](https://github.com/jenkinsci/git-changelog-plugin/commit/1e6229725fb4e4a) Tomas Bjerre *2021-06-05 04:16:13*

**[maven-release-plugin] prepare for next development iteration**


[78d74](https://github.com/jenkinsci/git-changelog-plugin/commit/78d740e2b0f96d7) Tomas Bjerre *2021-06-05 04:04:19*


## git-changelog-3.4 (2021-06-05)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.4**


[49b5d](https://github.com/jenkinsci/git-changelog-plugin/commit/49b5d493528461b) Tomas Bjerre *2021-06-05 04:03:11*

**[maven-release-plugin] prepare for next development iteration**


[408e8](https://github.com/jenkinsci/git-changelog-plugin/commit/408e8e6e5653bf2) Tomas Bjerre *2021-05-27 19:09:45*


## git-changelog-3.3 (2021-05-27)

### Features

-  support conventional commits ([a90ee](https://github.com/jenkinsci/git-changelog-plugin/commit/a90ee202c98da56) Tomas Bjerre)  

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.3**


[000a1](https://github.com/jenkinsci/git-changelog-plugin/commit/000a181d362faa7) Tomas Bjerre *2021-05-27 19:08:26*

**[maven-release-plugin] prepare for next development iteration**


[a166c](https://github.com/jenkinsci/git-changelog-plugin/commit/a166c5f9d97096f) Tomas Bjerre *2021-03-29 16:01:07*


## git-changelog-3.2 (2021-03-29)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.2**


[57c53](https://github.com/jenkinsci/git-changelog-plugin/commit/57c5385eeb8b651) Tomas Bjerre *2021-03-29 15:59:50*

**pretty printing output JENKINS-65252**

* Avoiding additional linebreaks and whitepsaces: 
* https://github.com/tomasbjerre/git-changelog-lib/commit/bea18ab90db148c 

[ca122](https://github.com/jenkinsci/git-changelog-plugin/commit/ca1221a23a65946) Tomas Bjerre *2021-03-29 15:52:06*

**[maven-release-plugin] prepare for next development iteration**


[09365](https://github.com/jenkinsci/git-changelog-plugin/commit/093650a92ac68a0) Tomas Bjerre *2021-01-18 17:37:46*


## git-changelog-3.1 (2021-01-18)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.1**


[7d171](https://github.com/jenkinsci/git-changelog-plugin/commit/7d17141e9491e51) Tomas Bjerre *2021-01-18 17:36:30*

**Removing default ignore filter on message**


[2a318](https://github.com/jenkinsci/git-changelog-plugin/commit/2a318eb88506081) Tomas Bjerre *2021-01-18 17:35:02*

**Cleanup**


[9833c](https://github.com/jenkinsci/git-changelog-plugin/commit/9833cb3d18e12b7) Tomas Bjerre *2020-10-28 18:45:10*

**Merge pull request #52 from nwton/fixup_docker_images**

* Hacktoberfest - Rename jenkins/jnlp-slave -&gt; jenkins/inbound-agent 

[f3927](https://github.com/jenkinsci/git-changelog-plugin/commit/f3927c052f021e3) Tomas Bjerre *2020-10-18 04:00:29*

**Rename jenkins/jnlp-slave -> jenkins/inbound-agent**


[46182](https://github.com/jenkinsci/git-changelog-plugin/commit/4618258d114168c) Sergey Slabnov *2020-10-17 20:44:56*

**[maven-release-plugin] prepare for next development iteration**


[ad090](https://github.com/jenkinsci/git-changelog-plugin/commit/ad09002e0e64d69) Tomas Bjerre *2020-05-29 05:14:11*


## git-changelog-3.0 (2020-05-29)

### Other changes

**[maven-release-plugin] prepare release git-changelog-3.0**


[932a6](https://github.com/jenkinsci/git-changelog-plugin/commit/932a68c37afc6b3) Tomas Bjerre *2020-05-29 05:12:53*

**Merge pull request #47 from jenkinsci/feature/removing-git-changelog**

* Removing git changelog 

[16269](https://github.com/jenkinsci/git-changelog-plugin/commit/16269efb76a8fb5) Tomas Bjerre *2020-05-29 05:05:32*

**removing git-changelog #41**


[19adf](https://github.com/jenkinsci/git-changelog-plugin/commit/19adf92d004aa3b) Tomas Bjerre *2020-05-27 14:33:14*

**[maven-release-plugin] prepare for next development iteration**


[875bc](https://github.com/jenkinsci/git-changelog-plugin/commit/875bc2694509add) Tomas Bjerre *2020-04-21 17:12:15*


## git-changelog-2.23 (2020-04-21)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.23**


[7fe1c](https://github.com/jenkinsci/git-changelog-plugin/commit/7fe1c18ad465204) Tomas Bjerre *2020-04-21 17:10:55*

**Correcting regression from #42 reported in #44**


[45a54](https://github.com/jenkinsci/git-changelog-plugin/commit/45a547887c386f8) Tomas Bjerre *2020-04-21 17:09:55*

**[maven-release-plugin] prepare for next development iteration**


[9be9e](https://github.com/jenkinsci/git-changelog-plugin/commit/9be9e51a15c6e04) Tomas Bjerre *2020-04-16 15:03:30*


## git-changelog-2.22 (2020-04-16)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.22**


[cf07c](https://github.com/jenkinsci/git-changelog-plugin/commit/cf07cbcda6ec369) Tomas Bjerre *2020-04-16 15:02:12*

**doc**


[f6bdd](https://github.com/jenkinsci/git-changelog-plugin/commit/f6bdde07d13c32d) Tomas Bjerre *2020-04-16 15:01:21*

**Merge pull request #42 from nemui/JiraApiToken**

* add support for jira api token 

[4c823](https://github.com/jenkinsci/git-changelog-plugin/commit/4c8235db8f6fe3c) Tomas Bjerre *2020-04-16 14:36:23*

**update changelog-lib version**


[42df3](https://github.com/jenkinsci/git-changelog-plugin/commit/42df33ba6bc2d71) Dmitry Mamchur *2020-04-14 07:55:20*

**add support for jira api token**


[a97bd](https://github.com/jenkinsci/git-changelog-plugin/commit/a97bdf3e006485c) Dmitry Mamchur *2020-04-10 10:57:42*

**[maven-release-plugin] prepare for next development iteration**


[8411d](https://github.com/jenkinsci/git-changelog-plugin/commit/8411dd626dce9bd) Tomas Bjerre *2019-11-08 14:41:47*


## git-changelog-2.21 (2019-11-08)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.21**


[c74ca](https://github.com/jenkinsci/git-changelog-plugin/commit/c74ca00497f055e) Tomas Bjerre *2019-11-08 14:39:40*

**Removing Jira credentials from log #38**


[c1a95](https://github.com/jenkinsci/git-changelog-plugin/commit/c1a9528c07bd369) Tomas Bjerre *2019-11-08 14:37:42*

**[maven-release-plugin] prepare for next development iteration**


[3d33d](https://github.com/jenkinsci/git-changelog-plugin/commit/3d33d00adf82bd3) Tomas Bjerre *2019-10-24 18:36:59*


## git-changelog-2.20 (2019-10-24)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.20**


[889cd](https://github.com/jenkinsci/git-changelog-plugin/commit/889cd3a40025a0b) Tomas Bjerre *2019-10-24 18:35:46*

**Setting URL to README.md to update plugins.jenkins.io**


[9644e](https://github.com/jenkinsci/git-changelog-plugin/commit/9644e04038d0234) Tomas Bjerre *2019-10-24 18:34:53*

**Merge pull request #36 from jenkinsci/feature/taking-care-of-some-sca**

* Taking care of some SCA findings 

[1f015](https://github.com/jenkinsci/git-changelog-plugin/commit/1f015dea56ac35d) Tomas Bjerre *2019-10-14 16:32:27*

**Taking care of some SCA findings**


[7cbd2](https://github.com/jenkinsci/git-changelog-plugin/commit/7cbd27ba3fd5300) Tomas Bjerre *2019-10-14 16:29:15*

**Create FUNDING.yml**


[a66ed](https://github.com/jenkinsci/git-changelog-plugin/commit/a66ed818f4aa726) Tomas Bjerre *2019-09-28 06:51:47*

**[maven-release-plugin] prepare for next development iteration**


[42fc0](https://github.com/jenkinsci/git-changelog-plugin/commit/42fc029418e3f63) Tomas Bjerre *2019-09-14 05:44:03*


## git-changelog-2.19 (2019-09-14)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.19**


[a55c4](https://github.com/jenkinsci/git-changelog-plugin/commit/a55c4dfa337180c) Tomas Bjerre *2019-09-14 05:42:52*

**Removing raw GitLab/GitHub tokens and forcing credentials**

* SECURITY-1574 

[305e8](https://github.com/jenkinsci/git-changelog-plugin/commit/305e80d8b0eb972) Tomas Bjerre *2019-09-14 05:41:26*

**[maven-release-plugin] prepare for next development iteration**


[6a78e](https://github.com/jenkinsci/git-changelog-plugin/commit/6a78e50e15c2090) Tomas Bjerre *2019-09-13 18:26:56*


## git-changelog-2.18 (2019-09-13)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.18**


[ea98e](https://github.com/jenkinsci/git-changelog-plugin/commit/ea98e742225ad89) Tomas Bjerre *2019-09-13 18:25:42*

**Remving raw Jira username/password and forcing credentials**

* Also removing MediaWiki support. Because of security reasons in combination with, probably, few users. There should probably be another MediaWiki publisher plugin to do that. 
* SECURITY-1574 

[35624](https://github.com/jenkinsci/git-changelog-plugin/commit/356243aa6d3f6ad) Tomas Bjerre *2019-09-13 18:24:36*

**doc**


[3ac4b](https://github.com/jenkinsci/git-changelog-plugin/commit/3ac4b9b7b25e2d5) Tomas Bjerre *2019-06-15 12:36:10*

**[maven-release-plugin] prepare for next development iteration**


[c09a0](https://github.com/jenkinsci/git-changelog-plugin/commit/c09a0ebe00cf698) Tomas Bjerre *2019-06-11 17:10:27*


## git-changelog-2.17 (2019-06-11)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.17**


[ec4b2](https://github.com/jenkinsci/git-changelog-plugin/commit/ec4b2a6a5610663) Tomas Bjerre *2019-06-11 17:09:02*

**Removing dependency on javax.xml #34**


[f5932](https://github.com/jenkinsci/git-changelog-plugin/commit/f59327b9ff09fa2) Tomas Bjerre *2019-06-11 17:08:11*

**[maven-release-plugin] prepare for next development iteration**


[e1fe9](https://github.com/jenkinsci/git-changelog-plugin/commit/e1fe9cd828b3d40) Tomas Bjerre *2019-02-16 17:19:20*


## git-changelog-2.16 (2019-02-16)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.16**


[89c12](https://github.com/jenkinsci/git-changelog-plugin/commit/89c1272cf0e80a8) Tomas Bjerre *2019-02-16 17:18:07*

**Allowing JSONArray #32**


[57c7c](https://github.com/jenkinsci/git-changelog-plugin/commit/57c7c06db0c06c2) Tomas Bjerre *2019-02-16 17:17:03*

**Doc**


[82bc9](https://github.com/jenkinsci/git-changelog-plugin/commit/82bc9553431df8f) Tomas Bjerre *2019-02-08 19:00:56*

**[maven-release-plugin] prepare for next development iteration**


[cbf27](https://github.com/jenkinsci/git-changelog-plugin/commit/cbf276bdcda6e8b) Tomas Bjerre *2019-01-08 18:36:05*


## git-changelog-2.15 (2019-01-08)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.15**


[31a5b](https://github.com/jenkinsci/git-changelog-plugin/commit/31a5bb97907b66d) Tomas Bjerre *2019-01-08 18:34:52*

**Jira linked issues**


[770e2](https://github.com/jenkinsci/git-changelog-plugin/commit/770e243895faa98) Tomas Bjerre *2019-01-08 18:34:01*

**Merge pull request #30 from darxriggs/code-cleanup**

* Code Improvements 

[3eddc](https://github.com/jenkinsci/git-changelog-plugin/commit/3eddc7a1764f3a7) Tomas Bjerre *2018-10-30 05:01:32*

**Upgrade to latest parent pom**


[ea316](https://github.com/jenkinsci/git-changelog-plugin/commit/ea316d3edb5978d) René Scheibe *2018-10-29 22:03:24*

**Replace Guava with JDK functionality**


[e06ec](https://github.com/jenkinsci/git-changelog-plugin/commit/e06ec581cc16774) René Scheibe *2018-10-29 22:03:24*

**Inline redundant variables**


[de51c](https://github.com/jenkinsci/git-changelog-plugin/commit/de51cbdf5b2b76d) René Scheibe *2018-10-29 22:03:24*

**Fix dangling JavaDoc**


[9e933](https://github.com/jenkinsci/git-changelog-plugin/commit/9e933e5f332e006) René Scheibe *2018-10-29 22:03:24*

**Use HTTPS for Jenkins repository**


[92bce](https://github.com/jenkinsci/git-changelog-plugin/commit/92bceb1c6a2107e) René Scheibe *2018-10-29 22:03:24*

**Remove unnecessary return statement**

* That&#x27;s anyway the last statement in the method. 

[556ac](https://github.com/jenkinsci/git-changelog-plugin/commit/556ac7358c15aec) René Scheibe *2018-10-29 22:03:24*

**Use diamond operator to reduce type duplication**


[4e0e0](https://github.com/jenkinsci/git-changelog-plugin/commit/4e0e074ee78acd7) René Scheibe *2018-10-29 22:03:24*

**Use the StringBuilder properly**


[4b515](https://github.com/jenkinsci/git-changelog-plugin/commit/4b515b89105cd59) René Scheibe *2018-10-29 22:03:24*

**Fix typos**


[aeed8](https://github.com/jenkinsci/git-changelog-plugin/commit/aeed80ce46e3da1) René Scheibe *2018-10-29 22:03:23*

**[maven-release-plugin] prepare for next development iteration**


[fd3af](https://github.com/jenkinsci/git-changelog-plugin/commit/fd3af142b484116) Tomas Bjerre *2018-10-27 17:56:30*


## git-changelog-2.14 (2018-10-27)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.14**


[c41a4](https://github.com/jenkinsci/git-changelog-plugin/commit/c41a4cd65a853e7) Tomas Bjerre *2018-10-27 17:55:03*

**Correcting GitLab integration after upgrade**


[19855](https://github.com/jenkinsci/git-changelog-plugin/commit/19855ff830a92c1) Tomas Bjerre *2018-10-27 17:54:09*

**[maven-release-plugin] prepare for next development iteration**


[a7fe3](https://github.com/jenkinsci/git-changelog-plugin/commit/a7fe3f6feb99cf8) Tomas Bjerre *2018-10-27 16:38:51*


## git-changelog-2.13 (2018-10-27)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.13**


[c5760](https://github.com/jenkinsci/git-changelog-plugin/commit/c5760690decb706) Tomas Bjerre *2018-10-27 16:37:25*

**GitLab API v4**


[07b66](https://github.com/jenkinsci/git-changelog-plugin/commit/07b66942922a16c) Tomas Bjerre *2018-10-27 16:36:26*

**[maven-release-plugin] prepare for next development iteration**


[83cc8](https://github.com/jenkinsci/git-changelog-plugin/commit/83cc84d96899c33) Tomas Bjerre *2018-10-27 06:13:50*


## git-changelog-2.12 (2018-10-27)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.12**


[a5efc](https://github.com/jenkinsci/git-changelog-plugin/commit/a5efca4e94a8206) Tomas Bjerre *2018-10-27 06:12:30*

**isJira, isGitHub...**


[2c4ec](https://github.com/jenkinsci/git-changelog-plugin/commit/2c4ec6476c77cd9) Tomas Bjerre *2018-10-27 06:11:34*

**Using escape-by-default true and out to indicate it is intended and safe**


[32a61](https://github.com/jenkinsci/git-changelog-plugin/commit/32a61fb9a7cf741) Tomas Bjerre *2018-09-25 17:48:19*

**[maven-release-plugin] prepare for next development iteration**


[baf96](https://github.com/jenkinsci/git-changelog-plugin/commit/baf966905a33705) Tomas Bjerre *2018-09-25 15:36:59*


## git-changelog-2.11 (2018-09-25)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.11**


[7e799](https://github.com/jenkinsci/git-changelog-plugin/commit/7e79938b17a4172) Tomas Bjerre *2018-09-25 15:30:02*

**Adding release script**


[2d98c](https://github.com/jenkinsci/git-changelog-plugin/commit/2d98c6729136d18) Tomas Bjerre *2018-09-25 15:29:16*

**Re-enabling HTML on summary page #29**


[7dd2e](https://github.com/jenkinsci/git-changelog-plugin/commit/7dd2e78895f7102) Tomas Bjerre *2018-09-25 15:24:40*

**Cleaning pom**


[5593c](https://github.com/jenkinsci/git-changelog-plugin/commit/5593c2ecac6826b) Tomas Bjerre *2018-09-25 15:23:30*

**Automatically stepping dependencies**


[1690b](https://github.com/jenkinsci/git-changelog-plugin/commit/1690bdbe6e74b22) Tomas Bjerre *2018-09-23 18:59:07*

**[maven-release-plugin] prepare for next development iteration**


[e2cd8](https://github.com/jenkinsci/git-changelog-plugin/commit/e2cd86cb592673d) Tomas Bjerre *2018-09-13 19:10:34*


## git-changelog-2.10 (2018-09-13)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.10**


[29846](https://github.com/jenkinsci/git-changelog-plugin/commit/298467b94eb884f) Tomas Bjerre *2018-09-13 19:08:56*

**Whitelisting context methods #27**


[cc77a](https://github.com/jenkinsci/git-changelog-plugin/commit/cc77add3abbf6ab) Tomas Bjerre *2018-09-13 19:07:40*

**doc**


[fea28](https://github.com/jenkinsci/git-changelog-plugin/commit/fea28267aa2e871) Tomas Bjerre *2018-09-13 15:47:05*

**[maven-release-plugin] prepare for next development iteration**


[4b410](https://github.com/jenkinsci/git-changelog-plugin/commit/4b410da5696035b) Tomas Bjerre *2018-09-13 07:25:26*


## git-changelog-2.9 (2018-09-13)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.9**


[87985](https://github.com/jenkinsci/git-changelog-plugin/commit/879850e408b22b4) Tomas Bjerre *2018-09-13 07:24:05*

**git-changelog-lib 1.82**


[bda19](https://github.com/jenkinsci/git-changelog-plugin/commit/bda19353f67c2c1) Tomas Bjerre *2018-09-13 07:23:10*

**[maven-release-plugin] prepare for next development iteration**


[c7ae2](https://github.com/jenkinsci/git-changelog-plugin/commit/c7ae294a3f07d71) Tomas Bjerre *2018-09-12 15:23:25*


## git-changelog-2.8 (2018-09-12)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.8**


[4dddd](https://github.com/jenkinsci/git-changelog-plugin/commit/4ddddec465546f1) Tomas Bjerre *2018-09-12 15:21:48*

**Correcting ownerName when dot in repo name #24**


[19cbb](https://github.com/jenkinsci/git-changelog-plugin/commit/19cbbc18b0ee958) Tomas Bjerre *2018-09-12 15:20:49*

**Updating fmt-maven-plugin**


[74790](https://github.com/jenkinsci/git-changelog-plugin/commit/74790d757ca6edd) Tomas Bjerre *2018-08-30 17:55:32*

**[maven-release-plugin] prepare for next development iteration**


[7e1f6](https://github.com/jenkinsci/git-changelog-plugin/commit/7e1f62229603fc0) Tomas Bjerre *2018-08-26 14:10:53*


## git-changelog-2.7 (2018-08-22)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.7**


[b1c58](https://github.com/jenkinsci/git-changelog-plugin/commit/b1c58db6de84b4e) Tomas Bjerre *2018-08-22 07:39:30*

**Escaping HTML to avoid XSS**

* This reverts the change from #11 and will no longer allow HTML on summary page. 

[a078e](https://github.com/jenkinsci/git-changelog-plugin/commit/a078e105107afe4) Tomas Bjerre *2018-08-22 07:34:30*

**Correcting license**


[ac4d8](https://github.com/jenkinsci/git-changelog-plugin/commit/ac4d87b241e836f) Tomas Bjerre *2018-06-21 17:20:08*

**[maven-release-plugin] prepare for next development iteration**


[3e00e](https://github.com/jenkinsci/git-changelog-plugin/commit/3e00e753d34ba50) Tomas Bjerre *2018-05-09 14:17:07*


## git-changelog-2.6 (2018-05-09)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.6**


[ba645](https://github.com/jenkinsci/git-changelog-plugin/commit/ba6454689276e55) Tomas Bjerre *2018-05-09 14:15:16*

**Not ignoring commits, unless pattern supplied #22**


[7f0c1](https://github.com/jenkinsci/git-changelog-plugin/commit/7f0c10b9fe43049) Tomas Bjerre *2018-05-09 14:14:25*

**[maven-release-plugin] prepare for next development iteration**


[6021c](https://github.com/jenkinsci/git-changelog-plugin/commit/6021c6b726a5107) Tomas Bjerre *2018-05-05 07:48:50*


## git-changelog-2.5 (2018-05-05)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.5**


[d149f](https://github.com/jenkinsci/git-changelog-plugin/commit/d149f8ff16c9079) Tomas Bjerre *2018-05-05 07:48:42*

**Closing connection to Jira**


[ff1a3](https://github.com/jenkinsci/git-changelog-plugin/commit/ff1a38d1e518756) Tomas Bjerre *2018-05-05 07:47:37*

**[maven-release-plugin] prepare for next development iteration**


[cc4e4](https://github.com/jenkinsci/git-changelog-plugin/commit/cc4e48005f2f813) Tomas Bjerre *2018-05-02 15:41:48*


## git-changelog-2.4 (2018-05-02)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.4**


[9bd97](https://github.com/jenkinsci/git-changelog-plugin/commit/9bd97acc78045b5) Tomas Bjerre *2018-05-02 15:37:05*

**Correcting snippet generator for custom issues #21**


[fb94b](https://github.com/jenkinsci/git-changelog-plugin/commit/fb94b6dc7cbb71e) Tomas Bjerre *2018-05-02 15:35:48*

**[maven-release-plugin] prepare for next development iteration**


[ebe9c](https://github.com/jenkinsci/git-changelog-plugin/commit/ebe9c49dcfcf2a8) Tomas Bjerre *2018-04-26 03:49:49*


## git-changelog-2.3 (2018-04-26)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.3**


[35358](https://github.com/jenkinsci/git-changelog-plugin/commit/353584a55d92005) Tomas Bjerre *2018-04-26 03:49:40*

**JENKINS-50990 Adding ClassFilter for changelog**


[ce8bc](https://github.com/jenkinsci/git-changelog-plugin/commit/ce8bc9268fe79dc) Tomas Bjerre *2018-04-26 03:48:28*

**[maven-release-plugin] prepare for next development iteration**


[33e7d](https://github.com/jenkinsci/git-changelog-plugin/commit/33e7d84a8e8fe6c) Tomas Bjerre *2018-04-23 18:17:52*


## git-changelog-2.2 (2018-04-23)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.2**


[2d9a2](https://github.com/jenkinsci/git-changelog-plugin/commit/2d9a28c0317f3c7) Tomas Bjerre *2018-04-23 18:13:13*

**Second correction file path on remote agents #20**


[9fef4](https://github.com/jenkinsci/git-changelog-plugin/commit/9fef4f13ba59f15) Tomas Bjerre *2018-04-23 18:12:17*

**[maven-release-plugin] prepare for next development iteration**


[14873](https://github.com/jenkinsci/git-changelog-plugin/commit/14873cbac6dbad1) Tomas Bjerre *2018-04-23 14:03:11*


## git-changelog-2.1 (2018-04-23)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.1**


[5555f](https://github.com/jenkinsci/git-changelog-plugin/commit/5555fd04f81fc36) Tomas Bjerre *2018-04-23 14:02:57*

**Correct file path on remote agents #20**


[a8981](https://github.com/jenkinsci/git-changelog-plugin/commit/a8981abb64c1762) Tomas Bjerre *2018-04-23 14:02:08*

**[maven-release-plugin] prepare for next development iteration**


[51d7b](https://github.com/jenkinsci/git-changelog-plugin/commit/51d7bd7ccc76853) Tomas Bjerre *2018-04-21 13:41:31*


## git-changelog-2.0 (2018-04-19)

### Other changes

**[maven-release-plugin] prepare release git-changelog-2.0**


[aca41](https://github.com/jenkinsci/git-changelog-plugin/commit/aca4193c010b3c8) Tomas Bjerre *2018-04-19 18:27:08*

**Adding steps #18**


[62f0e](https://github.com/jenkinsci/git-changelog-plugin/commit/62f0e8639e8913a) Tomas Bjerre *2018-04-19 18:26:18*

**Cleaning pom**


[38fcc](https://github.com/jenkinsci/git-changelog-plugin/commit/38fcc24e0bb0834) Tomas Bjerre *2018-01-28 16:50:58*

**Doc**


[bdf9b](https://github.com/jenkinsci/git-changelog-plugin/commit/bdf9bd0eb52798c) Tomas Bjerre *2018-01-13 21:09:09*

**[maven-release-plugin] prepare for next development iteration**


[157d8](https://github.com/jenkinsci/git-changelog-plugin/commit/157d816368dea65) Tomas Bjerre *2018-01-10 16:30:48*


## git-changelog-1.57 (2018-01-09)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.57**


[fdf2f](https://github.com/jenkinsci/git-changelog-plugin/commit/fdf2fc0a450e7d9) Tomas Bjerre *2018-01-09 21:38:57*

**Removing faulty error check from file creation**

* mkdirs will return false if the dir already exists. So false here is not an error! 

[1a46e](https://github.com/jenkinsci/git-changelog-plugin/commit/1a46e41f521dbc3) Tomas Bjerre *2018-01-09 21:37:25*

**[maven-release-plugin] prepare for next development iteration**


[ae90f](https://github.com/jenkinsci/git-changelog-plugin/commit/ae90fdcd2cbd594) Tomas Bjerre *2018-01-09 21:05:19*


## git-changelog-1.56 (2018-01-09)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.56**


[ac39d](https://github.com/jenkinsci/git-changelog-plugin/commit/ac39db71c92790b) Tomas Bjerre *2018-01-09 21:03:25*

**Removing state from GitHub Client**

* The client was created once, with one API, and kept for all future invcations. So that if a changelog was created for one repo (A) and then for a repo (B), then B would use the API from A. Resulting in wrong issue information in B. 

[25770](https://github.com/jenkinsci/git-changelog-plugin/commit/25770b069f3f93a) Tomas Bjerre *2018-01-09 21:02:28*

**[maven-release-plugin] prepare for next development iteration**


[90c1e](https://github.com/jenkinsci/git-changelog-plugin/commit/90c1e0e8b9aecb0) Tomas Bjerre *2018-01-07 09:36:51*


## git-changelog-1.55 (2018-01-07)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.55**


[f97ef](https://github.com/jenkinsci/git-changelog-plugin/commit/f97ef2932d01f45) Tomas Bjerre *2018-01-07 09:30:58*

**Making config attributes optional**

* This enables smaller pipeline scripts. 

[9de7b](https://github.com/jenkinsci/git-changelog-plugin/commit/9de7b11bd949ebe) Tomas Bjerre *2018-01-07 09:29:25*

**Doc**


[b4d7c](https://github.com/jenkinsci/git-changelog-plugin/commit/b4d7ca00198a193) Tomas Bjerre *2018-01-05 10:31:48*

**[maven-release-plugin] prepare for next development iteration**


[62553](https://github.com/jenkinsci/git-changelog-plugin/commit/62553445e38e95d) Tomas Bjerre *2017-12-30 20:53:37*


## git-changelog-1.54 (2017-12-30)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.54**


[3ff8d](https://github.com/jenkinsci/git-changelog-plugin/commit/3ff8d6eac2a1be9) Tomas Bjerre *2017-12-30 20:50:44*

**Closing RevWalk JENKINS-19994 #15**


[4dd0b](https://github.com/jenkinsci/git-changelog-plugin/commit/4dd0b1c8a82edeb) Tomas Bjerre *2017-12-30 20:49:37*

**Violations Maven Plugin**


[a7baa](https://github.com/jenkinsci/git-changelog-plugin/commit/a7baaeeac3b76fb) Tomas Bjerre *2017-12-25 19:31:55*

**Doc**


[d55e5](https://github.com/jenkinsci/git-changelog-plugin/commit/d55e599e6056ec5) Tomas Bjerre *2017-12-19 12:39:52*

**[maven-release-plugin] prepare for next development iteration**


[17771](https://github.com/jenkinsci/git-changelog-plugin/commit/177714f5d3428e5) Tomas Bjerre *2017-12-19 12:37:31*


## git-changelog-1.53 (2017-12-19)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.53**


[a21db](https://github.com/jenkinsci/git-changelog-plugin/commit/a21db9d9b9f874b) Tomas Bjerre *2017-12-19 12:37:19*

**Updating lib from 1.72 to 1.76**

* Adding support for Jira Issue Description 
* Avoid fetching from integrations if not used 
* Avoiding usage of Guava Objects 
* https://github.com/tomasbjerre/git-changelog-lib/blob/master/CHANGELOG.md 

[46b94](https://github.com/jenkinsci/git-changelog-plugin/commit/46b94f93fbde081) Tomas Bjerre *2017-12-19 12:34:23*

**[maven-release-plugin] prepare for next development iteration**


[cbb5c](https://github.com/jenkinsci/git-changelog-plugin/commit/cbb5cefa169b659) Tomas Bjerre *2017-09-03 09:29:49*


## git-changelog-1.52 (2017-09-03)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.52**


[e5e5c](https://github.com/jenkinsci/git-changelog-plugin/commit/e5e5c96eafc8f7e) Tomas Bjerre *2017-09-03 09:29:41*

**Allowing edit config after created by DSL**

* Config page crashed on save after created by Job DSL. 
* Updating readme with new DSL. 
* Also changing MediaWiki integration to, hopefully, allow login. 

[ad8ca](https://github.com/jenkinsci/git-changelog-plugin/commit/ad8ca1e5149708c) Tomas Bjerre *2017-09-03 09:27:30*

**[maven-release-plugin] prepare for next development iteration**


[1a214](https://github.com/jenkinsci/git-changelog-plugin/commit/1a21490431be6e7) Tomas Bjerre *2017-07-25 18:33:40*


## git-changelog-1.51 (2017-07-25)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.51**


[38bad](https://github.com/jenkinsci/git-changelog-plugin/commit/38bad0b411545b0) Tomas Bjerre *2017-07-25 18:33:32*

**Lib 1.71**


[efc14](https://github.com/jenkinsci/git-changelog-plugin/commit/efc14adca3665f6) Tomas Bjerre *2017-07-25 18:32:35*

**doc**


[f64f2](https://github.com/jenkinsci/git-changelog-plugin/commit/f64f2fc00946994) Tomas Bjerre *2017-07-24 20:09:17*

**[maven-release-plugin] prepare for next development iteration**


[b036f](https://github.com/jenkinsci/git-changelog-plugin/commit/b036f520976c7ea) Tomas Bjerre *2017-07-24 20:07:12*


## git-changelog-1.50 (2017-07-24)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.50**


[f470d](https://github.com/jenkinsci/git-changelog-plugin/commit/f470da6fe59c65a) Tomas Bjerre *2017-07-24 20:07:05*

**Lib 1.70**


[9354d](https://github.com/jenkinsci/git-changelog-plugin/commit/9354d5ce2f8e6d4) Tomas Bjerre *2017-07-24 20:04:15*

**Cleaning**


[d8940](https://github.com/jenkinsci/git-changelog-plugin/commit/d894006b748fd76) Tomas Bjerre *2017-07-16 05:08:19*

**git-changelog-lib 1.69**


[00112](https://github.com/jenkinsci/git-changelog-plugin/commit/00112d32b80626e) Tomas Bjerre *2017-07-08 08:06:15*

**doc**


[91670](https://github.com/jenkinsci/git-changelog-plugin/commit/916703810a8e6fb) Tomas Bjerre *2017-04-14 09:28:13*

**[maven-release-plugin] prepare for next development iteration**


[3ee2a](https://github.com/jenkinsci/git-changelog-plugin/commit/3ee2a7e82cab695) Tomas Bjerre *2017-04-14 09:26:35*


## git-changelog-1.49 (2017-04-14)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.49**


[bc4be](https://github.com/jenkinsci/git-changelog-plugin/commit/bc4bede4031135b) Tomas Bjerre *2017-04-14 09:26:28*

**tag time added to tag model**


[c4d45](https://github.com/jenkinsci/git-changelog-plugin/commit/c4d45a1b4b4d3a6) Tomas Bjerre *2017-04-14 09:25:24*

**[maven-release-plugin] prepare for next development iteration**


[5be0f](https://github.com/jenkinsci/git-changelog-plugin/commit/5be0fcd2cebc53e) Tomas Bjerre *2017-03-29 15:17:55*


## git-changelog-1.48 (2017-03-29)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.48**


[0eacc](https://github.com/jenkinsci/git-changelog-plugin/commit/0eacc00f6ef4135) Tomas Bjerre *2017-03-29 15:17:48*

**Not escaping HTML in symmary #11**


[aa01e](https://github.com/jenkinsci/git-changelog-plugin/commit/aa01ee84af485a7) Tomas Bjerre *2017-03-29 15:15:21*

**doc**


[a2c4e](https://github.com/jenkinsci/git-changelog-plugin/commit/a2c4e7b2e984cef) Tomas Bjerre *2017-03-26 10:11:32*

**[maven-release-plugin] prepare for next development iteration**


[d40f2](https://github.com/jenkinsci/git-changelog-plugin/commit/d40f258509e0f2e) Tomas Bjerre *2017-03-26 10:10:01*


## git-changelog-1.47 (2017-03-26)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.47**


[cc7a7](https://github.com/jenkinsci/git-changelog-plugin/commit/cc7a7505b94eecc) Tomas Bjerre *2017-03-26 10:09:54*

**Using Credentials for Jira, GitHub and GitLab**


[41f0c](https://github.com/jenkinsci/git-changelog-plugin/commit/41f0c725b8360dc) Tomas Bjerre *2017-03-26 10:08:53*

**[maven-release-plugin] prepare for next development iteration**


[349e2](https://github.com/jenkinsci/git-changelog-plugin/commit/349e29346ec0055) Tomas Bjerre *2017-03-26 06:25:43*


## git-changelog-1.46 (2017-03-26)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.46**


[24170](https://github.com/jenkinsci/git-changelog-plugin/commit/241709248641395) Tomas Bjerre *2017-03-26 06:25:36*

**GitLab integration**


[f7964](https://github.com/jenkinsci/git-changelog-plugin/commit/f796401c6db7e54) Tomas Bjerre *2017-03-26 06:24:32*

**[maven-release-plugin] prepare for next development iteration**


[a6fb1](https://github.com/jenkinsci/git-changelog-plugin/commit/a6fb124e4cff2bc) Tomas Bjerre *2017-03-20 18:38:31*


## git-changelog-1.45 (2017-03-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.45**


[a9d08](https://github.com/jenkinsci/git-changelog-plugin/commit/a9d08c4bd25675f) Tomas Bjerre *2017-03-20 18:38:23*

**[maven-release-plugin] prepare for next development iteration**


[3acfd](https://github.com/jenkinsci/git-changelog-plugin/commit/3acfde3744573d9) Tomas Bjerre *2017-03-20 18:33:25*


## git-changelog-1.44 (2017-03-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.44**


[48f39](https://github.com/jenkinsci/git-changelog-plugin/commit/48f3994cc50c4df) Tomas Bjerre *2017-03-20 18:33:18*

**[maven-release-plugin] prepare for next development iteration**


[74530](https://github.com/jenkinsci/git-changelog-plugin/commit/7453044a600a312) Tomas Bjerre *2017-03-20 18:23:11*


## git-changelog-1.43 (2017-03-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.43**


[414e9](https://github.com/jenkinsci/git-changelog-plugin/commit/414e93a4df83fde) Tomas Bjerre *2017-03-20 18:23:02*

**Fix Jira labels**


[c279a](https://github.com/jenkinsci/git-changelog-plugin/commit/c279a303781cfb6) Tomas Bjerre *2017-03-20 18:21:47*

**[maven-release-plugin] prepare for next development iteration**


[f76c2](https://github.com/jenkinsci/git-changelog-plugin/commit/f76c279811bc299) Tomas Bjerre *2017-03-18 09:27:30*


## git-changelog-1.42 (2017-03-18)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.42**


[f0d9c](https://github.com/jenkinsci/git-changelog-plugin/commit/f0d9ca285a52a5b) Tomas Bjerre *2017-03-18 09:27:23*

**Git Changelog Lib 1.58 -> 1.64**

* Jira issueType and labels 
* GitHub labels 
* 10 seconds timeout to GitHub 

[e6208](https://github.com/jenkinsci/git-changelog-plugin/commit/e6208cf70e5dffa) Tomas Bjerre *2017-03-18 09:26:26*

**Google java code standard**


[3aae4](https://github.com/jenkinsci/git-changelog-plugin/commit/3aae4ffc9df122a) Tomas Bjerre *2017-03-17 16:24:33*

**Jenkinsfile and building with new plugin parent**


[3c3c0](https://github.com/jenkinsci/git-changelog-plugin/commit/3c3c013b8806032) Tomas Bjerre *2017-03-08 05:28:14*

**Adding changelog**


[74b7f](https://github.com/jenkinsci/git-changelog-plugin/commit/74b7f34abf558e1) Tomas Bjerre *2017-02-02 06:08:22*

**Adding example job DSL**


[54b06](https://github.com/jenkinsci/git-changelog-plugin/commit/54b06967637a1a3) Tomas Bjerre *2016-11-02 20:00:07*

**[maven-release-plugin] prepare for next development iteration**


[d2ff2](https://github.com/jenkinsci/git-changelog-plugin/commit/d2ff21e66421790) Tomas Bjerre *2016-11-01 19:33:13*


## git-changelog-1.41 (2016-11-01)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.41**


[61ea4](https://github.com/jenkinsci/git-changelog-plugin/commit/61ea4cf79b849b8) Tomas Bjerre *2016-11-01 19:32:57*

**Merge pull request #9 from Jerbell/bugfix/chooseFromReferenceAndToReference**

* Choose git ref or commit using job DSL 

[59395](https://github.com/jenkinsci/git-changelog-plugin/commit/5939531ecb7d512) Tomas Bjerre *2016-11-01 19:31:43*

**Fix bug that prevents you from setting up 'Choose from reference' and 'Choose to reference' through job DSL.**


[1a6d5](https://github.com/jenkinsci/git-changelog-plugin/commit/1a6d53f2a0cd74d) jbe30 *2016-11-01 15:11:21*

**[maven-release-plugin] prepare for next development iteration**


[c7b30](https://github.com/jenkinsci/git-changelog-plugin/commit/c7b30145447688d) Tomas Bjerre *2016-10-22 10:42:08*


## git-changelog-1.40 (2016-10-22)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.40**


[369c7](https://github.com/jenkinsci/git-changelog-plugin/commit/369c77de921e93b) Tomas Bjerre *2016-10-22 10:41:40*

**Adding annotation to context of tag**


[6f9fd](https://github.com/jenkinsci/git-changelog-plugin/commit/6f9fdbb0b3e6cfb) Tomas Bjerre *2016-10-22 10:39:49*

**[maven-release-plugin] prepare for next development iteration**


[dda66](https://github.com/jenkinsci/git-changelog-plugin/commit/dda66a32d3ca36f) Tomas Bjerre *2016-10-05 19:25:39*


## git-changelog-1.39 (2016-10-05)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.39**


[02e49](https://github.com/jenkinsci/git-changelog-plugin/commit/02e49d561c80b77) Tomas Bjerre *2016-10-05 19:25:17*

**Distribution management in pom**


[ce534](https://github.com/jenkinsci/git-changelog-plugin/commit/ce534819908bea1) Tomas Bjerre *2016-10-05 19:23:25*

**[maven-release-plugin] prepare for next development iteration**


[51f7a](https://github.com/jenkinsci/git-changelog-plugin/commit/51f7ad160925fcd) Tomas Bjerre *2016-10-05 18:48:18*


## git-changelog-1.38 (2016-10-05)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.38**


[67e35](https://github.com/jenkinsci/git-changelog-plugin/commit/67e351fdbafdae6) Tomas Bjerre *2016-10-05 18:48:00*

**Adding merge boolean to commits**


[aa1d9](https://github.com/jenkinsci/git-changelog-plugin/commit/aa1d9ebf2955ec0) Tomas Bjerre *2016-10-05 18:46:09*

**[maven-release-plugin] prepare for next development iteration**


[ca37f](https://github.com/jenkinsci/git-changelog-plugin/commit/ca37f65eca806c8) Tomas Bjerre *2016-08-11 15:22:16*


## git-changelog-1.37 (2016-08-11)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.37**


[183e8](https://github.com/jenkinsci/git-changelog-plugin/commit/183e89cfbd14ded) Tomas Bjerre *2016-08-11 15:21:54*

**Lib 1.56 correcting link to Jira**


[5db1d](https://github.com/jenkinsci/git-changelog-plugin/commit/5db1d44bb651f44) Tomas Bjerre *2016-08-11 15:01:50*

**[maven-release-plugin] prepare for next development iteration**


[d3991](https://github.com/jenkinsci/git-changelog-plugin/commit/d399177dea57d2a) Tomas Bjerre *2016-08-11 14:58:20*


## git-changelog-1.36 (2016-08-11)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.36**


[ac79e](https://github.com/jenkinsci/git-changelog-plugin/commit/ac79e3ef48d8e58) Tomas Bjerre *2016-08-11 14:58:00*

**[maven-release-plugin] prepare for next development iteration**


[2ceea](https://github.com/jenkinsci/git-changelog-plugin/commit/2ceea8df277377d) Tomas Bjerre *2016-08-10 18:19:31*


## git-changelog-1.35 (2016-08-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.35**


[693d4](https://github.com/jenkinsci/git-changelog-plugin/commit/693d4dde0b4921e) Tomas Bjerre *2016-08-10 18:19:15*

**[maven-release-plugin] prepare for next development iteration**


[b02d6](https://github.com/jenkinsci/git-changelog-plugin/commit/b02d605483f9112) Tomas Bjerre *2016-08-10 18:17:55*


## git-changelog-1.34 (2016-08-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.34**


[0662d](https://github.com/jenkinsci/git-changelog-plugin/commit/0662d863bbaa9a7) Tomas Bjerre *2016-08-10 18:17:34*

**Making it compatible with Job DSL and Pipeline Plugins #7**


[769c5](https://github.com/jenkinsci/git-changelog-plugin/commit/769c5291571bb48) Tomas Bjerre *2016-08-10 18:13:14*

**[maven-release-plugin] prepare for next development iteration**


[b4972](https://github.com/jenkinsci/git-changelog-plugin/commit/b497227324e2247) Tomas Bjerre *2016-08-02 18:17:07*


## git-changelog-1.33 (2016-08-02)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.33**


[2a1ff](https://github.com/jenkinsci/git-changelog-plugin/commit/2a1ff8146cda42a) Tomas Bjerre *2016-08-02 18:16:49*

**Using git-changelog-lib 1.55**

* Adds support for {{hashFull}} variable. 

[61b47](https://github.com/jenkinsci/git-changelog-plugin/commit/61b475a89eb6449) Tomas Bjerre *2016-08-02 18:15:56*

**[maven-release-plugin] prepare for next development iteration**


[08057](https://github.com/jenkinsci/git-changelog-plugin/commit/08057c3e8221521) Tomas Bjerre *2016-06-25 00:11:28*


## git-changelog-1.32 (2016-06-25)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.32**


[b29c5](https://github.com/jenkinsci/git-changelog-plugin/commit/b29c594df45f9d9) Tomas Bjerre *2016-06-25 00:11:12*

**Faster**


[010aa](https://github.com/jenkinsci/git-changelog-plugin/commit/010aaf5f2185e6f) Tomas Bjerre *2016-06-25 00:10:02*

**[maven-release-plugin] prepare for next development iteration**


[313f9](https://github.com/jenkinsci/git-changelog-plugin/commit/313f948b0d7fed6) Tomas Bjerre *2016-06-24 21:07:16*


## git-changelog-1.31 (2016-06-24)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.31**


[db26d](https://github.com/jenkinsci/git-changelog-plugin/commit/db26d2d22f7aaca) Tomas Bjerre *2016-06-24 21:06:55*

**Fixing merge commits... again...**


[46097](https://github.com/jenkinsci/git-changelog-plugin/commit/46097569efa4d34) Tomas Bjerre *2016-06-24 21:06:11*

**[maven-release-plugin] prepare for next development iteration**


[1b6b2](https://github.com/jenkinsci/git-changelog-plugin/commit/1b6b2dcc70f0df7) Tomas Bjerre *2016-06-24 13:00:46*


## git-changelog-1.30 (2016-06-24)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.30**


[c86ae](https://github.com/jenkinsci/git-changelog-plugin/commit/c86ae8ea6e824b4) Tomas Bjerre *2016-06-24 13:00:28*

**Better error message if ref not found**


[2f39f](https://github.com/jenkinsci/git-changelog-plugin/commit/2f39f9c9b3c01c0) Tomas Bjerre *2016-06-24 12:59:45*

**[maven-release-plugin] prepare for next development iteration**


[31cf7](https://github.com/jenkinsci/git-changelog-plugin/commit/31cf72533d698dc) Tomas Bjerre *2016-06-24 09:25:58*


## git-changelog-1.29 (2016-06-24)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.29**


[84c7f](https://github.com/jenkinsci/git-changelog-plugin/commit/84c7f895491483a) Tomas Bjerre *2016-06-24 09:25:39*

**Including commits from merges lib issue 49**


[05705](https://github.com/jenkinsci/git-changelog-plugin/commit/05705717d88a8e2) Tomas Bjerre *2016-06-24 09:24:38*

**Add idea files to gitignore**


[e6e12](https://github.com/jenkinsci/git-changelog-plugin/commit/e6e1294680c8152) Paul Wellner Bou *2016-06-09 08:55:43*

**[maven-release-plugin] prepare for next development iteration**


[5279f](https://github.com/jenkinsci/git-changelog-plugin/commit/5279f75396fc193) Paul Wellner Bou *2016-06-09 06:42:45*


## git-changelog-1.28 (2016-06-09)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.28**


[616e1](https://github.com/jenkinsci/git-changelog-plugin/commit/616e1da12fdc86f) Paul Wellner Bou *2016-06-09 06:42:41*

**Bump git-changelog version to 2.3**


[0452f](https://github.com/jenkinsci/git-changelog-plugin/commit/0452fb51452fc45) Paul Wellner Bou *2016-06-09 06:24:35*

**[maven-release-plugin] prepare for next development iteration**


[62cc8](https://github.com/jenkinsci/git-changelog-plugin/commit/62cc8798a630353) Tomas Bjerre *2016-06-02 18:38:08*


## git-changelog-1.27 (2016-06-02)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.27**


[3603d](https://github.com/jenkinsci/git-changelog-plugin/commit/3603d82aa871947) Tomas Bjerre *2016-06-02 18:37:52*

**Lib 1.49, finding first commit as parents from HEAD**


[24e53](https://github.com/jenkinsci/git-changelog-plugin/commit/24e53fa9da1cb9c) Tomas Bjerre *2016-06-02 18:37:09*

**[maven-release-plugin] prepare for next development iteration**


[30afb](https://github.com/jenkinsci/git-changelog-plugin/commit/30afb82809bdd91) Tomas Bjerre *2016-05-20 19:27:54*


## git-changelog-1.26 (2016-05-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.26**


[63fec](https://github.com/jenkinsci/git-changelog-plugin/commit/63fecdb650fe1c4) Tomas Bjerre *2016-05-20 19:27:39*

**[maven-release-plugin] prepare for next development iteration**


[8b09b](https://github.com/jenkinsci/git-changelog-plugin/commit/8b09b71d00493c2) Tomas Bjerre *2016-05-20 19:24:50*


## git-changelog-1.25 (2016-05-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.25**


[10cab](https://github.com/jenkinsci/git-changelog-plugin/commit/10cabfd8e722e01) Tomas Bjerre *2016-05-20 19:24:28*

**[maven-release-plugin] prepare for next development iteration**


[27d08](https://github.com/jenkinsci/git-changelog-plugin/commit/27d08f61735ee52) Tomas Bjerre *2016-05-20 19:21:17*


## git-changelog-1.24 (2016-05-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.24**


[6c1b5](https://github.com/jenkinsci/git-changelog-plugin/commit/6c1b58764ef8057) Tomas Bjerre *2016-05-20 19:20:41*

**Ignoring trailing slash in JIRA URL**


[1365d](https://github.com/jenkinsci/git-changelog-plugin/commit/1365da5ddff99c3) Tomas Bjerre *2016-05-20 19:19:29*

**[maven-release-plugin] prepare for next development iteration**


[25fb5](https://github.com/jenkinsci/git-changelog-plugin/commit/25fb5f497303464) Tomas Bjerre *2016-05-13 20:58:06*


## git-changelog-1.23 (2016-05-13)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.23**


[56fce](https://github.com/jenkinsci/git-changelog-plugin/commit/56fceb33a678d31) Tomas Bjerre *2016-05-13 20:57:49*

**Formatting code after merge of PR**


[03f05](https://github.com/jenkinsci/git-changelog-plugin/commit/03f05466c0c5912) Tomas Bjerre *2016-05-13 20:55:46*

**Merge pull request #4 from s3r3n3-1/master**

* add the ability to do a changelog in a subdirectory of the workspace 

[3d3b4](https://github.com/jenkinsci/git-changelog-plugin/commit/3d3b4763057a661) Tomas Bjerre *2016-05-13 20:38:22*

**add the ability to do a changelog in a subdirectory of the workspace**


[b89f8](https://github.com/jenkinsci/git-changelog-plugin/commit/b89f83a2c18c91a) marrein *2016-05-13 18:00:56*


## 1.22 (2016-04-13)

### Other changes

**[maven-release-plugin] prepare for next development iteration**


[b98da](https://github.com/jenkinsci/git-changelog-plugin/commit/b98da06fb6d5dca) Tomas Bjerre *2016-04-13 18:50:47*


## git-changelog-1.22 (2016-04-13)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.22**


[850bb](https://github.com/jenkinsci/git-changelog-plugin/commit/850bb9b573069d9) Tomas Bjerre *2016-04-13 18:50:30*

**Including correct commits + performance JENKINS-34156**

* Found major performance problem when sorting tags by commit time, fixed. 
* Now not following parents, unless *from* is merged into them. 

[10ebd](https://github.com/jenkinsci/git-changelog-plugin/commit/10ebd79f8643079) Tomas Bjerre *2016-04-13 18:48:14*

**[maven-release-plugin] prepare for next development iteration**


[968da](https://github.com/jenkinsci/git-changelog-plugin/commit/968da6fb4edc9e1) Tomas Bjerre *2016-04-12 18:42:06*


## git-changelog-1.21 (2016-04-12)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.21**


[52852](https://github.com/jenkinsci/git-changelog-plugin/commit/528524620df3943) Tomas Bjerre *2016-04-12 18:41:47*

**Improving default templates**


[b8610](https://github.com/jenkinsci/git-changelog-plugin/commit/b8610618439988f) Tomas Bjerre *2016-04-12 18:40:09*

**[maven-release-plugin] prepare for next development iteration**


[2d3a2](https://github.com/jenkinsci/git-changelog-plugin/commit/2d3a26f440f58dd) Tomas Bjerre *2016-04-12 18:05:54*


## git-changelog-1.20 (2016-04-12)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.20**


[dd4e8](https://github.com/jenkinsci/git-changelog-plugin/commit/dd4e8360deb947e) Tomas Bjerre *2016-04-12 18:05:39*

**Adding default values for templates**


[b22d4](https://github.com/jenkinsci/git-changelog-plugin/commit/b22d45e1c84bc63) Tomas Bjerre *2016-04-12 18:04:34*

**Better exception logging**


[63b1c](https://github.com/jenkinsci/git-changelog-plugin/commit/63b1c5c437e7199) Tomas Bjerre *2016-04-12 17:38:18*

**[maven-release-plugin] prepare for next development iteration**


[90a7d](https://github.com/jenkinsci/git-changelog-plugin/commit/90a7d422711b8c1) Tomas Bjerre *2016-04-12 17:08:06*


## git-changelog-1.19 (2016-04-12)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.19**


[a9f55](https://github.com/jenkinsci/git-changelog-plugin/commit/a9f55934e2a47e6) Tomas Bjerre *2016-04-12 17:07:50*

**JENKINS-34155 Support short SHA**


[49a39](https://github.com/jenkinsci/git-changelog-plugin/commit/49a392944c93766) Tomas Bjerre *2016-04-12 17:06:29*

**[maven-release-plugin] prepare for next development iteration**


[9dfac](https://github.com/jenkinsci/git-changelog-plugin/commit/9dfac7489868537) Tomas Bjerre *2016-04-10 18:26:54*


## git-changelog-1.18 (2016-04-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.18**


[07665](https://github.com/jenkinsci/git-changelog-plugin/commit/076655ff0712ad8) Tomas Bjerre *2016-04-10 18:25:44*

**Triggering build**


[d5b76](https://github.com/jenkinsci/git-changelog-plugin/commit/d5b769b283d849d) Tomas Bjerre *2016-04-10 17:41:13*

**[maven-release-plugin] prepare for next development iteration**


[82f03](https://github.com/jenkinsci/git-changelog-plugin/commit/82f03c121b0df9d) Tomas Bjerre *2016-04-10 09:19:17*


## git-changelog-1.17 (2016-04-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.17**


[901fe](https://github.com/jenkinsci/git-changelog-plugin/commit/901fea6021a1d9b) Tomas Bjerre *2016-04-10 09:19:02*

**Lib 1.43, Parsing commits, oldest first**


[cbc4f](https://github.com/jenkinsci/git-changelog-plugin/commit/cbc4f860b960018) Tomas Bjerre *2016-04-10 09:17:53*

**[maven-release-plugin] prepare for next development iteration**


[25473](https://github.com/jenkinsci/git-changelog-plugin/commit/25473b12f030d25) Tomas Bjerre *2016-04-10 08:59:55*


## git-changelog-1.16 (2016-04-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.16**


[27f1b](https://github.com/jenkinsci/git-changelog-plugin/commit/27f1b7320272a7d) Tomas Bjerre *2016-04-10 08:59:39*

**Lib 1.42, Parsing commits, oldest first**


[22d54](https://github.com/jenkinsci/git-changelog-plugin/commit/22d54d23a397e6f) Tomas Bjerre *2016-04-10 08:58:59*

**[maven-release-plugin] prepare for next development iteration**


[0dbb7](https://github.com/jenkinsci/git-changelog-plugin/commit/0dbb7e10b3e63b0) Tomas Bjerre *2016-04-09 20:33:52*


## git-changelog-1.15 (2016-04-09)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.15**


[407bd](https://github.com/jenkinsci/git-changelog-plugin/commit/407bd2478bd8098) Tomas Bjerre *2016-04-09 20:33:31*

**Lib 1.41, Commits added to correct tags**


[e2ccc](https://github.com/jenkinsci/git-changelog-plugin/commit/e2ccc5c0700a1fd) Tomas Bjerre *2016-04-09 20:32:07*

**[maven-release-plugin] prepare for next development iteration**


[b78dd](https://github.com/jenkinsci/git-changelog-plugin/commit/b78dd3ddb5b43e3) Tomas Bjerre *2016-04-07 19:43:43*


## git-changelog-1.14 (2016-04-07)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.14**


[55470](https://github.com/jenkinsci/git-changelog-plugin/commit/55470ee948ed864) Tomas Bjerre *2016-04-07 19:43:23*

**Lib 1.40 can ignore tags by regexp**


[636e9](https://github.com/jenkinsci/git-changelog-plugin/commit/636e93b1ecaab69) Tomas Bjerre *2016-04-07 19:41:48*

**[maven-release-plugin] prepare for next development iteration**


[2969b](https://github.com/jenkinsci/git-changelog-plugin/commit/2969bb8ab4d698f) Tomas Bjerre *2016-03-20 10:37:56*


## git-changelog-1.13 (2016-03-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.13**


[2835e](https://github.com/jenkinsci/git-changelog-plugin/commit/2835e29dac83af0) Tomas Bjerre *2016-03-20 10:37:39*

**Allowing commits to be ignored if no issue**

* If a commit is not included in any issue, it can now be ignored. 
* Adding title config to custom issues. 
* Using Lib 1.39. 

[1f59b](https://github.com/jenkinsci/git-changelog-plugin/commit/1f59b904a3160ff) Tomas Bjerre *2016-03-20 10:32:26*

**[maven-release-plugin] prepare for next development iteration**


[9f378](https://github.com/jenkinsci/git-changelog-plugin/commit/9f3784865f95e0c) Tomas Bjerre *2016-03-16 19:35:57*


## git-changelog-1.12 (2016-03-16)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.12**


[eb463](https://github.com/jenkinsci/git-changelog-plugin/commit/eb46301e394c962) Tomas Bjerre *2016-03-16 19:35:38*

**Release 1.11 did not show up in update sites, trying again**


[15d98](https://github.com/jenkinsci/git-changelog-plugin/commit/15d98b42f410aa2) Tomas Bjerre *2016-03-16 19:35:04*

**[maven-release-plugin] prepare for next development iteration**


[8bfb6](https://github.com/jenkinsci/git-changelog-plugin/commit/8bfb68c5efde48d) Tomas Bjerre *2016-03-16 16:46:58*


## git-changelog-1.11 (2016-03-16)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.11**


[65c59](https://github.com/jenkinsci/git-changelog-plugin/commit/65c593549701403) Tomas Bjerre *2016-03-16 16:46:14*

**Supporting GitHub OAuth2 token**


[e62d3](https://github.com/jenkinsci/git-changelog-plugin/commit/e62d39dc6b706eb) Tomas Bjerre *2016-03-16 16:45:37*

**[maven-release-plugin] prepare for next development iteration**


[741e4](https://github.com/jenkinsci/git-changelog-plugin/commit/741e4d83d8b0a59) Tomas Bjerre *2016-03-12 00:11:22*


## git-changelog-1.10 (2016-03-12)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.10**


[da4e5](https://github.com/jenkinsci/git-changelog-plugin/commit/da4e57c6d257fa6) Tomas Bjerre *2016-03-12 00:11:02*

**Removing password from toString**


[af6cc](https://github.com/jenkinsci/git-changelog-plugin/commit/af6ccce44589fe3) Tomas Bjerre *2016-03-11 18:31:54*

**[maven-release-plugin] prepare for next development iteration**


[7a040](https://github.com/jenkinsci/git-changelog-plugin/commit/7a0406bb2b59018) Tomas Bjerre *2016-03-11 18:14:07*


## git-changelog-1.9 (2016-03-11)

### Other changes

**Making it work with slaves setup**


[d7a5f](https://github.com/jenkinsci/git-changelog-plugin/commit/d7a5fc7b0af73ea) Tomas Bjerre *2016-03-11 18:11:23*

**[maven-release-plugin] prepare for next development iteration**


[5263b](https://github.com/jenkinsci/git-changelog-plugin/commit/5263b12d01dda7d) Tomas Bjerre *2016-03-10 18:08:58*


## git-changelog-1.8 (2016-03-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.8**


[bd3e3](https://github.com/jenkinsci/git-changelog-plugin/commit/bd3e34d3a79ab60) Tomas Bjerre *2016-03-10 18:08:24*

**Trying to support slaves setup**


[f849a](https://github.com/jenkinsci/git-changelog-plugin/commit/f849ae0afae2831) Tomas Bjerre *2016-03-10 18:03:23*

**[maven-release-plugin] prepare for next development iteration**


[a037c](https://github.com/jenkinsci/git-changelog-plugin/commit/a037cb15a9aeee3) Tomas Bjerre *2016-02-20 09:00:17*


## git-changelog-1.7 (2016-02-20)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.7**


[15fe7](https://github.com/jenkinsci/git-changelog-plugin/commit/15fe77033e9fc85) Tomas Bjerre *2016-02-20 08:59:26*

**Supplying commit in each issue mentioned in message**


[affc7](https://github.com/jenkinsci/git-changelog-plugin/commit/affc742f9339397) Tomas Bjerre *2016-02-20 08:57:44*

**[maven-release-plugin] prepare for next development iteration**


[bc7ec](https://github.com/jenkinsci/git-changelog-plugin/commit/bc7ec61370fdfb0) Tomas Bjerre *2016-02-15 18:25:19*


## git-changelog-1.6 (2016-02-15)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.6**


[9dbf3](https://github.com/jenkinsci/git-changelog-plugin/commit/9dbf3a6711eb487) Tomas Bjerre *2016-02-15 18:25:02*

**Git Changelog Lib 1.30, supporting multiple tags on same commit**


[530b9](https://github.com/jenkinsci/git-changelog-plugin/commit/530b93f070c497d) Tomas Bjerre *2016-02-15 18:24:16*

**Git changelog lib 1.29**


[653a0](https://github.com/jenkinsci/git-changelog-plugin/commit/653a04fd6bbbc4f) Tomas Bjerre *2016-02-14 18:07:28*

**[maven-release-plugin] prepare for next development iteration**


[eee9d](https://github.com/jenkinsci/git-changelog-plugin/commit/eee9d26b45d9350) Tomas Bjerre *2016-02-13 17:18:15*


## git-changelog-1.5 (2016-02-13)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.5**


[8466a](https://github.com/jenkinsci/git-changelog-plugin/commit/8466a9983f3f99f) Tomas Bjerre *2016-02-13 17:17:55*

**Significant performance improvements**

* Using lib 1.27. 

[2de19](https://github.com/jenkinsci/git-changelog-plugin/commit/2de19d474fdd4b4) Tomas Bjerre *2016-02-13 09:02:51*

**Git changelog lib 1.25**


[bf4f5](https://github.com/jenkinsci/git-changelog-plugin/commit/bf4f5291fcf678b) Tomas Bjerre *2016-02-10 18:08:19*

**[maven-release-plugin] prepare for next development iteration**


[40247](https://github.com/jenkinsci/git-changelog-plugin/commit/40247678434aeab) Tomas Bjerre *2016-02-09 20:05:28*


## git-changelog-1.4 (2016-02-09)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.4**


[d5552](https://github.com/jenkinsci/git-changelog-plugin/commit/d5552b84e459e4f) Tomas Bjerre *2016-02-09 20:04:48*

**Added variables: messageTitle, messageBody, messageItems #5**


[a58a8](https://github.com/jenkinsci/git-changelog-plugin/commit/a58a8dbff6c9dc9) Tomas Bjerre *2016-02-09 20:02:35*

**Using lib 1.23**


[d295d](https://github.com/jenkinsci/git-changelog-plugin/commit/d295d2ed60ff19c) Tomas Bjerre *2016-01-31 11:23:49*

**[maven-release-plugin] prepare for next development iteration**


[6bfd3](https://github.com/jenkinsci/git-changelog-plugin/commit/6bfd3e8f47a042b) Tomas Bjerre *2015-12-17 09:51:41*


## git-changelog-1.3 (2015-12-17)

### Other changes

**Merge pull request #2 from tomasbjerre/master**

* JENKINS-32111 Making changelog task applicable for all project types 

[30da4](https://github.com/jenkinsci/git-changelog-plugin/commit/30da408348b6532) Tomas Bjerre *2015-12-17 07:58:10*

**JENKINS-32111 Making changelog task applicable for all project types**

* Was only applicable to free-style 

[2f618](https://github.com/jenkinsci/git-changelog-plugin/commit/2f61838bf15ff1f) Tomas Bjerre *2015-12-17 07:47:43*

**Adding CloudBees badge to readme**


[146ed](https://github.com/jenkinsci/git-changelog-plugin/commit/146ed97fa4f8d8c) Tomas Bjerre *2015-12-12 19:02:00*

**Updating readme**

* To make the new features introduced in 1.2, git-changelog-lib, clearer. 

[b35a5](https://github.com/jenkinsci/git-changelog-plugin/commit/b35a5ca95eb2400) Tomas Bjerre *2015-12-12 18:35:00*

**[maven-release-plugin] prepare for next development iteration**


[fe802](https://github.com/jenkinsci/git-changelog-plugin/commit/fe80273918b3346) Paul Wellner Bou *2015-12-10 19:52:22*


## git-changelog-1.2 (2015-12-10)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.2**


[e0a9d](https://github.com/jenkinsci/git-changelog-plugin/commit/e0a9d4588dcb256) Paul Wellner Bou *2015-12-10 19:52:18*

**Merge pull request #1 from tomasbjerre/master**

* Git Changelog Lib 1.18 

[e5cb2](https://github.com/jenkinsci/git-changelog-plugin/commit/e5cb209387a26e5) Paul Wellner Bou *2015-12-10 17:52:26*

**Git Changelog Lib 1.18**


[b9340](https://github.com/jenkinsci/git-changelog-plugin/commit/b9340a7819a5e6e) Tomas Bjerre *2015-12-09 15:27:12*

**Fix typo in pom**


[7b8c0](https://github.com/jenkinsci/git-changelog-plugin/commit/7b8c07f862fd6be) Paul Wellner Bou *2015-10-05 12:54:10*

**Add ci and issue mgmt information**


[7aede](https://github.com/jenkinsci/git-changelog-plugin/commit/7aede0bfe6e31ba) Paul Wellner Bou *2015-10-05 12:50:47*

**Fix typo**


[95717](https://github.com/jenkinsci/git-changelog-plugin/commit/95717851d565ca0) Paul Wellner Bou *2015-10-05 12:37:35*

**[maven-release-plugin] prepare for next development iteration**


[ef1b4](https://github.com/jenkinsci/git-changelog-plugin/commit/ef1b4dc8b0d3f7c) Paul Wellner Bou *2015-10-05 12:18:26*


## git-changelog-1.1 (2015-10-05)

### Other changes

**[maven-release-plugin] prepare release git-changelog-1.1**


[3a20a](https://github.com/jenkinsci/git-changelog-plugin/commit/3a20a5b4dd99004) Paul Wellner Bou *2015-10-05 12:18:23*

**set https github connections**


[85f2a](https://github.com/jenkinsci/git-changelog-plugin/commit/85f2a8f9f6da75e) Paul Wellner Bou *2015-10-05 12:16:20*

**Preparation for jenkins hosting**


[fdd32](https://github.com/jenkinsci/git-changelog-plugin/commit/fdd32995769414f) Paul Wellner Bou *2015-10-05 11:18:00*

**Adjust pom for jenkins github fork**


[cc738](https://github.com/jenkinsci/git-changelog-plugin/commit/cc73800269c3c65) Paul Wellner Bou *2015-10-05 10:23:23*

**Add email-ext plugin only when running with hpi:run**


[04f83](https://github.com/jenkinsci/git-changelog-plugin/commit/04f8313ad94ff65) Paul Wellner Bou *2015-10-04 13:03:48*

**Merge pull request #2 from paulwellnerbou/bugfix-jenkins-slave**

* Fixing #1: jenkins slave 

[7d661](https://github.com/jenkinsci/git-changelog-plugin/commit/7d661cf3526577e) Paul Wellner Bou *2015-10-02 20:37:34*

**Pin git-changelog version to 2.2**


[41c26](https://github.com/jenkinsci/git-changelog-plugin/commit/41c26fdf3095151) Paul Wellner Bou *2015-10-02 20:36:22*

**Refactoring and fixing for issue #1**


[be5de](https://github.com/jenkinsci/git-changelog-plugin/commit/be5de060191fa73) Paul Wellner Bou *2015-10-02 20:35:55*

**Make task serializable (#1)**


[22b91](https://github.com/jenkinsci/git-changelog-plugin/commit/22b91f5f4737ff2) Paul Wellner Bou *2015-10-01 11:12:01*

**Add slave/master sensitive task to publisher (#1)**


[735fa](https://github.com/jenkinsci/git-changelog-plugin/commit/735fac36b0871ef) Paul Wellner Bou *2015-10-01 10:56:19*

**Add logging**


[5b1ef](https://github.com/jenkinsci/git-changelog-plugin/commit/5b1ef7e52e7960f) Paul Wellner Bou *2015-10-01 05:42:08*

**Add logging**


[ffb0c](https://github.com/jenkinsci/git-changelog-plugin/commit/ffb0cdcc4170288) Paul Wellner Bou *2015-10-01 05:12:11*

**refactor and rename: Generify changelog generation, jira filter is just one possibility for output**


[a6605](https://github.com/jenkinsci/git-changelog-plugin/commit/a66056892f01f00) Paul Wellner Bou *2015-09-29 22:10:45*

**refactor and rename: Generify changelog generation, jira filter is just one possibility for output**


[1774b](https://github.com/jenkinsci/git-changelog-plugin/commit/1774baa5dcd6b67) Paul Wellner Bou *2015-09-29 22:10:35*

**Adjust documentation headings**


[3ff9d](https://github.com/jenkinsci/git-changelog-plugin/commit/3ff9d2d9beb8054) Paul Wellner Bou *2015-09-25 11:50:30*

**Extend documentation**


[c9536](https://github.com/jenkinsci/git-changelog-plugin/commit/c95361447452b74) Paul Wellner Bou *2015-09-25 11:49:12*

**downscale images**


[84bf5](https://github.com/jenkinsci/git-changelog-plugin/commit/84bf5f374c3931d) Paul Wellner Bou *2015-09-25 11:40:32*

**Add README**


[ac5b8](https://github.com/jenkinsci/git-changelog-plugin/commit/ac5b8c3d84b4cb7) Paul Wellner Bou *2015-09-25 11:38:48*

**Adjust pom and run script, set jenkins parent to latest LTS version**


[5d53a](https://github.com/jenkinsci/git-changelog-plugin/commit/5d53ac3daa31622) Paul Wellner Bou *2015-09-25 10:17:24*

**Delete non project file**


[47bb6](https://github.com/jenkinsci/git-changelog-plugin/commit/47bb6c03dc670d9) Paul Wellner Bou *2015-09-25 10:16:36*

**Prepare pom for Jenkins hosting**


[48ae1](https://github.com/jenkinsci/git-changelog-plugin/commit/48ae18dddbfffb7) Paul Wellner Bou *2015-07-13 15:31:52*


## 1.0 (2015-06-24)

### Other changes

**Set version to 1.0**


[fa325](https://github.com/jenkinsci/git-changelog-plugin/commit/fa32544f0e59c05) Paul Wellner Bou *2015-06-24 10:17:26*

**Fix bugs, add a bit of documentation and index.jelly, add torev/fromrev fields for publisher**


[4c7a1](https://github.com/jenkinsci/git-changelog-plugin/commit/4c7a170c490e78a) Paul Wellner Bou *2015-06-23 22:48:01*

**Fix developer/scm connection in pom**


[c5fd4](https://github.com/jenkinsci/git-changelog-plugin/commit/c5fd431d01bda14) Paul Wellner Bou *2015-06-23 14:44:05*

**Inital commit**


[333ec](https://github.com/jenkinsci/git-changelog-plugin/commit/333eccf5a64ff86) Paul Wellner Bou *2015-06-23 14:38:30*

**Initial commit**


[44c98](https://github.com/jenkinsci/git-changelog-plugin/commit/44c98a744c23437) Paul Wellner Bou *2015-06-23 14:36:40*



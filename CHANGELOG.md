# v2.2.2

## What's Changed

- Add support for Fabric 26.4.x ([`f8fab37`](https://github.com/MinceraftMC/BetterView/commit/f8fab3780a9aede983b3e9b1b6df102c90477bc5), [`22832fe`](https://github.com/MinceraftMC/BetterView/commit/22832fecb6a0c4537cf2306f69d4885e70e265a9))
- Add support for Paper 26.4.x ([`f8fab37`](https://github.com/MinceraftMC/BetterView/commit/f8fab3780a9aede983b3e9b1b6df102c90477bc5))

**Full Changelog**: [`v2.2.1...v2.2.2`](https://github.com/MinceraftMC/BetterView/compare/v2.2.1...v2.2.2)

# v2.2.1

## What's Changed

- Fix missing chunk upgrading ([`5c1289d`](https://github.com/MinceraftMC/BetterView/commit/5c1289d926f527aa6d5767214cb4ea2338b9afb8))
- Fix support for fabric carpet mod fake players ([`19e7dff`](https://github.com/MinceraftMC/BetterView/commit/19e7dffb332084aa445ef4f513f3e2771036ba9b))
- Add support for Fabric 26.3.x ([`42a52cf`](https://github.com/MinceraftMC/BetterView/commit/42a52cf1aa23ee634dd29430542895d8c7e8db97), [`75ed841`](https://github.com/MinceraftMC/BetterView/commit/75ed841c7b377b8f61a18f76b18d2174877c6dfb), [`96bd08d`](https://github.com/MinceraftMC/BetterView/commit/96bd08d0c6990b8cd05eb598ceaa670a4d893e5b), [`ebfa6ec`](https://github.com/MinceraftMC/BetterView/commit/ebfa6ec6fe35f7e6dfda7dab3fa33fe3d6e696f1))
- Add support for Paper 26.3.x ([`e787402`](https://github.com/MinceraftMC/BetterView/commit/e787402282c3d9ea5a5698d08a89c52c0ac3fd36), [`017ecac`](https://github.com/MinceraftMC/BetterView/commit/017ecacfaf4d0c0b01c5ff21ac98e1b5f016023e))
- Fix dimension switch race condition ([`e39b08f`](https://github.com/MinceraftMC/BetterView/commit/e39b08f0b33b687d2f83150306b4757bac219168), [`5c1697c`](https://github.com/MinceraftMC/BetterView/commit/5c1697cb367f4a656726da3b65a82c4d53141b96))
- Fix issue with fabric mod for versions older than 26.1 ([`b9cdeb5`](https://github.com/MinceraftMC/BetterView/commit/b9cdeb5222cea9d0f8c07f5e677f83f45785bcbe))

**Full Changelog**: [`v2.2.0...v2.2.1`](https://github.com/MinceraftMC/BetterView/compare/v2.2.0...v2.2.1)

# v2.2.0

## What's Changed

- Add support for Fabric 26.2.x ([`e9f3310`](https://github.com/MinceraftMC/BetterView/commit/e9f33100295fca4a32874b8b49ee55c83f0ae1e5))
- Fix player chunk position synchronization issues ([`6ea4ca4`](https://github.com/MinceraftMC/BetterView/commit/6ea4ca411d4821bf4e4b41c8c974ced6dcd19919), [`1480989`](https://github.com/MinceraftMC/BetterView/commit/1480989b12b4d798074d491d23e43a9760c3b4a0), [`2064ce1`](https://github.com/MinceraftMC/BetterView/commit/2064ce153aff81c3d33155bb6b62f003b974d6f4))
- Add chunk sending batching option ([`7143aca`](https://github.com/MinceraftMC/BetterView/commit/7143aca07a55837eea006004247489578daac639))
- Fix compatibility with squaremap/Bluemap by always generating full chunks ([`8adee89`](https://github.com/MinceraftMC/BetterView/commit/8adee892606c904263f95b9131ada245f6d9e18e))
- Add support for Paper 26.2.x ([`9efc61f`](https://github.com/MinceraftMC/BetterView/commit/9efc61f9fcc24a0534ef5101b38a758102dfe4eb))
- Fix compatibility with https://github.com/DrexHD/AntiXray ([`3fe18a3`](https://github.com/MinceraftMC/BetterView/commit/3fe18a3b0d63db7061382da28a702150344d1e46))
- Add default dimension config ([#16](https://github.com/MinceraftMC/BetterView/issues/16), [`81b9e7a`](https://github.com/MinceraftMC/BetterView/commit/81b9e7ad3850bcc641b2fb1c8d18e80f0678cf72), [`b1b1583`](https://github.com/MinceraftMC/BetterView/commit/b1b1583e7d57a2bc64e1803392c67aa44c62e827))
- Add support for Paper 26.1.x ([`80c8000...a851089`](https://github.com/MinceraftMC/BetterView/compare/80c800051205f17cf5c6bbe45fb066f0d87c62f1...a85108951f20b6ccc25f255ec0b666c9123172ea))
- Add support for Fabric 26.1.x ([`b0d3f31...88976f9`](https://github.com/MinceraftMC/BetterView/compare/b0d3f31885cb7a96c1f9191263781506fd27fa16...88976f9362c96768aca17be0bc1b30f9ae8af559), [`d391b16`](https://github.com/MinceraftMC/BetterView/commit/d391b16cdc8e4b4e5cc990094da05a1f558ef08e))
- Add a stable API ([#15](https://github.com/MinceraftMC/BetterView/issues/15), [`507e4a7...d8eb95e`](https://github.com/MinceraftMC/BetterView/compare/507e4a731c8a64e6922fba308b444cf8b64de5be...d8eb95e1b334acaa1102675618677228e17b23b7))
  - See project description for more details
- Add support for Folia ([#12](https://github.com/MinceraftMC/BetterView/issues/12), [`361405e...ad1075c`](https://github.com/MinceraftMC/BetterView/compare/361405e358daca8306c19a758d1bca89a403ffbb...ad1075cbfc922f5093cc886ca241530bcc5e82ff))

**Full Changelog**: [`v2.1.2...v2.2.0`](https://github.com/MinceraftMC/BetterView/compare/v2.1.2...v2.2.0)

# v2.1.2

## What's Changed

- Add support for Paper 1.21.11 ([`6d71286`](https://github.com/MinceraftMC/BetterView/commit/6d712865847e1c0e8caefc4ec4169136e5283d84))
- Add support for Fabric 1.21.11 ([`98ab764`](https://github.com/MinceraftMC/BetterView/commit/98ab764e82a201d9d3461b7875cc5b7709252cd7))

**Full Changelog**: [`v2.1.1...v2.1.2`](https://github.com/MinceraftMC/BetterView/compare/v2.1.1...v2.1.2)

# v2.1.1

## What's Changed

> [!NOTE]
> The fabric mod no longer bundles a required dependency. If you update the fabric mod, you now have to install [adventure-platform-mod](https://modrinth.com/mod/adventure-platform-mod) separately.

* Add support for Paper 1.21.9/1.21.10 ([`0917d67...992c511`](https://github.com/MinceraftMC/BetterView/compare/0917d679ccfd261356065d8f9a9b8d4c4c33a1eb...992c511dd990c99602db2c0d8754a03990f107b2))
* Add support for Fabric 1.21.9/1.21.10 ([`048f07f...4ecffd0`](https://github.com/MinceraftMC/BetterView/compare/048f07f208e6e2c7aac341a5810583aee5154a2c...4ecffd06e5012a3770e55bec90491ae9733d1423))
* Stop including adventure-platform mod for fabric ([`048f07f`](https://github.com/MinceraftMC/BetterView/commit/048f07f208e6e2c7aac341a5810583aee5154a2c))
* Don't fail when failing to inject into fake players ([#4](https://github.com/MinceraftMC/BetterView/issues/4), [`89a5668`](https://github.com/MinceraftMC/BetterView/commit/89a56682e0fb7776ca8b4d261c6534e9de102978))
* Ensure expired cache entries don't get used ([`594264d`](https://github.com/MinceraftMC/BetterView/commit/594264dfc568824900c6b07dd731ec7754fdf425))
* Retain cache entries while in queue ([#5](https://github.com/MinceraftMC/BetterView/issues/5), [`0bec503`](https://github.com/MinceraftMC/BetterView/commit/0bec5033b45ab6f8da34b2f5c74dad777c432b7f))
* Automatically remove cache entries after they expire ([#5](https://github.com/MinceraftMC/BetterView/issues/5), [`1a636fb`](https://github.com/MinceraftMC/BetterView/commit/1a636fb179a0997d3ee69d6089aadbcdbcf97f21))
* Implement system properties for memory allocation logic ([`795e618`](https://github.com/MinceraftMC/BetterView/commit/795e618bd27f7d14a88a65bc1acda198f0c72ca1))

**Full Changelog**: [`v2.1.0...v2.1.1`](https://github.com/MinceraftMC/BetterView/compare/v2.1.0...v2.1.1)

# v2.1.0

## What's Changed

* Implement lightweight anti-xray support ([#1](https://github.com/MinceraftMC/BetterView/pull/1))
* 1.21.6/1.21.7 support ([#3](https://github.com/MinceraftMC/BetterView/pull/3))

**Full Changelog**: [`v2.0.0...v2.1.0`](https://github.com/MinceraftMC/BetterView/compare/v2.0.0...v2.1.0)

# v2.0.0

## What's Changed

* Initial public release, see project description for full description of this project

**Full Changelog**: [`v2.0.0`](https://github.com/MinceraftMC/BetterView/commits/v2.0.0)

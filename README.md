![SyriaWiFiFix banner](assets/syriawififix-banner.svg)

<div align="center">

# 🇸🇾 SyriaWiFiFix

**SyriaWiFiFix is an Android Wi-Fi region checker and troubleshooting utility.**

It helps users inspect the Wi-Fi country code (regulatory domain) reported by an Android device and, on compatible devices, manage supported region settings. The project focuses on Wi-Fi connectivity issues reported in Syria, while being useful to Android users worldwide. It does not guarantee a fix for every Wi-Fi problem.

**بالعربية:** سوريا واي فاي فيكس (SyriaWiFiFix) تطبيق أندرويد لفحص رمز بلد أو منطقة الواي فاي ومساعدة المستخدمين على تشخيص بعض مشاكل الاتصال، مع تركيز خاص على المشاكل التي يواجهها المستخدمون في سوريا. تختلف الإمكانيات حسب الجهاز وإصدار أندرويد، ولا يضمن التطبيق حل جميع مشاكل الواي فاي.

[![Latest Release](https://img.shields.io/github/v/release/sadekxl/SyriaWiFiFix?display_name=tag&style=for-the-badge&color=2585ff)](https://github.com/sadekxl/SyriaWiFiFix/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/sadekxl/SyriaWiFiFix/total?style=for-the-badge&color=168bff)](https://github.com/sadekxl/SyriaWiFiFix/releases)
[![Platform](https://img.shields.io/badge/platform-Android-3ddc84?style=for-the-badge&logo=android&logoColor=white)](#)
[![Maintained by](https://img.shields.io/badge/maintained%20by-Sadek%20XL-111827?style=for-the-badge)](https://github.com/sadekxl)
[![License](https://img.shields.io/badge/license-MIT-3da639?style=for-the-badge)](LICENSE)

**[⬇️ Download APK](https://github.com/sadekxl/SyriaWiFiFix/releases/latest)** · **[Releases](https://github.com/sadekxl/SyriaWiFiFix/releases)** · **[Report a problem](https://github.com/sadekxl/SyriaWiFiFix/issues)**

</div>

---

## ✨ About

SyriaWiFiFix helps users inspect the Wi-Fi country/region code reported by their Android device and manage supported settings on compatible devices.

The project gives particular attention to connectivity problems experienced by users in Syria, while remaining intended for users worldwide.

## 🚀 Features

- 🌐 View the Wi-Fi country/region code currently reported by the device.
- ⚙️ Request a region-setting change on supported Android devices.
- ↩️ Undo the previous change.
- 🔄 Restart Wi-Fi after applying a setting.
- 📲 Optional automatic application at device startup.

Feature availability depends on the Android version, device firmware, Wi-Fi implementation, and granted privileges.

## 📱 Tested devices

The following device and software configuration has been tested:

- **Samsung Galaxy S21 5G (SM-G991B, Exynos)** — running **LineageOS 23.2 (unofficial)**.

Compatibility may vary across firmware versions, Android builds, and device variants. A successful test on one configuration does not guarantee identical behavior on all devices.

## 📥 Download

<div align="center">

### SyriaWiFiFix v1.0

Get the latest published APK from GitHub Releases.

[![Download SyriaWiFiFix](https://img.shields.io/badge/Download-APK-1677ff?style=for-the-badge&logo=android&logoColor=white)](https://github.com/sadekxl/SyriaWiFiFix/releases/latest)

</div>

To install, download the APK from the release page and follow Android's installation prompt. Only install APKs from sources you trust.

## 📋 Requirements

- Android device.
- Root access (such as Magisk) for system-level region-setting changes.
- Compatible Android firmware and Wi-Fi implementation.

Some features may be unavailable without the required privileges or device support.

## ⚠️ Important regulatory notice

Wi-Fi region codes are regulatory settings. They can affect the channels and transmission limits a device is permitted to use.

**Use only the country/region setting that matches the device's actual location and applicable local regulations.** SyriaWiFiFix is not intended to bypass wireless regulations, unlock prohibited frequencies, or increase transmit power beyond legal limits.

Changing a region setting does not guarantee that every connectivity issue will be fixed. Results vary by device and firmware. Keep a record of the original setting before making changes.

## 🧩 Project information

| | |
|---|---|
| Project | SyriaWiFiFix |
| Developer | [Sadek XL](https://github.com/sadekxl) |
| Brand | SadekLab |
| Platform | Android |
| Current release | v1.0 |
| Package name | `lab.sadek.syriawifi` |

## 👥 Credits & acknowledgements

<div align="center">

### Sadek XL
**Project creator & developer**

[GitHub profile](https://github.com/sadekxl)

### Claude (Anthropic)
**AI development assistant**

Assisted with the development process, problem-solving, and project documentation.

</div>

SyriaWiFiFix was created and is maintained by Sadek XL. Claude is credited for AI assistance and is not a GitHub account contributor.

## 🧩 Source reconstruction

The original APK archive did not include the original Android Studio project or Java source files. A clearly separated, work-in-progress Java reconstruction scaffold is available in [`source-reconstruction/`](source-reconstruction/README.md). It is new reconstruction work, not a claim that the original source has been recovered exactly. The initial scaffold focuses on read-only Wi-Fi country-code inspection; device compatibility and Android builds still need verification.

## 🐛 Feedback & contributions

Found a problem or have compatibility feedback? [Open an issue](https://github.com/sadekxl/SyriaWiFiFix/issues).

When reporting an issue, include your device model, Android version, and a clear description of the problem. Do not post passwords, personal information, or sensitive device identifiers.

## 📄 License

Original source code and documentation authored by Sadek XL are licensed under the [MIT License](LICENSE). This grant does **not** automatically cover pre-existing APK/DEX binaries, third-party materials, dependencies, trademarks, or assets with separate ownership or license terms. See [LICENSE-SCOPE.md](LICENSE-SCOPE.md) for the exact scope and exclusions before reusing those materials.

---

<div align="center">

**Made by [Sadek XL](https://github.com/sadekxl)**

A **SadekLab** project · 🇸🇾

</div>

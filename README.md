![SyriaWiFiFix banner](assets/syriawififix-banner.svg)

<div align="center">

# 🇸🇾 Syria WiFi Fix for Google Pixel
## أداة سوريا لتشخيص مشاكل Wi-Fi على أجهزة Google Pixel

**A community-built Android Wi-Fi troubleshooting tool, focused on Google Pixel devices and connectivity issues reported in Syria.**

Syria WiFi Fix helps inspect the Wi-Fi country/region code reported by an Android device and, where supported, manage compatible region settings. Google Pixel compatibility must be verified for each model and Android build; this project is **not an official Google product**, is not affiliated with Google, and does not claim that every Pixel Wi-Fi restriction or connectivity issue can be removed.

**بالعربية:** أداة مجتمعية لفحص إعدادات منطقة الواي فاي وتشخيص مشاكل الاتصال على أجهزة Android، مع تركيز خاص على أجهزة **Google Pixel** ومشاكل الاتصال التي يواجهها المستخدمون في سوريا. تختلف الإمكانيات حسب موديل الجهاز وإصدار أندرويد والصلاحيات المتاحة. **هذه الأداة ليست رسمية من Google ولا تتبع لشركة Google**، ولا تضمن إزالة جميع قيود الواي فاي أو حل كل مشاكل الاتصال.

[![Latest Release](https://img.shields.io/github/v/release/sadekxl/SyriaWiFiFix?display_name=tag&style=for-the-badge&color=2585ff)](https://github.com/sadekxl/SyriaWiFiFix/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/sadekxl/SyriaWiFiFix/total?style=for-the-badge&color=168bff)](https://github.com/sadekxl/SyriaWiFiFix/releases)
[![Platform](https://img.shields.io/badge/platform-Android-3ddc84?style=for-the-badge&logo=android&logoColor=white)](#)
[![Maintained by](https://img.shields.io/badge/maintained%20by-Sadek%20XL-111827?style=for-the-badge)](https://github.com/sadekxl)
[![License](https://img.shields.io/badge/license-MIT-3da639?style=for-the-badge)](LICENSE)

**[⬇️ Download APK](https://github.com/sadekxl/SyriaWiFiFix/releases/latest)** · **[Releases](https://github.com/sadekxl/SyriaWiFiFix/releases)** · **[Report a problem](https://github.com/sadekxl/SyriaWiFiFix/issues)**

</div>

---

## ✨ About

Syria WiFi Fix is focused on helping Google Pixel and other Android users diagnose Wi-Fi region and connectivity issues, with particular attention to problems reported in Syria.

It can inspect the Wi-Fi country/region code and request supported settings changes on compatible devices. Pixel model/build compatibility is not yet established for every device, so check the tested-device information and report your results. This is an independent community project, not an official Google utility.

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
| Project | Syria WiFi Fix for Google Pixel |
| Developer | [Sadek XL](https://github.com/sadekxl) |
| Brand | SadekLab |
| Platform | Android |
| Current release | v1.0 |
| Package name | `lab.sadek.syriawifi` |

## 👥 Credits & acknowledgements

<div align="center">

### Sadek XL
**Human creator, project owner & lead developer**

Project direction, requirements, decisions, testing, review, and development work.

[GitHub profile](https://github.com/sadekxl)

### Claude (Anthropic)
**AI development collaborator**

Provided assistance with selected coding tasks, troubleshooting, and documentation under Sadek XL's direction.

</div>

**Built through human–AI collaboration.** Syria WiFi Fix is a hybrid project: Sadek XL is the creator and lead developer, responsible for the project's direction, decisions, integration, and validation. Claude contributed AI-assisted coding and problem-solving support. The project is not solely authored by Claude, and AI assistance does not replace the human creator's work or responsibility. Claude is acknowledged as an AI tool/collaborator, not represented as a GitHub account contributor.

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

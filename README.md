<div dir="rtl">

# تواصل | Tawasol

تطبيق أندرويد لـ **جمعية تواصل الخيرية** (قرية شها، المنصورة، مصر — مشهرة سنة 2021).
الهدف إن الناس تتعرف على مشاريع الجمعية وتتبرع لها بسهولة من الموبايل.
التطبيق عربي أولاً (RTL) وبيدعم الوضع الليلي (Dark Mode).

> 🚧 **حالة المشروع:** تحت التطوير. الشاشات بتتبني دلوقتي بـ **داتا ثابتة (Static Data)**، والربط بالباك إند هييجي في الآخر.

---

## 📱 الشاشات

| الشاشة | الحالة | الوصف |
|---|---|---|
| الرئيسية (Home) | 🟡 شغالين فيها | هيدر فيه زر الإشعارات، بانر اليوم (بيعرض اسم اليوم بالعربي + زر تبرع)، وكارت مشروع مميز بيتغير عشوائي |
| المشاريع (Projects) | ✅ خلصت | قائمة بكل مشاريع الجمعية، كل كارت فيه نوع المشروع وشريط تقدم التمويل لو ليه هدف |
| تفاصيل المشروع (Project Details) | ✅ خلصت | صورة المشروع مع زرار رجوع ومشاركة، اختيار مبلغ التبرع، عن المشروع، توزيع التبرع، ملاحظة الخصوصية والإشهار، وبار تبرع تحت |
| التبرع (Donate) | ⏳ لسه | Placeholder لحد ما نبدأ فيها |

### أنواع المشاريع
- **شهري (Monthly):** زي كفالة اليتيم، شنطة الطعام، كارت المريض.
- **موسمي (Seasonal):** زي بطاطين الشتا، ليه هدف وتاريخ انتهاء.
- **هدف تمويل (FundingGoal):** زي المستشفى الخيري، ليه مبلغ مستهدف وشريط تقدم.

---

## 🛠️ التقنيات المستخدمة

<div dir="ltr">

| | |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Navigation | Navigation 3 (`NavKey` + `NavDisplay`) with Bottom Navigation (3 tabs) |
| Serialization | kotlinx.serialization (for nav keys) |
| Font | IBM Plex (`res/font/ibmfont.ttf`) |
| Min SDK / Target SDK | 30 / 37 |

</div>

---

## 🗂️ هيكل المشروع

<div dir="ltr">

```
com.nawa.tawasol
├── MainActivity.kt          # Entry point → TawasolTheme + AppNav
├── navigation/
│   ├── AppNavigation.kt     # Scaffold + NavigationBar + NavDisplay
│   └── DestinationsKeys.kt  # HomeKey, ProjectsKey, DonateKey, ProjectDetailKey(id)
├── screens/                 # Home, Projects, ProjectDetails (+ Route), Donate
├── components/              # Reusable composables (cards, header, chips, bars...)
├── data/                    # Project, ProjectType, Category + static data
└── ui/theme/                # Colors, Typography, Theme (light & dark)
```

</div>

- **screens:** كل شاشة في ملف لوحدها، ومعاها Preview للوضع الفاتح والليلي.
- **components:** المكونات اللي بتتكرر (زي `ProjectCard` و`AmountSelectorCard` و`DonateBottomBar`) معمولة لوحدها عشان تتستخدم في أكتر من شاشة.
- **data:** الداتا الثابتة حالياً (`ProjectsData.kt`، `Category.kt`)، والنصوص كلها في `strings.xml` (عربي في `values-ar`).
- **ProjectDetailsScreenRoute:** بياخد الـ `id` من الـ nav key ويجيب المشروع ويمسك الـ state (المبلغ المختار)، و`ProjectDetailsScreen` بتعرض بس (Stateless).

---

## 🗺️ الخطة (Roadmap)

- [x] إعداد المشروع والثيم والخط العربي
- [x] Bottom Navigation بـ Navigation 3
- [x] شاشة المشاريع
- [x] شاشة تفاصيل المشروع
- [ ] الشاشة الرئيسية كاملة
- [ ] شاشة التبرع
- [ ] باقي الشاشات (Bottom Nav بـ 5 تابات)
- [ ] **الربط بالباك إند (Firebase):** Firestore للنصوص والأرقام، Cloud Storage للصور، Authentication + Security Rules للأدمن — عشان الجمعية تضيف مشاريعها بنفسها
- [ ] النشر على Google Play

### ⚠️ مشاكل معروفة
- لما ترجع من تفاصيل المشروع لشاشة المشاريع، الـ Bottom Bar الرئيسي بيظهر لحظة قبل ما بار التفاصيل يختفي. هيتصلح مع تاسك الـ 5 تابات.

---

## ▶️ التشغيل

1. اعمل Clone للريبو.
2. افتحه بأحدث نسخة من **Android Studio**.
3. استنى الـ Gradle Sync وشغّل على إيموليتر أو موبايل (Android 11 أو أعلى).

---

## 💳 طرق التبرع الحالية للجمعية
فودافون كاش • WE Cash • InstaPay

</div>

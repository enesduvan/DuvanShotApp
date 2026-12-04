package com.enesduvan.duvanshotapp.ui.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import com.enesduvan.duvanshotapp.R
import com.enesduvan.duvanshotapp.ui.theme.color.AccentPair
import com.enesduvan.duvanshotapp.ui.theme.color.LocalCustomColors

enum class ScreenshotCategory(
    @param:StringRes val labelRes: Int,
    @param:StringRes val shortLabelRes: Int,
    @param:DrawableRes val iconRes: Int,
    val sampleCount: Int
) {
    INVOICES(R.string.cat_invoices, R.string.cat_invoices_short, R.drawable.ic_cat_invoice, 36),
    SHOPPING(R.string.cat_shopping, R.string.cat_shopping, R.drawable.ic_cat_shopping, 28),
    TRAVEL(R.string.cat_travel, R.string.cat_travel, R.drawable.ic_cat_travel, 24),
    WORK(R.string.cat_work, R.string.cat_work_short, R.drawable.ic_cat_work, 31),
    NOTES(R.string.cat_notes, R.string.cat_notes_short, R.drawable.ic_cat_notes, 22),
    SOCIAL(R.string.cat_social, R.string.cat_social, R.drawable.ic_cat_social, 27),
    RESERVATIONS(R.string.cat_reservations, R.string.cat_reservations, R.drawable.ic_cat_reservation, 18),
    EDUCATION(R.string.cat_education, R.string.cat_education, R.drawable.ic_cat_education, 29),
    OTHER(R.string.cat_other, R.string.cat_other, R.drawable.ic_cat_other, 33);

    @Composable
    fun accentPair(): AccentPair {
        val custom = LocalCustomColors.current
        return when (this) {
            INVOICES -> custom.invoice
            SHOPPING -> custom.shopping
            TRAVEL -> custom.travel
            WORK -> custom.work
            NOTES -> custom.notes
            SOCIAL -> custom.social
            RESERVATIONS -> custom.reservation
            EDUCATION -> custom.work
            OTHER -> custom.other
        }
    }
}

enum class SmartActionType(
    @param:StringRes val labelRes: Int,
    @param:DrawableRes val iconRes: Int
) {
    CREATE_REMINDER(R.string.action_create_reminder, R.drawable.ic_bell),
    ADD_CALENDAR(R.string.action_add_calendar, R.drawable.ic_calendar),
    ADD_COLLECTION(R.string.action_add_collection, R.drawable.ic_bookmark),
    COPY_TEXT(R.string.action_copy_text, R.drawable.ic_copy),
    COPY_IBAN(R.string.action_copy_iban, R.drawable.ic_copy),
    SAVE_PDF(R.string.action_save_pdf, R.drawable.ic_pdf),
    TRANSLATE(R.string.action_translate, R.drawable.ic_translate),
    SHARE(R.string.action_share, R.drawable.ic_share),
    ADD_CONTACT(R.string.action_add_contact, R.drawable.ic_person_add),
    OPEN_MAP(R.string.action_open_map, R.drawable.ic_map_pin)
}

@Immutable
data class ExtractedField(
    @param:StringRes val labelRes: Int,
    val value: String,
    val copyable: Boolean = false
)

@Immutable
data class ScreenshotUiItem(
    val id: String,
    val title: String,
    val subtitleHighlight: String,
    val category: ScreenshotCategory,
    @param:DrawableRes val imageRes: Int,
    val capturedAt: String,
    val resolution: String,
    val fileSize: String,
    val confidencePercent: Int,
    val hasDate: Boolean,
    val hasAmountOrIban: Boolean,
    val hasReminder: Boolean,
    val extractedFields: List<ExtractedField>,
    val suggestedActions: List<SmartActionType>,
    val ocrText: String,
    val summaryPoints: List<String>,
    val translatedText: String
)

@Immutable
data class SmartSuggestionUi(
    val id: String,
    val screenshotId: String,
    val category: ScreenshotCategory,
    val title: String,
    val subtitle: String,
    val primaryAction: SmartActionType,
    val hasUrgentDot: Boolean = false
)

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

enum class AppLanguage {
    SYSTEM,
    TURKISH,
    ENGLISH
}

object SampleUiData {
    val screenshots: List<ScreenshotUiItem> = listOf(
        ScreenshotUiItem(
            id = "shot_invoice",
            title = "E-Arşiv Fatura — TechSoft",
            subtitleHighlight = "2.400,00 TL • 20.08.2026",
            category = ScreenshotCategory.INVOICES,
            imageRes = R.drawable.sample_invoice,
            capturedAt = "20 Ağu 2026, 14:30",
            resolution = "1179 × 2556",
            fileSize = "412 KB",
            confidencePercent = 98,
            hasDate = true,
            hasAmountOrIban = true,
            hasReminder = true,
            extractedFields = listOf(
                ExtractedField(R.string.field_amount, "2.400,00 TL", copyable = true),
                ExtractedField(R.string.field_due_date, "20.08.2026"),
                ExtractedField(R.string.field_vendor, "TechSoft Bilişim A.Ş."),
                ExtractedField(R.string.field_invoice_no, "GIB2026000018492", copyable = true)
            ),
            suggestedActions = listOf(
                SmartActionType.CREATE_REMINDER,
                SmartActionType.ADD_CALENDAR,
                SmartActionType.SAVE_PDF,
                SmartActionType.COPY_TEXT,
                SmartActionType.TRANSLATE,
                SmartActionType.SHARE
            ),
            ocrText = "E-ARŞİV FATURA\nFatura No: GIB2026000018492\nFatura Tarihi: 20/08/2026\nSatıcı: TechSoft Bilişim A.Ş.\nAlıcı: Enes Duvan\n1x Yıllık Bulut Sunucu Lisansı - 2.000,00 TL\nKDV (%20): 400,00 TL\nÖdenecek Tutar: 2.400,00 TL",
            summaryPoints = listOf(
                "TechSoft Bilişim A.Ş. tarafından kesilen yıllık bulut sunucu faturası.",
                "KDV dahil toplam ödenecek tutar: 2.400,00 TL.",
                "Fatura tarihi 20/08/2026 — hatırlatıcı veya PDF arşivi önerilir."
            ),
            translatedText = "E-ARCHIVE INVOICE\nInvoice No: GIB2026000018492\nDate: 20/08/2026\nSeller: TechSoft Bilisim Inc.\nItem: 1x Annual Cloud Server License - 2,000.00 TRY\nVAT (20%): 400.00 TRY\nTotal Payable: 2,400.00 TRY"
        ),
        ScreenshotUiItem(
            id = "shot_travel",
            title = "TK 2410 Biniş Kartı (IST → AYT)",
            subtitleHighlight = "25 Ağu 14:30 • Kapı 214",
            category = ScreenshotCategory.TRAVEL,
            imageRes = R.drawable.sample_travel,
            capturedAt = "24 Ağu 2026, 18:15",
            resolution = "1179 × 2556",
            fileSize = "380 KB",
            confidencePercent = 99,
            hasDate = true,
            hasAmountOrIban = false,
            hasReminder = true,
            extractedFields = listOf(
                ExtractedField(R.string.field_route, "IST → AYT"),
                ExtractedField(R.string.field_departure, "25 Ağu 2026 • 14:30"),
                ExtractedField(R.string.field_pnr, "TK8492", copyable = true),
                ExtractedField(R.string.field_gate_seat, "Kapı 214 • 14B")
            ),
            suggestedActions = listOf(
                SmartActionType.ADD_CALENDAR,
                SmartActionType.CREATE_REMINDER,
                SmartActionType.ADD_COLLECTION,
                SmartActionType.COPY_TEXT,
                SmartActionType.SHARE
            ),
            ocrText = "Biniş Kartı / Boarding Pass\nIST -> AYT\nİstanbul Havalimanı (IST) -> Antalya Havalimanı (AYT)\nKalkış: 14:30 | Varış: 15:50 | Tarih: 25 Ağu 2026\nYolcu: Enes Duvan | PNR: TK8492\nUçuş No: TK 2410 | Koltuk: 14B | Kapı: 214\nBiniş Saati: 13:50",
            summaryPoints = listOf(
                "İstanbul (IST) – Antalya (AYT) uçuşu, 25 Ağustos 14:30.",
                "PNR kodu TK8492, Kapı 214 ve Koltuk 14B.",
                "Biniş saati 13:50 için takvim etkinliği oluşturulabilir."
            ),
            translatedText = "Boarding Pass\nIstanbul Airport (IST) -> Antalya Airport (AYT)\nDeparture: 14:30 | Arrival: 15:50 | Date: 25 Aug 2026\nPassenger: Enes Duvan | PNR: TK8492 | Flight: TK 2410\nSeat: 14B | Gate: 214 | Boarding: 13:50"
        ),
        ScreenshotUiItem(
            id = "shot_health",
            title = "Hastane Randevusu & Reçete",
            subtitleHighlight = "28 Ağu 10:30 • Göz Polikliniği",
            category = ScreenshotCategory.RESERVATIONS,
            imageRes = R.drawable.sample_health,
            capturedAt = "22 Ağu 2026, 09:40",
            resolution = "1179 × 2556",
            fileSize = "354 KB",
            confidencePercent = 96,
            hasDate = true,
            hasAmountOrIban = false,
            hasReminder = true,
            extractedFields = listOf(
                ExtractedField(R.string.field_clinic, "Göz Hastalıkları"),
                ExtractedField(R.string.field_doctor, "Uzm. Dr. Mehmet Demir"),
                ExtractedField(R.string.field_appointment, "28/08/2026 • 10:30"),
                ExtractedField(R.string.field_prescription, "4K9A2X", copyable = true)
            ),
            suggestedActions = listOf(
                SmartActionType.ADD_CALENDAR,
                SmartActionType.CREATE_REMINDER,
                SmartActionType.COPY_TEXT,
                SmartActionType.OPEN_MAP,
                SmartActionType.SHARE
            ),
            ocrText = "İstanbul Kadıköy Devlet Hastanesi\nPoliklinik: Göz Hastalıkları Polikliniği\nHekim: Uzm. Dr. Mehmet Demir\nRandevu Tarihi: 28/08/2026\nRandevu Saati: 10:30\nReçete No: 4K9A2X",
            summaryPoints = listOf(
                "Kadıköy Devlet Hastanesi Göz Hastalıkları randevusu.",
                "Tarih ve saat: 28 Ağustos 2026, 10:30.",
                "Reçete kodu: 4K9A2X."
            ),
            translatedText = "Istanbul Kadikoy State Hospital\nDepartment: Ophthalmology\nPhysician: Dr. Mehmet Demir\nAppointment: 28/08/2026 at 10:30\nPrescription No: 4K9A2X"
        ),
        ScreenshotUiItem(
            id = "shot_shopping",
            title = "Sony WH-1000XM5 Kulaklık",
            subtitleHighlight = "12.499,00 TL • Siyah",
            category = ScreenshotCategory.SHOPPING,
            imageRes = R.drawable.sample_shopping,
            capturedAt = "19 Ağu 2026, 21:05",
            resolution = "1179 × 2556",
            fileSize = "298 KB",
            confidencePercent = 95,
            hasDate = false,
            hasAmountOrIban = true,
            hasReminder = false,
            extractedFields = listOf(
                ExtractedField(R.string.field_product, "Sony WH-1000XM5"),
                ExtractedField(R.string.field_price, "12.499,00 TL", copyable = true),
                ExtractedField(R.string.field_shipping, "Aynı Gün Ücretsiz Kargo")
            ),
            suggestedActions = listOf(
                SmartActionType.ADD_COLLECTION,
                SmartActionType.CREATE_REMINDER,
                SmartActionType.COPY_TEXT,
                SmartActionType.SHARE
            ),
            ocrText = "Sony WH-1000XM5 Kablosuz Kulak Üstü Kulaklık (Siyah)\n4.8 (4.112 Değerlendirme)\nKargo Bedava • Aynı Gün Kargo\n12.499,00 TL\nSeçili Renk: Siyah",
            summaryPoints = listOf(
                "Sony WH-1000XM5 kablosuz kulaklık ürün sayfası.",
                "Fiyat: 12.499,00 TL, aynı gün ücretsiz kargo."
            ),
            translatedText = "Sony WH-1000XM5 Wireless Over-Ear Headphones (Black)\nRating: 4.8 (4,112 Reviews)\nFree Same-Day Shipping\nPrice: 12,499.00 TRY"
        ),
        ScreenshotUiItem(
            id = "shot_chat",
            title = "Ahmet Yılmaz — Toplantı & IBAN",
            subtitleHighlight = "Saat 15:00 • IBAN Algılandı",
            category = ScreenshotCategory.WORK,
            imageRes = R.drawable.sample_chat,
            capturedAt = "21 Ağu 2026, 14:34",
            resolution = "1179 × 2556",
            fileSize = "446 KB",
            confidencePercent = 97,
            hasDate = true,
            hasAmountOrIban = true,
            hasReminder = false,
            extractedFields = listOf(
                ExtractedField(R.string.field_person, "Ahmet Yılmaz"),
                ExtractedField(R.string.field_meeting_time, "Bugün • 15:00"),
                ExtractedField(R.string.field_iban, "TR32 0006 2000 1122 3344 5566 77", copyable = true)
            ),
            suggestedActions = listOf(
                SmartActionType.COPY_IBAN,
                SmartActionType.ADD_CALENDAR,
                SmartActionType.ADD_CONTACT,
                SmartActionType.COPY_TEXT,
                SmartActionType.SHARE
            ),
            ocrText = "Ahmet Yılmaz\nAhmet: Selam Enes, toplantı saat 15:00'te başlayacak mı?\nEnes: Evet, sunumu hazırladım link burada: https://duvanshot.app/sunum\nAhmet: IBAN: TR32 0006 2000 1122 3344 5566 77 (Garanti BBVA)",
            summaryPoints = listOf(
                "Ahmet Yılmaz ile saat 15:00 toplantısı teyit edildi.",
                "Garanti BBVA IBAN numarası ve sunum bağlantısı çıkarıldı."
            ),
            translatedText = "Ahmet Yilmaz\nAhmet: Hi Enes, will the meeting start at 15:00?\nEnes: Yes, I prepared the presentation here: https://duvanshot.app/sunum\nAhmet: IBAN: TR32 0006 2000 1122 3344 5566 77 (Garanti BBVA)"
        ),
        ScreenshotUiItem(
            id = "shot_finance",
            title = "Kredi Kartı Özeti — Duvance",
            subtitleHighlight = "3.120,50 TL • 15/09/2026",
            category = ScreenshotCategory.INVOICES,
            imageRes = R.drawable.sample_finance,
            capturedAt = "01 Eyl 2026, 11:25",
            resolution = "1080 × 2186",
            fileSize = "460 KB",
            confidencePercent = 96,
            hasDate = true,
            hasAmountOrIban = true,
            hasReminder = true,
            extractedFields = listOf(
                ExtractedField(R.string.field_amount, "3.120,50 TL", copyable = true),
                ExtractedField(R.string.field_due_date, "15/09/2026"),
                ExtractedField(R.string.field_iban, "TR89 0006 2000 1234 5678 9012 34", copyable = true)
            ),
            suggestedActions = listOf(
                SmartActionType.CREATE_REMINDER,
                SmartActionType.COPY_IBAN,
                SmartActionType.SAVE_PDF,
                SmartActionType.COPY_TEXT
            ),
            ocrText = "Vadesiz TL Hesabı • Bakiye: 15.450,75 TL\nIBAN: TR89 0006 2000 1234 5678 9012 34\nDuvance Gold Kart • Güncel Borç: 3.120,50 TL\nSon Ödeme Tarihi: 15/09/2026",
            summaryPoints = listOf(
                "Duvance Gold Kart güncel borcu 3.120,50 TL.",
                "Son ödeme tarihi 15/09/2026 ve hesap IBAN'ı algılandı."
            ),
            translatedText = "Checking TRY Account • Balance: 15,450.75 TRY\nIBAN: TR89 0006 2000 1234 5678 9012 34\nDuvance Gold Card • Current Balance Due: 3,120.50 TRY\nDue Date: 15/09/2026"
        ),
        ScreenshotUiItem(
            id = "shot_location",
            title = "Anıtkabir Yol Tarifi — Ankara",
            subtitleHighlight = "8,4 km • 25 dk",
            category = ScreenshotCategory.NOTES,
            imageRes = R.drawable.sample_location,
            capturedAt = "18 Ağu 2026, 15:30",
            resolution = "1179 × 2556",
            fileSize = "495 KB",
            confidencePercent = 94,
            hasDate = false,
            hasAmountOrIban = false,
            hasReminder = false,
            extractedFields = listOf(
                ExtractedField(R.string.field_destination, "Anıtkabir, Çankaya"),
                ExtractedField(R.string.field_eta, "25 dk • 8,4 km")
            ),
            suggestedActions = listOf(
                SmartActionType.OPEN_MAP,
                SmartActionType.ADD_COLLECTION,
                SmartActionType.COPY_TEXT,
                SmartActionType.SHARE
            ),
            ocrText = "Anıtkabir, Çankaya\n600 m sonra İnönü Bulvarı yönünde sağa dönün\nAnkara • Varış Süresi: 25 dk • 8,4 km (17:30)",
            summaryPoints = listOf(
                "Çankaya / Anıtkabir navigasyon rotası.",
                "Tahmini varış süresi 25 dakika (8,4 km)."
            ),
            translatedText = "Anitkabir, Cankaya, Ankara\nTurn right in 600 m toward Inonu Boulevard\nETA: 25 min • 8.4 km (17:30)"
        ),
        ScreenshotUiItem(
            id = "shot_food",
            title = "Burger Lab Sipariş Takibi",
            subtitleHighlight = "385,00 TL • #YM-849201",
            category = ScreenshotCategory.OTHER,
            imageRes = R.drawable.sample_food,
            capturedAt = "17 Ağu 2026, 15:30",
            resolution = "1179 × 2556",
            fileSize = "390 KB",
            confidencePercent = 93,
            hasDate = false,
            hasAmountOrIban = true,
            hasReminder = false,
            extractedFields = listOf(
                ExtractedField(R.string.field_amount, "385,00 TL", copyable = true),
                ExtractedField(R.string.field_destination, "Moda Mah. Kadıköy")
            ),
            suggestedActions = listOf(
                SmartActionType.COPY_TEXT,
                SmartActionType.OPEN_MAP,
                SmartActionType.SHARE
            ),
            ocrText = "Sipariş Durumu #YM-849201\nKurye Yolda • Tahmini Teslimat: 20-30 dk\nTeslimat Adresi: Moda Mah. Ağabey Sok. No:14 Kadıköy/İstanbul\nBurger Lab - Kadıköy • Toplam Tutar: 385,00 TL",
            summaryPoints = listOf(
                "Burger Lab Kadıköy siparişi (#YM-849201).",
                "Toplam tutar 385,00 TL, teslimat adresi Moda Mah."
            ),
            translatedText = "Order Status #YM-849201\nCourier on the way • Estimated delivery: 20-30 min\nAddress: Moda St. No:14 Kadikoy/Istanbul\nTotal: 385.00 TRY"
        )
    )

    val homeSuggestions: List<SmartSuggestionUi> = listOf(
        SmartSuggestionUi(
            id = "sug_invoice",
            screenshotId = "shot_invoice",
            category = ScreenshotCategory.INVOICES,
            title = "Fatura son ödeme tarihi",
            subtitle = "2.400,00 TL • 20 Ağu • Hatırlatıcı oluşturulabilir.",
            primaryAction = SmartActionType.CREATE_REMINDER,
            hasUrgentDot = true
        ),
        SmartSuggestionUi(
            id = "sug_travel",
            screenshotId = "shot_travel",
            category = ScreenshotCategory.TRAVEL,
            title = "Seyahat bilgisi bulundu",
            subtitle = "IST → AYT (TK 2410) • Takvime veya koleksiyona ekle.",
            primaryAction = SmartActionType.ADD_CALENDAR,
            hasUrgentDot = false
        ),
        SmartSuggestionUi(
            id = "sug_chat",
            screenshotId = "shot_chat",
            category = ScreenshotCategory.WORK,
            title = "Toplantı ve IBAN algılandı",
            subtitle = "Ahmet Yılmaz • 15:00 toplantısı & Garanti IBAN",
            primaryAction = SmartActionType.COPY_IBAN,
            hasUrgentDot = false
        )
    )

    val weeklySeries: List<Float> = listOf(12f, 19f, 15f, 28f, 22f, 34f, 29f)
    val monthlySeries: List<Float> = listOf(42f, 58f, 51f, 76f, 64f, 89f, 94f)
    val allTimeSeries: List<Float> = listOf(90f, 130f, 165f, 190f, 215f, 232f, 248f)

    val recentQueries: List<String> = listOf("IBAN", "Fatura", "IST", "2.400", "Kadıköy")
}

package ai.erythro;

import java.util.List;
import java.util.Locale;

/**
 * Short commercial coverage annex for PDF/Markdown.
 * Deliberately omits lab protocol, tools, endpoints and scoring internals.
 * Injected into Pro, Diagnostic and Free (preview) A4-4 reports.
 */
public final class ReportScopeOfWork {

    private ReportScopeOfWork() {}

    public static String inject(String html, String lang, String localesStr) {
        if (html == null || html.isBlank()) {
            return html;
        }
        int styleEnd = html.lastIndexOf("</style>");
        if (styleEnd >= 0) {
            html = html.substring(0, styleEnd) + CSS + html.substring(styleEnd);
        }
        String section = htmlSection(lang, localesStr, 5, 5, A44Tier.PRO);
        String marker = "<!-- {{SCOPE_OF_WORK}} -->";
        if (html.contains(marker)) {
            return html.replace(marker, section);
        }
        String needleLf = "    </div>\n        </td></tr></tbody>";
        String needleCrlf = "    </div>\r\n        </td></tr></tbody>";
        int pos = html.lastIndexOf(needleCrlf);
        String needle = needleCrlf;
        if (pos < 0) {
            pos = html.lastIndexOf(needleLf);
            needle = needleLf;
        }
        if (pos >= 0) {
            return html.substring(0, pos) + section + needle + html.substring(pos + needle.length());
        }
        return html;
    }

    public static String sectionRow(String lang, String localesStr) {
        return sectionRow(lang, localesStr, 5, 5, A44Tier.PRO);
    }

    public static String sectionRow(String lang, String localesStr, int pageCap) {
        return sectionRow(lang, localesStr, pageCap, pageCap, A44Tier.PRO);
    }

    public static String sectionRow(String lang, String localesStr, int labPages, int disclosedPages, A44Tier tier) {
        return htmlSection(lang, localesStr, labPages, disclosedPages, tier);
    }

    public static String markdown(String lang, List<String> locales) {
        String localesStr = locales == null || locales.isEmpty()
                ? ""
                : String.join(", ", locales).toUpperCase(Locale.ROOT);
        Copy copy = copyFor(lang);
        StringBuilder sb = new StringBuilder();
        sb.append("\n## ").append(copy.mdTitle).append("\n\n");
        sb.append(plain(copy.lead, localesStr)).append("\n\n");
        for (String item : coverageItems(copy, localesStr, 5, 5, A44Tier.PRO)) {
            sb.append("- ").append(item).append("\n");
        }
        sb.append("\n").append(plain(copy.closing, localesStr)).append("\n");
        return sb.toString();
    }

    private static String htmlSection(String lang, String localesStr, int labPages, int disclosedPages, A44Tier tier) {
        Copy copy = copyFor(lang);
        String localesDisp = localesStr == null || localesStr.isBlank() ? "—" : esc(localesStr);
        String lead = leadFor(copy, tier).replace("{{LOCALES}}", localesDisp);
        String closing = closingFor(copy, tier);
        StringBuilder items = new StringBuilder();
        items.append("<ul class=\"scope-items\">");
        for (String item : coverageItems(copy, localesStr, labPages, disclosedPages, tier)) {
            items.append("<li>").append(esc(item)).append("</li>");
        }
        items.append("</ul>");

        return "\n        <div class=\"section-row section-scope\">\n"
                + "            <div class=\"section-toc\">\n"
                + "                <div class=\"toc-item\">\n"
                + "                    <div class=\"toc-bar\"></div>\n"
                + "                    <div class=\"toc-text\">" + copy.tocHtml + "</div>\n"
                + "                </div>\n"
                + "            </div>\n"
                + "            <div class=\"section-content\">\n"
                + "                <div class=\"scope\">\n"
                + "                    <p class=\"scope-lead\">"
                + lead
                + "</p>\n"
                + items
                + "                    <p class=\"scope-note\">" + closing + "</p>\n"
                + "                </div>\n"
                + "            </div>\n"
                + "        </div>\n";
    }

    private static String leadFor(Copy copy, A44Tier tier) {
        if (tier == A44Tier.FREE) {
            return copy.leadPreview;
        }
        if (tier == A44Tier.DIAGNOSTIC) {
            return copy.leadDiagnostic;
        }
        return copy.lead;
    }

    private static String closingFor(Copy copy, A44Tier tier) {
        if (tier == A44Tier.FREE) {
            return copy.closingPreview;
        }
        if (tier == A44Tier.DIAGNOSTIC) {
            return copy.closingDiagnostic;
        }
        return copy.closing;
    }

    private static String[] coverageItems(Copy copy, String localesStr, int labPages, int disclosedPages, A44Tier tier) {
        boolean rtl = hasLocale(localesStr, "he");
        String[] src = rtl ? copy.itemsWithRtl : copy.items;
        String[] out = new String[src.length];
        String lab = String.valueOf(Math.max(1, labPages));
        String shown = String.valueOf(Math.max(1, disclosedPages));
        for (int i = 0; i < src.length; i++) {
            String item = src[i];
            if (i == src.length - 1) {
                item = tier == A44Tier.FREE ? copy.funnelPreview : copy.funnelPaid;
            }
            out[i] = item.replace("{{LAB}}", lab).replace("{{SHOWN}}", shown).replace("{{PAGES}}", shown);
        }
        return out;
    }

    private static boolean hasLocale(String localesStr, String code) {
        if (localesStr == null || localesStr.isBlank() || code == null || code.isBlank()) {
            return false;
        }
        String needle = code.trim().toLowerCase(Locale.ROOT);
        for (String part : localesStr.split("[,/|]")) {
            if (part.trim().toLowerCase(Locale.ROOT).equals(needle)) {
                return true;
            }
        }
        return false;
    }

    private static String plain(String html, String localesStr) {
        String locales = localesStr == null || localesStr.isBlank() ? "—" : localesStr;
        return html.replace("{{LOCALES}}", locales).replaceAll("<[^>]+>", "");
    }

    private static String esc(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    private static Copy copyFor(String lang) {
        if (lang == null) return RU;
        return switch (lang.trim().toLowerCase(Locale.ROOT)) {
            case "en" -> EN;
            case "he" -> HE;
            default -> RU;
        };
    }

    private record Copy(
            String tocHtml,
            String mdTitle,
            String lead,
            String leadDiagnostic,
            String leadPreview,
            String closing,
            String closingDiagnostic,
            String closingPreview,
            String funnelPaid,
            String funnelPreview,
            String[] items,
            String[] itemsWithRtl
    ) {}

    private static final String CSS = """

    .section-row.section-scope {
        page-break-inside: avoid;
        break-inside: avoid;
    }
    .section-scope .section-toc {
        padding-top: 20rem;
    }
    .section-scope .section-content {
        width: 379rem;
        margin: 20rem;
        padding: 30rem;
        background: #ffffff;
        box-sizing: border-box;
    }
    .scope {
        width: auto;
        margin: 0;
    }
    .scope-lead {
        font-size: 8rem;
        font-weight: 400;
        line-height: 12rem;
        color: #1e1e1e;
        margin: 0 0 8rem 0;
    }
    .scope-items {
        margin: 0 0 8rem 0;
        padding: 0 4rem 0 16rem;
    }
    .scope-items li {
        font-size: 8rem;
        line-height: 13rem;
        color: #1e1e1e;
        padding: 0;
        margin: 0 0 3rem 0;
    }
    .scope-items li::marker {
        color: #e52421;
    }
    .scope-note {
        font-size: 7rem;
        line-height: 11rem;
        color: #3f3f3f;
        margin: 0;
        padding: 6rem 8rem;
        background: #ffffff;
        border-left: 2rem solid #e52421;
        box-sizing: border-box;
    }
    html.rtl-report .scope-items {
        padding: 0 16rem 0 4rem;
    }
    html.rtl-report .scope-note {
        border-left: none;
        border-right: 2rem solid #e52421;
    }
""";

    private static final String[] RU_ITEMS = {
            "Скорость и мобильный UX — насколько сайт держит рекламный трафик на смартфоне",
            "Лидогенерация — формы, антиспам и канал мгновенного ответа",
            "SEO и превью в поиске и мессенджерах",
            "Безопасность соединения и стабильность работы сайта",
            "Видимость бренда для AI-ассистентов и поисковых систем нового поколения",
            "Ключевые коммерческие страницы воронки — до {{PAGES}} URL, не только главная"
    };
    private static final String[] RU_ITEMS_RTL = {
            RU_ITEMS[0], RU_ITEMS[1], RU_ITEMS[2], RU_ITEMS[3], RU_ITEMS[4],
            "Версия на иврите и RTL-вёрстка для аудитории Израиля",
            RU_ITEMS[5]
    };

    private static final Copy RU = new Copy(
            "протокол<br>выполненного<br>аудита",
            "9. Протокол выполненного аудита",
            "В этом коммерческом отчёте сайт проверен по языковым версиям <strong>{{LOCALES}}</strong> "
                    + "на мобильном и десктопе. Ниже — контуры, которые закрыты в работе. "
                    + "Детальный лабораторный протокол остаётся у Erythro.ai; клиенту передаются выводы и приоритеты.",
            "В этом диагностическом отчёте сайт проверен по языковым версиям <strong>{{LOCALES}}</strong> "
                    + "на мобильном и десктопе. Ниже — контуры, которые закрыты в работе. "
                    + "Рекомендации и план исправления — в полном отчёте Pro.",
            "В этом превью сайт проверен по языковым версиям <strong>{{LOCALES}}</strong> "
                    + "на мобильном и десктопе. Ниже — контуры, которые закрыты в работе. "
                    + "Детальный лабораторный протокол, полный чеклист и план исправления — в полном отчёте.",
            "В отчёт входят executive scorecard, топ-3 уязвимости конверсии, сводная таблица статусов "
                    + "и метрики загрузки. Сырые технические данные по запросу — не часть публикуемого PDF.",
            "В отчёт входят executive scorecard, топ-3 уязвимости конверсии, сводная таблица статусов "
                    + "и метрики загрузки. Рекомендации по исправлению — в полном отчёте.",
            "В превью входят executive scorecard, топ-3 уязвимости конверсии и метрики загрузки. "
                    + "Полный чеклист, таблица статусов и план исправления — в полном отчёте.",
            "Ключевые коммерческие страницы воронки — в лаборатории {{LAB}} URL; в этом отчёте раскрыто {{SHOWN}}",
            "Ключевые коммерческие страницы воронки — в лаборатории {{LAB}} URL; в этом превью раскрыта главная",
            RU_ITEMS,
            RU_ITEMS_RTL
    );

    private static final String[] EN_ITEMS = {
            "Speed and mobile UX — whether the site holds paid traffic on a phone",
            "Lead capture — forms, anti-spam and an instant-response channel",
            "SEO and link previews in search and messengers",
            "Connection security and runtime stability",
            "Brand visibility for AI assistants and next-generation search",
            "Key funnel pages — up to {{PAGES}} URLs, not only the homepage"
    };
    private static final String[] EN_ITEMS_RTL = {
            EN_ITEMS[0], EN_ITEMS[1], EN_ITEMS[2], EN_ITEMS[3], EN_ITEMS[4],
            "Hebrew version and RTL layout for the Israel audience",
            EN_ITEMS[5]
    };

    private static final Copy EN = new Copy(
            "completed<br>audit protocol",
            "9. Completed audit protocol",
            "This commercial report covers the site in locales <strong>{{LOCALES}}</strong> "
                    + "on mobile and desktop. The contours below are in scope. "
                    + "The lab protocol stays with Erythro.ai; you receive findings and priorities.",
            "This diagnostic report covers the site in locales <strong>{{LOCALES}}</strong> "
                    + "on mobile and desktop. The contours below are in scope. "
                    + "Recommendations and the fix plan are in the full Pro report.",
            "This preview covers the site in locales <strong>{{LOCALES}}</strong> "
                    + "on mobile and desktop. The contours below are in scope. "
                    + "The lab protocol, full checklist and fix plan are in the paid report.",
            "The pack includes the executive scorecard, the top-3 conversion gaps, the status table "
                    + "and load metrics. Raw technical dumps are available on request — not in this PDF.",
            "The pack includes the executive scorecard, the top-3 conversion gaps, the status table "
                    + "and load metrics. Fix recommendations are in the full report.",
            "This preview includes the executive scorecard, the top-3 conversion gaps and load metrics. "
                    + "The full checklist, status table and fix plan are in the paid report.",
            "Key funnel pages — {{LAB}} URLs in the lab; this report discloses {{SHOWN}}",
            "Key funnel pages — {{LAB}} URLs in the lab; this preview discloses the homepage",
            EN_ITEMS,
            EN_ITEMS_RTL
    );

    private static final String[] HE_ITEMS = {
            "מהירות ו-UX מובייל — האם האתר מחזיק טראפיק ממומן בטלפון",
            "לידים — טפסים, אנטי-ספאם וערוץ מענה מיידי",
            "SEO ותצוגות מקדימות בחיפוש ובמסנג'רים",
            "אבטחת החיבור ויציבות זמן הריצה",
            "נראות המותג לעוזרי AI ולחיפוש מהדור הבא",
            "עמודי משפך מרכזיים — עד {{PAGES}} URL, לא רק דף הבית"
    };
    private static final String[] HE_ITEMS_RTL = {
            HE_ITEMS[0], HE_ITEMS[1], HE_ITEMS[2], HE_ITEMS[3], HE_ITEMS[4],
            "גרסה עברית ופריסת RTL לקהל בישראל",
            HE_ITEMS[5]
    };

    private static final Copy HE = new Copy(
            "פרוטוקול<br>האודיט<br>שבוצע",
            "9. פרוטוקול האודיט שבוצע",
            "הדוח המסחרי הזה מכסה את האתר בשפות <strong>{{LOCALES}}</strong> "
                    + "במובייל ובדסקטופ. להלן המתארים שנבדקו. "
                    + "פרוטוקול המעבדה נשאר אצל Erythro.ai; אתם מקבלים מסקנות וסדרי עדיפויות.",
            "דוח האבחון הזה מכסה את האתר בשפות <strong>{{LOCALES}}</strong> "
                    + "במובייל ובדסקטופ. להלן המתארים שנבדקו. "
                    + "המלצות ותוכנית התיקון — בדוח Pro המלא.",
            "התצוגה המקדימה מכסה את האתר בשפות <strong>{{LOCALES}}</strong> "
                    + "במובייל ובדסקטופ. להלן המתארים שנבדקו. "
                    + "פרוטוקול המעבדה, רשימת הבדיקות המלאה ותוכנית התיקון — בדוח המלא.",
            "החבילה כוללת scorecard להנהלה, 3 פערים מובילים בקונברסיה, טבלת סטטוסים "
                    + "ומדדי טעינה. נתונים טכניים גולמיים לפי בקשה — לא ב-PDF הזה.",
            "החבילה כוללת scorecard להנהלה, 3 פערים מובילים בקונברסיה, טבלת סטטוסים "
                    + "ומדדי טעינה. המלצות לתיקון — בדוח המלא.",
            "התצוגה המקדימה כוללת scorecard להנהלה, 3 פערים מובילים בקונברסיה ומדדי טעינה. "
                    + "רשימת הבדיקות המלאה, טבלת הסטטוסים ותוכנית התיקון — בדוח המלא.",
            "עמודי משפך — {{LAB}} URL במעבדה; בדוח זה נחשפים {{SHOWN}}",
            "עמודי משפך — {{LAB}} URL במעבדה; בתצוגה המקדימה נחשף דף הבית",
            HE_ITEMS,
            HE_ITEMS_RTL
    );
}

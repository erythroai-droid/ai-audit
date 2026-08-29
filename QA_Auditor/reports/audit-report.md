# 📊 QA Audit Report: https://erythro.ai/
**Дата проверки:** 2026-08-29 03:43:59 (IDT)  
**Проверяемые локали:** en, ru, he

## EXECUTIVE SUMMARY
- **Общий статус:** `PASS`
- **Ошибок сетевых запросов (HTTP 4xx/5xx):** 0
- **Сообщений Dev Console / JS Ошибок:** 26

## 1. 🖥️ DEV CONSOLE & UNCAUGHT JS ERRORS
| Error Type | Message / Exception | Source Location | Active Locale |
| :--- | :--- | :--- | :--- |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | en |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | en |
| `error` | Refused to load the script 'https://cdnjs.cloudflare.com/ajax/libs/axe-core/4.10.2/axe.min.js' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `:8:0` | en |
| `warning` | The resource https://erythro.ai/_next/static/media/e4af272ccee01ff0-s.p.woff2?dpl=dpl_BTC9YNTSnXNtErYL542wn3VUoKGo was preloaded using link preload but not used within a few seconds from the window's load event. Please make sure it has an appropriate `as` value and it is preloaded intentionally. | `https://erythro.ai/:0:0` | en |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | ru |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | ru |
| `error` | Refused to load the script 'https://cdnjs.cloudflare.com/ajax/libs/axe-core/4.10.2/axe.min.js' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `:8:0` | ru |
| `warning` | The resource https://erythro.ai/_next/static/media/e4af272ccee01ff0-s.p.woff2?dpl=dpl_BTC9YNTSnXNtErYL542wn3VUoKGo was preloaded using link preload but not used within a few seconds from the window's load event. Please make sure it has an appropriate `as` value and it is preloaded intentionally. | `https://erythro.ai/:0:0` | ru |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | he |
| `error` | Refused to load the script 'https://cdnjs.cloudflare.com/ajax/libs/axe-core/4.10.2/axe.min.js' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `:8:0` | he |
| `warning` | The resource https://erythro.ai/_next/static/media/e4af272ccee01ff0-s.p.woff2?dpl=dpl_BTC9YNTSnXNtErYL542wn3VUoKGo was preloaded using link preload but not used within a few seconds from the window's load event. Please make sure it has an appropriate `as` value and it is preloaded intentionally. | `https://erythro.ai/:0:0` | he |
| `warning` | The resource https://erythro.ai/_next/image?url=https%3A%2F%2Fwgw9moyqjdjcaq9l.public.blob.vercel-storage.com%2FHero_Mobile.webp&w=640&q=70 was preloaded using link preload but not used within a few seconds from the window's load event. Please make sure it has an appropriate `as` value and it is preloaded intentionally. | `https://erythro.ai/:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/:0:0` | he |
| `warning` | The resource https://erythro.ai/_next/static/media/e4af272ccee01ff0-s.p.woff2?dpl=dpl_BTC9YNTSnXNtErYL542wn3VUoKGo was preloaded using link preload but not used within a few seconds from the window's load event. Please make sure it has an appropriate `as` value and it is preloaded intentionally. | `https://erythro.ai/:0:0` | he |
| `warning` | The resource https://erythro.ai/_next/image?url=https%3A%2F%2Fwgw9moyqjdjcaq9l.public.blob.vercel-storage.com%2FHero_Mobile.webp&w=640&q=70 was preloaded using link preload but not used within a few seconds from the window's load event. Please make sure it has an appropriate `as` value and it is preloaded intentionally. | `https://erythro.ai/:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/portfolio:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/contacts:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/services/enterprise-engineering:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/portfolio/next-project:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/order/enterprise-custom:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/services/design-branding:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/services/development:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/services/ai-automation:0:0` | he |
| `error` | Refused to load the script 'https://static.cloudflareinsights.com/beacon.min.js/v3d52b47920f24c319d37e2661827c42b1787588026925' because it violates the following Content Security Policy directive: "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com". Note that 'script-src-elem' was not explicitly set, so 'script-src' is used as a fallback.  | `https://erythro.ai/about:0:0` | he |

## 2. ⚡ SPEED TEST & PERFORMANCE METRICS (PAGESPEED INSIGHTS)
| Strategy | Status | Performance | Accessibility | Best Practices | SEO | FCP | LCP | CLS |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `mobile` | `SUCCESS` | 81 | 100 | 92 | 100 | 2.0 s | 4.2 s | 0.001 |
| `desktop` | `SUCCESS` | 91 | 100 | 92 | 100 | 0.6 s | 1.2 s | 0 |

## 3. 🌐 NETWORK & RESOURCE ERRORS
Сетевых ошибок HTTP 4xx/5xx не обнаружено.

## 4. 📱 MOBILE UX (375x667)
| Locale | Overflow-X | Document Width | RTL Declared | Offenders |
| :--- | :--- | :--- | :--- | :--- |
| `en` | 0 px | 375 | - | - |
| `ru` | 0 px | 375 | - | - |
| `he` | 0 px | 375 | true | - |

## 5. 🎯 LEAD CAPTURE & ANTI-SPAM
- **Форм на странице:** 1
- **Поля контакта:** email — да, телефон — да, имя — да
- **Кнопка отправки:** да
- **Защита от спама:** Honeypot
- **Чат-виджет:** нет
- **Ссылки в мессенджеры:** https://t.me/erythro_ai, https://wa.me/972505308305

## 6. 🔐 INFRASTRUCTURE & SECURITY HEADERS
- **HTTPS:** true | **HTTP-статус:** 200 | **TTFB:** 480 ms
- **robots.txt:** 200 | **sitemap.xml:** 200 (URL в карте: 19)

| Security Header | Value |
| :--- | :--- |
| `HSTS` | max-age=63072000 |
| `CSP` | default-src 'self'; script-src 'self' 'unsafe-inline' 'unsafe-eval' https://www.googletagmanager.com https://www.google-analytics.com https://va.vercel-scripts.com; style-src 'self' 'unsafe-inline'; img-src 'self' data: blob: https:; font-src 'self' data:; connect-src 'self' https://www.google-analytics.com https://region1.google-analytics.com https://vitals.vercel-insights.com https://*.public.blob.vercel-storage.com; media-src 'self' blob: https:; frame-ancestors 'self'; base-uri 'self'; form-action 'self' |
| `X-Frame-Options` | SAMEORIGIN |
| `X-Content-Type-Options` | nosniff |
| `Referrer-Policy` | strict-origin-when-cross-origin |
| `Permissions-Policy` | camera=(), microphone=(), geolocation=(), interest-cohort=() |

## 7. 🤖 AI VISIBILITY & BRAND DISCOVERY
- **AI Visibility score:** 100/100 (7/7 checks, вес scorecard без изменений)
- **Agent Readiness L1:** 5/5 (100%) — отчёт, без веса в overall

| Check | Status | Details | Fix hint |
| :--- | :--- | :--- | :--- |
| llms.txt | ✅ | HTTP 200, markdown OK | — |
| MCP manifest | ✅ | JSON mcp_version + endpoints | — |
| Organization schema | ✅ | JSON-LD Organization на главной | — |
| Brand Facts /about | ✅ | HTTP 200 | — |
| Robots AI bots | ✅ | Allow для AI-ботов | — |
| GA4 / dataLayer | ✅ | dataLayer + consent stub | — |
| FAQ schema | ✅ | FAQPage mainEntity найден | — |

#### Agent Readiness — Level 1

| Check | Status | Details | Fix hint |
| :--- | :--- | :--- | :--- |
| robots.txt (house rules) | ✅ | HTTP 200 | — |
| Sitemap для агентов | ✅ | Sitemap: https://erythro.ai/sitemap.xml; loc=19; lastmod=0.632 | — |
| AI Crawler Rules | ✅ | Allow: [GPTBot, ChatGPT-User, ClaudeBot, anthropic-ai, CCBot, Google-Extended, Applebot-Extended, PerplexityBot] | — |
| Content Signals | ✅ | {ai-train=no, search=yes, ai-input=yes} | — |
| Markdown Negotiation | ✅ | text/markdown; charset=utf-8; rel=alternate; нет Vary: Accept | — |

## 8. 🧭 AGENT BROWSE (КЛЮЧЕВЫЕ СТРАНИЦЫ)
- **Просмотрено страниц:** 10 / лимит 10 (кандидатов: 22)
- **Успешно открыто:** 10 | битых/soft-404: 0
- **CTA на внутренних:** 9 | форм на внутренних: 1

| URL | HTTP | Title | Forms | CTA | OK |
| :--- | :--- | :--- | :--- | :--- | :--- |
| https://erythro.ai/ | 200 | Erythro.ai \| סוכנות דיגיטל ואוטומציית AI מתקדמת | 0 | true | true |
| https://erythro.ai/portfolio | 200 | Portfolio \| Erythro.ai | 0 | true | true |
| https://erythro.ai/contacts | 200 | יצירת קשר \| Erythro.ai | 1 | true | true |
| https://erythro.ai/services/enterprise-engineering | 200 | פיתוח אתרים ארגוניים ושירותי Backend בעומס גבוה \| Erythro.ai | 0 | true | true |
| https://erythro.ai/portfolio/next-project | 200 | הפרויקט הבא \| Portfolio \| Erythro.ai | 0 | true | true |
| https://erythro.ai/order/enterprise-custom | 200 | פיתוח מערכות Enterprise ואוטומציית AI מותאמת אישית \| Erythro.ai | 0 | true | true |
| https://erythro.ai/services/design-branding | 200 | שירותי עיצוב אתרים, מיתוג ו-Motion UX/UI פרימיום \| Erythro.ai | 0 | true | true |
| https://erythro.ai/services/development | 200 | פיתוח פתרונות אינטרנט B2B, Java Spring Boot ו-Next.js \| Erythro.ai | 0 | true | true |
| https://erythro.ai/services/ai-automation | 200 | שירותי בינה מלאכותית ואוטומציה: סוכני בינה מלאכותית ייעודיים, צ'אטבוטים ובינה מלאכותית קולית \| Erythro.ai | 0 | true | true |
| https://erythro.ai/about | 200 | אודות Erythro.ai \| Erythro.ai | 0 | true | true |

**Gemini-вердикт:** Путь к заявке осложнен: лид-форма есть только на странице контактов. На ключевых продуктовых страницах и целевой /order/enterprise-custom формы отсутствуют.
- Пробелы воронки: Отсутствие форм обратной связи на сервисных страницах; Отсутствие формы конверсии на целевой странице заказа /order/enterprise-custom; Высокий отток из-за необходимости лишнего перехода на страницу контактов
- Приоритет: Добавить встроенные лид-формы на страницу заказа /order/enterprise-custom и в CTA-блоки сервисных страниц.
- Токены Gemini: 1939 (prompt: 703, response: 127)


## 9. Протокол выполненного аудита

В этом коммерческом отчёте сайт проверен по языковым версиям EN, RU, HE на мобильном и десктопе. Ниже — контуры, которые закрыты в работе. Детальный лабораторный протокол остаётся у Erythro.ai; клиенту передаются выводы и приоритеты.

- Скорость и мобильный UX — насколько сайт держит рекламный трафик на смартфоне
- Лидогенерация — формы, антиспам и канал мгновенного ответа
- SEO и превью в поиске и мессенджерах
- Безопасность соединения и стабильность работы сайта
- Видимость бренда для AI-ассистентов и поисковых систем нового поколения
- Версия на иврите и RTL-вёрстка для аудитории Израиля
- Ключевые коммерческие страницы воронки — в лаборатории 5 URL; в этом отчёте раскрыто 5

В отчёт входят executive scorecard, топ-3 уязвимости конверсии, сводная таблица статусов и метрики загрузки. Сырые технические данные по запросу — не часть публикуемого PDF.

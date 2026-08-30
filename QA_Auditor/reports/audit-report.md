# 📊 QA Audit Report: https://pizza-na-dom.mk.ua/
**Дата проверки:** 2026-08-30 02:56:49 (IDT)  
**Проверяемые локали:** en, ru

## EXECUTIVE SUMMARY
- **Общий статус:** `PASS`
- **Ошибок сетевых запросов (HTTP 4xx/5xx):** 0
- **Сообщений Dev Console / JS Ошибок:** 0

## 1. 🖥️ DEV CONSOLE & UNCAUGHT JS ERRORS
Ошибок JS и предупреждений в консоли браузера не обнаружено.

## 2. ⚡ SPEED TEST & PERFORMANCE METRICS (PAGESPEED INSIGHTS)
| Strategy | Status | Performance | Accessibility | Best Practices | SEO | FCP | LCP | CLS |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `mobile` | `SUCCESS` | 59 | 89 | 100 | 100 | 4.7 s | 11.2 s | 0 |
| `desktop` | `SUCCESS` | 88 | 89 | 100 | 100 | 0.9 s | 1.7 s | 0.103 |

## 3. 🌐 NETWORK & RESOURCE ERRORS
Сетевых ошибок HTTP 4xx/5xx не обнаружено.

## 4. 📱 MOBILE UX (375x667)
| Locale | Overflow-X | Document Width | RTL Declared | Offenders |
| :--- | :--- | :--- | :--- | :--- |
| `en` | 0 px | 375 | - | - |
| `ru` | 0 px | 375 | - | - |

## 5. 🎯 LEAD CAPTURE & ANTI-SPAM
- **Форм на странице:** 0
- **Поля контакта:** email — нет, телефон — нет, имя — нет
- **Кнопка отправки:** нет
- **Защита от спама:** не обнаружена
- **Чат-виджет:** нет
- **Ссылки в мессенджеры:** нет

## 6. 🔐 INFRASTRUCTURE & SECURITY HEADERS
- **HTTPS:** true | **HTTP-статус:** 200 | **TTFB:** 114 ms
- **robots.txt:** 404 | **sitemap.xml:** 404 (URL в карте: 0)

| Security Header | Value |
| :--- | :--- |
| `HSTS` | max-age=31536000 ; includeSubDomains |
| `CSP` | ❌ отсутствует |
| `X-Frame-Options` | DENY |
| `X-Content-Type-Options` | nosniff |
| `Referrer-Policy` | ❌ отсутствует |
| `Permissions-Policy` | ❌ отсутствует |

## 7. 🤖 AI VISIBILITY & BRAND DISCOVERY
- **AI Visibility score:** 29/100 (2/7 checks, вес scorecard без изменений)
- **Agent Readiness L1:** 0/5 (0%) — отчёт, без веса в overall

| Check | Status | Details | Fix hint |
| :--- | :--- | :--- | :--- |
| llms.txt | ⚠️ | Код 404 | Создайте /llms.txt по спецификации llmstxt.org |
| MCP manifest | ⚠️ | Код 200 | Добавьте GET /.well-known/mcp (JSON manifest) |
| Organization schema | ❌ | Schema не найден | JSON-LD Organization в layout с name, url, logo, sameAs, contactPoint |
| Brand Facts /about | ⚠️ | Страница недоступна | Опубликуйте /about с фактами бренда и контактами |
| Robots AI bots | ✅ | Allow для AI-ботов | — |
| GA4 / dataLayer | ⚠️ | Неполный bootstrap | Добавьте GA4 Consent Mode stub в head до cookie banner |
| FAQ schema | ⚠️ | FAQPage не найден | Добавьте FAQPage JSON-LD для AI-сниппетов |

#### Agent Readiness — Level 1

| Check | Status | Details | Fix hint |
| :--- | :--- | :--- | :--- |
| robots.txt (house rules) | ⚠️ | HTTP 404 | Опубликуйте валидный /robots.txt с User-agent и Allow/Disallow |
| Sitemap для агентов | ⚠️ | нет директивы Sitemap:; loc=0; lastmod=0.0 | Добавьте Sitemap: в robots.txt и XML с <loc> |
| AI Crawler Rules | ⚠️ | Allow: [] | Allow: / для GPTBot/ClaudeBot; выключите Cloudflare Managed robots.txt |
| Content Signals | ⚠️ | нет директивы Content-Signal: | Content-Signal: search=yes, ai-input=yes, ai-train=no (политика сайта) |
| Markdown Negotiation | ⚠️ | код 406;  | Отдавайте text/markdown по Accept: text/markdown с той же URL |

## 8. 🧭 AGENT BROWSE (КЛЮЧЕВЫЕ СТРАНИЦЫ)
- **Просмотрено страниц:** 6 / лимит 10 (кандидатов: 6)
- **Успешно открыто:** 6 | битых/soft-404: 0
- **CTA на внутренних:** 5 | форм на внутренних: 1

| URL | HTTP | Title | Forms | CTA | OK |
| :--- | :--- | :--- | :--- | :--- | :--- |
| https://pizza-na-dom.mk.ua/ | 200 | Mont Blank | 0 | true | true |
| https://pizza-na-dom.mk.ua/contacts | 200 | Contacts \| Mont Blank | 0 | true | true |
| https://pizza-na-dom.mk.ua/sign-in | 200 | Mont Blank | 1 | true | true |
| https://pizza-na-dom.mk.ua/all-offers | 200 | Mont Blank | 0 | true | true |
| https://pizza-na-dom.mk.ua/delivery | 200 | Delivery \| Mont Blank | 0 | true | true |
| https://pizza-na-dom.mk.ua/catalog/farm-gastronomy | 200 | Farm gastronomy \| Mont Blank | 0 | true | true |

**Gemini-вердикт:** Путь к заявке усложнен: отсутствуют формы заказа на страницах каталога и контактов, а единственная форма ведет на авторизацию.
- Пробелы воронки: Отсутствие корзины и формы быстрого заказа в каталоге; Обязательная авторизация (sign-in) для совершения целевого действия; Отсутствие формы обратной связи на странице контактов
- Приоритет: Внедрить сквозную корзину и форму оформления заказа без обязательной регистрации.
- Токены Gemini: 1439 (prompt: 387, response: 109)


## 9. Протокол выполненного аудита

Лаборатория Erythro.ai проверила pizza-na-dom.mk.ua в локалях EN, RU на мобильном (iPhone SE 375×667) и десктопе. 5 шкал scorecard и 7 баллов AI Visibility — это свод, не объём лаборатории.

**73 типов сигналов**  
**165 наблюдений**  
**2 локали · 56 проверок**  
**Lighthouse × 2**  
**лаборатория 6 URL**  

- Сеть и безопасность — 13 параметров: HTTPS, HTTP-статус главной, TTFB, Server, 6 заголовков (HSTS, CSP, X-Frame-Options, X-Content-Type-Options, Referrer-Policy, Permissions-Policy), ответы 4xx/5xx и runtime JS (console / PageError)
- Индексация — robots.txt, sitemap.xml (0 URL в карте), директива Sitemap:; правила для 8 AI-ботов (GPTBot, ChatGPT-User, ClaudeBot, anthropic-ai, CCBot, Google-Extended, Applebot-Extended, PerplexityBot) и флаг severe_block
- AI Visibility — GET /llms.txt, /.well-known/mcp, /api/mcp, /about; JSON-LD Organization/FAQ, link rel=describedby, dataLayer и consent stub. 7 критериев входят в балл scorecard; это не весь объём блока
- Agent Readiness Level 1 — 5 отдельных проверок (валидный robots, sitemap для агентов, правила ботов, Content-Signal, markdown negotiation). Балл L1 не входит в 7 критериев AI Visibility
- Google PageSpeed Insights — 10 метрик × 2 устройств (Performance, Accessibility, Best Practices, SEO, FCP, LCP, CLS, TBT, Speed Index, TTI)
- На каждой локали — 28 сигналов × 2 = 56: title, description, OpenGraph, canonical, hreflang, favicon, заголовки, overflow-x на 375px, формы и антиспам, axe-core WCAG 2.1 AA / IS 5568
- Орфография — LanguageTool на локалях EN и RU (с словарём исключений Erythro.ai)
- Агентный обход воронки — 6 кандидатов из sitemap и навигации; открыто 6 URL (успешно 6). На каждую страницу 9 сигналов: HTTP, title, h1, формы, CTA, soft-404, lang, dir, объём текста. В этом отчёте раскрыто 6
- Пакет Pro — 22 строк чеклиста, 6 URL воронки, scorecard и топ-3

В этот PDF входят executive scorecard (5 шкал), топ-3 уязвимости конверсии, чеклист из 22 строк, Lighthouse mobile+desktop и 6 страниц воронки. Сырой JSON — по запросу, не часть публикуемого файла.

# Agent Readiness Level 1 (Vercel / contentsignals.org)

Сбор в `QA_Auditor`: объект `ai_visibility.vercel_level1` в `reports/audit_data.json`.

## Зачем в том же аудиторе

Пять HTTP-проверок на том же origin, что и блок AI Visibility (robots.txt, sitemap, Accept: text/markdown). Отдельный агент дублировал бы парсер robots и контур PDF/MD.

## Вес scorecard

Коммерческая шкала `ai_visibility` остаётся на **7 критериях** (llms.txt, MCP, /about, robots AI, Organization, llms link, dataLayer). L1 markdown / Content-Signal / sitemap для агентов **не входят** в эти 7 и **не меняют** формулу overall (`ai_visibility * 0.11`).

Отдельное число: `vercel_level1.score` (0–100 из 5/5) и `executive_scorecard.agent_readiness_l1`.

## Пять checks

| ID | Pass |
|---|---|
| `robots_txt` | 200, не HTML, User-agent + Allow/Disallow, у `*` нет глухого `Disallow: /` |
| `sitemap` | директива `Sitemap: https://…` + XML + ≥1 `<loc>` |
| `ai_crawler_rules` | нет `severe_block` и валидный robots (L1-1) |
| `content_signals` | ≥1 директива `Content-Signal:` (search / ai-input / ai-train) |
| `markdown_negotiation` | `Accept: text/markdown` → markdown; `Accept: text/html` остаётся HTML |

## Отчёты

- Markdown: секция 7, подзаголовок Agent Readiness — Level 1 (5 строк).
- PDF / A44: две агрегированные строки (`content_signals`, `markdown_neg`).
- Findings: gaps в «ИИ-ассистенты не находят ваш сайт» + отдельные находки при fail L1-4 / L1-5.

## Спека источника

Vercel Dashboard → Improve your domain for AI agents → Level 1. Клиентский отчёт не брендируется как «Vercel».

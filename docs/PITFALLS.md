# Pitfalls — QA Auditor

## Protocol block: chips white-on-black, line-height 24, title/body split

- EXTRA_CSS used to paint `.scope-chip` gray (`#f4f4f4` / `#1e1e1e` text) after the template — chips must stay `color: #fff; background: #1e1e1e`.
- Sidebar «протокол / выполненного / аудита» is 3×24px: `.section-scope .toc-bar` must stretch (`min-height: 72px`), not the global 60px bar.
- List items split on ` — ` into `.scope-item-k` / `.scope-item-v`. Lead must not repeat chip numbers (73 types / 229 observations) or the block looks like one dense paragraph.

## Excellent cards must not show fail recommendations

- `A44Recommendations.forCheck` must branch on status. A `good` funnel page (`agent_*`) must not say «почините битые URL / soft-404».
- Same for HTTPS 6/6, GA4 stub present, /about live, etc.: keep/regression copy, not «add the missing header».

## Hebrew footer: phone and email bidi

- Do not set `direction: rtl` only on `.footer-contact-label` while `.footer-actions` stays LTR. The colon then jumps to the left of `טלפון` / `אימייל`, and the label sits on the left of the LTR value.
- Put `dir="rtl"` on the whole `.footer-contact` pair and `dir="ltr"` + `unicode-bidi: isolate` on the phone/email value.

## Protocol block must show lab volume, not 5–7 scorecard bullets

- «Протокол выполненного аудита» is the lab coverage, not the 5 executive scales or the 7 AI Visibility score points.
- Numbers come from `audit_data.json` via `ReportScopeOfWork.Stats`: unique signal types, observations (locale × funnel × Lighthouse), sitemap loc count, candidates, pages opened, pack disclosure (Free 1 / Diagnostic 5 / Pro 10 URLs).
- Free / Diagnostic protocol lists what this pack discloses (scorecard, top-3, summary cards), not the Pro 28-row check families. After the protocol, a CTA opens the full audit (`https://erythro.ai/audit`).

## A4-4 diagnostic checklist: 11 summary cards, excellent first

- Diagnostic stays at the aggregated table size (10–11 cards), not the Pro 28-row dump.
- On the page, cards go excellent → needs-attention → critical (same as Pro). Selection may still swap in failing aggregated extras (SEO/OG, a11y, TTFB, locales, agent summary) and drop spare greens so problems stay in the 11.
- Do not add per-URL `agent_*` funnel cards in Diagnostic.

## A4-4 diagnostic: missing «Решение от Erythro.ai:» in top-3 cards

- Diagnostic cards must always include the solution paragraph (`finding-box solution`), same as Free and Pro. Free/Diagnostic use the teaser copy; Pro uses the real fix.
- Do not hide it with `html.tier-diagnostic .finding-box.solution { display: none }`. That rule was meant for locked checklist recs only (`check-acc`), not the top-3 block.

## Agent Readiness / markdown negotiation

- `documentRequest()` шлёт `Accept: */*`. Проверка markdown **обязана** идти отдельным запросом с `Accept: text/markdown`. Иначе CDN/сервер всегда отдаст HTML и L1-5 ложно провалится (или наоборот — не отличить форматы).
- Нет `Vary: Accept` — CDN может отдать markdown браузеру или HTML агенту. Фиксируем `vary_accept=false` (warn), pass/fail по Content-Type и телу.
- Контрольный GET с `Accept: text/html` обязателен: если оба Accept отдают markdown, `browser_broken=true`.
- Cloudflare Managed robots.txt часто ставит `Disallow: /` для GPTBot и вырезает `Content-Signal`. На эталоне erythro.ai Managed должен быть выключен.
- Не требовать URL вида `/page.md`: эталон erythro.ai использует content negotiation на той же URL, что HTML.

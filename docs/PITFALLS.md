# Pitfalls — QA Auditor

## A4-4 diagnostic checklist: 11 summary cards, problems first

- Diagnostic stays at the aggregated table size (10–11 cards), not the Pro 28-row dump.
- Those cards must lead with critical, then needs-attention, then excellent. If the 11 scorecard lines are all green, fold in failing aggregated extras (SEO/OG, a11y, TTFB, locales, agent summary) and drop green rows to keep the count.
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

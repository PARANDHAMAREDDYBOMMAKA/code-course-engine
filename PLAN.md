# Content Plan — Faceless Programming Course

Faceless educational channel. TTS narration (ElevenLabs) + a custom Java engine
that renders animated concept explainers (headings, syntax-highlighted code,
output panels, callouts, word-synced subtitles). Long-form YouTube episodes,
later sliced into Shorts/Reels.

Engine: `app/` (Java, zero deps, Java2D -> ffmpeg). Run with `./yt`.

---

## Format
- **Primary:** 10-minute YouTube episodes, 16:9 (1920x1080).
- **Derived:** vertical 9:16 Reels/Shorts cut from episode highlights.
- Per-video format is configurable in the spec.

## Workflow per episode
1. Write the storyboard spec (`app/content/<Ep>.java`) — sections + segments.
2. `./yt render <id> --silent` — fast visuals-only preview (no API cost).
3. Review layout/pacing, iterate.
4. `./yt render <id>` — synthesize narration + final MP4 with audio.
5. Later: `./yt reel <id> <start> <end>` — cut a 9:16 reel (planned).

---

## Curriculum — Python Series (then other languages)

| # | Episode | Focus | Status |
|---|---------|-------|--------|
| 1 | What is Python? | What/why/where, how it runs, first program | TODO |
| 2 | Fundamentals I | Variables, data types, operators | TODO |
| 3 | Fundamentals II | Strings, I/O, type conversion | TODO |
| 4 | Collections | list, tuple, dict, set | TODO |
| 5 | Control flow (clauses) | if/elif/else, for, while, break/continue | TODO |
| 6 | Functions | def, args, return, scope, lambda | TODO |
| 7 | Modules & stdlib | import, pip, useful modules | TODO |
| 8 | Files & errors | open/read/write, try/except | TODO |
| 9 | OOP | classes, objects, methods, inheritance | TODO |
| 10 | Use cases / projects | automation, data, web, scripting | TODO |

After Python: repeat the arc for the next language (JS/TS likely).

---

## Episode 1 — "What is Python?" outline (~10 min)
1. Cold open / hook
2. What Python is (plain definition)
3. Why it's named Python + short history
4. Why it's so popular (readable, batteries-included, huge community)
5. What you can build (web, data/ML, automation, scripting) — use cases
6. How Python runs (interpreted, cross-platform)
7. Installing Python / checking the version
8. Your first program: `print("Hello, World")`
9. Variables — a 30-second taste
10. How to run a `.py` file
11. Recap + what's next (Episode 2)

---

## Engine work needed for the course
- [ ] Make width/height/fps configurable per spec (default 16:9 for episodes)
- [ ] New scene types: section divider, bullet list (reveal), definition card
- [ ] 16:9 layout pass (use horizontal space: code + side notes)
- [ ] Reel exporter: crop/reframe a time range to 9:16

## Log
- 2026-07-01 — Pivoted from Shorts tips to a long-form Python course.
  Video 01 (f-string tip) already built as the engine proof; kept as reference.

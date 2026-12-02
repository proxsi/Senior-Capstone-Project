# Capstone Checkpoint — Written Answers

**Student:** Shengrui Du (杜晟瑞 / Steven Du)
**Student ID:** 202384014024
**Class:** NE2301
**Project:** Qiang Intangible Cultural Heritage Digital-Human Question-Answering System
**Repository folder:** `ShengruiDu_StevenDu202384014024NE2301CourseDesignProject`

---

## 1. Have you submitted CODE (GitHub / USB)?

Yes. The complete codebase has been submitted on GitHub under the required folder
naming convention, together with the technical report (`docs/TechnicalPaper.pdf`).

- Folder contents: backend (`api_server`, `rag_core`, `crawler`, `knowledge_base`,
  `search_engine`), frontend (`frontend`), configuration samples and documentation.
- Secrets (`.env`), virtual environments, dependency directories and logs are
  intentionally excluded.
- A USB copy can be provided on request as a backup.

## 2. What is your CHECKPOINT status?

The project is at the highest completion level in the cohort: it is a fully working
end-to-end system, not a static mock-up.

Implemented and verified:

1. Crawler collects Qiang intangible cultural heritage material.
2. Knowledge base stores **172 knowledge chunks** in PostgreSQL, initialized on startup.
3. Retrieval-augmented generation answers questions from those chunks.
4. Large-language-model answers are produced through the DeepSeek API.
5. React frontend presents the answer through a digital-human presenter with
   text-to-speech.
6. The service runs locally and is reproducible from the repository alone.

Remaining work is optional rather than blocking: a larger corpus and further
mobile-layout polish.

## 3. Are you planning to change the scope to fit the timeline? Explain.

No scope reduction is planned. The full pipeline (crawl → store → retrieve →
generate → present) is already complete and demonstrable.

One deliberate design decision replaces scope reduction: instead of fine-tuning a
model on a large in-domain corpus, which would not fit the timeline, the system uses
retrieval-augmented generation over a curated knowledge base. This keeps answer
quality grounded in source material while remaining achievable within the schedule.

## 4. Are you planning to refactor your project? (Design principles / patterns / language choice)

No large-scale refactor is planned, because the architecture already separates
concerns along clear boundaries:

- `api_server` — HTTP interface and request orchestration
- `rag_core` — chunking, embedding and retrieval logic
- `crawler` — data acquisition (Scrapy)
- `knowledge_base` — schema definition and seeding
- `search_engine` — query handling over stored knowledge
- `frontend` — presentation layer (React + Vite + Tailwind)

Design principles applied: single responsibility per module, explicit interface
boundaries between layers, and configuration-driven dependency injection (providers
and credentials are supplied through configuration rather than hard-coded).

Design patterns applied: layered service structure, adapter-style provider wrappers
for different model backends, and a repository-style data access layer for the
knowledge store.

Language choice: Python for the backend because the retrieval and data-processing
ecosystem (FastAPI, psycopg2, NumPy) is mature there; TypeScript/React for the
frontend because component state and UI composition benefit from static typing.

If more time were available, the two refactoring targets would be: consolidating the
model-provider adapters behind a single registry, and unifying scattered
configuration loading into one settings module.

## 5. Share with another student about your project and his/hers.

I discussed my project with **Leo (GitHub: `Leon-202384014018`)**.

**His topic:** *To-Do · Today* — a single-page to-do web application built with plain
HTML/CSS/JavaScript, where tasks can be added, deleted and restored, and state is
persisted in the browser.

**What we compared:**

- His design optimises for zero dependencies and instant startup; mine optimises for
  grounded answers over a domain corpus.
- Both projects treat persistence as a first-class concern — browser `localStorage`
  in his case, PostgreSQL in mine.
- Both need graceful degradation: his page must remain usable without a server, my
  service must return a meaningful message when the model API is unavailable.

The exchange confirmed that the same engineering questions (state, failure handling,
deployment simplicity) appear regardless of project scale.

## 6. Is your project optimised for your goal?

Yes, within the constraints of a course project.

- **API calls / cost:** only the top-ranked knowledge chunks are sent to the model
  instead of the whole corpus, which reduces prompt size and latency. One model call
  per question; embeddings are computed offline during ingestion.
- **GPU:** none required. Inference is delegated to the model API, so the host runs
  on CPU only.
- **RAM / CPU:** similarity search is an in-memory NumPy operation over a small index
  (172 chunks), so memory and CPU cost stay low.
- **Network footprint:** the frontend is served by the same FastAPI process as static
  files; media assets are local; the only outbound traffic is the model API call.
- **Microservices:** intentionally avoided — a single process keeps operational
  overhead near zero for this scale.

Known limits: the design does not target concurrent high load, and the in-memory
index would need to be replaced by a vector index (for example pgvector) for a corpus
several orders of magnitude larger.

## 7. Portability of your project?

- **Server side:** Python runs on Windows and Linux; startup scripts
  (`entrypoint.sh`, `start_server.sh`) are included, and the layout is
  container-friendly.
- **Client side:** the frontend is a responsive web application, so it runs in any
  modern browser on desktop, tablet and phone; text-to-speech uses the browser
  capability.
- **Not provided:** native iOS, Android or TV applications. Packaging as a mobile app
  would require a wrapper such as Capacitor, which is outside the current scope.

## 8. Do you have any questions or statements?

Statement: following the feedback on file naming, the submission folder has been
renamed to `ShengruiDu_StevenDu202384014024NE2301CourseDesignProject`, which encodes
name, student ID, class and project, and a new pull request has been opened against
the course repository.

Question: could you confirm whether the naming convention applies only to the project
folder, or also to commit messages and pull-request titles? I will align the
remainder immediately if required.

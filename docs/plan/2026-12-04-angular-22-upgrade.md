# 2026-12-04 Angular 22 Upgrade

## Summary

Upgrade the frontend from Angular 14 to Angular 22. Dependabot PRs bumping `@angular-devkit/build-angular` to 22.x fail `npm ci` with ERESOLVE because the project is on Angular 14 (`@angular/compiler-cli` 14), so the framework must be upgraded first.

## Scope

- `frontend/` only (Angular packages, TypeScript, tsconfig, angular.json, specs affected by migrations).
- No backend, API, or authentication behavior changes.

## Key decisions

- Upgrade one major at a time (15 → 22), as `ng update` does not support skipping majors:
  `npx @angular/cli@N update @angular/core@N @angular/cli@N --allow-dirty --force`.
- Keep the Karma/Jasmine test runner; do not migrate to Vitest in this task.
- Review automated migration output (removed `.browserslistrc`, updated `test.ts`, `tsconfig.json`, interceptor, module) instead of accepting it blindly.
- Align companion dependencies (`rxjs`, `zone.js`, `@types/node`, karma packages) with each Angular major's peer requirements.
- Branch: `feature/update_angular_cli_version`.

## Progress

- [x] 15 through 22 applied (Angular 22.3.x, TypeScript 6.0); clean `npm ci`, build and 14/14 tests pass at 19, 20, 21 and 22.
- [x] TypeScript 6 fixes: removed deprecated `baseUrl` and `downlevelIteration` from `tsconfig.json` and replaced `src/...` imports with relative imports.
- [x] `ng update` 22 migrations: `withXhr()` for `provideHttpClient`, `istanbul-lib-instrument` dev dependency, tsconfig updates.
- Optional migrations (`use-application-builder`, `control-flow-migration`) intentionally not applied.
- [x] Full Compose stack verified (`--profile frontend`): db, backend and frontend healthy; `/actuator/health` 200, `/v1/film` 401 without token (directly and via the frontend proxy), SPA served on port 4200.
- [x] `backend/Dockerfile` now calls the image's `mvn` instead of `mvnw`: the Maven base image sets `MAVEN_CONFIG`, which `mvnw` treated as a lifecycle phase and broke the image build.

## Tests

- `npm run build` must succeed.
- `npm test -- --watch=false` must pass all existing specs (14 at baseline).

## Validation

1. `npm ci` from `frontend/` with a clean `node_modules` (no `--force`/`--legacy-peer-deps`).
2. `npm run build` and `npm test -- --watch=false`.
3. Confirm the pending Dependabot PRs install cleanly after the upgrade is merged.
4. Update `frontend/AGENTS.md` and `README.md` to the final Angular version.

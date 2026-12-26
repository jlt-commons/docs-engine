# Changelog

Notable changes to docs-engine, newest first. The format follows
[babashka's changelog](https://github.com/babashka/babashka/blob/master/CHANGELOG.md):
one bullet per user-visible change, written as what a reader would notice
rather than what a commit did.

A project's site only picks up a change when its workflow moves to a newer tag,
so read from the tag you pin up to the one you want. Entries that need a change
on your side are marked **Breaking**.

## Unreleased

- `jolt build <project>` generates the site, so every task runs as
  `jolt <task>`. Plain `jolt build` used to run jolt's own compiler command.
  `jolt run build` works as before.

## v0.4.9 - 2026-12-27

- `:search false` in `docs/site.edn` turns search off. The setting was dropped
  when the config was read, so it had no effect from v0.4.0 to v0.4.8.
- A link to a guide page with an underscore in its name, like `my_page.md`,
  reaches the built page. It used to keep its `.md` and lead to a 404. The same
  goes for a README homepage's images in a directory like `docs/my_images`.
- The top nav wraps onto a second line when its links don't fit. A site with a
  few `:nav-links` used to make every page wider than a phone's screen, so the
  whole page scrolled sideways. (#15)
- The git dependencies are pinned by tag as well as sha: `jolt-lang/yaml`
  v0.0.4, `jolt-lang/time` v0.0.25 and `ring-chez-adapter` v0.13.2. (#22, #25)
- CI runs on jolt 0.8.37, up from 0.8.27. (#28)

## v0.4.8 - 2026-11-20

- **Breaking: the engine runs on jolt only.** `bb.edn` became `deps.edn`, and
  `bb build`, `bb clean`, `bb test` and `bb serve` are gone. Use
  `jolt run <task>` instead. A script that recognises an engine checkout by its
  `bb.edn` should look for `src/site/core.clj`. (#13)
- `jolt run serve` works. The preview server binds with `ring-chez-adapter` in
  place of http-kit, and listens on 127.0.0.1 only. (#12, #13)
- `:nav-links` in `docs/site.edn` adds links to the top nav after Docs. An href
  starting with `/` gets the base path, and an absolute URL is left alone. (#14)

## v0.4.7 - 2026-11-18

- Code in a table cell no longer breaks in the middle of a name. A table too
  wide for the page scrolls sideways, and on a phone the prose columns beside
  the code keep a readable width. (#8)
- `jolt run test` runs the suite under jolt, which leaves `serve` as the only
  task that needs babashka. (#5)
- The default Contributing page has plainer wording in its closing note. (#9)
- markdown-clj goes from 1.11.4 to 1.12.14 and Selmer from 1.12.59 to 1.13.5,
  along with newer `jolt-lang/yaml` and `jolt-lang/time` pins. (#10)

## v0.4.6 - 2026-11-14

- On a homepage rendered from `README.md`, links to `docs/guide/x.md` reach the
  built guide page, with any `#fragment` kept. Each one used to be a 404. (#7)

## v0.4.5 - 2026-11-10

- `jolt run build` works on jolt 0.8.25, which rejected the `jolt-lang/time`
  version pinned before because of an unescaped quote in a docstring. (#6)

## v0.4.4 - 2026-11-07

- Images from a `README.md` homepage show up on the site. A path starting with
  `docs/<dir>/` now points at the built copy, as long as `<dir>` is listed in
  `:asset-dirs`.
- GitHub's alerts (`[!NOTE]`, `[!TIP]`, `[!IMPORTANT]`, `[!WARNING]` and
  `[!CAUTION]`) render as titled callouts. They used to come out as plain
  quotes with the marker showing.

## v0.4.3 - 2026-10-06

- A bare `<` in prose no longer hides the text after it. `compare x<y and stop.`
  used to display as `compare x`. The rule for what counts as HTML is GitHub's,
  and the contents of `<script>` and `<style>` are left untouched.

## v0.4.2 - 2026-10-05

- The search popover closes when you tab out of it.
- A guide page with no h1, or an empty one, is named after its file in the nav,
  the page title and search. The nav entry and title used to be blank.

## v0.4.1 - 2026-10-05

- Search hits are readable again. They had inherited the nav's link styles, so
  each hit's title, heading and snippet ran together in capitals on one line.

## v0.4.0 - 2026-10-05

- **Every site gets search, with nothing to configure.** A magnifier in the nav
  or the `/` key opens it, the arrow keys and Enter pick a hit, and a hit inside
  a collapsed section opens that section. lunr.js and the index load only when a
  reader first opens search.
- The build writes `search-documents.json`, with a record for each page, h2 and
  h3.
- A project that overrides `base.html` gets no search box, because the box lives
  in the engine's copy.
- Known issue: `:search false` in `docs/site.edn` is documented as the way to
  turn search off, but has no effect in any v0.4.x release up to v0.4.8.

## v0.3.2 - 2026-09-11

- `jolt run build` and `jolt run clean` work, so building a site no longer needs
  babashka. `test` and `serve` still do. (#3)

## v0.3.1 - 2026-09-11

- Every h1, h2 and h3 has a small `#` link to itself, shown when you hover or
  tab to it, so a reader can copy a link to any section.

## v0.3.0 - 2026-09-07

- **Every site gets a Contributing page**, placed right after `index.md` in the
  nav. A project's own `docs/guide/contributing.md` replaces it. (#2)
- `bb serve` previews a site under its `:base-path`, so the local URL matches
  the deployed one. Before this the homepage loaded unstyled and its links were
  dead. (#1)

## v0.2.0 - 2026-08-29

- Mermaid loads only on pages that have a diagram. The bundle is 3.4 MB and
  every page used to pay for it.
- `:mermaid` in `docs/site.edn` overrides the detection for the whole site.
  `true` always loads the bundle and `false` never does.

## v0.1.0 - 2026-08-29

The first release, extracted from the generator behind
[jlt-commons.github.io](https://github.com/jlt-commons/jlt-commons.github.io)
and generalized so any project can use it.

- Point it at a project with `docs/guide/*.md` and it writes a complete site to
  `_site/`. An optional `docs/site.edn` sets the title, description, base path
  and the rest.
- `:base-path` prefixes every URL, for a site served under `/your-project/`.
- The homepage comes from the guide index or the README. A project can ship its
  own template instead, and can override any engine template by name.
- `:asset-dirs` copies the listed directories under `docs/` into the site.
- Mermaid diagrams render from a fenced block and follow the reader's light or
  dark setting.

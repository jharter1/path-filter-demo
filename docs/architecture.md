# Architecture

- `core`: pricing rules (`discounted`).
- `app`: a command-line entry point that prints a receipt using `core`.

The app depends on core; core has no dependencies.

The GitLab pipeline in `.gitlab-ci.yml` applies the same filters.

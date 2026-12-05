#!/usr/bin/env bash
set -euo pipefail

docker compose run --rm --no-deps build
docker compose run --rm --no-deps test


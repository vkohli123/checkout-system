#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../infrastructure"
docker compose up --build

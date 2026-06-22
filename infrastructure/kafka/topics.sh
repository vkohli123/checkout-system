#!/usr/bin/env bash
set -euo pipefail
BROKER=${BROKER:-localhost:9092}
for topic in order.created inventory.reserved inventory.rejected payment.completed payment.failed order.confirmed order.cancelled notification.sent; do
  kafka-topics --bootstrap-server "$BROKER" --create --if-not-exists --topic "$topic" --partitions 3 --replication-factor 1
done

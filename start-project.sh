#!/usr/bin/env bash

set -e

echo "Starting backend..."
(
  cd spa-poc-be
  ./mvnw spring-boot:run
) &

echo "Starting frontend..."
(
  cd spa-poc-fe
  npm start
) &

wait

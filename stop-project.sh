#!/usr/bin/env bash

echo "Stopping services on ports 8080 and 3000..."

# Kill port 8080
if command -v lsof >/dev/null 2>&1; then
  lsof -ti :8080 | xargs kill 2>/dev/null || true
elif command -v netstat >/dev/null 2>&1 && command -v taskkill >/dev/null 2>&1; then
  netstat -ano | grep :8080 | grep LISTENING | awk '{print $5}' | xargs -I {} taskkill //F //PID {} 2>/dev/null || true
fi

# Kill port 3000
if command -v lsof >/dev/null 2>&1; then
  lsof -ti :3000 | xargs kill 2>/dev/null || true
elif command -v netstat >/dev/null 2>&1 && command -v taskkill >/dev/null 2>&1; then
  netstat -ano | grep :3000 | grep LISTENING | awk '{print $5}' | xargs -I {} taskkill //F //PID {} 2>/dev/null || true
fi

echo "Services stopped"

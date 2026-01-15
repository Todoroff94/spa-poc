#!/usr/bin/env bash

set -e

echo "=============================="
echo "Building backend dependencies"
echo "=============================="

cd spa-poc-be
./mvnw clean install
cd ..

echo
echo "=============================="
echo "Building frontend dependencies"
echo "=============================="

cd spa-poc-fe
npm install
cd ..

echo
echo "✅ All dependencies installed successfully"

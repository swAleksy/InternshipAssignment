#!/bin/sh
PORT=${1:-8080}
export PORT
docker compose up --build -d
echo "Started on http://localhost:$PORT"

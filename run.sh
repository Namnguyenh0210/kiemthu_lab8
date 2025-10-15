#!/bin/zsh
# Kill process on port 8080
PORT=8080
PID=$(lsof -ti tcp:$PORT)
if [ -n "$PID" ]; then
  echo "Killing process on port $PORT (PID: $PID)"
  kill -9 $PID
fi

# Build project
./mvnw clean package

# Run Spring Boot app
./mvnw spring-boot:run &
APP_PID=$!

echo "App is running. Access: http://localhost:8080/calculator"
echo "To stop the app, run: kill $APP_PID"

# Open calculator page in default browser (macOS)
open http://localhost:8080/calculator

.PHONY: build test up down seed fmt

build:
	if [ -x ./gradlew ]; then ./gradlew clean build -x test; else gradle clean build -x test; fi

test:
	if [ -x ./gradlew ]; then ./gradlew clean test jacocoTestReport; else gradle clean test jacocoTestReport; fi

up:
	docker compose -f infra/compose/docker-compose.yml up -d --build

down:
	docker compose -f infra/compose/docker-compose.yml down -v

seed:
	./infra/scripts/seed.sh

fmt:
	if [ -x ./gradlew ]; then ./gradlew spotlessApply || true; else true; fi


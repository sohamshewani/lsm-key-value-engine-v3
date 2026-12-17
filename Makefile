all:
	@echo 'Running Maven build'
	mvn clean install

check:
	@echo 'Running unit tests'
	mvn test -Dtest=*.Test

integration-test:
	@echo 'Running integration tests'
	mvn test -Dtest=IntegrationTest

clean:
	@echo 'Cleaning up build artifacts'
	mvn clean

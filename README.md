# demo-backend

Features:
- Java 17
- Spring-boot 3.3.5
- Gradle 8.14.4
- Postgresql 17
- DTOs + MapStruct
- Lombok
- Pagination
- Global error handling
- Flyway migrations
- Integration and Rest-assured tests
- Docker compose for Postgresql DB
- Intellij run config
- OpenAPI Docs
- Postman collection

Swagger UI → http://localhost:8080/swagger-ui/index.html

OpenAPI JSON → http://localhost:8080/v3/api-docs

APIs:
* Method	Endpoint							                      Description
* GET     /api/tasks?page=0&size=10&sort=dueDate,asc	Get all tasks
* GET		  /api/tasks/{id}						                  Get task by ID
* POST	  /api/tasks							                    Create task
* PUT	    /api/tasks							                    Update task
* PATCH	  /api/tasks/{id}/status?status=TODO	        Update task status
* DELETE	/api/tasks/{id}						                  Delete task

IntelliJ setup:
* Install Lombok plugin
* Enable annotation processing:
  * Settings → Build → Compiler → Annotation Processors
* Import as Gradle project

Docker:
* Start Docker Desktop
* Run with docker-compose
```bash
docker-compose up
```

Run demo-backend-application on command prompt:
```bash
./gradlew build
./gradlew build -x test
./gradlew test
./gradlew bootRun
```

Run demo-backend-application in IntelliJ:
* Execute run configuration: 'demo-backend [bootRun]'

Postman collection and API-Docs json files:
* postman-collection-json and api-docs-json files are available in the [`/docs`](./docs) folder under the project root.

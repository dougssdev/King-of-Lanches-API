# King of Lanches API

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
[![Licence](https://img.shields.io/github/license/Ileriayo/markdown-badges?style=for-the-badge)](./LICENSE)

This project is an API built using **Java, Java Spring, MySQL, and the H2 database**.

The API was developed to study and improve my knowledge in Java and its technologies. This project simulates a cafeteria system, where you can order pizzas, hamburgers and drinks. As you can see, it keeps receiving updates and improvements. 

## Contents

- [Installation](#installation)
- [Configuration](#configuration)
- [Usage](#usage)
- [API Endpoints](#api-endpoints)
- [Database](#database)
- [Contributing](#contributing)

## Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/dougssdev/King-of-Lanches-API
   ```

2. Install dependencies with Maven.

## Configuration

1. Adjust the ```application.properties``` file to suit your configuration. 

## Usage

1. Start the application with Maven
2. The API will be accessible at http://localhost:8080

### Run with Docker Compose

Docker Compose starts the API and MySQL, waits for the database health check, and stores database files in a named volume:

```bash
docker compose up --build -d
```

The API is available at http://localhost:8080. Follow its startup logs with `docker compose logs -f api`, and stop the services with `docker compose down`. The `mysql_data` volume is retained when stopping; `docker compose down -v` also deletes the database data.

The Compose file has development-only defaults. To customize them, create a local `.env` file (ignored by Git) with values such as `MYSQL_DATABASE`, `MYSQL_USER`, `MYSQL_PASSWORD`, `MYSQL_ROOT_PASSWORD`, `MYSQL_PORT`, and `API_PORT`. Do not use the default credentials in production.

## Database
The API uses [MySQL](https://www.mysql.com). Repository tests activate the `tests` profile and are configured for MySQL through Testcontainers; H2 is also present as a test dependency. The test sources currently reference a missing `AbstractIntegrationTest`, so they do not compile.

## Contributing

Contributions are welcome! If you find any issues or have suggestions for improvements, please open an issue or submit a pull request to the repository.

When contributing to this project, please follow the existing code style, [commit conventions](https://www.conventionalcommits.org/en/v1.0.0/), and submit your changes in a separate branch.


# ApiConsumer

## Description

ApiConsumer is a simple Spring Boot application acting as an API consumer (proxy).
It exposes an HTTP endpoint that returns GitHub repositories for a given user,
excluding forked repositories, together with their branches and last commit SHA.

The application uses GitHub REST API v3 as a backing API.

---

## Requirements

- Java 25
- Maven (via Maven Wrapper)

---

## API

### GET /repos

Returns all non-fork GitHub repositories for the given user.

#### Request parameters

| Name  | Type   | Required | Description       |
|-------|--------|----------|-------------------|
| login | String | yes      | GitHub user login |

#### Example request

~~~bash
GET /repos?login=octocat
~~~

#### Successful response (200)

~~~json
[
  {
    "name": "repository-name",
    "login": "octocat",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "abc123"
      }
    ]
  }
]
~~~

---

### Error response (404)

If the GitHub user does not exist, the application returns a 404 response
in the following format:

~~~json
{
  "status": 404,
  "message": "Not Found"
}
~~~

---

## Tests

- Only integration tests are used
- WireMock is used to simulate the GitHub API
- No mocks (Mockito) are used
- Tests cover:
    - Non-existing GitHub user (404 response)
    - Filtering out forked repositories
    - Correct mapping of branches and last commit SHA

---

## How to run

### Run tests

~~~bash
./mvnw clean test
~~~

### Run application

~~~bash
./mvnw spring-boot:run
~~~

---

## Notes

- Pagination is not supported (as required)
- No security or caching is implemented
- The application follows a simple Controller / Service / Client architecture
- No WebFlux is used

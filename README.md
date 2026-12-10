# Our Chemist Application

Our Chemist is a Spring Boot REST API for pharmacy accounts, medicine inventory, and sales. It stores data in MongoDB and provides JSON endpoints for registering and logging in a chemist, managing inventory, searching medicines, and recording a sale while reducing stock.

## Features

- Register, log in, and log out chemist accounts.
- Store password hashes rather than clear-text passwords. On a successful login, older accounts with clear-text passwords are upgraded to a hash.
- Add medicines, search by brand or generic name (case-insensitive partial match), and retrieve medicine details by MongoDB ID.
- Record sales for logged-in chemists. The sale captures item/price snapshots, calculates totals, and deducts stock in a MongoDB transaction.
- Validate request bodies and return useful HTTP error statuses.

## Requirements

- JDK 21 or newer.
- Maven 3.9 or newer.
- MongoDB, either a local database or MongoDB Atlas. Sales use MongoDB transactions, so use a replica set; Atlas clusters support this.

## Configure MongoDB

The application reads `MONGODB_URI` from the process environment. If it is not set, it uses `mongodb://localhost:27017/OurChemo`.

For MongoDB Atlas, create a database user, allow the application's IP address in Atlas Network Access, and copy the driver connection string. Replace its placeholders, URL-encode special characters in the username/password, then set the variable in PowerShell before starting the application:

```powershell
$env:MONGODB_URI = 'mongodb+srv://<username>:<password>@<cluster>/<database>?retryWrites=true&w=majority'
mvn spring-boot:run
```

In IntelliJ IDEA, set `MONGODB_URI` in the run configuration's environment variables. Do not paste a real connection string into source files, screenshots, commits, or this README. If a URI/password has already been shared or committed, rotate the database user's password in Atlas and update the environment variable.

## Run and test

```powershell
mvn test
mvn spring-boot:run
```

The API listens on `http://localhost:8080` by default. The project follows Maven's standard `src/main/java`, `src/main/resources`, and `src/test/java` layout.

## API

All request and response bodies use JSON unless noted. Replace `<medicineId>` and `<saleId>` with IDs returned by the API.

### Authentication

`POST /api/auth/register`

```json
{
  "userName": "chemist1",
  "password": "use-a-strong-password",
  "fullName": "Example Chemist"
}
```

Returns `201 Created` with the account's username and full name.

`POST /api/auth/login`

```json
{
  "userName": "chemist1",
  "password": "use-a-strong-password"
}
```

`POST /api/auth/logout`

```json
{
  "username": "chemist1"
}
```

Login and logout return the `ApiResponse` wrapper. **Authentication limitation:** this prototype records a `loggedIn` flag on the user; it does not issue a session or token. The username in requests is therefore not a secure authentication credential. Do not expose this API publicly until proper session/token authentication and authorization have been added.

### Medicines

`POST /api/drug/add-drug` (requires a username that is marked logged in)

```json
{
  "userName": "chemist1",
  "brandName": "Example brand",
  "genericName": "Example generic",
  "strength": 500,
  "dosageForm": "Tablet",
  "manufacturer": "Example manufacturer",
  "batchNumber": 12345,
  "manufactureDate": "2026-01-01",
  "expiryDate": "2028-01-01",
  "unitPrice": 500,
  "quantityInStock": 100
}
```

`GET /api/drug/search-brand-name?brandName=Example`

`GET /api/drug/drugs/search-drug?genericName=Example`

`GET /api/drug/{medicineId}`

Searches return a JSON array, including an empty array when there are no matches. Dates use the ISO `yyyy-MM-dd` format. `unitPrice` is stored as the integer value supplied by the caller; the API does not define a currency.

### Sales

`POST /api/sales` (requires a username that is marked logged in)

```json
{
  "userName": "chemist1",
  "items": [
    {
      "medicineId": "<medicineId>",
      "quantity": 2
    }
  ]
}
```

The response contains the sale ID, time, item snapshots, and total. Insufficient stock, expired medicines, missing inventory records, and repeated medicine IDs are rejected; stock changes and sale creation run in one MongoDB transaction.

`GET /api/sales/{saleId}` retrieves a recorded sale.

## Error behavior

- `400 Bad Request`: invalid or incomplete request data.
- `401 Unauthorized`: invalid password or account not marked logged in.
- `404 Not Found`: account, medicine, or sale does not exist.
- `409 Conflict`: duplicate username or a sale that cannot be completed because of current stock/state.

Errors currently return a plain-text message. Avoid exposing detailed internal exception information in a public deployment.

## Project layout

- `src/main/java/ng/pharmacy/Main.java` — Spring Boot entry point.
- `controller/` — REST endpoints.
- `service/` — authentication, medicine, and sale business logic.
- `data/models/` and `data/repositories/` — MongoDB documents and Spring Data repositories.
- `dto/` — validated API request and response types.
- `exceptions/` — domain exceptions and API error mapping.
- `src/main/resources/application.properties` — non-secret MongoDB configuration.
- `src/test/java/` — unit tests for services.
# Fox Insurance React Frontend

React + TypeScript + Vite client for the Lab 08 Spring Boot capstone.

## Features

- Customer CRUD: list, search, create, edit, delete
- Policy CRUD: list, filter, create, edit, delete
- Auto/Home/Travel/Health product types
- Basic Auth compatible with Lab 08
- Vite development proxy to Spring Boot on `http://localhost:8080`
- Responsive training-friendly UI

## Run the Spring Boot API

From `08-final-fox-insurance`:

```bash
mvn clean spring-boot:run
```

or

```bash
gradle clean bootRun
```

Demo users:

- `agent / agent123`
- `admin / admin123`

## Run React

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

## Production build

```bash
npm run build
```

Output is written to `frontend/dist`.

## Teaching flow

1. Start Spring Boot and explain `/api/customers` and `/api/policies`.
2. Start Vite and explain its `/api` proxy.
3. Inspect `src/services/api.ts` to show Basic Auth + fetch.
4. Create a customer.
5. Edit the customer and demonstrate validation.
6. Create an Auto/Home/Travel/Health policy for the customer.
7. Edit coverage/premium/status.
8. Filter/search the lists.
9. Delete records and discuss HTTP `204 No Content`.

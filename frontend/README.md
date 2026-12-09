# ShopEasy Frontend

This folder contains the React.js frontend for the ShopEasy e-commerce application.

## Features

- Home page and product listing
- Product search and browsing
- User registration and login
- Shopping cart management
- Checkout and order placement
- Order history
- Reusable components and shared cart context

## Technologies

- React.js
- JavaScript
- HTML5 and CSS3
- React Router
- Fetch API

## Run Locally

### Prerequisites

- Node.js and npm
- ShopEasy Spring Boot backend running on port `8080`

### Install dependencies

```bash
npm install
```

### Start the development server

```bash
npm start
```

The app normally runs at `http://localhost:3000`. If the terminal displays a different port, use that URL.

## Backend Connection

The frontend communicates with the Spring Boot backend at:

```text
http://localhost:8080
```

Start the backend before testing features that need products, login, cart, or orders.

## Source Structure

```text
src/
├── assets/       # Images and other assets
├── components/   # Shared UI components
├── context/      # Shared React context
├── css/          # Page and component styles
├── data/         # Frontend data
├── pages/        # Application pages
└── utils/        # Helper functions
```

## Available Scripts

- `npm start` – start the development server
- `npm test` – run tests
- `npm run build` – create a production build

For complete database and backend setup instructions, see the main project README.

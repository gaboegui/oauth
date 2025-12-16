# Spring Boot 3 - OAuth2 Client Example

This project is a simple Spring Boot 3 application that demonstrates how to implement OAuth2 client authentication with different providers.

## Description

This application allows users to log in using their accounts from various OAuth2 providers. It is pre-configured to support Google, GitHub, and Twitter(X), but can be extended to include other providers.

When a user accesses the application, they will be redirected to the default Spring Security login page, which will present the configured OAuth2 providers as login options. After successfully authenticating with one of the providers, the user will be redirected to the home page, which displays a "You have logged correctly" message.

## Features

*   **OAuth2 Client Integration:** Demonstrates integration with `spring-boot-starter-oauth2-client`.
*   **Multiple Providers:** Configured to support login with Google, GitHub, and Twitter(X).
*   **Secure by Default:** All routes are protected by default, requiring authentication.

## Prerequisites

*   Java 17 or later
*   Maven 3.2+

## Setup and Configuration

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd oauth
    ```

2.  **Configure OAuth2 Credentials:**

    You need to obtain OAuth2 client credentials from the providers you want to support. Open the `src/main/resources/application.properties` file and replace the placeholder values with your actual credentials.

    *   **For Google:**
        ```properties
        spring.security.oauth2.client.registration.google.client-id=your-google-client-id
        spring.security.oauth2.client.registration.google.client-secret=your-google-client-secret
        ```

    *   **For GitHub:**
        ```properties
        spring.security.oauth2.client.registration.github.client-id=your-github-client-id
        spring.security.oauth2.client.registration.github.client-secret=your-github-client-secret
        ```
    *   **For Twitter(X):**
        Create an app in the Twitter Developer Portal and configure the following properties.
        ```properties
        spring.security.oauth2.client.registration.x.client-id=your-x-client-id
        spring.security.oauth2.client.registration.x.client-secret=your-x-client-secret
        spring.security.oauth2.client.registration.x.redirect-uri=http://localhost:8080/login/oauth2/code/x
        ```

    **Note:** If you only want to enable one provider, you can remove the configuration for the others.

## How to Run

1.  **Run the application using Maven:**
    ```bash
    ./mvnw spring-boot:run
    ```

2.  The application will start on `http://localhost:8080`.

## Usage

1.  Open your web browser and navigate to `http://localhost:8080`.
2.  You will be redirected to a login page showing the configured OAuth2 providers.
3.  Click on the provider you want to use for authentication.
4.  You will be redirected to the provider's login page.
5.  After successful authentication, you will be redirected back to the application's home page, and you should see the message "You have logged correctly".

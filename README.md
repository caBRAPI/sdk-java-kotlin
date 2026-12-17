# @caBRAPI/sdk-java-kotlin

Official SDK of **caBRAPI** for **Java** and **Kotlin**.

The SDK provides a modern, unified, and strongly typed interface for integration with all platform services. Designed for client and server applications, it reduces integration complexity, increases security, and provides a consistent development experience.

## 📚 Table of Contents

* [Installation](#-installation)
* [Getting Started](#-getting-started)
* [Configuration](#-configuration)
* [Available Modules](#-available-modules)
* [Requirements](#-requirements)
* [Build](#-build)
* [License](#-license)

---

# 📦 Installation

The SDK is distributed through **GitHub Packages**.

Before adding the dependency to your project, configure the Maven repository using a GitHub **Personal Access Token** with the `read:packages` permission.

## Maven

### `settings.xml`

```xml
<servers>
    <server>
        <id>github</id>
        <username>YOUR_GITHUB_USERNAME</username>
        <password>${env.GITHUB_TOKEN}</password>
    </server>
</servers>
```

### `pom.xml`

```xml
<repositories>
    <repository>
        <id>github</id>
        <url>https://maven.pkg.github.com/caBRAPI/sdk-java-kotlin</url>
    </repository>
</repositories>

<dependency>
    <groupId>br.com.cabrapi</groupId>
    <artifactId>sdk-java-kotlin</artifactId>
    <version>1.2.0</version>
</dependency>
```

## Gradle

```groovy
repositories {
    maven {
        url = uri("https://maven.pkg.github.com/caBRAPI/sdk-java-kotlin")

        credentials {
            username = project.findProperty("gpr.user")
                    ?: System.getenv("GITHUB_USER")

            password = project.findProperty("gpr.key")
                    ?: System.getenv("GITHUB_TOKEN")
        }
    }
}

dependencies {
    implementation("br.com.cabrapi:sdk-java-kotlin:1.2.0")
}
```

---

# 🚀 Getting Started

## With API Key

```java
import br.com.cabrapi.sdk.caBRAPI;
import br.com.cabrapi.sdk.client.CoreClient;

// Shorthand
caBRAPI api = new caBRAPI("YOUR_API_KEY");

// Or with CoreClient.Options
caBRAPI api = new caBRAPI(
    new CoreClient.Options()
        .apiKey("YOUR_API_KEY")
);
```

## Without API Key (public endpoints)

```java
import br.com.cabrapi.sdk.caBRAPI;
import br.com.cabrapi.sdk.client.CoreClient;

caBRAPI api = new caBRAPI(new CoreClient.Options());
```

---

# 💻 Usage Examples

## 🔒 Authenticated requests

Ideal for administrative operations and protected access to API resources.

```java
import br.com.cabrapi.sdk.caBRAPI;
import br.com.cabrapi.sdk.model.affiliate.*;
import br.com.cabrapi.sdk.model.store.*;
import java.util.Arrays;

caBRAPI api = new caBRAPI("YOUR_API_KEY");

// List stores
api.stores().get(new GetStoresRequest(1, 10));

// Get a store
api.stores().getById("store-id");

// Create a store
api.stores().create(
    new CreateStoreRequest()
        .setName("My Store")
        .setTemplate(StoreTemplate.PERSONALIZADO)
);

// List affiliates with statistics
api.affiliates().get(
    "store-id",
    new GetAffiliatesRequest(1, 20)
        .setStatus(AffiliateStatus.ativo)
        .setStatistics(true)
);

// Create an affiliate
api.affiliates().create(
    "store-id",
    new CreateAffiliateRequest("Jane Doe", "jane@example.com", "jane-doe")
        .setCommissionRules(Arrays.asList(
            new AffiliateCommissionRule(AffiliateCommissionRuleType.DEFAULT, 10.0, 0)
        ))
);
```

## 🌐 Public endpoints

```java
caBRAPI api = new caBRAPI(new CoreClient.Options());

// List products
api.products().get(
    "store-id",
    new GetProductsRequest(1, 20)
);

// Create payment
api.payments().create(
    "store-id",
    new CreatePaymentRequest()
        .setName("John Doe")
        .setEmail("john@email.com")
        .setGateway(PaymentCreateGateway.MERCADOPAGO_ORDER_PIX)
);

// Track affiliate click (public)
api.affiliates().trackClick("store-id", "jane-doe");
```

It is also possible to use Asaas as a payment gateway:

```java
// Create payment via Asaas (PIX)
api.payments().create(
    "store-id",
    new CreatePaymentRequest()
        .setName("John Doe")
        .setEmail("john@email.com")
        .setGateway(PaymentCreateGateway.ASAAS_ORDER_PIX)
);
```

---

# ⚙️ Configuration

## `CoreClient.Options`

| Property  | Type     | Required | Description                                                |
| --------- | -------- | :------: | ---------------------------------------------------------- |
| `apiKey`  | `String` | Optional | API key used to authenticate protected requests.           |
| `baseURL` | `String` | Optional | Custom base URL (defaults to `https://api.cabrapi.com.br/v1`). |

---

# 📦 Available Modules

| Module        | Class              |
| ------------- | ------------------ |
| 🏪 Stores     | `StoresModule`     |
| 📦 Products   | `ProductsModule`   |
| 📁 Categories | `CategoriesModule` |
| 🎫 Coupons    | `CouponsModule`    |
| 🤝 Affiliates | `AffiliatesModule` |
| 💳 Payments   | `PaymentsModule`   |
| 📄 Pages      | `PagesModule`      |
| 🔗 Webhooks   | `WebhooksModule`   |

---

# ☕ Requirements

| Technology | Version           |
| ---------- | ----------------- |
| Java       | **8 or higher**   |

---

# 🔨 Build

Clone the repository:

```bash
git clone https://github.com/caBRAPI/sdk-java-kotlin.git
```

Access the project directory:

```bash
cd sdk-java-kotlin
```

Build the SDK:

```bash
mvn clean install
```

---

# 📄 License

This project is distributed under the **Apache License 2.0** license.
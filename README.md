# Law Firm Backend (Spring Boot)

## Setup

1. Open this folder in IntelliJ IDEA.
2. Make sure Java 17 is selected.
3. Update values in `src/main/resources/application.properties`.
4. Run the Spring Boot app.

Backend default URL: `http://localhost:8080`

## Available APIs

### Health check

```http
GET /api/health
```

### Site configuration

```http
GET /api/site-config
```

### Generate WhatsApp inquiry link

```http
POST /api/inquiries/whatsapp-link
Content-Type: application/json
```

Sample body:

```json
{
  "name": "Rahul Sharma",
  "phoneNumber": "+91 9876543210",
  "areaOfLaw": "Corporate Law"
}
```

Sample response:

```json
{
  "status": "success",
  "message": "WhatsApp link generated successfully.",
  "whatsappUrl": "https://wa.me/919999999999?text=..."
}
```

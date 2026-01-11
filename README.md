# AI-Assisted Text Classification API

A Spring Boot REST API service that classifies input text into categories (Complaint, Query, Feedback, or Other) using an AI model.

## Features

- REST API with a single POST endpoint for text classification
- Integration with OpenAI GPT model for intelligent text classification
- Fallback rule-based classification if AI API is unavailable
- Confidence scoring for classification results
- Comprehensive error handling and validation
- Health check endpoint

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Maven** for dependency management
- **Spring WebFlux** for reactive HTTP client
- **Lombok** for reducing boilerplate code
- **OpenAI GPT-3.5-turbo** (configurable) for AI classification

## Project Structure

```
text-classification-api/
├── src/
│   ├── main/
│   │   ├── java/com/textclassification/
│   │   │   ├── config/
│   │   │   │   └── ApiConfig.java          # AI API configuration
│   │   │   ├── controller/
│   │   │   │   └── ClassificationController.java  # REST endpoints
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java    # Error handling
│   │   │   ├── model/
│   │   │   │   ├── Category.java                  # Category enum
│   │   │   │   ├── ClassificationRequest.java     # Request DTO
│   │   │   │   └── ClassificationResponse.java    # Response DTO
│   │   │   ├── service/
│   │   │   │   ├── AiService.java                 # AI integration
│   │   │   │   └── ClassificationService.java     # Business logic
│   │   │   └── TextClassificationApplication.java # Main class
│   │   └── resources/
│   │       └── application.properties              # Configuration
│   └── test/
├── pom.xml
└── README.md
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+ 
- OpenAI API key (or compatible AI API)

## Setup and Installation

### 1. Clone the Repository

```bash
git clone <repository-url>
cd text-classification-api
```

### 2. Configure Environment Variables

Create a `.env` file or set environment variables:

```bash
# Required: OpenAI API Key
AI_API_KEY=your-openai-api-key-here

# Optional: Customize AI model and endpoint
AI_API_URL=https://api.openai.com/v1/chat/completions
AI_MODEL=gpt-3.5-turbo
```

Or update `src/main/resources/application.properties`:

```properties
ai.api.key=your-openai-api-key-here
ai.api.url=https://api.openai.com/v1/chat/completions
ai.model=gpt-3.5-turbo
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/text-classification-api-1.0.0.jar
```

The API will start on `http://localhost:8080`

## API Documentation

### Base URL

```
http://localhost:8080/api/v1
```

### Endpoints

#### 1. Classify Text

**POST** `/api/v1/classify`

Classifies input text into one of the categories: Complaint, Query, Feedback, or Other.

**Request Body:**
```json
{
  "text": "I have a problem with my order. The item arrived damaged."
}
```

**Response:**
```json
{
  "category": "Complaint",
  "confidence": 0.875,
  "originalText": "I have a problem with my order. The item arrived damaged."
}
```

**Response Fields:**
- `category` (String): One of "Complaint", "Query", "Feedback", or "Other"
- `confidence` (Double): Confidence score between 0.0 and 1.0
- `originalText` (String): The original input text

**Error Response (400 Bad Request):**
```json
{
  "message": "Validation failed",
  "details": "{text=Text cannot be blank}",
  "statusCode": 400,
  "timestamp": "2024-01-15T10:30:00"
}
```

**Error Response (500 Internal Server Error):**
```json
{
  "message": "Internal server error",
  "details": "Error details here",
  "statusCode": 500,
  "timestamp": "2024-01-15T10:30:00"
}
```

#### 2. Health Check

**GET** `/api/v1/health`

Returns the health status of the service.

**Response:**
```
Service is running
```

## API Examples

### Example 1: Classify a Complaint

```bash
curl -X POST http://localhost:8080/api/v1/classify \
  -H "Content-Type: application/json" \
  -d '{
    "text": "The product I received is completely broken and not working at all. This is unacceptable!"
  }'
```

**Expected Response:**
```json
{
  "category": "Complaint",
  "confidence": 0.875,
  "originalText": "The product I received is completely broken and not working at all. This is unacceptable!"
}
```

### Example 2: Classify a Query

```bash
curl -X POST http://localhost:8080/api/v1/classify \
  -H "Content-Type: application/json" \
  -d '{
    "text": "How do I return an item? What is your return policy?"
  }'
```

**Expected Response:**
```json
{
  "category": "Query",
  "confidence": 0.833,
  "originalText": "How do I return an item? What is your return policy?"
}
```

### Example 3: Classify Feedback

```bash
curl -X POST http://localhost:8080/api/v1/classify \
  -H "Content-Type: application/json" \
  -d '{
    "text": "I really enjoyed using your service. Great customer support and fast delivery!"
  }'
```

**Expected Response:**
```json
{
  "category": "Feedback",
  "confidence": 0.75,
  "originalText": "I really enjoyed using your service. Great customer support and fast delivery!"
}
```

## How AI is Used

### AI Model Integration

The service uses OpenAI's GPT-3.5-turbo model for text classification. Here's how it works:

1. **Prompt Construction**: The input text is wrapped in a classification prompt that instructs the AI to classify the text into one of the four categories.

2. **API Call**: The service makes an HTTP POST request to the OpenAI API endpoint with:
   - The classification prompt
   - Model configuration (temperature: 0.3 for more deterministic results)
   - Maximum tokens: 50 (enough for category name)

3. **Response Parsing**: The AI response is parsed to extract the category name, which is then mapped to the `Category` enum.

4. **Confidence Calculation**: Since OpenAI doesn't directly provide confidence scores for classification, the service uses a hybrid approach:
   - If AI classification succeeds, it uses keyword matching to calculate confidence
   - Confidence ranges from 0.5 to 1.0 based on keyword matches in the original text

### Fallback Mechanism

If the AI API call fails (network issues, API errors, rate limiting, etc.), the service automatically falls back to a rule-based classification system that uses keyword matching. This ensures the API remains functional even when the AI service is unavailable.

### Categories

- **Complaint**: Issues, problems, errors, negative feedback
- **Query**: Questions, inquiries, requests for information
- **Feedback**: Reviews, suggestions, opinions, ratings
- **Other**: Everything that doesn't fit the above categories

## Testing

### Using cURL

See the API Examples section above for cURL commands.

### Using Postman

Import the `postman_collection.json` file into Postman for a pre-configured collection of requests.

### Unit Tests (Future Enhancement)

```bash
mvn test
```

## Error Handling

The API includes comprehensive error handling:

- **Validation Errors**: Returns 400 Bad Request with validation details
- **API Errors**: Returns 500 Internal Server Error with error details
- **Global Exception Handler**: Catches all exceptions and returns standardized error responses

## Configuration

All configuration is done through `application.properties` or environment variables:

| Property | Environment Variable | Default | Description |
|----------|---------------------|---------|-------------|
| `ai.api.key` | `AI_API_KEY` | `your-api-key-here` | OpenAI API key |
| `ai.api.url` | `AI_API_URL` | `https://api.openai.com/v1/chat/completions` | AI API endpoint |
| `ai.model` | `AI_MODEL` | `gpt-3.5-turbo` | AI model name |
| `server.port` | - | `8080` | Server port |

## Troubleshooting

### Issue: API returns "Other" category frequently

**Solution**: Check your OpenAI API key is correctly configured and has sufficient credits. The fallback rule-based classification may not be as accurate as AI.

### Issue: Connection timeout errors

**Solution**: Verify your network connection and that the OpenAI API endpoint is accessible. The service will fallback to rule-based classification.

### Issue: Build fails with Maven errors

**Solution**: Ensure you have Java 17+ and Maven 3.6+ installed. Try:
```bash
mvn clean install -U
```

## Future Enhancements

- Add caching for frequently classified texts
- Implement confidence scores directly from AI model (if available)
- Add support for batch classification
- Add logging and monitoring
- Implement rate limiting
- Add authentication/authorization
- Support for custom categories

## License

This project is provided as-is for educational/demonstration purposes.

## Author

Built with Spring Boot and OpenAI API integration.


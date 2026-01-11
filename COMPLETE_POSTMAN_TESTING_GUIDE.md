# Complete Postman Testing Guide
## Text Classification API - Testing Documentation

**Document Version:** 1.0  
**Date:** January 2026  
**Application:** Text Classification API  
**Base URL:** `http://localhost:8080/api/v1`

---

## Table of Contents

1. [Overview](#overview)
2. [Prerequisites](#prerequisites)
3. [Application Setup](#application-setup)
4. [Postman Setup](#postman-setup)
5. [API Endpoints](#api-endpoints)
6. [Step-by-Step Testing Guide](#step-by-step-testing-guide)
7. [Test Cases](#test-cases)
8. [Expected Results](#expected-results)
9. [Troubleshooting](#troubleshooting)
10. [Test Results Summary](#test-results-summary)

---

## 1. Overview

### Application Description

The Text Classification API is a RESTful web service built with Spring Boot that classifies input text into predefined categories using AI technology. The API integrates with OpenAI's GPT-3.5-turbo model for intelligent text classification with automatic fallback to rule-based classification if the AI service is unavailable.

### Key Features

- **RESTful API** with JSON request/response format
- **AI-Powered Classification** using OpenAI GPT-3.5-turbo
- **Fallback Mechanism** to rule-based classification
- **Confidence Scoring** for classification results
- **Input Validation** with detailed error messages
- **Health Check Endpoint** for monitoring service status
- **Comprehensive Error Handling** with appropriate HTTP status codes

### Classification Categories

The API classifies text into one of four categories:

1. **Complaint** - Text expressing problems, issues, or dissatisfaction
2. **Query** - Text asking questions or seeking information
3. **Feedback** - Text providing reviews, suggestions, or opinions
4. **Other** - Text that doesn't fit into the above categories

---

## 2. Prerequisites

### Software Requirements

1. **Java 17 or higher**
   - Verify installation: `java -version`
   - Should display: Java version 17 or higher

2. **Maven 3.6+** (included with Maven Wrapper)
   - Verify installation: `mvn --version` or `.\mvnw.cmd --version`

3. **Postman Application**
   - Download from: https://www.postman.com/downloads/
   - Any recent version will work

4. **Internet Connection** (required for AI API calls)

### System Requirements

- **Operating System:** Windows, macOS, or Linux
- **RAM:** Minimum 512 MB available
- **Disk Space:** Minimum 100 MB free space
- **Network:** Port 8080 available (for local testing)

---

## 3. Application Setup

### Step 1: Verify Project Structure

Ensure you have the following project structure:

```
text-classification-api/
├── src/
│   ├── main/
│   │   ├── java/com/textclassification/
│   │   └── resources/
│   │       └── application.properties
├── pom.xml
├── mvnw.cmd (Windows) / mvnw (Linux/Mac)
└── postman_collection.json
```

### Step 2: Navigate to Project Directory

Open Command Prompt (Windows) or Terminal (Mac/Linux):

**Windows:**
```cmd
cd C:\Users\goura\OneDrive\Desktop\prj
```

**Mac/Linux:**
```bash
cd /path/to/project
```

### Step 3: Start the Application

**Windows:**
```cmd
.\mvnw.cmd spring-boot:run
```

**Mac/Linux:**
```bash
./mvnw spring-boot:run
```

**Wait for the application to start.** You should see:
```
Started TextClassificationApplication in X.XXX seconds
```

**Important:** Keep this terminal/command prompt window open while testing.

### Step 4: Verify Application is Running

**Option 1: Using Browser**
1. Open your web browser
2. Navigate to: `http://localhost:8080/api/v1/health`
3. You should see: `Service is running`

**Option 2: Using Command Line**
```cmd
curl http://localhost:8080/api/v1/health
```

**Expected Output:** `Service is running`

**Option 3: Check Port Status**
```cmd
netstat -ano | findstr :8080
```

You should see `LISTENING` status for port 8080.

---

## 4. Postman Setup

### Step 1: Install Postman

1. Download Postman from: https://www.postman.com/downloads/
2. Install the application following the installation wizard
3. Launch Postman

### Step 2: Import Postman Collection (Recommended)

**Method A: Import from File**
1. Open Postman
2. Click **"Import"** button (top left corner)
3. Click **"Upload Files"** tab
4. Navigate to the project directory
5. Select `postman_collection.json` file
6. Click **"Import"**

**Method B: Import from Link**
1. Click **"Import"** button
2. Click **"Link"** tab
3. Paste the collection URL (if available)
4. Click **"Continue"** and **"Import"**

### Step 3: Verify Collection Import

1. In the left sidebar, look for **"Text Classification API"** collection
2. Expand the collection to see all available requests
3. You should see the following requests:
   - Health Check
   - Classify - Complaint
   - Classify - Query
   - Classify - Feedback
   - Classify - Other
   - Classify - Validation Error (Empty Text)
   - Classify - Validation Error (Missing Field)

---

## 5. API Endpoints

### Base URL
```
http://localhost:8080/api/v1
```

### Endpoint 1: Health Check

**Purpose:** Verify that the application is running and accessible.

- **URL:** `http://localhost:8080/api/v1/health`
- **Method:** `GET`
- **Headers:** None required
- **Body:** None required
- **Authentication:** None required

**Expected Response:**
- **Status Code:** `200 OK`
- **Response Body:** `Service is running`
- **Response Time:** < 500ms

---

### Endpoint 2: Classify Text

**Purpose:** Classify input text into one of four categories (Complaint, Query, Feedback, or Other).

- **URL:** `http://localhost:8080/api/v1/classify`
- **Method:** `POST`
- **Headers:** 
  - `Content-Type: application/json` (required)
- **Body:** JSON format (required)
- **Authentication:** None required

**Request Body Schema:**
```json
{
  "text": "string (required, max 5000 characters)"
}
```

**Request Body Example:**
```json
{
  "text": "I have a problem with my order. The item arrived damaged."
}
```

**Response Schema:**
```json
{
  "category": "string (Complaint | Query | Feedback | Other)",
  "confidence": "number (0.0 to 1.0)",
  "originalText": "string"
}
```

**Response Example:**
```json
{
  "category": "Complaint",
  "confidence": 0.875,
  "originalText": "I have a problem with my order. The item arrived damaged."
}
```

**Status Codes:**
- `200 OK` - Successful classification
- `400 Bad Request` - Validation error (invalid input)
- `405 Method Not Allowed` - Wrong HTTP method used
- `500 Internal Server Error` - Server error

---

## 6. Step-by-Step Testing Guide

### Test 1: Health Check Endpoint

**Objective:** Verify the application is running and accessible.

#### Using Postman Collection (Recommended):

1. **Open Postman**
2. **Expand "Text Classification API" collection** (left sidebar)
3. **Click on "Health Check" request**
4. **Verify Request Configuration:**
   - Method: Should be `GET`
   - URL: Should be `http://localhost:8080/api/v1/health`
5. **Click the blue "Send" button** (top right)
6. **Check Response:**
   - Look at the bottom panel
   - Status: Should show `200 OK` (green)
   - Body: Should show `Service is running`
   - Time: Should show response time (< 500ms)

#### Creating Request Manually:

1. **Click "+" button** to create new request
2. **Set Method:**
   - Click dropdown next to URL bar
   - Select **"GET"**
3. **Enter URL:**
   ```
   http://localhost:8080/api/v1/health
   ```
4. **Click "Send" button**
5. **Verify Response:**
   - Status: `200 OK`
   - Body: `Service is running`

**✅ Success Criteria:**
- Status code is `200 OK`
- Response body contains "Service is running"
- Response time is less than 500ms

---

### Test 2: Classify Complaint Text

**Objective:** Test classification of complaint text.

#### Using Postman Collection:

1. **Click on "Classify - Complaint" request**
2. **Verify Request Configuration:**
   - Method: `POST`
   - URL: `http://localhost:8080/api/v1/classify`
   - Headers: `Content-Type: application/json`
   - Body: JSON with complaint text
3. **Click "Send" button**
4. **Check Response:**
   - Status: `200 OK`
   - Body: JSON response with `category: "Complaint"`

#### Creating Request Manually:

1. **Click "+" to create new request**
2. **Set Method to POST:**
   - Click dropdown
   - Select **"POST"**
3. **Enter URL:**
   ```
   http://localhost:8080/api/v1/classify
   ```
4. **Set Headers:**
   - Click **"Headers"** tab
   - Key: `Content-Type`
   - Value: `application/json`
5. **Set Body:**
   - Click **"Body"** tab
   - Select **"raw"** radio button
   - Select **"JSON"** from dropdown
   - Paste this JSON:
     ```json
     {
       "text": "I have a problem with my order. The item arrived damaged and is not working properly. This is completely unacceptable and I want a refund immediately."
     }
     ```
6. **Click "Send" button**
7. **Verify Response:**
   - Status: `200 OK`
   - Body: JSON with `category: "Complaint"`
   - Confidence: Number between 0.0 and 1.0

**✅ Success Criteria:**
- Status code is `200 OK`
- Response contains `category: "Complaint"`
- Confidence score is between 0.0 and 1.0
- `originalText` matches the input text

---

### Test 3: Classify Query Text

**Objective:** Test classification of query/question text.

1. **Click on "Classify - Query" request** (or create new POST request)
2. **Verify Body contains query text:**
   ```json
   {
     "text": "How do I return an item? What is your return policy and how long do I have to return it?"
   }
   ```
3. **Click "Send" button**
4. **Verify Response:**
   - Status: `200 OK`
   - Body: JSON with `category: "Query"`
   - Confidence: Number between 0.0 and 1.0

**✅ Success Criteria:**
- Status code is `200 OK`
- Response contains `category: "Query"`
- Confidence score is between 0.0 and 1.0

---

### Test 4: Classify Feedback Text

**Objective:** Test classification of feedback/review text.

1. **Click on "Classify - Feedback" request**
2. **Verify Body contains feedback text:**
   ```json
   {
     "text": "I really enjoyed using your service. The customer support was excellent and the delivery was super fast. I would definitely recommend this to others!"
   }
   ```
3. **Click "Send" button**
4. **Verify Response:**
   - Status: `200 OK`
   - Body: JSON with `category: "Feedback"`
   - Confidence: Number between 0.0 and 1.0

**✅ Success Criteria:**
- Status code is `200 OK`
- Response contains `category: "Feedback"`
- Confidence score is between 0.0 and 1.0

---

### Test 5: Classify Other Category Text

**Objective:** Test classification of text that doesn't fit other categories.

1. **Click on "Classify - Other" request**
2. **Verify Body contains neutral text:**
   ```json
   {
     "text": "The weather is nice today. I went for a walk in the park and saw many birds."
   }
   ```
3. **Click "Send" button**
4. **Verify Response:**
   - Status: `200 OK`
   - Body: JSON with `category: "Other"`
   - Confidence: Number between 0.0 and 1.0

**✅ Success Criteria:**
- Status code is `200 OK`
- Response contains `category: "Other"`
- Confidence score is between 0.0 and 1.0

---

### Test 6: Validation Error - Empty Text

**Objective:** Test error handling for empty text input.

1. **Click on "Classify - Validation Error (Empty Text)" request**
2. **Verify Body contains empty text:**
   ```json
   {
     "text": ""
   }
   ```
3. **Click "Send" button**
4. **Verify Response:**
   - Status: `400 Bad Request`
   - Body: JSON error response
   - Error message contains validation details

**✅ Success Criteria:**
- Status code is `400 Bad Request`
- Response contains error message about validation failure
- Error details mention "Text cannot be blank"

---

### Test 7: Validation Error - Missing Field

**Objective:** Test error handling for missing required field.

1. **Click on "Classify - Validation Error (Missing Field)" request**
2. **Verify Body is empty object:**
   ```json
   {}
   ```
3. **Click "Send" button**
4. **Verify Response:**
   - Status: `400 Bad Request`
   - Body: JSON error response
   - Error message contains validation details

**✅ Success Criteria:**
- Status code is `400 Bad Request`
- Response contains error message about validation failure
- Error details mention missing text field

---

### Test 8: Method Not Allowed Error

**Objective:** Test error handling for incorrect HTTP method.

1. **Create new request**
2. **Set Method to GET:**
   - Select "GET" from dropdown
3. **Enter URL:**
   ```
   http://localhost:8080/api/v1/classify
   ```
4. **Click "Send" button**
5. **Verify Response:**
   - Status: `405 Method Not Allowed`
   - Body: JSON error response

**✅ Success Criteria:**
- Status code is `405 Method Not Allowed`
- Response contains error message about method not allowed

---

## 7. Test Cases

### Test Case Matrix

| Test Case # | Test Name | Endpoint | Method | Input | Expected Status | Expected Category |
|-------------|-----------|----------|--------|-------|----------------|-------------------|
| TC-001 | Health Check | `/health` | GET | None | 200 OK | N/A |
| TC-002 | Classify Complaint | `/classify` | POST | Complaint text | 200 OK | Complaint |
| TC-003 | Classify Query | `/classify` | POST | Query text | 200 OK | Query |
| TC-004 | Classify Feedback | `/classify` | POST | Feedback text | 200 OK | Feedback |
| TC-005 | Classify Other | `/classify` | POST | Neutral text | 200 OK | Other |
| TC-006 | Empty Text Validation | `/classify` | POST | Empty string | 400 Bad Request | N/A |
| TC-007 | Missing Field Validation | `/classify` | POST | Empty object | 400 Bad Request | N/A |
| TC-008 | Wrong HTTP Method | `/classify` | GET | N/A | 405 Method Not Allowed | N/A |

### Detailed Test Cases

#### TC-001: Health Check

**Test Steps:**
1. Send GET request to `/api/v1/health`
2. Verify response

**Expected Result:**
- Status: `200 OK`
- Body: `Service is running`
- Response Time: < 500ms

---

#### TC-002: Classify Complaint

**Test Steps:**
1. Send POST request to `/api/v1/classify`
2. Include JSON body with complaint text
3. Verify response

**Request Body:**
```json
{
  "text": "I have a problem with my order. The item arrived damaged and is not working properly. This is completely unacceptable and I want a refund immediately."
}
```

**Expected Result:**
- Status: `200 OK`
- Response JSON:
  ```json
  {
    "category": "Complaint",
    "confidence": 0.75,
    "originalText": "I have a problem with my order. The item arrived damaged and is not working properly. This is completely unacceptable and I want a refund immediately."
  }
  ```
- Confidence: Between 0.0 and 1.0

---

#### TC-003: Classify Query

**Test Steps:**
1. Send POST request to `/api/v1/classify`
2. Include JSON body with query text
3. Verify response

**Request Body:**
```json
{
  "text": "How do I return an item? What is your return policy and how long do I have to return it?"
}
```

**Expected Result:**
- Status: `200 OK`
- Response JSON:
  ```json
  {
    "category": "Query",
    "confidence": 0.75,
    "originalText": "How do I return an item? What is your return policy and how long do I have to return it?"
  }
  ```
- Confidence: Between 0.0 and 1.0

---

#### TC-004: Classify Feedback

**Test Steps:**
1. Send POST request to `/api/v1/classify`
2. Include JSON body with feedback text
3. Verify response

**Request Body:**
```json
{
  "text": "I really enjoyed using your service. The customer support was excellent and the delivery was super fast. I would definitely recommend this to others!"
}
```

**Expected Result:**
- Status: `200 OK`
- Response JSON:
  ```json
  {
    "category": "Feedback",
    "confidence": 0.75,
    "originalText": "I really enjoyed using your service. The customer support was excellent and the delivery was super fast. I would definitely recommend this to others!"
  }
  ```
- Confidence: Between 0.0 and 1.0

---

#### TC-005: Classify Other

**Test Steps:**
1. Send POST request to `/api/v1/classify`
2. Include JSON body with neutral text
3. Verify response

**Request Body:**
```json
{
  "text": "The weather is nice today. I went for a walk in the park and saw many birds."
}
```

**Expected Result:**
- Status: `200 OK`
- Response JSON:
  ```json
  {
    "category": "Other",
    "confidence": 0.5,
    "originalText": "The weather is nice today. I went for a walk in the park and saw many birds."
  }
  ```
- Confidence: Between 0.0 and 1.0

---

#### TC-006: Empty Text Validation

**Test Steps:**
1. Send POST request to `/api/v1/classify`
2. Include JSON body with empty text field
3. Verify error response

**Request Body:**
```json
{
  "text": ""
}
```

**Expected Result:**
- Status: `400 Bad Request`
- Response JSON:
  ```json
  {
    "message": "Validation failed",
    "details": "{text=Text cannot be blank}",
    "statusCode": 400,
    "timestamp": "2026-01-11T..."
  }
  ```

---

#### TC-007: Missing Field Validation

**Test Steps:**
1. Send POST request to `/api/v1/classify`
2. Include empty JSON object
3. Verify error response

**Request Body:**
```json
{}
```

**Expected Result:**
- Status: `400 Bad Request`
- Response JSON:
  ```json
  {
    "message": "Validation failed",
    "details": "{text=Text cannot be blank}",
    "statusCode": 400,
    "timestamp": "2026-01-11T..."
  }
  ```

---

#### TC-008: Wrong HTTP Method

**Test Steps:**
1. Send GET request to `/api/v1/classify`
2. Verify error response

**Expected Result:**
- Status: `405 Method Not Allowed`
- Response JSON:
  ```json
  {
    "message": "Method not allowed",
    "details": "Request method 'GET' is not supported",
    "statusCode": 405,
    "timestamp": "2026-01-11T..."
  }
  ```

---

## 8. Expected Results

### Success Response Format

**Health Check Response:**
```
Service is running
```

**Classification Success Response:**
```json
{
  "category": "Complaint | Query | Feedback | Other",
  "confidence": 0.0-1.0,
  "originalText": "Original input text"
}
```

### Error Response Format

**Validation Error (400 Bad Request):**
```json
{
  "message": "Validation failed",
  "details": "{text=Text cannot be blank}",
  "statusCode": 400,
  "timestamp": "2026-01-11T10:30:00.0000000"
}
```

**Method Not Allowed (405):**
```json
{
  "message": "Method not allowed",
  "details": "Request method 'GET' is not supported",
  "statusCode": 405,
  "timestamp": "2026-01-11T10:30:00.0000000"
}
```

**Internal Server Error (500):**
```json
{
  "message": "Internal server error",
  "details": "Error details here",
  "statusCode": 500,
  "timestamp": "2026-01-11T10:30:00.0000000"
}
```

---

## 9. Troubleshooting

### Problem 1: Connection Refused

**Symptoms:**
- Error: `Could not get response`
- Error: `ECONNREFUSED`
- Error: `Connection refused`

**Solutions:**
1. **Verify application is running:**
   - Check the terminal/command prompt where you started the application
   - Look for: `Started TextClassificationApplication`
   - If not running, start it: `.\mvnw.cmd spring-boot:run`

2. **Check port 8080:**
   - Run: `netstat -ano | findstr :8080`
   - Should show `LISTENING` status
   - If port is in use, stop other applications using port 8080

3. **Verify URL:**
   - Ensure URL is: `http://localhost:8080/api/v1/health`
   - Don't use `https://`
   - Don't add trailing slash

---

### Problem 2: 404 Not Found

**Symptoms:**
- Status: `404 Not Found`
- Response: Page not found

**Solutions:**
1. **Check URL path:**
   - Health: `http://localhost:8080/api/v1/health`
   - Classify: `http://localhost:8080/api/v1/classify`
   - Ensure `/api/v1/` is included in the path

2. **Verify application is running:**
   - Check application logs for startup errors
   - Restart the application

---

### Problem 3: 405 Method Not Allowed

**Symptoms:**
- Status: `405 Method Not Allowed`
- Message: "Request method 'X' is not supported"

**Solutions:**
1. **Health endpoint:**
   - Use `GET` method (not POST)
   - Remove body if present

2. **Classify endpoint:**
   - Use `POST` method (not GET)
   - Include JSON body

---

### Problem 4: 400 Bad Request

**Symptoms:**
- Status: `400 Bad Request`
- Message: "Validation failed"

**Solutions:**
1. **Check request body:**
   - Ensure JSON is valid
   - Ensure `text` field is present
   - Ensure `text` field is not empty
   - Ensure `text` field is a string

2. **Check Content-Type header:**
   - Must be: `Content-Type: application/json`

3. **Verify JSON format:**
   - Use double quotes for strings
   - No trailing commas
   - Valid JSON structure

---

### Problem 5: 500 Internal Server Error

**Symptoms:**
- Status: `500 Internal Server Error`
- Message: "Internal server error"

**Solutions:**
1. **Check application logs:**
   - Look for error messages in the terminal
   - Check for stack traces

2. **Verify AI API configuration:**
   - Check `application.properties` for API key
   - Verify internet connection (required for AI API calls)

3. **Check application resources:**
   - Ensure sufficient memory available
   - Restart the application

---

### Problem 6: Postman Collection Not Importing

**Symptoms:**
- Collection not appearing in Postman
- Import error

**Solutions:**
1. **Verify file location:**
   - Ensure `postman_collection.json` exists in project directory
   - Check file is not corrupted

2. **Try manual import:**
   - Use "Upload Files" option
   - Select the JSON file directly

3. **Create requests manually:**
   - Follow step-by-step guide above
   - Use provided request examples

---

## 10. Test Results Summary

### Test Execution Checklist

Use this checklist to track your testing progress:

#### Health Check Tests
- [ ] TC-001: Health Check - GET request returns 200 OK
- [ ] TC-001: Health Check - Response body is "Service is running"
- [ ] TC-001: Health Check - Response time < 500ms

#### Classification Tests
- [ ] TC-002: Classify Complaint - Returns 200 OK with Complaint category
- [ ] TC-003: Classify Query - Returns 200 OK with Query category
- [ ] TC-004: Classify Feedback - Returns 200 OK with Feedback category
- [ ] TC-005: Classify Other - Returns 200 OK with Other category
- [ ] All classification responses include confidence score (0.0-1.0)
- [ ] All classification responses include originalText

#### Validation Tests
- [ ] TC-006: Empty Text - Returns 400 Bad Request
- [ ] TC-007: Missing Field - Returns 400 Bad Request
- [ ] TC-008: Wrong HTTP Method - Returns 405 Method Not Allowed

#### Response Format Tests
- [ ] All success responses have valid JSON structure
- [ ] All error responses have valid JSON structure
- [ ] All responses include appropriate HTTP status codes
- [ ] All responses have reasonable response times

---

### Test Results Template

**Test Execution Date:** _______________  
**Tested By:** _______________  
**Application Version:** 1.0.0  
**Environment:** Local Development

| Test Case | Test Name | Status | Notes |
|-----------|-----------|--------|-------|
| TC-001 | Health Check | ☐ Pass ☐ Fail | |
| TC-002 | Classify Complaint | ☐ Pass ☐ Fail | |
| TC-003 | Classify Query | ☐ Pass ☐ Fail | |
| TC-004 | Classify Feedback | ☐ Pass ☐ Fail | |
| TC-005 | Classify Other | ☐ Pass ☐ Fail | |
| TC-006 | Empty Text Validation | ☐ Pass ☐ Fail | |
| TC-007 | Missing Field Validation | ☐ Pass ☐ Fail | |
| TC-008 | Wrong HTTP Method | ☐ Pass ☐ Fail | |

**Overall Test Status:** ☐ Pass ☐ Fail

**Issues Found:**
1. _________________________________________________
2. _________________________________________________
3. _________________________________________________

**Additional Notes:**
_________________________________________________
_________________________________________________
_________________________________________________

---

## Appendix A: Sample Request/Response Examples

### Example 1: Successful Complaint Classification

**Request:**
```http
POST http://localhost:8080/api/v1/classify
Content-Type: application/json

{
  "text": "The product I received is completely broken and not working at all. This is unacceptable!"
}
```

**Response:**
```json
{
  "category": "Complaint",
  "confidence": 0.875,
  "originalText": "The product I received is completely broken and not working at all. This is unacceptable!"
}
```

---

### Example 2: Successful Query Classification

**Request:**
```http
POST http://localhost:8080/api/v1/classify
Content-Type: application/json

{
  "text": "How do I return an item? What is your return policy?"
}
```

**Response:**
```json
{
  "category": "Query",
  "confidence": 0.833,
  "originalText": "How do I return an item? What is your return policy?"
}
```

---

### Example 3: Validation Error

**Request:**
```http
POST http://localhost:8080/api/v1/classify
Content-Type: application/json

{
  "text": ""
}
```

**Response:**
```json
{
  "message": "Validation failed",
  "details": "{text=Text cannot be blank}",
  "statusCode": 400,
  "timestamp": "2026-01-11T10:30:00.9650945"
}
```

---

## Appendix B: Additional Resources

### Documentation Files

- **README.md** - Project overview and setup instructions
- **postman_collection.json** - Postman collection with all requests
- **application.properties** - Application configuration

### Useful Commands

**Start Application:**
```cmd
.\mvnw.cmd spring-boot:run
```

**Stop Application:**
- Press `Ctrl + C` in the terminal

**Check Application Status:**
```cmd
curl http://localhost:8080/api/v1/health
```

**Check Port Status:**
```cmd
netstat -ano | findstr :8080
```

---

## Contact & Support

For questions or issues regarding this testing guide, please refer to:
- Project documentation: `README.md`
- Application logs: Check terminal output when running the application

---

**Document End**

*This document provides complete testing instructions for the Text Classification API. Follow all steps sequentially for thorough testing.*

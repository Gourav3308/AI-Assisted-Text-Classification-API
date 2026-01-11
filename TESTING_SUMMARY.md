# Testing Summary - Quick Reference

## Application Information

- **Application Name:** Text Classification API
- **Version:** 1.0.0
- **Base URL:** `http://localhost:8080/api/v1`
- **Technology Stack:** Spring Boot 3.2.0, Java 17, OpenAI GPT-3.5-turbo

## Quick Start Testing

### Step 1: Start Application
```cmd
cd C:\Users\goura\OneDrive\Desktop\prj
.\mvnw.cmd spring-boot:run
```

### Step 2: Verify Application Running
Open browser: `http://localhost:8080/api/v1/health`
Expected: `Service is running`

### Step 3: Test in Postman

**Option A: Import Collection (Recommended)**
1. Open Postman
2. Click "Import"
3. Select `postman_collection.json`
4. Run all requests in the collection

**Option B: Manual Testing**
1. Create GET request to: `http://localhost:8080/api/v1/health`
2. Create POST request to: `http://localhost:8080/api/v1/classify`
   - Header: `Content-Type: application/json`
   - Body: `{"text": "Your text here"}`

## API Endpoints

| Endpoint | Method | Description | Status |
|----------|--------|-------------|--------|
| `/api/v1/health` | GET | Health check | ✅ 200 OK |
| `/api/v1/classify` | POST | Classify text | ✅ 200 OK |

## Test Checklist

- [ ] Health endpoint returns "Service is running"
- [ ] Complaint text → "Complaint" category
- [ ] Query text → "Query" category  
- [ ] Feedback text → "Feedback" category
- [ ] Other text → "Other" category
- [ ] Empty text → 400 Bad Request
- [ ] Missing field → 400 Bad Request
- [ ] Wrong HTTP method → 405 Method Not Allowed

## Full Documentation

See **COMPLETE_POSTMAN_TESTING_GUIDE.md** for:
- Detailed step-by-step instructions
- Complete test cases
- Troubleshooting guide
- Expected results
- Sample requests/responses

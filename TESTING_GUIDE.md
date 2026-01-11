# Step-by-Step Testing Guide for Text Classification API

## ✅ Application Status
**The application is running correctly!** 
- Health endpoint is working ✓
- The error you saw when accessing `/classify` with GET is expected (it requires POST)

## 📋 Prerequisites
- Application running on `http://localhost:8080`
- Choose one of the testing methods below

---

## Method 1: Using Postman (Recommended) ⭐

### Step 1: Import Postman Collection
1. Open Postman
2. Click **Import** button (top left)
3. Select the file: `postman_collection.json` (in the project root)
4. Click **Import**

### Step 2: Test Health Endpoint
1. Select **"Health Check"** request
2. Click **Send**
3. ✅ **Expected Response:** `Service is running`
4. **Status Code:** 200 OK

### Step 3: Test Classification Endpoint

#### Test Case 1: Complaint Text
1. Select **"Classify - Complaint"** request
2. Click **Send**
3. ✅ **Expected Response:**
   ```json
   {
     "category": "Complaint",
     "confidence": 0.875,
     "originalText": "I have a problem with my order..."
   }
   ```
4. **Status Code:** 200 OK

#### Test Case 2: Query Text
1. Select **"Classify - Query"** request
2. Click **Send**
3. ✅ **Expected Response:**
   ```json
   {
     "category": "Query",
     "confidence": 0.75,
     "originalText": "How do I return an item?..."
   }
   ```

#### Test Case 3: Feedback Text
1. Select **"Classify - Feedback"** request
2. Click **Send**
3. ✅ **Expected Response:**
   ```json
   {
     "category": "Feedback",
     "confidence": 0.8125,
     "originalText": "I really enjoyed using your service..."
   }
   ```

#### Test Case 4: Other Category
1. Select **"Classify - Other"** request
2. Click **Send**
3. ✅ **Expected Response:**
   ```json
   {
     "category": "Other",
     "confidence": 0.5,
     "originalText": "The weather is nice today..."
   }
   ```

### Step 4: Test Error Handling

#### Test Case 5: Validation Error (Empty Text)
1. Select **"Classify - Validation Error (Empty Text)"** request
2. Click **Send**
3. ✅ **Expected Response:**
   ```json
   {
     "message": "Validation failed",
     "details": "{text=Text cannot be blank}",
     "statusCode": 400,
     "timestamp": "2026-01-11T..."
   }
   ```
4. **Status Code:** 400 Bad Request

#### Test Case 6: Validation Error (Missing Field)
1. Select **"Classify - Validation Error (Missing Field)"** request
2. Click **Send**
3. ✅ **Expected Response:** Similar validation error
4. **Status Code:** 400 Bad Request

---

## Method 2: Using PowerShell/curl

### Step 1: Test Health Endpoint
```powershell
Invoke-WebRequest -Uri http://localhost:8080/api/v1/health -UseBasicParsing | Select-Object -ExpandProperty Content
```
**Expected:** `Service is running`

### Step 2: Test Classification Endpoint
```powershell
$body = @{
    text = "I have a problem with my order. The item arrived damaged."
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/classify -Method POST -Body $body -ContentType "application/json" -UseBasicParsing | Select-Object -ExpandProperty Content
```

**Expected Response:**
```json
{
  "category": "Complaint",
  "confidence": 0.875,
  "originalText": "I have a problem with my order. The item arrived damaged."
}
```

### Step 3: Test with Different Categories

**Query:**
```powershell
$body = @{
    text = "How do I return an item? What is your return policy?"
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/classify -Method POST -Body $body -ContentType "application/json" -UseBasicParsing | Select-Object -ExpandProperty Content
```

**Feedback:**
```powershell
$body = @{
    text = "I really enjoyed using your service. The customer support was excellent!"
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/classify -Method POST -Body $body -ContentType "application/json" -UseBasicParsing | Select-Object -ExpandProperty Content
```

### Step 4: Test Validation Error
```powershell
$body = @{
    text = ""
} | ConvertTo-Json

Invoke-WebRequest -Uri http://localhost:8080/api/v1/classify -Method POST -Body $body -ContentType "application/json" -UseBasicParsing
```

**Expected:** Status Code 400 (Bad Request)

---

## Method 3: Using Browser Developer Tools

### Step 1: Open Browser Console
1. Press `F12` to open Developer Tools
2. Go to **Console** tab

### Step 2: Test Health Endpoint
```javascript
fetch('http://localhost:8080/api/v1/health')
  .then(response => response.text())
  .then(data => console.log(data));
```
**Expected:** `Service is running`

### Step 3: Test Classification Endpoint
```javascript
fetch('http://localhost:8080/api/v1/classify', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    text: 'I have a problem with my order. The item arrived damaged.'
  })
})
  .then(response => response.json())
  .then(data => console.log(JSON.stringify(data, null, 2)));
```

---

## Method 4: Using curl (if installed)

### Health Check
```bash
curl http://localhost:8080/api/v1/health
```

### Classification
```bash
curl -X POST http://localhost:8080/api/v1/classify ^
  -H "Content-Type: application/json" ^
  -d "{\"text\": \"I have a problem with my order. The item arrived damaged.\"}"
```

---

## 📊 Expected Categories

The API classifies text into one of these categories:

1. **Complaint** - Text containing words like: complaint, problem, issue, error, wrong, bad
2. **Query** - Text containing words like: query, question, ask, how, what, when, where, why
3. **Feedback** - Text containing words like: feedback, review, suggestion, comment, opinion, rating
4. **Other** - Text that doesn't fit the above categories

---

## 🔍 Verification Checklist

- [ ] Health endpoint returns "Service is running"
- [ ] Complaint text is classified as "Complaint"
- [ ] Query text is classified as "Query"
- [ ] Feedback text is classified as "Feedback"
- [ ] Neutral text is classified as "Other"
- [ ] Empty text returns validation error (400)
- [ ] Missing text field returns validation error (400)
- [ ] GET request to /classify returns 405 Method Not Allowed
- [ ] All responses have proper JSON structure
- [ ] Confidence score is between 0.0 and 1.0

---

## 🚀 Quick Test Script

Run this PowerShell script to test all scenarios:

```powershell
# Health Check
Write-Host "Testing Health Endpoint..." -ForegroundColor Cyan
$health = Invoke-WebRequest -Uri http://localhost:8080/api/v1/health -UseBasicParsing
Write-Host "Health: $($health.Content)" -ForegroundColor Green

# Test Complaint
Write-Host "`nTesting Complaint Classification..." -ForegroundColor Cyan
$body = @{text = "I have a problem with my order. The item arrived damaged."} | ConvertTo-Json
$response = Invoke-WebRequest -Uri http://localhost:8080/api/v1/classify -Method POST -Body $body -ContentType "application/json" -UseBasicParsing
$result = $response.Content | ConvertFrom-Json
Write-Host "Category: $($result.category), Confidence: $($result.confidence)" -ForegroundColor Green
```

---

## 📝 Notes

- The API uses AI (OpenAI GPT-3.5-turbo) for classification
- If AI API fails, it falls back to rule-based classification
- All POST requests to `/api/v1/classify` must include JSON body with `text` field
- The `text` field must be non-blank and max 5000 characters
- Response includes `category`, `confidence` (0.0-1.0), and `originalText`

# Complete Postman Testing Guide - Step by Step

## 📋 Prerequisites
- Postman installed on your computer (Download from: https://www.postman.com/downloads/)
- Spring Boot application running on `http://localhost:8080`
- Postman application open

---

## Method 1: Using Pre-configured Postman Collection (Easiest) ⭐

### Step 1: Import the Postman Collection

1. **Open Postman** application

2. **Click on "Import" button** (top left corner of the Postman window)
   - You'll see a button labeled "Import" or a "+" icon with "Import" text

3. **Choose Import Method:**
   - **Option A:** Click "File" tab, then click "Upload Files"
   - **Option B:** Click "Link" tab if you have a shared collection URL
   - **Option C:** Drag and drop the file directly into Postman

4. **Navigate to your project folder:**
   - Go to: `C:\Users\goura\OneDrive\Desktop\prj\`
   - Select the file: `postman_collection.json`
   - Click **"Open"** or **"Import"**

5. **Verify Import:**
   - You should see "Text Classification API" collection appear in the left sidebar
   - Expand it to see all the requests

### Step 2: Test Health Endpoint (Check if Application is Running)

1. **In the left sidebar**, find the collection: **"Text Classification API"**

2. **Expand the collection** by clicking the arrow/chevron next to it

3. **Click on the request:** **"Health Check"**

4. **Verify the request details:**
   - **Method:** Should be `GET`
   - **URL:** Should be `http://localhost:8080/api/v1/health`

5. **Click the blue "Send" button** (top right of the request area)

6. **Check the Response:**
   - Look at the bottom panel where the response appears
   - **Status:** Should show `200 OK` (in green)
   - **Response Body:** Should show `Service is running`
   - **Time:** Should show response time (usually < 100ms)

   ✅ **If you see this, your application IS RUNNING!**

### Step 3: Test Classification Endpoint

1. **In the same collection**, click on: **"Classify - Complaint"**

2. **Verify the request details:**
   - **Method:** Should be `POST`
   - **URL:** Should be `http://localhost:8080/api/v1/classify`
   - **Headers:** Should include `Content-Type: application/json`
   - **Body:** Should have JSON with a "text" field

3. **Click the blue "Send" button**

4. **Check the Response:**
   - **Status:** Should show `200 OK` (in green)
   - **Response Body:** Should show JSON like:
     ```json
     {
       "category": "Complaint",
       "confidence": 0.875,
       "originalText": "I have a problem with my order..."
     }
     ```

---

## Method 2: Manual Request Creation (Step by Step)

### Step 1: Create a New Request

1. **Open Postman**

2. **Click the "+" button** (top left) to create a new tab/request
   - Or click "New" → "HTTP Request"

3. **You'll see a blank request window**

### Step 2: Test Health Endpoint (Check if Application is Running)

#### A. Set Request Method:
1. **Click the dropdown** next to the URL bar (it probably says "GET")
2. **Select "GET"** from the dropdown menu
   - Options: GET, POST, PUT, DELETE, PATCH, etc.

#### B. Enter the URL:
1. **Click in the URL bar** (it says "Enter request URL")
2. **Type exactly:** `http://localhost:8080/api/v1/health`
3. **Press Enter** or click outside

#### C. Send the Request:
1. **Click the blue "Send" button** (right side of the URL bar)

#### D. Check the Response:
1. **Look at the bottom panel** (Response section)
2. **Status Code:** Should show `200 OK` (green text)
3. **Response Body:** Should show exactly: `Service is running`
4. **Time:** Should show how long it took (e.g., "45 ms")

   ✅ **If you see `200 OK` and "Service is running" → Your application IS RUNNING!**

   ❌ **If you see errors:**
   - `Could not get response` → Application is NOT running
   - `ECONNREFUSED` → Application is NOT running
   - `404 Not Found` → URL is incorrect
   - `Connection refused` → Application is NOT running

---

### Step 3: Test Classification Endpoint (POST Request)

#### A. Create a New Request:
1. **Click the "+" button** to create another new request
2. **Or duplicate the previous request** by right-clicking the tab → "Duplicate"

#### B. Set Request Method:
1. **Click the dropdown** next to the URL bar
2. **Select "POST"** from the dropdown

#### C. Enter the URL:
1. **Click in the URL bar**
2. **Type exactly:** `http://localhost:8080/api/v1/classify`
3. **Press Enter**

#### D. Set Headers:
1. **Click on the "Headers" tab** (below the URL bar)
2. **In the "Key" field**, type: `Content-Type`
3. **In the "Value" field**, type: `application/json`
4. **Postman may auto-suggest this** - you can select it from the dropdown

#### E. Set Request Body:
1. **Click on the "Body" tab** (below the URL bar, next to Headers)
2. **Select "raw"** radio button
3. **In the dropdown next to "raw"**, select **"JSON"**
4. **Click in the text area** below
5. **Paste or type this JSON:**
   ```json
   {
     "text": "I have a problem with my order. The item arrived damaged."
   }
   ```

#### F. Send the Request:
1. **Click the blue "Send" button**

#### G. Check the Response:
1. **Status Code:** Should show `200 OK` (green)
2. **Response Body:** Should show JSON like:
   ```json
   {
     "category": "Complaint",
     "confidence": 0.875,
     "originalText": "I have a problem with my order. The item arrived damaged."
   }
   ```

---

## 🎯 Quick Verification Checklist

Use this checklist to verify your application is running:

- [ ] **Health Endpoint Test:**
  - [ ] Status Code: `200 OK`
  - [ ] Response Body: `Service is running`
  - [ ] Response Time: < 500ms

- [ ] **Classification Endpoint Test:**
  - [ ] Status Code: `200 OK`
  - [ ] Response contains `category` field
  - [ ] Response contains `confidence` field (between 0.0 and 1.0)
  - [ ] Response contains `originalText` field

---

## 🔍 Troubleshooting: Application Not Running

If you get connection errors:

### Step 1: Check if Application is Running
1. **Open Command Prompt** or **PowerShell**
2. **Navigate to your project folder:**
   ```cmd
   cd C:\Users\goura\OneDrive\Desktop\prj
   ```
3. **Run the application:**
   ```cmd
   .\mvnw.cmd spring-boot:run
   ```
4. **Wait for:** `Started TextClassificationApplication` message
5. **Keep this window open** (don't close it)

### Step 2: Verify Port 8080 is Listening
1. **Open a new Command Prompt/PowerShell**
2. **Run this command:**
   ```powershell
   netstat -ano | findstr :8080
   ```
3. **You should see:** `LISTENING` status
4. **If not:** Application is not running

### Step 3: Check Application Logs
- Look at the terminal where you ran `mvnw.cmd spring-boot:run`
- **Look for errors** in red text
- **Common issues:**
  - Port 8080 already in use
  - Compilation errors
  - Missing dependencies

---

## 📝 Sample Test Requests

### Test 1: Health Check
```
Method: GET
URL: http://localhost:8080/api/v1/health
Headers: (none required)
Body: (none required)
Expected Response: "Service is running"
```

### Test 2: Complaint Classification
```
Method: POST
URL: http://localhost:8080/api/v1/classify
Headers: Content-Type: application/json
Body:
{
  "text": "I have a problem with my order. The item arrived damaged."
}
Expected Response:
{
  "category": "Complaint",
  "confidence": 0.875,
  "originalText": "I have a problem with my order. The item arrived damaged."
}
```

### Test 3: Query Classification
```
Method: POST
URL: http://localhost:8080/api/v1/classify
Headers: Content-Type: application/json
Body:
{
  "text": "How do I return an item? What is your return policy?"
}
Expected Response:
{
  "category": "Query",
  "confidence": 0.75,
  "originalText": "How do I return an item? What is your return policy?"
}
```

### Test 4: Feedback Classification
```
Method: POST
URL: http://localhost:8080/api/v1/classify
Headers: Content-Type: application/json
Body:
{
  "text": "I really enjoyed using your service. The customer support was excellent!"
}
Expected Response:
{
  "category": "Feedback",
  "confidence": 0.8125,
  "originalText": "I really enjoyed using your service. The customer support was excellent!"
}
```

---

## ✅ Success Indicators

**Your application IS running correctly if:**

1. ✅ Health endpoint returns `200 OK` with "Service is running"
2. ✅ Classification endpoint returns `200 OK` with valid JSON
3. ✅ Response time is reasonable (< 2 seconds)
4. ✅ No connection errors
5. ✅ JSON response is properly formatted

---

## 🎓 Pro Tips

1. **Save Requests:** Click "Save" to save your request to a collection for future use
2. **Use Collections:** Organize related requests in collections
3. **Environment Variables:** Create an environment with `base_url = http://localhost:8080` to make URL management easier
4. **Tests Tab:** Add test scripts in the "Tests" tab to automatically verify responses
5. **Pretty Print:** Click "Pretty" button to format JSON responses for better readability

---

## 📞 Need Help?

If you're still getting errors:
1. Check that the application terminal shows "Started TextClassificationApplication"
2. Verify port 8080 is not blocked by firewall
3. Try accessing `http://localhost:8080/api/v1/health` in your browser
4. Check the application logs for error messages

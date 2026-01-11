# Postman Error Fix Guide

## ❌ The Error You're Seeing

**Error:** `405 Method Not Allowed`
**Message:** "Request method 'POST' is not supported"

## 🔍 The Problem

You're using **POST** method for the **health endpoint**, but the health endpoint only accepts **GET** requests.

---

## ✅ Solution: Use Correct HTTP Methods

### Endpoint 1: Health Check
- **URL:** `http://localhost:8080/api/v1/health`
- **Method:** `GET` ✅ (NOT POST)
- **Headers:** None required
- **Body:** None required

### Endpoint 2: Classification
- **URL:** `http://localhost:8080/api/v1/classify`
- **Method:** `POST` ✅
- **Headers:** `Content-Type: application/json`
- **Body:** JSON with `text` field

---

## 🔧 How to Fix in Postman

### Fix 1: Health Check Endpoint (Change POST to GET)

**Current (WRONG):**
```
POST  http://localhost:8080/api/v1/health  ❌
```

**Correct:**
```
GET  http://localhost:8080/api/v1/health  ✅
```

**Steps:**
1. In Postman, look at the method dropdown (left of URL bar)
2. It probably says **"POST"** - click it
3. Select **"GET"** from the dropdown
4. **Remove any body content** (health endpoint doesn't need a body)
5. Click **"Send"**

**Expected Response:**
- Status: `200 OK` ✅
- Body: `Service is running`

---

### Fix 2: Classification Endpoint (Use POST)

**URL:** `http://localhost:8080/api/v1/classify`
**Method:** `POST` ✅
**Body:** JSON required

**Steps:**
1. Method should be **"POST"** ✅
2. URL: `http://localhost:8080/api/v1/classify`
3. Headers tab: Add `Content-Type: application/json`
4. Body tab: Select "raw" and "JSON"
5. Body content:
   ```json
   {
     "text": "I have a problem with my order. The item arrived damaged."
   }
   ```
6. Click **"Send"**

**Expected Response:**
- Status: `200 OK` ✅
- Body: JSON with category, confidence, originalText

---

## 📋 Quick Reference Table

| Endpoint | Method | Headers | Body | Expected Status |
|----------|--------|---------|------|-----------------|
| `/api/v1/health` | **GET** | None | None | 200 OK |
| `/api/v1/classify` | **POST** | Content-Type: application/json | JSON with `text` | 200 OK |

---

## 🎯 Step-by-Step: Test Health Endpoint Correctly

1. **Open Postman**
2. **Click "+" to create new request**
3. **Set Method to GET:**
   - Click dropdown next to URL (it probably says "POST")
   - Select **"GET"**
4. **Enter URL:**
   ```
   http://localhost:8080/api/v1/health
   ```
5. **Check Body tab:**
   - Make sure "Body" tab is set to **"none"**
   - If there's JSON content, delete it
6. **Click "Send"**
7. **Expected Result:**
   - Status: `200 OK` (green) ✅
   - Body: `Service is running`

---

## 🎯 Step-by-Step: Test Classification Endpoint Correctly

1. **Create new request** (click "+")
2. **Set Method to POST:**
   - Click dropdown
   - Select **"POST"**
3. **Enter URL:**
   ```
   http://localhost:8080/api/v1/classify
   ```
4. **Set Headers:**
   - Click "Headers" tab
   - Key: `Content-Type`
   - Value: `application/json`
5. **Set Body:**
   - Click "Body" tab
   - Select **"raw"** radio button
   - Select **"JSON"** from dropdown
   - Enter this JSON:
     ```json
     {
       "text": "I have a problem with my order. The item arrived damaged."
     }
     ```
6. **Click "Send"**
7. **Expected Result:**
   - Status: `200 OK` (green) ✅
   - Body: JSON response with category, confidence, originalText

---

## ✅ Success Indicators

**Health Endpoint (GET):**
- ✅ Status: `200 OK`
- ✅ Body: `Service is running`
- ✅ No errors

**Classification Endpoint (POST):**
- ✅ Status: `200 OK`
- ✅ Body: Valid JSON with category field
- ✅ No errors

---

## ❌ Common Mistakes to Avoid

1. ❌ Using POST for `/health` endpoint → Use GET
2. ❌ Using GET for `/classify` endpoint → Use POST
3. ❌ Missing Content-Type header for POST requests
4. ❌ Sending body for GET requests (health endpoint)
5. ❌ Missing body for POST requests (classify endpoint)

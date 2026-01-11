# How to Find and Edit sts.ini File

## 🔍 Method 1: Find STS Installation Directory (Easiest)

### Step 1: Find STS Installation Location

#### Option A: From STS Shortcut (Recommended)
1. **Find STS shortcut** on your desktop or Start menu
2. **Right-click** on the STS shortcut
3. **Select "Properties"** from the context menu
4. Look at the **"Target"** field
   - Example: `C:\sts-4.19.0.RELEASE\SpringToolSuite4.exe`
   - The path BEFORE `SpringToolSuite4.exe` is your installation directory
   - Example: `C:\sts-4.19.0.RELEASE\`

#### Option B: From Task Manager (If STS is Running)
1. **Press `Ctrl + Shift + Esc`** to open Task Manager
2. Find **"SpringToolSuite4"** or **"STS"** in the list
3. **Right-click** on it → **"Open file location"**
4. This will open the STS installation directory

#### Option C: Search on Your Computer
1. **Open File Explorer** (Windows key + E)
2. **Navigate to:** `C:\Program Files\` or `C:\`
3. **Search for:** `sts.ini` in the search bar
4. Or search for folder: `sts-4` or `sts4`

### Step 2: Find sts.ini File

Once you find the STS installation directory:
1. **Open the folder** (e.g., `C:\sts-4.19.0.RELEASE\`)
2. Look for file named: **`sts.ini`** or **`SpringToolSuite4.ini`**
3. **It's in the root** of the installation directory (same folder as `SpringToolSuite4.exe`)

---

## 🔍 Method 2: Common Installation Locations

STS is usually installed in one of these locations:

### Typical Locations:
- `C:\sts-4.19.0.RELEASE\sts.ini`
- `C:\sts-4.18.0.RELEASE\sts.ini`
- `C:\sts-4.17.0.RELEASE\sts.ini`
- `C:\Program Files\sts-4.x.x.RELEASE\sts.ini`
- `C:\Users\YourName\sts-4.x.x.RELEASE\sts.ini`
- `C:\eclipse\sts\sts.ini`
- `D:\sts-4.x.x.RELEASE\sts.ini` (if installed on D drive)

**Replace `4.x.x.RELEASE` with your actual STS version number**

---

## 🔍 Method 3: Quick Search Method

1. **Press Windows key + R** to open Run dialog
2. Type: `notepad` and press Enter
3. In Notepad: **File → Open**
4. In the file dialog:
   - Navigate to: `C:\` (or `D:\` if you have multiple drives)
   - In the **"File name"** field, type: `sts.ini`
   - Click **"Search"** or navigate to common locations
5. Windows will search for the file

---

## 📝 Step-by-Step: How to Edit sts.ini

### Step 1: Locate sts.ini
Use one of the methods above to find the file

### Step 2: Make a Backup (Important!)
1. **Right-click** on `sts.ini`
2. Select **"Copy"**
3. **Paste** it in the same folder (creates `sts.ini - Copy`)
4. Or rename it to `sts.ini.backup`

### Step 3: Edit sts.ini
1. **Right-click** on `sts.ini`
2. Select **"Open with" → "Notepad"**
   - Or select "Edit" if available
   - **DO NOT use Word or WordPad** - use Notepad or any text editor

### Step 4: Find the -vmargs Line
1. Scroll down in the file
2. Look for the line: `-vmargs`
3. You'll see something like:
   ```
   -startup
   plugins/org.eclipse.equinox.launcher_1.6.400.v20210924-0641.jar
   --launcher.library
   plugins/org.eclipse.equinox.launcher.win32.win32.x86_64_1.2.600.v20211122-2030
   -vmargs
   -Dosgi.requiredJavaVersion=11
   ...
   ```

### Step 5: Add Lombok Java Agent
1. **Add this line BEFORE `-vmargs`:**
   ```
   -javaagent:lombok.jar
   ```
   Or if lombok.jar is in a specific location:
   ```
   -javaagent:C:\lombok\lombok.jar
   ```

2. **Example of correct placement:**
   ```
   --launcher.library
   plugins/org.eclipse.equinox.launcher.win32.win32.x86_64_1.2.600.v20211122-2030
   -javaagent:lombok.jar
   -vmargs
   -Dosgi.requiredJavaVersion=11
   -Xms256m
   -Xmx2048m
   ...
   ```

### Step 6: Save the File
1. **Press `Ctrl + S`** to save
2. Or **File → Save**
3. **Close Notepad**

### Step 7: Important Notes
- ⚠️ The `-javaagent:lombok.jar` line **MUST be BEFORE `-vmargs`**
- ⚠️ If you put it after `-vmargs`, it won't work
- ⚠️ Make sure there are no typos
- ⚠️ If lombok.jar is not in the STS directory, use the full path

---

## 📋 Complete Example of sts.ini

Here's what a correct `sts.ini` file should look like:

```
-startup
plugins/org.eclipse.equinox.launcher_1.6.400.v20210924-0641.jar
--launcher.library
plugins/org.eclipse.equinox.launcher.win32.win32.x86_64_1.2.600.v20211122-2030
-product
org.springframework.boot.ide.branding.sts4
-javaagent:lombok.jar
-vmargs
-Dosgi.requiredJavaVersion=11
-Dosgi.java.home=C:\Program Files\Java\jdk-17
-Xms256m
-Xmx2048m
--add-modules=ALL-SYSTEM
-Dosgi.requiredJavaVersion=11
-Dosgi.dataAreaRequiresExplicitInit=true
-Xverify:none
```

**Note:** The `-javaagent:lombok.jar` line is BEFORE `-vmargs`

---

## 🚨 Important: Where to Put lombok.jar

### Option 1: Put lombok.jar in STS Installation Directory (Recommended)
1. Copy `lombok.jar` to the STS installation directory
   - Example: `C:\sts-4.19.0.RELEASE\lombok.jar`
2. Then in `sts.ini`, use: `-javaagent:lombok.jar`

### Option 2: Put lombok.jar in a Specific Location
1. Create folder: `C:\lombok\`
2. Copy `lombok.jar` there: `C:\lombok\lombok.jar`
3. Then in `sts.ini`, use: `-javaagent:C:\lombok\lombok.jar`

---

## ✅ Verification

After editing `sts.ini`:
1. **Close STS completely** (if it's running)
2. **Start STS**
3. **Help → About STS**
4. Click **"Installation Details"**
5. Look for **"Lombok"** in the list
6. If you see it → Lombok is installed correctly! ✅

---

## 🔧 Troubleshooting

### Can't Find sts.ini?
- Check if STS is installed
- Look in Program Files folder
- Check all drives (C:\, D:\, etc.)
- Use Windows search: Search for "sts.ini"

### Can't Edit sts.ini? (Permission Denied)
1. **Right-click** on `sts.ini`
2. Select **"Properties"**
3. Uncheck **"Read-only"** (if checked)
4. Click **"Apply"** and **"OK"**
5. Try editing again

### Still Need Admin Rights?
1. **Right-click** on Notepad
2. Select **"Run as administrator"**
3. Then open `sts.ini` from within Notepad

---

## 📞 Quick Reference

**File to edit:** `sts.ini` or `SpringToolSuite4.ini`
**Location:** STS installation directory (same folder as SpringToolSuite4.exe)
**What to add:** `-javaagent:lombok.jar` (BEFORE `-vmargs` line)
**Editor to use:** Notepad (NOT Word or WordPad)

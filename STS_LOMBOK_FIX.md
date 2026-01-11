# Fixing Lombok Errors in STS (Spring Tool Suite) / Eclipse

## 🔴 The Error You're Seeing

```
Caused by: java.lang.Error: Unresolved compilation problems: 
	The blank final field classificationService may not have been initialized
	log cannot be resolved
	The method getText() is undefined for the type ClassificationRequest
```

## ✅ Solution: Install Lombok Plugin for STS/Eclipse

Lombok needs to be installed in STS/Eclipse to process annotations during compilation in the IDE.

---

## Method 1: Install Lombok Plugin (Recommended) ⭐

### Step 1: Download Lombok JAR

1. **Go to Lombok website:** https://projectlombok.org/download
2. **Download the latest `lombok.jar`** file
   - Or download directly: https://projectlombok.org/downloads/lombok.jar
3. **Save it to a location you remember** (e.g., `C:\lombok\lombok.jar`)

### Step 2: Install Lombok in STS/Eclipse

1. **Close STS/Eclipse** completely (important!)

2. **Locate your STS/Eclipse installation directory:**
   - Usually: `C:\sts-4.x.x.RELEASE\` or `C:\eclipse\`
   - Or right-click STS shortcut → Properties → Find Target location

3. **Run Lombok installer:**
   - **Double-click** the downloaded `lombok.jar` file
   - A window will open showing available IDEs
   - **Select your STS/Eclipse installation** from the list
   - Click **"Install / Update"**
   - Click **"Quit Installer"**

4. **Alternative method (if double-click doesn't work):**
   ```cmd
   java -jar C:\path\to\lombok.jar
   ```
   - Replace `C:\path\to\lombok.jar` with actual path to lombok.jar
   - Select your STS installation and click Install

5. **Important:** Create/Edit `sts.ini` or `eclipse.ini` file:
   - Located in STS/Eclipse installation directory
   - Add this line before `-vmargs`:
     ```
     -javaagent:lombok.jar
     ```
   - Or full path:
     ```
     -javaagent:C:\lombok\lombok.jar
     ```
   - Make sure it's BEFORE `-vmargs` line

### Step 3: Enable Annotation Processing in STS

1. **Open STS/Eclipse**

2. **Right-click on your project** → **Properties**

3. **Java Build Path** → **Libraries** tab:
   - Expand `Maven Dependencies`
   - Find `lombok-*.jar`
   - Make sure it's there

4. **Java Compiler** → **Annotation Processing**:
   - Check ✅ **"Enable annotation processing"**
   - Click **"Apply and Close"**

5. **Project** → **Clean...**:
   - Select your project
   - Click **"Clean"**

6. **Right-click project** → **Maven** → **Update Project...**:
   - Check ✅ **"Force Update of Snapshots/Releases"**
   - Click **"OK"**

7. **Restart STS/Eclipse**

---

## Method 2: Enable Annotation Processing (If Lombok is Already Installed)

If Lombok plugin is already installed but errors persist:

### Step 1: Enable Annotation Processing

1. **Right-click project** → **Properties**
2. **Java Compiler** → **Annotation Processing**
3. Check ✅ **"Enable annotation processing"**
4. Check ✅ **"Enable annotation processing in editor"**
5. Click **"Apply"**

### Step 2: Configure Annotation Processing Factory Path

1. Still in **Properties** → **Java Compiler** → **Annotation Processing** → **Factory Path**
2. Check ✅ **"Enable project specific settings"**
3. Make sure Lombok is in the factory path:
   - If missing, click **"Add JARs..."**
   - Navigate to: `.m2\repository\org\projectlombok\lombok\` → select latest version
4. Click **"Apply and Close"**

### Step 3: Clean and Rebuild

1. **Project** → **Clean...**
2. Select your project
3. Click **"Clean"**
4. Wait for rebuild to complete

---

## Method 3: Verify Lombok Installation

### Check if Lombok is Installed:

1. **Help** → **About STS** (or **About Eclipse**)
2. Click **"Installation Details"** button
3. Look for **"Lombok"** in the list of installed software
4. If you see it → Lombok is installed ✅
5. If not → Follow Method 1 to install

### Check sts.ini/eclipse.ini:

1. Open `sts.ini` or `eclipse.ini` in STS installation directory
2. Look for `-javaagent:lombok.jar` or `-javaagent:C:\path\to\lombok.jar`
3. Must be BEFORE `-vmargs` line
4. If missing → Add it manually

Example `sts.ini`:
```
-startup
plugins/org.eclipse.equinox.launcher_1.x.x.jar
--launcher.library
plugins/org.eclipse.equinox.launcher.win32.win32.x86_64_1.x.x
-vmargs
-javaagent:lombok.jar    <-- This line must be here (before -vmargs)
-Dosgi.requiredJavaVersion=11
...
```

---

## Method 4: Alternative - Use Command Line (Temporary Workaround)

If you can't install Lombok in STS right now, you can still run the application:

### Run from Command Line:
```cmd
cd C:\Users\goura\OneDrive\Desktop\prj
.\mvnw.cmd spring-boot:run
```

The application works perfectly from command line (as you've already tested).

---

## Quick Fix Checklist

- [ ] Lombok plugin installed in STS/Eclipse
- [ ] `-javaagent:lombok.jar` added to sts.ini/eclipse.ini (BEFORE -vmargs)
- [ ] Annotation processing enabled in project properties
- [ ] Project cleaned and rebuilt
- [ ] STS/Eclipse restarted after installation

---

## Troubleshooting

### Still Getting Errors?

1. **Verify Lombok in pom.xml:**
   - Lombok dependency should be present ✅
   - Check: `pom.xml` line 51-55

2. **Delete .classpath and rebuild:**
   - Close STS
   - Delete `.classpath` file from project root
   - Delete `target` folder
   - Reopen STS
   - Right-click project → Maven → Update Project

3. **Check Java Version:**
   - Project uses Java 17
   - STS/Eclipse should be using Java 17 or higher
   - **Window** → **Preferences** → **Java** → **Installed JREs**

4. **Re-import Project:**
   - Close STS
   - Delete `.project`, `.classpath`, `.settings` folders
   - Reopen STS
   - File → Import → Existing Maven Projects
   - Select project folder

---

## Success Indicators

After fixing, you should see:
- ✅ No red error markers in IDE
- ✅ No compilation errors
- ✅ `log` variable is recognized
- ✅ `getText()` method is recognized
- ✅ `classificationService` is recognized
- ✅ Application runs from STS Run button

---

## Notes

- **Command line build works** because Maven processes Lombok annotations correctly
- **STS/Eclipse needs Lombok plugin** to process annotations during IDE compilation
- **Both methods work** - command line or IDE, but IDE requires plugin installation

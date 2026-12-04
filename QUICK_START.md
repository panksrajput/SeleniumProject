# 🚀 Quick Start Guide - Selenium Test Automation with HTML Reports

## ⚡ 30-Second Overview

This project is a **production-ready Selenium test automation framework** with:
- ✅ **Maven** build system (Java 21)
- ✅ **JUnit 5** testing framework
- ✅ **XML + HTML test reports** (auto-generated)
- ✅ **Screenshot capture** on test failures
- ✅ **GitHub Actions CI/CD** workflow (automated)
- ✅ **Headless Chrome** for CI, normal Chrome locally

---

## 📋 Before You Start

**Prerequisites:**
- Java 21+
- Maven 3.8+
- Chrome browser
- Git (for version control)

**Verify installation:**
```bash
java -version        # Should show Java 21+
mvn --version        # Should show Maven 3.8+
google-chrome --version  # Should show Chrome version
```

---

## 🎯 Local Development Workflow

### 1️⃣ Run Tests
```bash
mvn clean test
```

**Output:**
- ✓ Tests execute locally (Chrome opens normally)
- ✓ XML reports created: `target/surefire-reports/`
- ✓ Screenshots captured on failure: `target/screenshots/`

### 2️⃣ Generate HTML Report
```bash
mvn surefire-report:report
```

**Output:**
- ✓ Beautiful HTML report created
- ✓ Location: `target/site/surefire-report.html`
- ✓ Contains: test summary, results, timings, errors

### 3️⃣ View Reports
```bash
# Windows
start target\site\surefire-report.html

# macOS
open target/site/surefire-report.html

# Linux
xdg-open target/site/surefire-report.html
```

---

## 🌐 GitHub Actions Workflow

### How It Works
1. **Push** to `main` branch → Workflow starts
2. **Tests run** in headless Chrome on Ubuntu
3. **Reports generated** automatically
4. **Artifacts uploaded** to GitHub Actions
5. **Keep for 30 days** then auto-delete

### View Results in GitHub

**Step 1:** Go to your repository → **Actions** tab

**Step 2:** Click **"Selenium Tests"** workflow

**Step 3:** Click the specific run (e.g., "Create QUICK_START.md")

**Step 4:** Scroll to **Artifacts** section

**Step 5:** Download **"Test Reports and Screenshots"**

**Step 6:** Extract and open `surefire-report.html` in browser

---

## 📊 Available Reports

| Report | Location | Type | Use Case |
|--------|----------|------|----------|
| **XML** | `target/surefire-reports/` | Machine-readable | CI/CD integration, parsing |
| **HTML** | `target/site/surefire-report.html` | Human-readable | Manual review, debugging |
| **Screenshots** | `target/screenshots/` | Visual evidence | Failure analysis |
| **Text** | `target/surefire-reports/` | Summary | Quick overview |

---

## ✍️ Writing Tests

### Basic Test Structure
```java
public class MyTest extends BaseTest {
    
    @Test
    public void testSomething() {
        driver.get("https://example.com");
        
        // Use explicit waits (not Thread.sleep)
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("some-id")));
        
        // Find elements
        WebElement element = driver.findElement(By.id("element-id"));
        
        // Perform actions
        element.click();
        element.sendKeys("text");
        
        // Assert results
        assertEquals("Expected", element.getText(), "Clear assertion message");
    }
}
```

### Key Points
- ✓ Extend `BaseTest` (handles driver setup/teardown)
- ✓ Use `wait` object for explicit waits (pre-configured)
- ✓ Avoid `Thread.sleep()` and XPath when possible
- ✓ Use clear assertion messages
- ✓ One logical test per method

### Running Specific Tests
```bash
# Run single test class
mvn test -Dtest=WebFormTest

# Run single test method
mvn test -Dtest=WebFormTest#testWebFormSubmission

# Run tests matching pattern
mvn test -Dtest=*Form*
```

---

## 🔍 Understanding Test Reports

### HTML Report Contains

**Summary Section:**
```
Tests run:     1
Passed:        1  ✓
Failed:        0
Errors:        0
Success Rate:  100%
Time:          4.459s
```

**Test Details:**
- Test name
- Status (✓ Passed / ✗ Failed)
- Execution time
- Error message (if failed)
- Stack trace (if failed)

**Visual Indicators:**
- 🟢 Green = Test passed
- 🔴 Red = Test failed or error
- ⚪ Gray = Test skipped

---

## 🐛 Troubleshooting Common Issues

### Test Fails: "NoSuchElementException"
**Problem:** Element not found  
**Check:**
1. Is the page fully loaded?
2. Is the selector correct? (Use browser DevTools)
3. Does the element exist in current page?

**Fix:**
```java
wait.until(ExpectedConditions.presenceOfElementLocated(By.id("element-id")));
WebElement element = driver.findElement(By.id("element-id"));
```

### Test Fails: "TimeoutException"
**Problem:** Wait condition not met in time  
**Check:**
1. Is the expected element/state appearing?
2. Is the wait condition correct?
3. Is 10 seconds enough? (default wait)

**Fix:**
```java
wait.until(ExpectedConditions.elementToBeClickable(By.id("button-id")));
// Or increase wait time for specific elements
WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
longWait.until(ExpectedConditions.presenceOfElementLocated(By.id("slow-element")));
```

### Tests Don't Run
**Problem:** `mvn test` doesn't execute anything  
**Check:**
1. Test file name ends with `Test.java`?
2. Test class extends `BaseTest`?
3. Test methods are `public void`?

**Fix:**
```java
public class MyTest extends BaseTest {  // ✓ Correct naming
    @Test
    public void testSomething() {       // ✓ Correct method signature
        // test code
    }
}
```

### Report Not Generated
**Problem:** `target/site/surefire-report.html` doesn't exist  
**Solution:**
```bash
# Step 1: Run tests
mvn clean test

# Step 2: Generate report
mvn surefire-report:report

# Step 3: Verify
ls -la target/site/surefire-report.html
```

---

## 🚀 CI Mode vs Local Mode

### Local Mode (CI=false or not set)
```bash
mvn clean test
```
- Chrome opens visually
- Full browser UI visible
- Good for debugging
- Slower execution

### CI Mode (CI=true - GitHub Actions)
```bash
CI=true mvn clean test
```
- Chrome runs headless (no UI)
- Faster execution
- Better for automation
- Same reliability

**Headless Chrome Arguments:**
```
--headless=new              # New headless mode
--no-sandbox               # Required in containers
--disable-dev-shm-usage    # Prevents memory issues
--window-size=1920,1080    # Fixed resolution
```

---

## 📂 Project Structure

```
SeleniumProject/
├── pom.xml                                  # Maven configuration
├── .gitignore                               # Git exclusions
├── README.md                                # Project documentation
├── REPORTS.md                               # Report documentation
├── TEST_RESULTS_GUIDE.md                    # Detailed report guide
├── QUICK_START.md                           # This file
│
├── .github/
│   └── workflows/
│       └── selenium-tests.yml               # GitHub Actions workflow
│
├── src/test/java/com/example/selenium/
│   ├── BaseTest.java                        # Base test class
│   └── WebFormTest.java                     # Example test
│
└── target/                                  # Build artifacts
    ├── surefire-reports/                    # XML reports
    │   ├── TEST-com.example.selenium.WebFormTest.xml
    │   └── com.example.selenium.WebFormTest.txt
    ├── screenshots/                         # Failure screenshots
    └── site/
        └── surefire-report.html             # HTML report
```

---

## 🔧 Customization

### Change Report Retention (GitHub Actions)
Edit `.github/workflows/selenium-tests.yml`:
```yaml
retention-days: 30  # Change to desired number of days
```

### Add More Tests
1. Create `src/test/java/com/example/selenium/YourTest.java`
2. Extend `BaseTest`
3. Add `@Test` methods
4. Run `mvn clean test`

### Modify Screenshot Naming
Edit `src/test/java/com/example/selenium/ScreenshotExtension.java`:
```java
// Change filename pattern here
String filename = "YourPattern_" + timestamp + ".png";
```

### Change Default Wait Time
Edit `src/test/java/com/example/selenium/BaseTest.java`:
```java
wait = new WebDriverWait(driver, Duration.ofSeconds(20));  // Change 20 to desired value
```

---

## 📚 Documentation Files

| File | Purpose |
|------|---------|
| **README.md** | Project overview, setup, structure |
| **REPORTS.md** | Detailed report types and formats |
| **TEST_RESULTS_GUIDE.md** | FAQ, troubleshooting, best practices |
| **QUICK_START.md** | This file - quick reference |

---

## 🎓 Learning Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Getting Started](https://maven.apache.org/guides/getting-started/)
- [GitHub Actions Documentation](https://docs.github.com/en/actions)

---

## ✅ Common Commands

```bash
# Build and run tests
mvn clean test

# Generate HTML report
mvn surefire-report:report

# Run specific test
mvn test -Dtest=WebFormTest

# Skip tests during build
mvn clean install -DskipTests

# Run tests with debugging output
mvn test -X

# Clean generated files
mvn clean

# View Maven help
mvn help:describe -Dplugin=surefire
```

---

## 🎯 Next Steps

1. ✅ Verify tests run locally: `mvn clean test`
2. ✅ Generate reports: `mvn surefire-report:report`
3. ✅ View HTML report: Open `target/site/surefire-report.html`
4. ✅ Push to GitHub: `git add . && git commit && git push`
5. ✅ Check GitHub Actions: Verify workflow runs and artifacts upload
6. ✅ Download artifacts: Test report download from Actions tab
7. ✅ Add more tests: Create additional test classes as needed

---

## 💡 Tips & Tricks

- 🔍 **Use browser DevTools** to find stable selectors
- ⏱️ **10 second wait** is default; adjust per element as needed
- 📸 **Failure screenshots** are saved automatically
- 🔄 **Re-run failed tests** without full rebuild: `mvn test -Dtest=YourTest`
- 📋 **Keep reports** for regression analysis and trend tracking
- 🌐 **Share HTML reports** with team (self-contained file)
- 🚀 **GitHub Actions** runs in parallel; can add more workflows

---

## 📞 Support

For issues or questions:
1. Check the **FAQ** in `TEST_RESULTS_GUIDE.md`
2. Review **Troubleshooting** section above
3. Check test execution logs (displayed in console)
4. Review HTML report for error details
5. Consult Selenium and JUnit 5 documentation

---

**Happy Testing! 🎉**

---

*Last Updated: 2024-12-04*  
*Project: Selenium Test Automation with Maven & JUnit 5*  
*Status: ✅ Production Ready*

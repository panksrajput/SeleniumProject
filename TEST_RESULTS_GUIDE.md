# Test Results and HTML Reports Guide

## Quick Summary

Your Selenium test automation project now includes **automated HTML report generation** with both **XML** and **human-readable HTML formats**.

---

## 📊 Available Reports

### 1. XML Test Reports (Auto-Generated)
**Location:** `target/surefire-reports/`

Files:
- `TEST-com.example.selenium.WebFormTest.xml` - Structured test results
- `com.example.selenium.WebFormTest.txt` - Plain text summary

**Use Case:** Machine parsing, CI/CD integration, test aggregation tools

### 2. HTML Test Report (Generated via Maven)
**Location:** `target/site/surefire-report.html`

**Features:**
- ✓ Beautiful, interactive web interface
- ✓ Test summary with pass/fail statistics
- ✓ Individual test details with timing
- ✓ Full error messages and stack traces
- ✓ Self-contained (can be shared via email)

**Use Case:** Manual review, debugging, sharing with team

### 3. Failure Screenshots
**Location:** `target/screenshots/`

**Generated when:**
- Tests fail during execution
- Captured automatically via `@ExtendWith(ScreenshotExtension.class)`

**Naming:** `{TestClass}_{testMethod}_{timestamp}.png`

---

## 🏃 Local Workflow

### Step 1: Run Tests
```bash
mvn clean test
```

**Output:**
- `target/surefire-reports/` - XML reports created
- Tests execute; screenshots captured on failure
- Build output shows pass/fail summary

### Step 2: Generate HTML Report
```bash
mvn surefire-report:report
```

**Output:**
- `target/site/surefire-report.html` - HTML report created
- CSS and images copied to `target/site/css/` and `target/site/images/`

### Step 3: View Reports

#### On Windows:
```bash
# Open HTML report
start target\site\surefire-report.html

# Or open the folder
explorer target\surefire-reports\
```

#### On macOS:
```bash
# Open HTML report
open target/site/surefire-report.html
```

#### On Linux:
```bash
# Open HTML report
xdg-open target/site/surefire-report.html
```

---

## 🚀 GitHub Actions Workflow

### What Happens Automatically

```yaml
1. Test Execution          → mvn test (CI=true set for headless mode)
2. HTML Report Generation  → mvn surefire-report:report
3. Artifact Upload         → target/surefire-reports + target/site uploaded
4. Retention               → Artifacts kept for 30 days
```

### Accessing Results in GitHub

**Step 1: Go to Actions**
1. Push to `main` or create a Pull Request
2. Go to repository → Actions tab
3. Click "Selenium Tests" workflow

**Step 2: View Run Details**
1. Click on the specific run
2. Scroll to "Artifacts" section
3. See: "Test Reports and Screenshots" (even if tests failed!)

**Step 3: Download and View**
```
Download artifact
  ↓
Extract ZIP
  ↓
Open: surefire-report.html in browser
  ↓
Review test results & screenshots
```

### Directory Structure in Artifact
```
Test Reports and Screenshots/
├── target/surefire-reports/
│   ├── TEST-com.example.selenium.WebFormTest.xml
│   └── com.example.selenium.WebFormTest.txt
├── target/screenshots/
│   └── (failure images, if any)
└── target/site/surefire-report.html
```

---

## 📋 HTML Report Features

### Test Summary Section
```
Tests run:     1
Passed:        1  ✓
Failed:        0
Errors:        0
Skipped:       0
Success Rate:  100%
```

### Test Details
For each test:
- **Test Name:** `testWebFormSubmission`
- **Status:** ✓ Passed / ✗ Failed
- **Time:** Execution duration (e.g., 4.459s)
- **Details:** Error message, stack trace (if failed)

### Visual Indicators
| Icon | Meaning |
|------|---------|
| ✓ Green | Test passed |
| ✗ Red | Test failed or error |
| ⊘ Gray | Test skipped |

---

## 🔍 Interpreting Results

### Scenario 1: All Tests Pass ✓
```
Expected in HTML Report:
- Status: All tests marked with ✓
- Success Rate: 100%
- Artifacts: Uploaded (empty screenshots folder)
- Build: SUCCESS
```

### Scenario 2: Tests Fail ✗
```
Expected in HTML Report:
- Status: Failed test marked with ✗
- Error Message: Shows exception details
- Stack Trace: Shows exact line that failed
- Artifacts: Uploaded WITH screenshots
- Build: FAILURE
```

### Scenario 3: Timeout Error ⏱️
```
Expected Message:
"TimeoutException: waiting for element. Current title: ..."

Likely Causes:
- Element not found in time
- Selector is incorrect
- Page didn't load
- JavaScript not executed

Fix:
- Verify CSS selector/XPath
- Increase wait time (if appropriate)
- Check network/page load
```

---

## 💾 File Locations Reference

### After `mvn clean test`:
```
target/
├── classes/                          # Compiled production code
├── test-classes/                     # Compiled test code
├── surefire-reports/                 # XML reports ← USE THESE
│   ├── TEST-com.example.selenium.WebFormTest.xml
│   └── com.example.selenium.WebFormTest.txt
├── screenshots/                      # Failure screenshots ← IF ANY
│   └── WebFormTest_*.png
└── maven-status/                     # Build metadata
```

### After `mvn surefire-report:report`:
```
target/
├── site/                             # HTML reports ← OPEN THIS
│   ├── surefire-report.html          # ← MAIN FILE TO VIEW
│   ├── css/                          # Styles
│   │   ├── maven-base.css
│   │   ├── maven-theme.css
│   │   ├── print.css
│   │   └── site.css
│   └── images/                       # Icons
│       └── ...
└── surefire-reports/                 # XML reports
    └── ...
```

---

## 🔗 Workflow File Details

The workflow automatically:

✓ Checks out code  
✓ Sets up Java 21  
✓ Caches Maven dependencies  
✓ Displays versions (for diagnostics)  
✓ Runs tests with `CI=true` (headless mode)  
✓ Generates HTML report (even on failure)  
✓ **Uploads artifacts (always, even on failure)**  
✓ Provides summary message  

**Key Configuration:**
```yaml
- name: Run Selenium tests
  run: mvn --batch-mode --no-transfer-progress clean test
  env:
    CI: "true"  # Triggers headless Chrome mode

- name: Generate HTML report
  if: always()  # Runs even if tests fail
  run: mvn --batch-mode surefire-report:report -DskipTests

- name: Upload test artifacts
  if: always()  # Always uploads, fail or pass
  uses: actions/upload-artifact@v4
  with:
    name: Test Reports and Screenshots
    path: |
      target/surefire-reports/
      target/screenshots/
      target/site/surefire-report.html
    retention-days: 30
```

---

## 🎯 Best Practices

### For Local Testing
1. Run `mvn clean test` after code changes
2. Run `mvn surefire-report:report` after tests
3. Open `target/site/surefire-report.html` to review
4. Check `target/screenshots/` for failure evidence
5. Fix issues and re-run

### For CI/CD (GitHub Actions)
1. Create a Pull Request or push to main
2. Wait for workflow to complete
3. Check the job summary
4. Download artifact if needed
5. Review HTML report and screenshots
6. Share results with team if required

### For Team Collaboration
1. HTML report is self-contained (no dependencies)
2. Can be emailed or uploaded to docs
3. Screenshots provide visual evidence
4. Timestamps help identify when test ran
5. Keep artifacts for 30+ days for regression analysis

---

## ❓ FAQ

### Q: Where do I find the HTML report locally?
**A:** `target/site/surefire-report.html` - Open in any web browser

### Q: How do I see test results in GitHub Actions?
**A:** 
1. Go to Actions → Selenium Tests workflow
2. Click the run
3. Download "Test Reports and Screenshots" artifact
4. Extract and open `surefire-report.html`

### Q: Can I change the report retention period?
**A:** Yes, edit `.github/workflows/selenium-tests.yml`:
```yaml
retention-days: 30  # Change this number
```

### Q: What if no screenshots are captured?
**A:** Tests passed! Screenshots are only created on failure.

### Q: Can I view the HTML report without downloading?
**A:** GitHub Actions doesn't provide inline viewing, but you can:
1. Download the artifact
2. Extract locally
3. Open in browser
4. Or set up GitHub Pages to serve reports

### Q: Do XML and HTML reports contain the same information?
**A:** Mostly. HTML is more readable; XML is for tools/parsing. Both have full details.

### Q: How long are artifacts kept?
**A:** 30 days by default. Change `retention-days` in workflow to adjust.

---

## 🚨 Troubleshooting

### "Report file not found"
```bash
# Ensure you ran both commands:
mvn clean test              # Creates XML reports
mvn surefire-report:report  # Creates HTML report
```

### "Report won't open in browser"
- Ensure entire `target/site/` folder exists (not just the HTML file)
- Try using Python's built-in server:
  ```bash
  python -m http.server 8000
  # Then visit: http://localhost:8000/target/site/surefire-report.html
  ```

### "Artifacts not uploading to GitHub"
- Check if workflow has permission (usually automatic)
- Verify `if: always()` condition is present
- Ensure `path:` sections are correct
- Check workflow logs for errors

### "Screenshot folder is empty"
- This is normal! Means all tests passed
- Screenshots only created on failure

---

## 📚 Additional Resources

- [Maven Surefire Plugin Documentation](https://maven.apache.org/surefire/maven-surefire-plugin/)
- [Maven Surefire Report Plugin](https://maven.apache.org/plugins/maven-surefire-report-plugin/)
- [GitHub Actions Artifacts Guide](https://docs.github.com/en/actions/managing-workflow-runs/downloading-artifacts-from-a-workflow-run)
- [Selenium Best Practices](https://www.selenium.dev/documentation/webdriver/best_practices/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)

---

**Last Updated:** 2024-12-04  
**Project:** Selenium Test Automation with Maven & JUnit 5

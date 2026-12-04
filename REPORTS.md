# Test Reports and Results

## Overview

This project generates multiple types of test reports to help you understand test execution results:

1. **XML Reports** - Machine-readable Surefire test results
2. **HTML Reports** - User-friendly visual test reports
3. **Screenshots** - Visual evidence of test failures (when enabled)

---

## Local Execution

### Running Tests with Reports

```bash
# Run tests (generates XML reports automatically)
mvn clean test

# Generate HTML report from XML results
mvn surefire-report:report

# Or run both in one go
mvn clean test surefire-report:report
```

### Viewing Local Reports

#### XML Reports (Auto-generated)
Location: `target/surefire-reports/`

Files generated:
- `TEST-com.example.selenium.WebFormTest.xml` - Detailed test results in XML format
- `com.example.selenium.WebFormTest.txt` - Plain text summary

#### HTML Report (Generated via Maven)
Location: `target/site/surefire-report.html`

Steps to view:
1. After running `mvn surefire-report:report`, open the HTML file in your web browser:
   ```bash
   # Windows
   start target\site\surefire-report.html
   
   # macOS
   open target/site/surefire-report.html
   
   # Linux
   xdg-open target/site/surefire-report.html
   ```

2. The report shows:
   - Test class summary
   - Individual test results (passed/failed)
   - Execution time for each test
   - Error details and stack traces (if any)
   - Success rate percentage

#### Screenshots
Location: `target/screenshots/`

Generated when:
- A test fails
- Captured using the filename pattern: `{TestClassName}_{testMethodName}_{timestamp}.png`

Example: `WebFormTest_testWebFormSubmission_2024-12-04_22_59_38_123.png`

---

## GitHub Actions Execution

### Automated Report Generation

When tests run in GitHub Actions:

1. **Tests are executed** with `CI=true` environment variable
2. **HTML report is generated** automatically via `mvn surefire-report:report`
3. **All artifacts are uploaded** to GitHub Actions
4. **Reports remain accessible** for download

### Accessing Results in GitHub

#### Step 1: Navigate to Workflow Run
1. Go to your GitHub repository
2. Click the **Actions** tab
3. Select the workflow run (e.g., "Selenium Tests")
4. Click on the specific job run

#### Step 2: Download Artifacts
1. Scroll down to the **Artifacts** section
2. Click **Test Reports and Screenshots** to download
3. The archive contains:
   ```
   Test Reports and Screenshots/
   ├── target/surefire-reports/
   │   ├── TEST-com.example.selenium.WebFormTest.xml
   │   └── com.example.selenium.WebFormTest.txt
   ├── target/screenshots/
   │   └── (failure screenshots, if any)
   └── target/site/
       └── surefire-report.html
   ```

#### Step 3: View Reports Locally
1. Extract the downloaded archive
2. Open `surefire-report.html` in your web browser
3. View screenshots in the `target/screenshots/` folder

### Report Retention

- Artifacts are retained for **30 days** (configured in workflow)
- After 30 days, artifacts are automatically deleted
- Modify `retention-days: 30` in `.github/workflows/selenium-tests.yml` to change this

---

## HTML Report Contents

The HTML Surefire Report provides:

### Summary Section
- Total tests run
- Passed/Failed/Skipped/Error counts
- Success rate percentage
- Total execution time

### Test Details
For each test class:
- Test class name and package
- List of individual tests with:
  - Test name
  - Status (✓ Passed / ✗ Failed)
  - Execution time
  - Error/Failure details (if applicable)

### Error Details
If a test fails, the report includes:
- Exception type
- Error message
- Full stack trace
- Context and line numbers

---

## CI/CD Pipeline Behavior

### When Tests Pass
✓ Tests run successfully  
✓ HTML report is generated  
✓ Artifacts are uploaded (success summary + empty screenshots folder)  
✓ Build succeeds  

### When Tests Fail
✗ Tests fail with error  
✗ Screenshots are captured automatically  
✗ HTML report is still generated  
✓ Artifacts are uploaded with failure details and screenshots  
✗ Build fails (allowing detection in CI/CD)  

### Report Accessibility
- **Always uploaded** due to `if: always()` condition
- Available for download even when tests fail
- Helps diagnose issues post-run

---

## Report File Structure

```
target/
├── surefire-reports/              # XML reports (auto-generated)
│   ├── TEST-com.example.selenium.WebFormTest.xml
│   └── com.example.selenium.WebFormTest.txt
├── screenshots/                   # Failure screenshots (if any)
│   └── WebFormTest_testWebFormSubmission_*.png
├── site/                          # HTML reports (generated via Maven)
│   ├── surefire-report.html       # Main report
│   ├── css/                       # Stylesheets
│   ├── images/                    # Icons and logos
│   └── ...
└── ...
```

---

## Report Interpretation

### Status Indicators

| Status | Meaning | Action |
|--------|---------|--------|
| ✓ Passed | Test executed successfully | None required |
| ✗ Failed | Assertion failed | Review failure message and stack trace |
| ✗ Error | Unexpected exception | Review exception type and stack trace |
| ⊘ Skipped | Test was skipped | Check for `@Disabled` annotations |

### Timing Information
- **Slow Tests**: Tests taking > 5 seconds may indicate:
  - Flaky waits or timing issues
  - Page load delays
  - Unnecessary explicit waits

### Common Failure Patterns

| Pattern | Likely Cause | Fix |
|---------|--------------|-----|
| NoSuchElementException | Locator doesn't match current DOM | Verify locator; check page load |
| TimeoutException | Wait condition not met | Increase wait time; fix condition |
| StaleElementReference | DOM changed; element no longer valid | Re-locate element after updates |
| Connection refused | Browser/driver issue | Check Chrome/ChromeDriver versions |

---

## Best Practices

1. **Review reports after each run** - Catch flaky tests early
2. **Keep failure screenshots** - Visual evidence for debugging
3. **Archive old reports** - For trend analysis and regression detection
4. **Share HTML reports** - Easy to distribute to team members (self-contained HTML)
5. **Monitor execution times** - Identify performance regressions
6. **Check stack traces** - Provides exact line where test failed

---

## Troubleshooting

### "Report not generated"
```bash
# Ensure tests ran successfully
mvn clean test

# Then generate report
mvn surefire-report:report
```

### "Screenshots folder is empty"
- Tests passed (no failures, so no screenshots captured)
- Or screenshot capture failed (check logs for details)

### "Artifact not available in GitHub Actions"
- Check workflow ran and completed
- Verify `if: always()` condition in workflow
- Confirm artifact retention hasn't expired

### "HTML report won't open"
- Ensure the entire `target/site/` folder is preserved
- Some browsers may require local server:
  ```bash
  # Python
  python -m http.server 8000
  # Then visit: http://localhost:8000/target/site/surefire-report.html
  ```

---

## See Also

- [Maven Surefire Report Plugin](https://maven.apache.org/plugins/maven-surefire-report-plugin/)
- [Surefire Test Results Format](https://maven.apache.org/surefire/maven-surefire-plugin/usage.html)
- [GitHub Actions Artifacts](https://docs.github.com/en/actions/managing-workflow-runs/downloading-artifacts-from-a-workflow-run)

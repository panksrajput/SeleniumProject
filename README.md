# Selenium Test Automation Project

A minimal but properly structured Java-based test automation project using Selenium WebDriver 4 and JUnit 5.

## Technology Stack

- **Java**: 21
- **Build System**: Apache Maven
- **Test Framework**: JUnit 5 (Jupiter)
- **WebDriver**: Selenium 4.54.0
- **WebDriver Management**: Selenium Manager (built-in, no WebDriverManager required)
- **Test Reporting**: Maven Surefire Report (HTML, XML, Text)
- **CI/CD**: GitHub Actions

## Prerequisites

- Java Development Kit (JDK) 21 or later
- Apache Maven 3.9.0 or later
- Google Chrome browser (latest version recommended)
- Git (for version control)

## Project Structure

```
SeleniumProject/
├── pom.xml                                      # Maven configuration with dependencies and plugins
├── .gitignore                                   # Git exclusion rules
├── README.md                                    # This file
├── .github/
│   └── workflows/
│       └── selenium-tests.yml                   # GitHub Actions workflow configuration
└── src/
    └── test/
        └── java/
            └── com/example/selenium/
                ├── BaseTest.java                # Base class with WebDriver setup/teardown
                └── WebFormTest.java             # Test class for web form submission
```

## Running Tests Locally

### Prerequisites Check
Ensure Java 21 and Maven are installed:
```bash
java -version
mvn --version
```

### Execute All Tests
```bash
mvn clean test
```

### Run a Specific Test
```bash
mvn clean test -Dtest=WebFormTest
```

### Run with Verbose Output
```bash
mvn clean test -X
```

### Generate HTML Test Report (After Running Tests)
```bash
mvn surefire-report:report
```

## Viewing Test Results

### Local Test Execution - Report Locations

After running `mvn clean test`, find reports at:

**Text Reports:**
```
target/surefire-reports/com.example.selenium.WebFormTest.txt
```

**XML Reports:**
```
target/surefire-reports/TEST-com.example.selenium.WebFormTest.xml
```

**HTML Report:**
```
target/site/surefire-report.html
```

To view the HTML report locally:
1. Run: `mvn clean test`
2. Run: `mvn surefire-report:report`
3. Open in browser: `target/site/surefire-report.html`

### HTML Report Contents

The generated HTML report includes:
- **Summary**: Total tests, errors, failures, skipped, success rate, execution time
- **Package List**: Organized by package (com.example.selenium)
- **Test Cases**: Detailed results for each test method with execution time
- **Visual Indicators**: Green checkmarks for passed tests, red for failures
- **Professional Styling**: Maven default theme with responsive layout

### Sample Report Metrics
```
Tests:          1
Errors:         0
Failures:       0
Skipped:        0
Success Rate:   100%
Execution Time: 3.402 seconds
```

## CI/CD Configuration

### GitHub Actions Workflow

The project includes a GitHub Actions workflow (`.github/workflows/selenium-tests.yml`) that:

- **Triggers on**:
  - Pushes to `main` branch
  - Pull requests targeting `main` branch
  - Manual workflow dispatch (`workflow_dispatch`)

- **Environment**: Ubuntu Latest (ubuntu-latest)
- **Job Timeout**: 15 minutes
- **Java Version**: Eclipse Temurin 21 with Maven caching enabled

- **Diagnostic Outputs**:
  - Java version
  - Maven version
  - Google Chrome version
  - ChromeDriver version

- **Test Execution**:
  ```bash
  mvn --batch-mode --no-transfer-progress clean test
  ```
  - Environment variable `CI=true` enables headless Chrome mode
  - Tests run in headless mode with optimized Chrome arguments

- **Report Generation**:
  - Automatically generates HTML Surefire report
  - Command: `mvn --batch-mode surefire-report:report -DskipTests`
  - Report path: `target/site/surefire-report.html`

- **Failure Artifacts**:
  - Surefire test reports: `target/surefire-reports/`
  - HTML report: `target/site/surefire-report.html`
  - Failure screenshots: `target/screenshots/`
  - Uploaded as GitHub artifact: "Test Reports and Screenshots"
  - Retention: 30 days

## Viewing Results in GitHub Actions

### Step 1: Navigate to GitHub Actions
1. Go to your repository on GitHub
2. Click the **Actions** tab at the top
3. Select the most recent workflow run (Selenium Tests)

### Step 2: View Test Summary
- The workflow run summary displays:
  - Build status (SUCCESS/FAILURE)
  - Test counts (run, passed, failed, errors)
  - Execution time
  - Java, Maven, Chrome, ChromeDriver versions

### Step 3: Download Test Artifacts
1. Scroll down to **Artifacts** section
2. Click **Test Reports and Screenshots** to download (ZIP file)
3. Extract the ZIP file containing:
   - `target/surefire-reports/` - Text and XML reports
   - `target/site/surefire-report.html` - Formatted HTML report
   - `target/screenshots/` - Failure screenshots (if any)

### Step 4: View HTML Report
1. Extract the downloaded ZIP
2. Open `target/site/surefire-report.html` in any web browser
3. View detailed test results with:
   - Summary statistics
   - Package breakdown
   - Individual test case details
   - Execution times
   - Pass/fail indicators

### Step 5: Check for Failures
If tests fail:
- Download the **Test Reports and Screenshots** artifact
- View screenshots in `target/screenshots/` folder
- Review error messages in `target/surefire-reports/`
- Each screenshot filename includes test name and timestamp

## Headless Execution

When `CI=true` environment variable is set, Chrome runs in headless mode with these optimizations:

```
--headless=new          # Headless mode (new implementation)
--no-sandbox            # Disable sandbox (required in containers)
--disable-dev-shm-usage # Avoid /dev/shm issues in containerized environments
--window-size=1920,1080 # Fixed window size for consistent screenshots
```

Locally (without `CI=true`), Chrome opens normally with a visible browser window.

## Selenium Manager

This project uses **Selenium Manager**, a built-in tool included with Selenium WebDriver 4.6+ that automatically manages ChromeDriver:

- **Automatic Detection**: Detects your installed Chrome version
- **Automatic Download**: Downloads the matching ChromeDriver if needed
- **No Configuration Required**: Works out of the box; no need for `WebDriverManager` library
- **Fallback**: Uses system PATH as fallback if Selenium Manager detection fails

Selenium Manager ensures consistent WebDriver versions between local and CI environments.

## BaseTest Class Features

The `BaseTest` class provides common functionality for all tests:

- **Setup** (`@BeforeEach`):
  - Creates ChromeDriver instance with appropriate options
  - Initializes WebDriverWait with 10-second timeout
  - Detects CI mode via `CI` environment variable

- **Teardown** (`@AfterEach`):
  - Cleanly quits WebDriver after each test
  - Runs even if test fails (guaranteed cleanup)

- **Screenshot Utility**:
  - `takeScreenshot(testMethodName)` method
  - Saves PNG files to `target/screenshots/`
  - Includes timestamp in filename for uniqueness
  - Called automatically on test failures

- **Explicit Waits**:
  - `WebDriverWait` configured with 10-second timeout
  - Uses `Duration.ofSeconds()` (modern API, no Thread.sleep)
  - No implicit waits (explicit waits only)

## WebFormTest Example

The `WebFormTest` demonstrates a reliable UI test pattern:

1. Navigate to test URL
2. Verify page title
3. Locate elements using stable selectors (ID, name, CSS selectors)
4. Interact with elements (clear, sendKeys, click)
5. Wait explicitly for expected conditions
6. Assert expected results with meaningful messages
7. Automatic screenshot capture on failure

## Configuration Details

### Maven Properties (pom.xml)

| Property | Value |
|----------|-------|
| `maven.compiler.source` | 21 |
| `maven.compiler.target` | 21 |
| `project.build.sourceEncoding` | UTF-8 |
| `selenium.version` | 4.54.0 |
| `junit.version` | 5.11.0 |
| `maven.surefire.plugin.version` | 3.3.1 |

### Dependencies

| Artifact | Version | Scope |
|----------|---------|-------|
| selenium-java | 4.54.0 | compile |
| junit-jupiter-api | 5.11.0 | test |
| junit-jupiter-engine | 5.11.0 | test |

### Plugins

| Plugin | Version | Purpose |
|--------|---------|---------|
| maven-compiler-plugin | 3.13.0 | Java 21 compilation |
| maven-surefire-plugin | 3.3.1 | Test execution |
| maven-surefire-report-plugin | 3.3.1 | HTML report generation |

## Troubleshooting

### "No tests found" Error
- Ensure test classes end with `Test.java` (e.g., `WebFormTest.java`)
- Check that test methods are annotated with `@Test`
- Verify package structure matches: `src/test/java/com/example/selenium/`

### Chrome Not Found
- Ensure Google Chrome is installed on your system
- Check that Selenium Manager can detect your Chrome installation
- For manual driver management, download ChromeDriver from [chromedriver.chromium.org](https://chromedriver.chromium.org)

### Headless Mode Issues
- Verify `CI=true` is set when running in containers
- Check Chrome version compatibility with ChromeDriver version
- Review GitHub Actions logs for detailed error messages

### Screenshot Not Captured
- Verify `target/` directory exists
- Check file system permissions in `target/` directory
- Review exception output for `takeScreenshot()` errors

### HTML Report Not Generated
- Run: `mvn clean test` to execute tests first
- Then run: `mvn surefire-report:report` to generate HTML
- Check that `target/site/surefire-report.html` is created

## Best Practices

1. **Use Explicit Waits**: Always use `WebDriverWait` instead of `Thread.sleep()`
2. **Stable Selectors**: Prefer ID and name attributes over XPath when possible
3. **Clear Assertions**: Use meaningful assertion messages for debugging
4. **Page Objects**: Consider implementing Page Object Model for larger test suites
5. **Error Handling**: Screenshot capture on failure helps diagnose issues
6. **CI Mode**: Always test locally with `CI=true` to replicate CI behavior

## Contributing

When adding new tests:

1. Extend `BaseTest` to inherit WebDriver setup/teardown
2. Use explicit waits (`wait.until()`) for element conditions
3. Add descriptive `@DisplayName` annotations
4. Implement try-catch with `takeScreenshot()` for failure capture
5. Use meaningful assertion messages
6. Keep test methods focused on single functionality

## License

This project is provided as-is for learning and reference purposes.

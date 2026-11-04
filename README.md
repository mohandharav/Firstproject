# Selenium + Java + TestNG sample

A small Maven project for importing into Eclipse and practising Git commits/pushes.

## Requirements

- JDK 17 or later
- Eclipse IDE with Maven support (m2e)
- Google Chrome installed
- Internet access for Maven dependencies and the example website

Selenium Manager (included with Selenium) automatically manages the matching ChromeDriver in supported environments. You normally do not need to download ChromeDriver manually.

## Import into Eclipse

1. Extract this ZIP file to a normal folder, for example `C:\\workspace\\Selenium-TestNG-Git-Sample`.
2. In Eclipse, choose **File → Import**.
3. Select **Maven → Existing Maven Projects** and click **Next**.
4. Browse to the extracted project folder.
5. Ensure `pom.xml` is selected, then click **Finish**.
6. Right-click the project → **Maven → Update Project**.
7. Confirm Eclipse is using JDK 17 or later: **Window → Preferences → Java → Installed JREs**.

## Run the tests

From Eclipse:
- Right-click the project → **Run As → Maven test**.

Or from a terminal opened in the project folder:

```bash
mvn clean test
```

To run Chrome in headless mode:

```bash
mvn -Pheadless clean test
```

The tests open `https://www.example.com`, verify its page title and main heading, and close the browser after each test.

## Create your first local Git commit

1. In Eclipse, right-click the project → **Team → Share Project → Git** (if it is not already a Git repository).
2. Choose **Create** or use the existing local repository if Eclipse offers it.
3. Open **Window → Show View → Other → Git → Git Staging**.
4. Stage the project files. Do not stage `target/` or `test-output/`; they are excluded by `.gitignore`.
5. Enter commit message: `Initial commit - Selenium TestNG sample`.
6. Click **Commit** (not Commit and Push).

## Push to GitHub

After the local commit exists:
1. Create an empty GitHub repository (do not initialize it with a README if you want the simplest first push).
2. In Eclipse Git Repositories, add/configure remote `origin` with your repository's HTTPS URL, for example:
   `https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git`
3. Authenticate using your GitHub username and a Personal Access Token with access to that repository and **Contents: Read and write**.
4. Push the current branch.

Never put your token in source files, `pom.xml`, or Git commits.

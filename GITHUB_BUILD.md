# GitHub Actions quick guide

After pushing this project to GitHub:

- Go to **Actions**.
- Choose **Build Android APK**.
- Click **Run workflow**.
- Wait for the job to finish.
- Download the artifact named `Youtubecar-Developer-debug`.

The generated APK is a debug-signed build for development/testing. It is not a Play Store release package. For release distribution, configure a private signing key through GitHub Actions Secrets and add a separate release workflow; never commit a keystore or passwords to Git.

# GitHub upload (beginner steps)

1. Sign in to GitHub and click **New repository**.
2. Repository name: `UrbanSense`. Choose Public if your evaluator must access it.
3. Do not initialize it with a README if you will push this existing folder.
4. Extract this ZIP on your computer.
5. Open a terminal in the extracted project folder (the folder containing `pom.xml`).
6. Run these commands, replacing the URL with your own repository URL:

```bash
git init
git add .
git status
git commit -m "Add UrbanSense smart city complaint management system"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/UrbanSense.git
git push -u origin main
```

Before `git add .`, check that no passwords or personal files are inside the folder. The provided `.gitignore` excludes common IDE/build files and `.env`.

If Git says `remote origin already exists`, use `git remote -v` to inspect it; do not blindly add another remote.

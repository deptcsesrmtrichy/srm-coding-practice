# SRM coding practice

An example of the repository that students of the Department of CSE, SRMIST Tiruchirappalli use for LeetCode, HackerRank and other solutions. The department portal reads each student's own copy and shows their progress.

> [!IMPORTANT]
> **Do not fork this repository or push to it.** The portal creates your own copy in your GitHub account. Keep your solutions there, and open your pull requests there. Nothing added here counts towards your progress.

## Get your own repository

1. Open [Coding Practice in the portal](https://portal.csesrmtrichy.in/coding-practice).
2. Choose the platforms you use and select **Connect GitHub**.
3. Sign in with your own GitHub account and allow access. You cannot change the account later.

The portal creates a public repository named `srm-coding-practice` in your account, with a folder for each platform.

**Already forked this repository?** If you kept the name `srm-coding-practice`, connecting GitHub uses your fork and it works the same way. When you open a pull request, change **base repository** to your own.

## Set up Git on your computer

You can skip this if you add solutions on the GitHub website.

1. Copy your own repository, with your username in the address:

   ```bash
   git clone https://github.com/YOUR-USERNAME/srm-coding-practice.git
   cd srm-coding-practice
   ```

2. Tell Git to use an email address from [your GitHub email settings](https://github.com/settings/emails). Otherwise GitHub cannot tell that the commits are yours, and they will not count:

   ```bash
   git config user.name "YOUR-USERNAME"
   git config user.email "your-github-email@example.com"
   ```

## Add a solution

Save each solution as:

```
platform/difficulty/problem-name.ext
```

For example, `leetcode/easy/two-sum.py`.

| Part | Use |
|---|---|
| platform | `leetcode`, `hackerrank`, `codechef`, `codeforces`, `geeksforgeeks`, `hackerearth` |
| difficulty | `easy`, `medium` or `hard` |
| problem-name | The name of the problem, in lower case, with hyphens |

The [examples](examples) folder shows finished files. It is only in this repository, and is not counted.

### Use a pull request for each solution

Do not push straight to `main`. Make a branch, open a pull request inside your own repository and merge it. The solution counts once it is merged.

**On the GitHub website**

1. In the portal, fill in **Add a solution** and select **Create file on GitHub**. The file name is filled in for you.
2. Paste your code and select **Commit changes**.
3. Choose **Create a new branch for this commit and start a pull request**, then select **Propose changes**.
4. Select **Create pull request**, check the code, then select **Merge pull request**.

**With Git on your computer**

1. Get the latest version and start a branch:

   ```bash
   git switch main
   git pull
   git switch -c add-two-sum
   ```

2. Save your solution, commit it and push the branch:

   ```bash
   git add leetcode/easy/two-sum.py
   git commit -m "Add Two Sum"
   git push -u origin add-two-sum
   ```

3. Open your repository on GitHub and select **Compare & pull request**.
4. Select **Create pull request**, check the changes, then select **Merge pull request**.

## What counts

- Only files committed with the GitHub account you connected in the portal. Commits by anyone else are not counted.
- One file is one solved problem. The same problem in two languages counts once.
- The same file saved under several names counts once.
- Files outside a platform folder are ignored, so you can keep notes here too.
- Keep `.srm-coding-practice.json`. The portal uses it to recognise your repository.
- Keep your repository public, or the portal cannot read it.

Your repository is public, so other people can read your code. Submit your own work.

## If your progress does not change

1. Check that the pull request is merged into `main` of your repository.
2. Check that the file is inside a platform folder and has a code extension such as `.py`, `.java` or `.cpp`.
3. Check that your picture is next to the commit on GitHub. If it is missing, Git used an email address that is not on your account. Add it in your GitHub email settings.
4. Select **Sync now** in the portal.

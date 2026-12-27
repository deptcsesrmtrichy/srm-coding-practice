# SRM coding practice

A starter repository for students of the Department of CSE, SRMIST Tiruchirappalli. Fork it, save your LeetCode, HackerRank and other solutions in your fork, and the department portal shows your progress.

> [!IMPORTANT]
> **Keep your solutions in your own fork, never in this repository.** Open your pull requests inside your own fork, not here. This copy is only the starting point, and nothing added to it counts towards your progress.

## Do you need to fork this?

- **Already connected GitHub in the portal?** No. The portal made `srm-coding-practice` in your account. Use that one.
- **Not connected yet?** You can fork this first, or skip the fork and let the portal make the repository for you. Both work the same way.

## Set up your fork

1. Select **Fork** at the top of this page. Choose your own account as the owner, keep the name `srm-coding-practice` and keep it public.
2. Open [Coding Practice in the portal](https://portal.csesrmtrichy.in/coding-practice), choose your platforms and select **Connect GitHub**. The portal finds your fork and uses it.
3. Clone your fork, with your own username in the address:

   ```bash
   git clone https://github.com/YOUR-USERNAME/srm-coding-practice.git
   cd srm-coding-practice
   ```

4. Check that it points to your account before you push:

   ```bash
   git remote -v
   ```

   If you see `deptcsesrmtrichy` in the output, you cloned this repository by mistake. Point it to your fork:

   ```bash
   git remote set-url origin https://github.com/YOUR-USERNAME/srm-coding-practice.git
   ```

5. Tell Git to use an email address from [your GitHub email settings](https://github.com/settings/emails). Otherwise GitHub cannot tell that the commits are yours, and they will not count:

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

The [examples](examples) folder shows finished files. It is not counted, so you can keep it or delete it.

### Use a pull request for each solution

Do not push straight to `main`. Make a branch, open a pull request inside your own fork and merge it. The solution counts once it is merged.

**On the GitHub website**

1. In the portal, fill in **Add a solution** and select **Create file on GitHub**. The file name is filled in for you.
2. Paste your code and select **Commit changes**.
3. Choose **Create a new branch for this commit and start a pull request**, then select **Propose changes**.
4. Check that **base repository** is your own fork, not `deptcsesrmtrichy/srm-coding-practice`.
5. Select **Create pull request**, check the code, then select **Merge pull request**.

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

3. Open your fork on GitHub and select **Compare & pull request**.
4. Change **base repository** to your own fork. GitHub suggests this repository first, which is the wrong one.
5. Select **Create pull request**, check the changes, then select **Merge pull request**.

## What counts

- Only files committed with the GitHub account you connected in the portal. Commits by anyone else are not counted.
- One file is one solved problem. The same problem in two languages counts once.
- The same file saved under several names counts once.
- Files outside a platform folder are ignored, so you can keep notes here too.
- Keep `.srm-coding-practice.json`. The portal uses it to recognise your repository.
- Keep your fork public, or the portal cannot read it.

Your repository is public, so other people can read your code. Submit your own work.

## If your progress does not change

1. Check that the pull request is merged into `main` of your fork.
2. Check that the file is inside a platform folder and has a code extension such as `.py`, `.java` or `.cpp`.
3. Check that your picture is next to the commit on GitHub. If it is missing, Git used an email address that is not on your account. Add it in your GitHub email settings.
4. Select **Sync now** in the portal.

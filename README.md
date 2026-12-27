# SRM coding practice

A starter repository for students of the Department of CSE, SRMIST Tiruchirappalli. Fork it, save your LeetCode, HackerRank and other solutions in your fork, and the department portal shows your progress.

> [!IMPORTANT]
> **Push your solutions to your own fork, never to this repository.** Please do not open pull requests here. This copy is only the starting point, and nothing added to it counts towards your progress.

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

## Add a solution

Save each solution as:

```
platform/difficulty/problem-name.ext
```

For example, `leetcode/easy/two-sum.py`. Then push it to your fork:

```bash
git add .
git commit -m "Add Two Sum"
git push
```

You can also do this without Git: use **Add a solution** in the portal, which opens GitHub with the file name filled in.

| Part | Use |
|---|---|
| platform | `leetcode`, `hackerrank`, `codechef`, `codeforces`, `geeksforgeeks`, `hackerearth` |
| difficulty | `easy`, `medium` or `hard` |
| problem-name | The name of the problem, in lower case, with hyphens |

The [examples](examples) folder shows finished files. It is not counted, so you can keep it or delete it.

## What counts

- One file is one solved problem. The same problem in two languages counts once.
- The same file saved under several names counts once.
- Files outside a platform folder are ignored, so you can keep notes here too.
- Keep `.srm-coding-practice.json`. The portal uses it to recognise your repository.
- Keep your fork public, or the portal cannot read it.

Your repository is public, so other people can read your code. Submit your own work.

## If your progress does not change

1. Look at your fork on GitHub and check that the new file is there.
2. Check that the file is inside a platform folder and has a code extension such as `.py`, `.java` or `.cpp`.
3. Select **Sync now** in the portal.

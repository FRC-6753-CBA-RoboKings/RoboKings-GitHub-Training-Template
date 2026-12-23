# Coach runbook | 60 minutes

## Before the meeting

Create one private repository under the team organization. In GitHub Desktop use File → New repository, name it RoboKings-GitHub-Training and select a parent directory outside the extracted folder. Copy the contents of the extracted project into that new repository, including .github, .gitignore and .gitattributes. Keep the new repository's .git directory. Confirm README.md sits at the root. Commit the files on main and publish privately to the team organization.

Give each participant write access, confirm invitations and sign-ins, and share the same repository URL. Everyone clones that URL. Individual template copies would split the pull requests across separate projects. Keep the original ZIP for a fresh class.

Assign 01–24 once each. Pair adjacent numbers for review. Use a group of three for odd attendance. With shared computers, alternate drivers between laps and assess each person separately. Check java -version and run java Demo.java from the repo root on each machine. Use a JDK 17+ or the paper math fallback. Print QUICK.md and rehearse the demo.

## Run the room

| Minutes | Checkpoint |
|---|---|
| 0–5 | Ask how to recover yesterday's working autonomous code. Run Demo.java and show PASS. |
| 5–10 | Show a local commit, a remote branch and the main branch. Explain who can see each change. |
| 10–17 | Clone together. Verify station numbers and branch names. |
| 17–27 | Model the first lap. Have everyone predict the distance before running. |
| 27–35 | Inspect one line, commit, publish and open a pull request. |
| 35–45 | Review in pairs. Let authors merge after partner review if permitted. Pull main and verify. |
| 45–50 | Run the recovery exercise below. |
| 50–58 | Solo lap. Let participants use QUICK.md. Collect PR links. |
| 58–60 | Ask each pair to explain commit versus push. Record who needs another rep. |

## Recovery exercise

Prepare a branch called demo/reverse before class. Change RIGHT in Demo.java to -1, commit only that file, publish and open a PR. Leave it unmerged until the demo. Use a merge commit for this PR.

1. Merge the deliberate mistake with any required review. Pull main. Run java Demo.java and show FAIL.
2. In GitHub Desktop History, locate the merge and show the changed line.
3. Open the merged PR on GitHub. Click Revert, create the proposed reversal PR, review and merge it. Pull main and rerun. Expect PASS.
4. If Revert is unavailable, branch from updated main, restore RIGHT to 1, commit, push and merge through review. Show that the station changes remain.

If offline, use local branches on pre-cloned machines. Demonstrate the fault as a single local commit on a demo branch and revert that commit in Desktop History. Record the online steps as pending.

## Assessment

For each station record independent, prompted or pending for each skill. Check branch selection, one-file diff, meaningful commit, published branch, PR targeting main, peer feedback and verification after pulling. A solo PR with correct math is the exit ticket. Finish outstanding reviews after the exercise.

## Answer key

Speeds are in simulated meters per second. The solo lap uses one second less drive time.

| Station | Guided | Solo |
|---|---:|---:|
| 01 | 0.25 | 0.5 |
| 02 | 0.5 | 0.75 |
| 03 | 0.75 | 1.0 |
| 04 | 0.5 | 1.0 |
| 05 | 1.0 | 1.5 |
| 06 | 1.5 | 2.0 |
| 07 | 0.75 | 1.5 |
| 08 | 1.5 | 2.25 |
| 09 | 2.25 | 3.0 |
| 10 | 1.0 | 2.0 |
| 11 | 2.0 | 3.0 |
| 12 | 3.0 | 4.0 |
| 13 | 0.25 | 0.5 |
| 14 | 0.5 | 0.75 |
| 15 | 0.75 | 1.0 |
| 16 | 0.5 | 1.0 |
| 17 | 1.0 | 1.5 |
| 18 | 1.5 | 2.0 |
| 19 | 0.75 | 1.5 |
| 20 | 1.5 | 2.25 |
| 21 | 2.25 | 3.0 |
| 22 | 1.0 | 2.0 |
| 23 | 2.0 | 3.0 |
| 24 | 3.0 | 4.0 |

# 6753 • CBA RoboKings | GitHub pit practice

**Mission** — Your simulated swerve robot stops short of the finish line. Fix your station, get a teammate to review it, then prove you can repeat the workflow on your own.

Training only. The model assumes constant speed and ignores acceleration and wheel slip. No robot, WPILib or vendor libraries required. Never deploy these examples.

[Coach setup and demo](COACH.md) · [Quick reference](QUICK.md) · [Station files](stations/)

## 1 · Find your station

Get a two-digit number from your coach, 01–24. Replace 07 in every example with your number. Work only in your file.

1. In GitHub Desktop choose **File → Clone repository → URL**. Paste the team's shared repo URL and clone into an empty local folder.
2. Select **main**, click **Fetch origin**, then **Pull origin** if offered.
3. Under **Current branch**, create `drive/07` from main. Confirm the branch name before editing.
4. Open the repository in VS Code. Open `stations/Station07.java`.

## 2 · Make the robot reach the line

Read the target distance and travel time in your file. In a terminal at the repository root, run the following with a JDK 17 or newer.

```sh
java stations/Station07.java
```

Expect **SHORT** at first. Calculate speed by dividing target meters by seconds. Change only SPEED_MPS, save and run again. Stop when you see **ON TARGET**. If Java is unavailable, verify the multiplication by hand and say so in your review request.

## 3 · Get your change onto main

1. In Desktop check **Changes**. Expect one file and one changed line. Red shows the old line and green shows the new one.
2. Write a specific summary such as “Set station 07 speed to reach the finish line”. Commit to your branch. A commit saves history locally.
3. Click **Publish branch** or **Push origin**. Your teammates can now see the branch.
4. Open a pull request on GitHub with base `main` and compare `drive/07`. Fill in the template and send the link to your partner.
5. Swap reviews. Under **Files changed**, check the file number, math and test evidence. Leave a review explaining what you checked. If changes are needed, edit, commit and push on the same branch.
6. Once reviewed, have the designated person merge. Switch to main in Desktop, fetch and pull. Open your file and verify your change is there.

## 4 · Solo lap

Start from updated main. On a fresh branch named `auto/07`, simulate an autonomous routine with a one-second start delay. Change START_DELAY_SECONDS to 1. Keep the original target and finish deadline. Adjust speed to hit the line in the remaining time. Test, commit, push and open a second pull request. Show your coach the diff and explain how much driving time remains.

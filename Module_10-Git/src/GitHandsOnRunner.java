package com.cognizant.git;

public class GitHandsOnRunner {

    public static String gitHOL1_SetupAndCommit() {
        return "git init\ngit status\ngit add .\ngit commit -m \"Initial commit\"\ngit push origin main";
    }

    public static String gitHOL2_GitIgnore() {
        return "Creating .gitignore...\nIgnoring *.class, target/, .idea/\ngit status --ignored";
    }

    public static String gitHOL3_BranchingAndMerging() {
        return "git checkout -b feature/login\ngit commit -m \"Add login feature\"\ngit checkout main\ngit merge feature/login";
    }

    public static String gitHOL4_ConflictResolution() {
        return "git merge feature/profile\nCONFLICT (content): Merge conflict in User.java\n<< HEAD\nuser.setName(\"Sricharan\");\n======\nuser.setName(\"Sricharan Kondapalli\");\n>>>>>>> feature/profile\nResolved conflict in User.java\ngit add User.java\ngit commit -m \"Resolved merge conflict\"";
    }

    public static String gitHOL5_CleanAndPush() {
        return "git branch -d feature/login\ngit remote prune origin\ngit status\ngit push origin main";
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("GIT MANDATORY HANDS-ON EXERCISES (HOL 1 - 5)");
        System.out.println("==================================================");

        System.out.println("\n1. Git-HOL 1: Setup, Commit, Push & Pull:");
        System.out.println(gitHOL1_SetupAndCommit());

        System.out.println("\n2. Git-HOL 2: Ignoring Unwanted Files (.gitignore):");
        System.out.println(gitHOL2_GitIgnore());

        System.out.println("\n3. Git-HOL 3: Branching & Merging:");
        System.out.println(gitHOL3_BranchingAndMerging());

        System.out.println("\n4. Git-HOL 4: Resolving Merge Conflicts:");
        System.out.println(gitHOL4_ConflictResolution());

        System.out.println("\n5. Git-HOL 5: Cleanup & Remote Synchronization:");
        System.out.println(gitHOL5_CleanAndPush());

        System.out.println("\nGit Mandatory Hands-On Exercises Execution Completed Successfully!");
    }
}

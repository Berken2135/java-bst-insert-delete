# Binary Search Tree (BST) Insert & Delete – Java

This repository contains a Java implementation of a **Binary Search Tree (BST)** with:

- Insert
- Delete (handles cases: leaf / one child / two children)
- In-order traversal (sorted output)
- Optional ASCII tree display

A small `main` method demonstrates a sequence of insertions and deletions.

---

## How It Works

### Insert
Values smaller than the current node go left, larger values go right.

### Delete
Deletion handles 3 cases:
1. **No child**: remove node
2. **One child**: replace node with its child
3. **Two children**: replace node with the **inorder successor** (minimum value in right subtree)

---

## How to Run

### Compile
```bash
javac BST.java
```
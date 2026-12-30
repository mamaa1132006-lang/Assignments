# Data Structure — Assignment 1: Theoretical Questions

**Question:** What are the differences between Singly Linked List, Circular Linked List, and Doubly Linked List in the following aspects: uses of each one, cons of each one, and pros of each one?

## Short definitions

- **Singly Linked List:** each node stores data and one reference (`next`) to the following node. The last node points to `null`.
- **Circular Linked List:** like a singly linked list, but the last node points back to the first node instead of `null`, forming a circle with no end.
- **Doubly Linked List:** each node stores data and two references: `next` (the following node) and `prev` (the previous node). The first node's `prev` and the last node's `next` are `null`.

## Comparison table

| Aspect | Singly Linked List | Circular Linked List | Doubly Linked List |
| --- | --- | --- | --- |
| References per node | One (`next`) | One (`next`) | Two (`next` and `prev`) |
| Last node points to | `null` | The first node | `null` |
| Traversal direction | Forward only | Forward, can loop forever | Forward and backward |
| Memory per node | Lowest | Lowest | Highest (extra `prev` reference) |
| Reaching the previous node | Must restart from the head | Must go almost full circle | Directly through `prev` |
| Deleting a known node | Needs the previous node | Needs the previous node | Easy, `prev` is known |

## Uses of each one

**Singly Linked List**
- Implementing stacks and queues.
- Simple dynamic lists where we mostly move forward, such as a list of tasks processed in order.
- Undo history in simple form, and adjacency lists in graphs.

**Circular Linked List**
- Round-robin scheduling, where the CPU gives each process a turn in a cycle.
- Circular buffers and repeating playlists (after the last song, play the first again).
- Multiplayer games where turns pass from player to player in a circle.
- Any process that must keep cycling through the same items without reaching an end.

**Doubly Linked List**
- Browser back/forward navigation and undo/redo in editors, where we move in both directions.
- Music players with previous/next track buttons.
- LRU cache implementation, where nodes are moved and deleted from the middle frequently.
- Deques (double-ended queues).

## Pros of each one

**Singly Linked List**
- Simple to implement and understand.
- Uses less memory per node than a doubly linked list.
- Insertion and deletion at the head are O(1); size can grow and shrink dynamically, unlike an array.

**Circular Linked List**
- No `null` end: from any node we can reach every other node.
- We can start traversal from any node and go around the whole list.
- Keeping only a tail reference gives O(1) access to both the tail and the head (`tail.next`), so adding at either end is O(1).

**Doubly Linked List**
- Traversal in both directions.
- Deleting a node is easier because the previous node is known through `prev`.
- Insertion before a known node is O(1) once the node is reached.

## Cons of each one

**Singly Linked List**
- Cannot traverse backward; reaching the previous node means starting again from the head.
- Deleting a node requires finding its predecessor first.
- No random access: reaching the element at position *i* takes O(i) steps.

**Circular Linked List**
- Traversal must be controlled carefully (count the nodes or compare with the head), otherwise it loops forever.
- More complex to implement correctly; a small mistake breaks the circle or creates an infinite loop.
- Still forward-only, so reaching the previous node is slow.

**Doubly Linked List**
- Uses more memory because every node stores an extra `prev` reference.
- Insertion and deletion must update more references, so the code is more complex and more error-prone.
- Still no random access; reaching position *i* takes O(i) steps.

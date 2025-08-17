# Task Management App

A simple **Task Management app** for a small team built with Android, Room, LiveData, and Flow.  
This app demonstrates a complete data layer with Room, relationships, type converters, and reactive UI updates.

---

## Features

- Create, read, and list **Projects**.
- Each Project can have multiple **Tasks**.
- Tasks can have **Attachments** (images, PDFs).
- **LiveData** for reactive Project updates.
- **Flow** for reactive Task updates.
- **Snapshot suspend functions** for one-time queries.
- TypeConverters for `List<String>` and `Date`.
- Room relationships:
  - **1-to-many**: User → Project
  - **1-to-many**: Project → Task
  - **1-to-many**: Task → Attachment
- Raw SQL query examples for performance testing.
- Logging for inserts, LiveData, Flow, and snapshot queries.

---

## Room Schema

Entities:

- **User**: `id`, `name`, `email`
- **Project**: `id`, `title`, `ownerId`
- **Task**: `id`, `description`, `projectId`
- **Attachment**: `id`, `filePath`, `taskId`

Relationships:

- User → Projects (1-to-many)
- Project → Tasks (1-to-many)
- Task → Attachments (1-to-many)

TypeConverters:

- `List<String>` ↔ `String` (comma-separated)
- `Date` ↔ `Long` (timestamp)

---# dbBM

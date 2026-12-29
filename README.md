# Sawa

Sawa is a chat app. Users can send messages and make voice calls, one-to-one and in groups.

> **Status:** The project is at the start. The database design is ready. The features below are planned and are being built.

## Features (planned)

- One-to-one chats and group chats
- Text messages and files (images, documents, audio)
- Reply to a message
- See if a message was delivered and read
- Voice calls, one-to-one and in groups

## Technologies

| Part | Technology |
|---|---|
| Language | Java |
| Build tool | Maven (multi-module) |
| User interface | JavaFX |
| Database | PostgreSQL |

## Project structure

```
Chat-Project
├── docs
│   ├── sawa_erd.docx          # ERD design steps
│   ├── sawa_final_erd.docx    # Final ERD
│   └── sawa_schema.sql        # Database script
└── sawa
    ├── sawa-shared            # Code used by the client and the server
    ├── sawa-client            # Desktop app
    ├── sawa-server            # Server and database access
    └── pom.xml                # Parent Maven file
```

## Database

| Table | What it saves |
|---|---|
| `users` | User accounts |
| `conversations` | Direct and group chats |
| `conversation_members` | Who is in each chat |
| `messages` | Messages and replies |
| `attachments` | Information about files |
| `message_receipts` | Delivered and read times |
| `calls` | Voice calls |
| `call_participants` | Who is in each call |

### Important rules

- A direct chat has exactly 2 members.
- `direct_key` is made from the two user IDs, with the smaller ID first.
- Only members of a chat can send messages or join its calls.
- A reply and its original message are in the same chat.
- A chat can have only one active call at a time.
- Messages are not removed from the database. We set `deleted_at`.
- The database saves the file address (`file_url`), not the file.

## Getting started

### You need

- JDK (the version in `pom.xml`)
- Maven
- PostgreSQL 18 or newer
- Git

### 1. Get the code

```bash
git clone https://github.com/ahmedshaaban-1/sawa
cd sawa
```

### 2. Create the database

```bash
createdb -U postgres sawa
psql -U postgres -d sawa -v ON_ERROR_STOP=1 -f docs/sawa_schema.sql
```

### 3. Build the project

```bash
cd sawa
mvn clean install
```
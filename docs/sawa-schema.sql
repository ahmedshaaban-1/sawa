-- Sawa: Physical Design(we are using postgresql)

-- USERS (user_id [PK], phone [UK], username [UK], password_hash, display_name, avatar_url, last_seen_at, created_at)
CREATE TABLE users (
  user_id           UUID PRIMARY KEY DEFAULT uuidv7(),
  phone             VARCHAR(20)   NOT NULL UNIQUE,
  username          VARCHAR(30)   NOT NULL UNIQUE,
  password_hash     VARCHAR(255)  NOT NULL,
  display_name      VARCHAR(60)   NOT NULL,
  avatar_url        TEXT,
  last_seen_at      TIMESTAMPTZ,
  created_at        TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- CONVERSATIONS (conversation_id [PK], type, direct_key [UK], title, avatar_url, created_at, created_by [FK])
CREATE TABLE conversations (
  conversation_id   UUID PRIMARY KEY DEFAULT uuidv7(),
  type              VARCHAR(10) NOT NULL CHECK(type IN('direct', 'group')),
  direct_key        VARCHAR(73) UNIQUE,
  title             VARCHAR(80),
  avatar_url        TEXT,
  created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
  created_by        UUID NOT NULL REFERENCES users,
  CHECK(
    (type = 'direct' AND direct_key IS NOT NULL AND title IS NULL AND avatar_url IS NULL)
    OR (type = 'group' AND direct_key IS NULL AND title IS NOT NULL)
  )
);

-- CONVERSATION_MEMBERS (conversation_id [PK, FK], user_id [PK, FK], role, joined_at, left_at, last_read_message_id [FK])
CREATE TABLE conversation_members (
  conversation_id       UUID        NOT NULL  REFERENCES conversations,
  user_id               UUID        NOT NULL  REFERENCES users,
  role                  VARCHAR(10) NOT NULL  DEFAULT 'member' CHECK (role IN('admin', 'member')),
  joined_at             TIMESTAMPTZ NOT NULL  DEFAULT now(),
  left_at               TIMESTAMPTZ,
  last_read_message_id  UUID,
  PRIMARY KEY (conversation_id, user_id)
);

-- MESSAGES (message_id [PK], type, body, created_at, edited_at, deleted_at, conversation_id [FK], sender_id [FK], reply_to_id [FK])
CREATE TABLE messages (
  message_id        UUID        PRIMARY KEY DEFAULT uuidv7(),
  conversation_id   UUID        NOT NULL,
  sender_id         UUID        NOT NULL,
  reply_to_id       UUID,
  type              VARCHAR(10) NOT NULL DEFAULT 'text' CHECK (type IN('text', 'image', 'file', 'audio')),
  body              TEXT,
  created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
  edited_at         TIMESTAMPTZ,
  deleted_at        TIMESTAMPTZ,
  CHECK (type <> 'text' OR body IS NOT NULL),
  UNIQUE (conversation_id, message_id),
  FOREIGN KEY (conversation_id, sender_id)    REFERENCES conversation_members,
  FOREIGN KEY (conversation_id, reply_to_id)  REFERENCES messages (conversation_id, message_id)
);

ALTER TABLE conversation_members
    ADD FOREIGN KEY (conversation_id, last_read_message_id)
    REFERENCES messages (conversation_id, message_id);

-- ATTACHMENTS (attachment_id [PK], file_url, file_type, file_size, message_id [FK])
CREATE TABLE attachments (
  attachment_id     UUID  PRIMARY KEY DEFAULT uuidv7(),
  message_id        UUID  NOT NULL REFERENCES messages,
  file_url          TEXT  NOT NULL,
  file_type         VARCHAR(100) NOT NULL,
  file_size         BIGINT  NOT NULL CHECK (file_size >= 0)
);

-- MESSAGE_RECEIPTS (message_id [PK, FK], user_id [PK, FK], delivered_at, read_at)
CREATE TABLE message_receipts (
  message_id        UUID NOT NULL REFERENCES messages,
  user_id           UUID NOT NULL REFERENCES users,
  delivered_at      TIMESTAMPTZ,
  read_at           TIMESTAMPTZ,
  PRIMARY KEY (message_id, user_id)
);

-- CALLS (call_id [PK], status, created_at, answered_at, ended_at, conversation_id [FK], started_by [FK])
CREATE TABLE calls (
  call_id           UUID PRIMARY KEY DEFAULT uuidv7(),
  conversation_id   UUID NOT NULL,
  started_by        UUID NOT NULL,
  status            VARCHAR(10) NOT NULL DEFAULT 'ringing' CHECK(status IN('ringing', 'ongoing', 'ended', 'missed')),
  created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
  answered_at       TIMESTAMPTZ,
  ended_at          TIMESTAMPTZ,
  FOREIGN KEY (conversation_id, started_by) REFERENCES conversation_members
);

-- CALL_PARTICIPANTS (call_id [PK, FK], user_id [PK, FK], status, joined_at, left_at)
CREATE TABLE call_participants (
  call_id           UUID NOT NULL REFERENCES calls,
  user_id           UUID NOT NULL REFERENCES users,
  status            VARCHAR(10) NOT NULL DEFAULT 'invited' CHECK (status IN ('invited', 'joined', 'declined', 'missed', 'left')),
  joined_at         TIMESTAMPTZ,
  left_at           TIMESTAMPTZ,
  PRIMARY KEY (call_id, user_id)
);

-- only one active call in a chat
CREATE UNIQUE INDEX one_active_call ON calls (conversation_id) WHERE status IN ('ringing', 'ongoing');

CREATE INDEX idx_members_user       ON conversation_members (user_id);
CREATE INDEX idx_messages_time      ON messages             (conversation_id, created_at);
CREATE INDEX idx_attachments_msg    ON attachments          (message_id);
CREATE INDEX idx_calls_chat         ON calls                (conversation_id, created_at);
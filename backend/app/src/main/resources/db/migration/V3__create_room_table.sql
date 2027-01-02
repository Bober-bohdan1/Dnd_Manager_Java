
CREATE TABLE room (
  id BEGIN GENERATE ALWAYS AS PRIMARY KEY,
  owner_id REFERENCES user_app(id) NOT NULL,
  name VARCHAR(150) NOT NULL,
  description TEXT,
  invite_code VARCHAR(15) NOT NULL
);
-- Adding Users
INSERT INTO users (username, role, active) VALUES ('Sudhanshu_Admin', 'ADMIN', true);
INSERT INTO users (username, role, active) VALUES ('Analyst_User', 'ANALYST', true);
INSERT INTO users (username, role, active) VALUES ('Viewer_User', 'VIEWER', true);

-- Adding Initial Finance Records
INSERT INTO financial_records (amount, type, category, date, description)
VALUES (25000.00, 'INCOME', 'Salary', CURRENT_DATE, 'April Monthly Pay');

INSERT INTO financial_records (amount, type, category, date, description)
VALUES (1200.50, 'EXPENSE', 'Utilities', CURRENT_DATE, 'Electricity and Water');
-- Non-compliant employee (salary deduction applies)
INSERT INTO employee (employee_id, name, department, salary, compliant)
VALUES (1001, 'Ramesh Kumar', 'Revenue', 50000, false);

-- Compliant employee (no deduction)
INSERT INTO employee (employee_id, name, department, salary, compliant)
VALUES (1002, 'Suresh Reddy', 'Education', 62000, true);

-- Another non-compliant employee
INSERT INTO employee (employee_id, name, department, salary, compliant)
VALUES (1003, 'Anita Sharma', 'Health', 48000, false);


------

-- Dependent parent for employee 1001
INSERT INTO parent (parent_id, employee_id, name, age, bank_account, dependent)
VALUES (2001, 1001, 'Lakshmi Devi', 68, '123456789012', true);

-- Dependent parent for employee 1002 (employee compliant)
INSERT INTO parent (parent_id, employee_id, name, age, bank_account, dependent)
VALUES (2002, 1002, 'Narasimha Rao', 72, '987654321098', true);

-- Non-dependent parent (no scheme benefit)
INSERT INTO parent (parent_id, employee_id, name, age, bank_account, dependent)
VALUES (2003, 1003, 'Kamala Sharma', 65, '456789123456', false);

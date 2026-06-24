-- Exercise - 1
CREATE TABLE Customers (
    CustomerID NUMBER PRIMARY KEY,
    Name VARCHAR2(20),
    Age NUMBER
);

CREATE TABLE Loans (
    LoanID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    InterestRate NUMBER(5,2)
);

INSERT INTO Customers VALUES (1,'John',65);
INSERT INTO Customers VALUES (2,'Mike',45);
INSERT INTO Customers VALUES (3,'David',70);

INSERT INTO Loans VALUES (101,1,10);
INSERT INTO Loans VALUES (102,2,12);
INSERT INTO Loans VALUES (103,3,9);

COMMIT;

-- Scenario - 1
BEGIN
    FOR cust IN (
        SELECT CustomerID, Name, Age
        FROM Customers
    )
    LOOP
        IF cust.Age > 60 THEN

            UPDATE Loans
            SET InterestRate = InterestRate - 1
            WHERE CustomerID = cust.CustomerID;

            DBMS_OUTPUT.PUT_LINE(
                '1% discount applied to ' || cust.Name
            );

        END IF;
    END LOOP;

    COMMIT;
END;
/

SELECT * FROM Loans;


-- scenario - 2
ALTER TABLE Customers
ADD (
    Balance NUMBER(10,2),
    IsVIP VARCHAR2(5)
);

UPDATE Customers
SET Balance = 15000
WHERE CustomerID = 1;

UPDATE Customers
SET Balance = 5000
WHERE CustomerID = 2;

UPDATE Customers
SET Balance = 20000
WHERE CustomerID = 3;

COMMIT;

-- Scenario - 2
DECLARE
CURSOR cust_cursor IS
SELECT CustomerID, Name, Balance
FROM Customers;

BEGIN
    FOR cust IN cust_cursor
    LOOP
        IF cust.Balance > 10000 THEN

            UPDATE Customers
            SET IsVIP = 'TRUE'
            WHERE CustomerID = cust.CustomerID;

            DBMS_OUTPUT.PUT_LINE(
                'VIP status granted to ' || cust.Name
            );

        END IF;
    END LOOP;

    COMMIT;
END;
/

-- Scenario - 3
ALTER TABLE Loans
ADD DueDate DATE;

UPDATE Loans
SET DueDate = TO_DATE('10-07-2026','DD-MM-YYYY')
WHERE LoanID = 101;

UPDATE Loans
SET DueDate = SYSDATE+13
WHERE LoanID = 102;

UPDATE Loans
SET DueDate = TO_DATE('07-07-2026','DD-MM-YYYY')
WHERE LoanID = 103;

COMMIT;

DECLARE
    CURSOR loan_cursor IS
        SELECT CustomerID, LoanID, DueDate
        FROM Loans
        WHERE DueDate BETWEEN SYSDATE AND SYSDATE + 30;

BEGIN
    FOR loan IN loan_cursor
    LOOP
        DBMS_OUTPUT.PUT_LINE('Reminder: Loan ID: ' ||loan.LoanID ||' is due on ' ||loan.DueDate);
    END LOOP;
END;
/



-- EXERCISE - 3:

-- Scenario - 1
CREATE TABLE Accounts (
    AccountID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    AccountType VARCHAR2(20),
    Balance NUMBER(10,2)
);

INSERT INTO Accounts VALUES (1,1,'Savings',10000);
INSERT INTO Accounts VALUES (2,2,'Current',5000);
INSERT INTO Accounts VALUES (3,3,'Savings',20000);

COMMIT;

CREATE OR REPLACE PROCEDURE ProcessMonthlyInterest
IS
BEGIN

    UPDATE Accounts
    SET Balance = Balance + (Balance * 0.01)
    WHERE AccountType = 'Savings';

    COMMIT;

END;
/

EXEC ProcessMonthlyInterest;

SELECT * FROM Accounts;

-- Scenario - 2
CREATE TABLE Employees (
    EmployeeID NUMBER PRIMARY KEY,
    Name VARCHAR2(20),
    Department VARCHAR2(20),
    Salary NUMBER(10,2)
);

INSERT INTO Employees VALUES (1,'John','IT',50000);
INSERT INTO Employees VALUES (2,'Mike','HR',40000);
INSERT INTO Employees VALUES (3,'David','IT',60000);

COMMIT;

CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus(
    dept_name IN VARCHAR2,
    bonus_percent IN NUMBER
)
IS
BEGIN

    UPDATE Employees
    SET Salary = Salary + (Salary * bonus_percent / 100)
    WHERE Department = dept_name;

    COMMIT;

END;
/

EXEC UpdateEmployeeBonus('IT',10);

SELECT * FROM Employees;


-- Scenario - 3
CREATE TABLE Accounts3 (
    AccountID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    AccountType VARCHAR2(20),
    Balance NUMBER(10,2)
);

INSERT INTO Accounts3 VALUES (1,1,'Savings',10000);
INSERT INTO Accounts3 VALUES (2,2,'Current',5000);
INSERT INTO Accounts3 VALUES (3,3,'Savings',20000);

COMMIT;

CREATE OR REPLACE PROCEDURE TransferFunds(
    source_account IN NUMBER, 
    destination_account IN NUMBER,
    amount IN NUMBER
)
IS
source_balance NUMBER;
BEGIN
    SELECT Balance
    INTO source_balance
    FROM Accounts3
    WHERE AccountID = source_account;

    IF source_balance >= amount THEN
    UPDATE Accounts3
    SET Balance = Balance - amount
    WHERE AccountID = source_account;

    UPDATE Accounts3
    SET Balance = Balance + amount
    WHERE AccountID = destination_account;

    DBMS_OUTPUT.PUT_LINE('Transfer Successful');

    COMMIT;

    ELSE 
    DBMS_OUTPUT.PUT_LINE('Insufficient Balance');

    END IF;
END;
/

EXEC TransferFunds(1,2,2000);
Select * FROM Accounts3;
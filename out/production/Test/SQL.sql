-- To calculate the cumulative/running sum (check sub-query) -- sub-query always is executed first
SELECT T1.YEAR AS YEAR, SUM(T1.INCHES) AS YEAR_TOTAL_INCHES,
(SELECT SUM(T2.INCHES) FROM RAIN_TABLE T2 WHERE
T2.YEAR <= T1.YEAR) AS CUMULATIVE_TOTAL_INCHES
FROM RAIN_TABLE T1
GROUP BY YEAR
ORDER BY YEAR

-- Difference of count of a column with it's distinct count.
SELECT COUNT(COLUMN_NAME) - COUNT(DISTINCT(COLUMN_NAME )) FROM TABLE_NAME;

-- Nth highest salary -- https://www.programmerinterview.com/database-sql/find-nth-highest-salary-sql/
SELECT E1.EMPLOYEE_NAME, E1.SALARY FROM
EMPLOYEE E1 WHERE
N-1 = (SELECT COUNT(DISTINCT(E2.EMPLOYEE_NAME)) FROM EMPLOYEE E2
WHERE E2.SALARY > E1.SALARY);

-- 2nd Highest Salary
SELECT EMPLOYEE_NAME, SALARY FROM EMPLOYEE WHERE SALARY IN
(SELECT MAX(SALARY) FROM
EMPLOYEE WHERE SALARY NOT IN
(SELECT MAX(SALARY) FROM EMPLOYEE));

-- USING Group By
SELECT MAX(SALARY), DEPT_ID FROM EMPLOYEE
GROUP BY DEPT_ID

-- Greater than average marks
SELECT S.STUDENTS FROM STUDENTS S, MARKS M
WHERE S.STUDENT_ID = M.STUDENT_ID
AND M.MARKS > Select AVG(Marks) from table;
-- (OR)
SELECT student, marks FROM table WHERE marks > SELECT AVG(marks) from table;

-- FINDING duplicates
SELECT NAME, COUNT(NAME) AS TIMES FROM CONTACTS
GROUP BY NAME, PHONE
HAVING TIMES > 1

-- Deleting duplicates -- Deleting max ID in the duplicate rows
DELETE FROM Employees
    WHERE ID NOT IN
    (
        SELECT MAX(ID) AS MaxRecordID
        FROM Employees
        GROUP BY [FirstName],
                 [LastName],
                 [Country]
    );

-- When list must contains something at last while ordering
SELECT * FROM nobel_win WHERE year=1970 ORDER BY
CASE
  WHEN subject IN ('Economics','Chemistry') THEN 1
  ELSE 0
END ASC,
subject, winner;

-- Formatting output
SELECT ' For ',ord_date,',there are',
COUNT (DISTINCT ord_no),'orders.'
FROM orders
GROUP BY ord_date;

-- The older order date will come first and the highest purchase amount of same day will come first.
-- Meaning if there are any duplicates in the first sorted column, it will be sorted based on the
-- next available field. Here if ord_date is same for 2 rows, 1st row will be sorted with MAX purch_amt
SELECT * FROM orders
ORDER BY ord_date, purch_amt DESC

SELECT O.ord_no, C.cust_name, O.customer_id, O.salesman_id
FROM salesman S, customer C, orders O
WHERE O.salesman_id = S.salesman_id
AND C.customer_id = O.customer_id
AND (C.city <> S.city)

-- Make a join on the tables salesman, customer and orders in such a form that the same column of each table will appear once and only the relational rows will come.
SELECT *
FROM orders
NATURAL JOIN customer
NATURAL JOIN salesman;

-- TODO When the input asks to belongs to.. (Ex. belongs to a city) Use IS NOT NULL

-- TODO https://www.w3resource.com/sql-exercises/
-- TODO https://www.java67.com/2013/04/10-frequently-asked-sql-query-interview-questions-answers-database.html
-- TODO https://javarevisited.blogspot.com/2017/02/top-6-sql-query-interview-questions-and-answers.html#axzz6opJ2n9L7


-- TODO TRUNCATE TABLE	Deletes the data inside a table, but not the table itself
-- TODO DROP	Deletes a column, constraint, database, index, table, or view
-- UNION	Combines the result set of two or more SELECT statements (only distinct values)
-- UNION ALL	Combines the result set of two or more SELECT statements (allows duplicate values)

-- Stored Procedure Syntax
CREATE PROCEDURE procedure_name
AS
sql_statement
GO;
-- Execute a Stored Procedure
EXEC procedure_name;

-- A trigger is a stored procedure in database which automatically invokes whenever a special event in the database occurs.
-- For example, a trigger can be invoked when a row is inserted into a specified table or when certain table columns are being updated.
create trigger [trigger_name]
[before | after]
{insert | update | delete}
on [table_name]
[for each row]
[trigger_body]
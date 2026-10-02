# Write your MySQL query statement below
select 'Low Salary' as category , count(case when income < 20000 then 1 END) as accounts_count
from Accounts
union 
select 'Average Salary' as category , count( case when income between 20000 and 50000 then 1 End) as accounts_count 
from Accounts 
union
select 'High Salary' as category , count(case when 50000 < income then 1 End) as accounts_count 
from Accounts
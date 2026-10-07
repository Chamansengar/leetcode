# Write your MySQL query statement below
WITH R AS(
    Select requester_id id from RequestAccepted
    UNION ALL
    Select accepter_id id from RequestAccepted
)
Select id , COUNT(*) as num
From R
Group By id
Order By num Desc
LIMIT 1

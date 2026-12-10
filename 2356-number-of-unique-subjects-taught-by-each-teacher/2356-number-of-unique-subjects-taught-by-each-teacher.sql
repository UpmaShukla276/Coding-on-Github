# Write your MySQL query statement below
-- code
SELECT teacher_id,
    (
        COUNT(DISTINCT subject_id)
    )AS cnt
FROM Teacher 
GROUP BY teacher_id;
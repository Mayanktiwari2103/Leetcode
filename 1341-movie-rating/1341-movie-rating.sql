# Write your MySQL query statement below
(SELECT u.name as results  FROM Users u JOIN MovieRating m on u.user_id=m.user_id group by u.user_id, u.name ORDER BY COUNT(*) DESC , u.name ASC LIMIT 1)

UNION ALL

(SELECT m.title as results  FROM Movies m JOIN MovieRating mo on m.movie_id=mo.movie_id WHERE mo.created_at >= '2020-02-01'
AND mo.created_at < '2020-03-01' group by mo.movie_id , m.title ORDER BY AVG(mo.rating) DESC , m.title ASC LIMIT 1)

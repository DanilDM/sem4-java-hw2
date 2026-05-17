(SELECT name, birthday, 'YOUNGEST' AS type
FROM workers
ORDER BY birthday DESC
LIMIT 1)

UNION

(SELECT name, birthday, 'OLDEST' AS type
FROM workers
ORDER BY birthday ASC
LIMIT 1);
SELECT p.id, SUM(w.salary) AS price
FROM projects p
JOIN project_worker pw ON p.id = pw.project_id
JOIN workers w ON pw.worker_id = w.id
WHERE p.id = ?
GROUP BY p.id;
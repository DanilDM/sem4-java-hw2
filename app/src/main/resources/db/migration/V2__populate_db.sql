INSERT INTO clients(name) VALUES
('Google'),
('Amazon'),
('Microsoft'),
('Netflix'),
('Apple');

INSERT INTO workers(name, birthday, level, salary) VALUES
('John Doe', '1990-01-01', 'Junior', 800),
('Jane Smith', '1985-05-10', 'Middle', 2500),
('Bob Brown', '1992-07-20', 'Senior', 4000),
('Alice White', '1995-03-15', 'Junior', 900),
('Tom Black', '1988-11-30', 'Senior', 5000);

INSERT INTO projects(client_id, start_date, finish_date) VALUES
(1, '2023-01-01', '2023-06-01'),
(1, '2023-02-01', '2023-08-01'),
(2, '2023-03-01', '2023-09-01'),
(3, '2023-04-01', '2023-10-01'),
(4, '2023-05-01', '2023-11-01');

INSERT INTO project_worker VALUES
(1,1),(1,2),
(2,2),(2,3),
(3,3),(3,4),
(4,4),(4,5),
(5,1),(5,5);
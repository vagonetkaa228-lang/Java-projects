--1 Задание
SELECT ticket_id,
       status,
       final_price,
       ROW_NUMBER() OVER (ORDER BY final_price DESC) AS global_rn,
       ROW_NUMBER() OVER (PARTITION BY status ORDER BY final_price DESC) AS status_rn
FROM TICKET;


--2 Задание
SELECT ticket_id,
       final_price,
       ROW_NUMBER() OVER (ORDER BY final_price DESC) AS rn,
       RANK() OVER (ORDER BY final_price DESC) AS rnk,
       DENSE_RANK() OVER (ORDER BY final_price DESC) AS dense_rnk
FROM TICKET;

--3 Задание

SELECT session_id,
       start_time,
       LAG(start_time) OVER (ORDER BY start_time) AS prev_start,
       LEAD(start_time) OVER (ORDER BY start_time) AS next_start,
       CAST(julianday(start_time) - julianday(LAG(start_time) OVER (ORDER BY start_time)) AS INTEGER) AS days_gap
FROM SESSION;

--4 Задание

SELECT ticket_id,
       final_price,
       SUM(final_price) OVER (ORDER BY ticket_id) AS running_total,
       SUM(final_price) OVER (PARTITION BY status) AS status_sum,
       ROUND(100.0 * final_price / SUM(final_price) OVER (), 1) AS pct_of_total
FROM TICKET;


--5 Задание

WITH RankedTickets AS (
    SELECT session_id,
           ticket_id,
           final_price,
           ROW_NUMBER() OVER (PARTITION BY session_id ORDER BY final_price DESC) AS rn
    FROM TICKET
)
SELECT session_id,
       ticket_id,
       final_price,
       rn
FROM RankedTickets
WHERE rn <= 2
ORDER BY session_id, rn;

-- PostgreSQL: orders whose header total differs from sum of line items.
SELECT o.order_id, o.customer_id, o.total AS order_total,
       COALESCE(SUM(i.price * i.qty), 0) AS calculated_item_total
FROM orders o LEFT JOIN order_items i ON i.order_id=o.order_id
GROUP BY o.order_id,o.customer_id,o.total
HAVING o.total <> COALESCE(SUM(i.price * i.qty),0);

-- Same-customer orders placed within five minutes (PostgreSQL).
SELECT a.customer_id,a.order_id AS first_order_id,b.order_id AS second_order_id,
       a.created_at AS first_order_time,b.created_at AS second_order_time
FROM orders a JOIN orders b
 ON a.customer_id=b.customer_id
 AND a.order_id < b.order_id
 AND b.created_at > a.created_at
 AND b.created_at <= a.created_at + INTERVAL '5 minutes';

-- MySQL time predicate alternative:
-- AND b.created_at <= DATE_ADD(a.created_at, INTERVAL 5 MINUTE);
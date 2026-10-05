select product_name , sum(unit) as unit 
from Products p 
left join Orders o
On p.product_id = o.product_id 
where  order_date like '2020-02-%%'
group by product_name 
having unit >= 100

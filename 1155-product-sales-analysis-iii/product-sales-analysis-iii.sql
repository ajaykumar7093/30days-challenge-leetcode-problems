select product_id,year as first_year,quantity,price
from sales As a
where (product_id,year)in (select product_id,min(year)
from sales As s group by product_id);
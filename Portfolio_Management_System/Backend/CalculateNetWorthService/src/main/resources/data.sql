create table portfolio_stock_table(id int primary key,portfolio_id int,stock_id int,stock_count int,stock_name varchar(100));
create table portfolio_mutual_table(id int primary key,portfolio_id int ,mutual_id int,mutualFund_name varchar(100));


insert into portfolio_stock_table values(1,101,51,4,'Reliance');
insert into portfolio_stock_table values(2,101,52,10,'Adani Green Ene');
insert into portfolio_stock_table values(3,101,53,30,'HCL Tech');
insert into portfolio_stock_table values(4,101,54,7,'TCS');
insert into portfolio_stock_table values(5,101,70,10,'Axis Bank');
insert into portfolio_stock_table values(6,101,55,23,'IndusInd Bank');
insert into portfolio_stock_table values(7,101,68,50,'ITC');
insert into portfolio_stock_table values(8,101,65,10,'NMDC');


insert into portfolio_stock_table values(9,102,54,10,'TCS');
insert into portfolio_stock_table values(10,102,55,23,'IndusInd Bank');
insert into portfolio_stock_table values(11,102,56,45,'Infosys');
insert into portfolio_stock_table values(12,102,58,76,'Kotak Bank');
insert into portfolio_stock_table values(13,102,59,10,'JSW Steel');
insert into portfolio_stock_table values(14,102,61,25,'India Hotels Company');
insert into portfolio_stock_table values(15,102,62,50,'Lemon Tree Hotels');



insert into portfolio_stock_table values(16,103,61,15,'India Hotels Company');
insert into portfolio_stock_table values(17,103,62,20,'Lemon Tree Hotels');
insert into portfolio_stock_table values(18,103,54,5,'TCS');
insert into portfolio_stock_table values(19,103,70,10,'Axis Bank');
insert into portfolio_stock_table values(20,103,55,12,'IndusInd Bank');
insert into portfolio_stock_table values(21,103,69,10,'Wipro');
insert into portfolio_stock_table values(22,103,68,30,'ITC');
insert into portfolio_stock_table values(23,103,65,5,'NMDC');



insert into portfolio_stock_table values(24,104,68,12,'ITC');
insert into portfolio_stock_table values(25,104,65,5,'NMDC');
insert into portfolio_stock_table values(26,104,61,9,'India Hotels Company');
insert into portfolio_stock_table values(27,104,62,10,'Lemon Tree Hotels');
insert into portfolio_stock_table values(28,104,70,3,'Axis Bank');
insert into portfolio_stock_table values(29,104,55,12,'IndusInd Bank');




insert into portfolio_mutual_table values(1,101,11,'Bank of India Credit Risk Fund');
insert into portfolio_mutual_table values(2,101,12,'Aditya Birla Sun Life Medium Term Plan');



insert into portfolio_mutual_table values(3,102,16,'UTI Bond Fund');
insert into portfolio_mutual_table values(4,102,17,'Canara Robeco Small Cap Fund');
insert into portfolio_mutual_table values(5,102,18,'IDBI Credit Risk Fund');


insert into portfolio_mutual_table values(6,103,13,'Motilal Oswal Midcap 30 Fund');
insert into portfolio_mutual_table values(7,103,15,'Quant Infrastructure Fund');
insert into portfolio_mutual_table values(8,102,16,'UTI Bond Fund');


insert into portfolio_mutual_table values(9,104,19,'SBI Contra Fund');
insert into portfolio_mutual_table values(10,104,20,'Sundaram Select Micro Cap - Series XVI');








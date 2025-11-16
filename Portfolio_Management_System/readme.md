<h3>Authorization-Service </h3>

server.port= 8085

swagger-ui= http://localhost:8085/authorization

@FeignClient(url = "http://localhost:8085/authorization", name = "authorization-service")

------------------------------------------------------------------------------------------------------------------------------

<h3>DailySharePrice-Service</h3>

server.port=8086

swagger-ui= http://localhost:8086/dailyshareprice

@FeignClient(url = "http://localhost:8086/dailyshareprice", name = "dailyshareprice-service")

------------------------------------------------------------------------------------------------------------------------------

<h3>DailyMutualFund-Service</h3>

swagger-ui= http://localhost:8087/dailymutualfund

@FeignClient(url = "http://localhost:8087/dailymutualfund", name = "dailymutualfund-service")

------------------------------------------------------------------------------------------------------------------------------

<h3>CalculateNetWorth-Service</h3>

swagger-ui= http://localhost:8088/calculatenetworth

server.servlet.context-path=/calculatenetworth

server.port=8088

-----------------------------------------------------------------------------------------------------------------------------
<h3>Data Flow Diagram</h3>

<img height="800px" width="800px" src="Other Files/Portfolio Management System.jpeg">

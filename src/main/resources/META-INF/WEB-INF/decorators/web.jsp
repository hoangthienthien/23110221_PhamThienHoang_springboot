<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title><decorator:title/></title>
    <link rel="stylesheet" href="/css/web.css"/>
</head>
<body>
<jsp:include page="/META-INF/commons/web/navbar.jsp"/>
<decorator:body/>
<jsp:include page="/META-INF/commons/web/footer.jsp"/>
</body>
</html>

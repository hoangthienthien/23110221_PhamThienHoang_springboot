<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title><decorator:title/></title>
    <link rel="stylesheet" href="/css/admin.css"/>
</head>
<body>
<jsp:include page="/META-INF/commons/admin/header.jsp"/>
<jsp:include page="/META-INF/commons/admin/sidebar.jsp"/>
<div class="content">
    <decorator:body/>
</div>
<jsp:include page="/META-INF/commons/admin/footer.jsp"/>
</body>
</html>

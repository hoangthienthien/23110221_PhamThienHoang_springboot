<h2>Search Category</h2>
<form action="/admin/categories/search" method="get">
    Keyword: <input type="text" name="keyword"/>
    <button type="submit">Search</button>
</form>
<c:forEach var="cat" items="${categories}">
    <p>${cat.name} - ${cat.description}</p>
</c:forEach>

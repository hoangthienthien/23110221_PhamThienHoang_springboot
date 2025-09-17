<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<decorator:title>Category List</decorator:title>
<h2>Categories</h2>
<a href="/admin/categories/add">Add New</a>
<table>
    <tr><th>ID</th><th>Name</th><th>Description</th><th>Action</th></tr>
    <c:forEach var="cat" items="${categories}">
        <tr>
            <td>${cat.id}</td>
            <td>${cat.name}</td>
            <td>${cat.description}</td>
            <td>
                <a href="/admin/categories/edit/${cat.id}">Edit</a> |
                <a href="/admin/categories/delete/${cat.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

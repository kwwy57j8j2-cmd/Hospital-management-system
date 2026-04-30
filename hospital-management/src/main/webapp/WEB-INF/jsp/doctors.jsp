<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
<title>Doctors</title>
<link rel="stylesheet" href="/css/style.css">
</head>

<body>

<div class="container">

<h2>Doctor List</h2>

<a href="/doctor/add">Add Doctor</a>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Specialization</th>
<th>Email</th>
<th>Action</th>
</tr>

<c:forEach var="d" items="${doctors}">
<tr>
<td>${d.doctorId}</td>
<td>${d.name}</td>
<td>${d.specialization}</td>
<td>${d.email}</td>
<td>
<a href="/doctor/edit/${d.doctorId}">Edit</a>
<a href="/doctor/delete/${d.doctorId}"
onclick="return confirm('Delete this doctor?')">Delete</a>
</td>
</tr>
</c:forEach>

</table>

<br>
<a href="/">Back</a>

</div>

</body>
</html>
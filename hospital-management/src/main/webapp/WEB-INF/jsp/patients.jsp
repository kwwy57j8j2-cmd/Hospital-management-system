<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
<title>Patients</title>
<link rel="stylesheet" href="/css/style.css">
</head>

<body>

<div class="container">

<h2>Patient List</h2>

<a href="/patient/add">Add Patient</a>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Age</th>
<th>Disease</th>
<th>Doctor</th>
<th>Action</th>
</tr>

<c:forEach var="p" items="${patients}">
<tr>
<td>${p.patientId}</td>
<td>${p.name}</td>
<td>${p.age}</td>
<td>${p.disease}</td>
<td>${p.doctor.name}</td>
<td>
<a href="/patient/edit/${p.patientId}">Edit</a>
<a href="/patient/delete/${p.patientId}"
onclick="return confirm('Delete this patient?')">Delete</a>
</td>
</tr>
</c:forEach>

</table>

<br>
<a href="/">Back</a>

</div>

</body>
</html>
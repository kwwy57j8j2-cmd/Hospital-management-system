<html>
<head>
<title>Doctor Form</title>
<link rel="stylesheet" href="/css/style.css">
</head>

<body>

<div class="card">

<h2>Add / Update Doctor</h2>

<form action="/doctor/save" method="post">

<input type="hidden" name="doctorId" value="${doctor.doctorId}">

<input type="text" name="name" placeholder="Doctor Name" value="${doctor.name}" required><br><br>

<input type="text" name="specialization" placeholder="Specialization" value="${doctor.specialization}" required><br><br>

<input type="email" name="email" placeholder="Email" value="${doctor.email}" required><br><br>

<button type="submit">Save</button>

</form>

<br>
<a href="/doctors">Back</a>

</div>

</body>
</html>
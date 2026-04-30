<html>
<head>
<title>Patient Form</title>
<link rel="stylesheet" href="/css/style.css">
</head>

<body>

<div class="card">

<h2>Add / Update Patient</h2>

<form action="/patient/save" method="post">

<input type="hidden" name="patientId" value="${patient.patientId}">

<input type="text" name="name" placeholder="Patient Name" value="${patient.name}" required><br><br>

<input type="number" name="age" placeholder="Age" value="${patient.age}" required><br><br>

<input type="text" name="disease" placeholder="Disease" value="${patient.disease}" required><br><br>

<input type="number" name="doctor.doctorId" placeholder="Doctor ID" required><br><br>

<button type="submit">Save</button>

</form>

<br>
<a href="/patients">Back</a>

</div>

</body>
</html>
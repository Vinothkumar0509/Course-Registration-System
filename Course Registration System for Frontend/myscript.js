function showCourses() {
    fetch("http://localhost:8080/courses")
        .then(response => response.json())
        .then(courses => {
            const dataTable = document.getElementById("coursetable");
            dataTable.innerHTML = "";

            courses.forEach(course => {
                let row = `<tr>
                    <td>${course.courseId}</td>
                    <td>${course.courseName}</td>
                    <td>${course.trainer}</td>
                    <td>${course.durationInWeeks}</td>
                </tr>`;
                dataTable.innerHTML += row;
            });
        })
        .catch(error => console.error("Error fetching courses:", error));
}

function showEnrolledStudents()
{
  fetch("http://localhost:8080/courses/enrolled")
          .then(response => response.json())
          .then(students => {
              const dataTable = document.getElementById("enrolledTable");
              dataTable.innerHTML = "";

              students.forEach(student => {
                  let row = `<tr>
                      <td>${student.name}</td>
                      <td>${student.emailId}</td>
                      <td>${student.courseName}</td>

                  </tr>`;
                  dataTable.innerHTML += row;
              });
          })
          .catch(error => console.error("Error fetching courses:", error));
}
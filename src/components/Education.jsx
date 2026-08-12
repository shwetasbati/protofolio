import { useEffect, useState } from "react";
import "./Education.css";

function Education() {
  const [education, setEducation] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/education")
      .then((response) => response.json())
      .then((data) => {
        setEducation(data);
      })
      .catch((error) => {
        console.error("Error fetching education:", error);
      });
  }, []);

  return (
    <section id="education" className="education">

      <h2>Education</h2>

      <div className="education-container">

        {education.map((edu) => (
          <div className="education-card" key={edu.id}>

            <h3>{edu.degree}</h3>

            <h4>{edu.institution}</h4>

            <p>
              <strong>Field:</strong> {edu.field}
            </p>

            <p>
              <strong>Duration:</strong>{" "}
              {edu.startYear} - {edu.endYear}
            </p>

            <p>{edu.description}</p>

          </div>
        ))}

      </div>

    </section>
  );
}

export default Education;
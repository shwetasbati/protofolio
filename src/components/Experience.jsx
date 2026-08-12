import { useEffect, useState } from "react";
import "./Experience.css";

function Experience() {
  const [experiences, setExperiences] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/experience")
      .then((response) => response.json())
      .then((data) => {
        setExperiences(data);
      })
      .catch((error) => {
        console.error("Error fetching experience:", error);
      });
  }, []);

  return (
    <section id="experience" className="experience">

      <h2>Experience</h2>

      <div className="experience-container">

        {experiences.length === 0 ? (
          <div className="experience-card">
            <h3>Fresher</h3>

            <p>
              Currently seeking opportunities to begin my professional career.
            </p>
          </div>
        ) : (
          experiences.map((experience) => (
            <div className="experience-card" key={experience.id}>

              <h3>{experience.jobTitle}</h3>

              <h4>{experience.company}</h4>

              <p>
                <strong>Location:</strong> {experience.location}
              </p>

              <p>
                <strong>Duration:</strong>{" "}
                {experience.startDate} - {experience.endDate}
              </p>

              <p>{experience.description}</p>

            </div>
          ))
        )}

      </div>

    </section>
  );
}

export default Experience;
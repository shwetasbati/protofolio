import { useEffect, useState } from 'react'
import './Skills.css'

function Skills() {

  const [skills, setSkills] = useState([])

  useEffect(() => {

    fetch('http://localhost:8080/api/skills')
      .then(response => response.json())
      .then(data => {
        setSkills(data)
      })
      .catch(error => {
        console.error('Error fetching skills:', error)
      })

  }, [])

  return (
    <section id="skills" className="skills">

      <h2>Skills</h2>

      <div className="skills-container">

        {skills.map(skill => (
          <div className="skill-card" key={skill.id}>

            <h3>{skill.name}</h3>

            <p>
              <strong>Category:</strong> {skill.category}
            </p>

            <p>
              <strong>Level:</strong> {skill.level}
            </p>

          </div>
        ))}

      </div>

    </section>
  )
}

export default Skills
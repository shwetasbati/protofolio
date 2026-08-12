import { useEffect, useState } from 'react'
import './About.css'

function About() {

  const [about, setAbout] = useState(null)

  useEffect(() => {

    fetch('http://localhost:8080/api/about')
      .then(response => response.json())
      .then(data => {
        setAbout(data[0])
      })
      .catch(error => {
        console.error('Error fetching About Me:', error)
      })

  }, [])

  if (!about) {
    return <p>Loading...</p>
  }

  return (
    <section id="about" className="about">

      <div className="about-container">

        <h2>About Me</h2>

        <h3>{about.name}</h3>

        <h4>{about.title}</h4>

        <p className="about-description">
          {about.description}
        </p>

        <div className="about-details">
          <p>
            <strong>Email:</strong> {about.email}
          </p>

          <p>
            <strong>Location:</strong> {about.location}
          </p>
        </div>

      </div>

    </section>
  )
}

export default About
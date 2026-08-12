import "./Home.css";

function Home() {
  return (
    <section id="home" className="home">

      <div className="home-content">

        <p className="intro">Hello, I'm</p>

        <h1>Shweta</h1>

        <h2>Java Full Stack Developer</h2>

        <p className="description">
          I am a passionate developer interested in building web applications.
        </p>

        <a href="#projects" className="projects-button">
          View My Projects
        </a>

      </div>

    </section>
  );
}

export default Home;
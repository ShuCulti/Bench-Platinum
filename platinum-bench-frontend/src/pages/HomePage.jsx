import { useState, useEffect } from "react"
import { useNavigate } from "react-router"
import { Activity, BarChart3, Database, ArrowUpRight } from "lucide-react"
import { Navbar } from "../components/NavBar.jsx"
import { Footer } from "../components/Footer.jsx"
import "../components/Components.css"
import "./HomePage.css"
import api from "../services/api.js"

export default function HomePage(){
    return(
        <>
            <div className="page">
                <Navbar/>
                <HomeHero/>
                <HomeSteps/>
                <HomeLeaderboard/>
                <HomeModels/>
                <Footer/>
            </div>
        </>
    )
}

function HomeHero(){
    const navigate = useNavigate()

    return(
        <>
            <section className="HomePage-hero">
                <div className="HomePage-hero-copy">
                    <div className="HomePage-badge">
                        <Activity size={12}/>
                        Latest result: 2 min ago
                    </div>
                    <h1 className="HomePage-title">
                        Bench your<br/>
                        <span className="HomePage-title-gradient">metal</span>
                    </h1>
                    <p className="HomePage-intro">
                        The open-source leaderboard for local LLM inference. Compare tokens per second and tokens
                        per watt across GPUs, CPUs and quants, measured with llama.cpp on real contributor hardware.
                    </p>
                    <div className="HomePage-hero-buttons">
                        <button className="btn-primary" onClick={() => navigate("/download")}>Download CLI</button>
                        <button className="btn-secondary" onClick={() => navigate("/leaderboard")}>View rankings →</button>
                    </div>
                </div>
                <HomeTerminal/>
            </section>
        </>
    )
}

function HomeTerminal(){
    return(
        <>
            <div className="HomePage-terminal">
                <div className="HomePage-terminal-bar"></div>
                <div className="HomePage-terminal-header">
                    <div className="HomePage-terminal-dots">
                        <span></span><span></span><span></span>
                    </div>
                    <span>platinum-bench run --config default</span>
                </div>

                <div className="HomePage-terminal-output">
                    <p className="HomePage-terminal-line">
                        <span className="HomePage-terminal-prompt">❯ </span>
                        <span className="HomePage-terminal-label">Engine: </span>
                        <span>llama.cpp [BUILD] (Vulkan)</span>
                    </p>
                    <p className="HomePage-terminal-line">
                        <span className="HomePage-terminal-prompt">❯ </span>
                        <span className="HomePage-terminal-label">Model file: </span>
                        <span>Qwen2.5-7B-Instruct-Q4_K_M.gguf</span>
                    </p>
                    <p className="HomePage-terminal-line">
                        <span className="HomePage-terminal-prompt">❯ </span>
                        <span className="HomePage-terminal-label">Hardware: </span>
                        <span className="HomePage-terminal-accent">NVIDIA RTX 5070 (12 GB)</span>
                    </p>
                    <p className="HomePage-terminal-line HomePage-terminal-done">Repetition 3 of 3 done. Uploading job…</p>
                </div>

                <div className="HomePage-terminal-results">
                    <div>
                        <p className="HomePage-terminal-result-label">Generation (median)</p>
                        <p className="HomePage-terminal-result-big">98.4 <span>t/s</span></p>
                    </div>
                    <div>
                        <p className="HomePage-terminal-result-label">Efficiency</p>
                        <p className="HomePage-terminal-result">0.54 <span>t/W</span></p>
                    </div>
                    <div>
                        <p className="HomePage-terminal-result-label">Avg power</p>
                        <p className="HomePage-terminal-result">182 <span>W</span></p>
                    </div>
                </div>
            </div>
        </>
    )
}

function HomeSteps(){
    return(
        <>
            <section className="HomePage-section">
                <h2 className="HomePage-section-title">How it works</h2>
                <div className="HomePage-steps">
                    <div className="card HomePage-step">
                        <span className="HomePage-step-number">01</span>
                        <h3 className="HomePage-step-title">Install the CLI</h3>
                        <p className="HomePage-step-text">One download for Linux, macOS or Windows. It finds your llama.cpp build and detects your CPU and GPUs.</p>
                    </div>
                    <div className="card HomePage-step">
                        <span className="HomePage-step-number">02</span>
                        <h3 className="HomePage-step-title">Run a config</h3>
                        <p className="HomePage-step-text">Pick a model file and a config. The CLI runs every repetition, samples power and VRAM, and keeps each sample.</p>
                    </div>
                    <div className="card HomePage-step">
                        <span className="HomePage-step-number">03</span>
                        <h3 className="HomePage-step-title">Upload the job</h3>
                        <p className="HomePage-step-text">Results go up as one batch with your token. You see exactly what gets sent before anything leaves your machine.</p>
                    </div>
                </div>
            </section>
        </>
    )
}

function HomeLeaderboard(){
    const navigate = useNavigate()

    return(
        <>
            <section className="HomePage-section HomePage-leaderboard">
                <div>
                    <h2 className="HomePage-section-title HomePage-section-title-icon">
                        <BarChart3 size={32} color="#00ff9d"/>
                        Global leaderboard
                    </h2>
                    <p className="page-subtitle">Community results, median of every repetition.</p>
                </div>

                <div className="table-wrapper">
                    <table className="table">
                        <thead>
                            <tr>
                                <th>Rank</th>
                                <th>Hardware</th>
                                <th>Model file</th>
                                <th className="table-right">Gen t/s</th>
                                <th className="table-right">Tokens/W</th>
                                <th className="table-right">Avg power</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td className="HomePage-empty" colSpan={6}>No runs yet.</td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <span className="HomePage-more-link" onClick={() => navigate("/leaderboard")}>
                    Full leaderboard <ArrowUpRight size={16}/>
                </span>
            </section>
        </>
    )
}

function HomeModels(){
    const navigate = useNavigate()
    const [models, setModels] = useState([])

    useEffect(()=> {
        api.get("/models")
        .then(res => setModels(res.data))
        .catch(err => console.error("Failed to fetch models", err))
    }, [])

    return(
        <>
            <section className="HomePage-section">
                <div className="HomePage-section-header">
                    <h2 className="HomePage-section-title HomePage-section-title-icon">
                        <Database size={28} color="#a78bfa"/>
                        Benchmarked models
                    </h2>
                    <span className="HomePage-more-link" onClick={() => navigate("/models")}>
                        View all models <ArrowUpRight size={16}/>
                    </span>
                </div>

                <div className="HomePage-models">
                    {models.slice(0, 3).map((model) => {
                        return (
                            <div key={model.id} className="card HomePage-model-card">
                                <div className="HomePage-model-top">
                                    <div>
                                        <h3 className="HomePage-model-name">{model.name}</h3>
                                        <p className="HomePage-model-family">{model.family}</p>
                                    </div>
                                    <span className="HomePage-model-params">{model.parameterB}B</span>
                                </div>
                            </div>
                        )
                    })}
                </div>
            </section>
        </>
    )
}

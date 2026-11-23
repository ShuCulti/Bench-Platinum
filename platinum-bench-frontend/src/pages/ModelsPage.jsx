import { useState, useEffect } from "react"
import { useNavigate } from "react-router"
import { Navbar } from "../components/NavBar.jsx"
import { Footer } from "../components/Footer.jsx"
import "../components/Components.css"
import "./ModelsPage.css"
import api from "../services/api.js"

export default function ModelsPage(){
    const navigate = useNavigate()
    const [models, setModels] = useState([])

    useEffect(()=> {
        api.get("/models")
        .then(res => setModels(res.data))
        .catch(err => console.error("Failed to fetch models", err))
    }, [])

    return(
        <>
            <div className="page">
                <Navbar/>
                <main className="page-main">
                    <div>
                        <h1 className="page-title">Models</h1>
                        <p className="page-subtitle">
                            Every model with at least one benchmarked file. A model can have several files (quants),
                            and each file is recognised by its SHA-256 hash, so the same bytes always count as the same file.
                        </p>
                    </div>

                    <div className="table-wrapper">
                        <table className="table">
                            <thead>
                                <tr>
                                    <th>Model</th>
                                    <th>Family</th>
                                    <th className="table-right">Parameters</th>
                                </tr>
                            </thead>
                            <tbody>
                                {models.map((model) => {
                                    return (
                                        <tr key={model.id}>
                                            <td className="Models-name">{model.name}</td>
                                            <td className="Models-muted">{model.family}</td>
                                            <td className="table-right">{model.parameterB}B</td>
                                        </tr>
                                    )
                                })}
                            </tbody>
                        </table>
                    </div>

                    <div className="Models-note">
                        <p className="Models-note-text">
                            Missing a model? You don't add it here. When the CLI uploads a run with a file the database
                            doesn't know yet, the model and file are created from its metadata and hash.
                        </p>
                        <span className="Models-note-link" onClick={() => navigate("/methodology")}>How files are recognised →</span>
                    </div>
                </main>
                <Footer/>
            </div>
        </>
    )
}

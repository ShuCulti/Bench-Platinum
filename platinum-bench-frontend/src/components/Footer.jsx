import "./Footer.css"
import { useNavigate } from "react-router"
import { Zap } from "lucide-react"

export function Footer(){
    const navigate = useNavigate()

    return(
        <>
            <footer className="footer">
                <div className="footer-brand">
                    <div className="footer-logo">
                        <Zap size={18} color="#00ff9d"/>
                        <span>PLATINUM//BENCH</span>
                    </div>
                    <p className="footer-tagline">Open-source benchmarks for local LLM inference.</p>
                </div>
                <div className="footer-links">
                    <a className="footer-link" href="https://github.com/ShuCulti/Bench-Platinum" target="_blank">GitHub</a>
                    <span className="footer-link" onClick={() => navigate("/methodology")}>Methodology</span>
                    <span className="footer-link" onClick={() => navigate("/download")}>Download CLI</span>
                    <span className="footer-link" onClick={() => navigate("/methodology")}>Data & privacy</span>
                </div>
            </footer>
        </>
    )
}

import "./NavBar.css"
import { NavLink, useNavigate } from "react-router"
import { Zap } from "lucide-react"

export function Navbar(){
    const navigate = useNavigate()

    return(
        <>
            <nav className="navbar">
                <div className="navbar-logo" onClick={() => navigate("/")}>
                    <Zap size={20} color="#00ff9d"/>
                    <span>PLATINUM</span>
                    <span className="navbar-logo-slash">//</span>
                    <span>BENCH</span>
                </div>

                <div className="navbar-links">
                    <NavLink className="navbar-btn" to="/leaderboard">Leaderboard</NavLink>
                    <NavLink className="navbar-btn" to="/models">Models</NavLink>
                    <NavLink className="navbar-btn" to="/hardware">Hardware</NavLink>
                    <NavLink className="navbar-btn" to="/methodology">Methodology</NavLink>
                </div>

                <div className="navbar-right">
                    <button className="navbar-myruns" onClick={() => navigate("/my-runs")}>My runs</button>
                    <button className="btn-primary" onClick={() => navigate("/download")}>Submit data</button>
                </div>
            </nav>
        </>
    )
}

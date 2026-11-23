import { Navbar } from "../components/NavBar.jsx"
import { Footer } from "../components/Footer.jsx"
import "../components/Components.css"
import "./LeaderboardPage.css"

export default function LeaderboardPage(){
    return(
        <>
            <div className="page">
                <Navbar/>
                <main className="page-main">
                    <div>
                        <h1 className="page-title">Leaderboard</h1>
                        <p className="page-subtitle">
                            Every finished, complete run. Speeds are the median of all repetitions, with the spread next to it.
                        </p>
                    </div>

                    <div className="table-wrapper">
                        <table className="table">
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Hardware</th>
                                    <th>Model file</th>
                                    <th className="table-right">Gen t/s</th>
                                    <th className="table-right">Prompt t/s</th>
                                    <th className="table-right">Tokens/W</th>
                                    <th>Engine</th>
                                    <th>By</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td className="Leaderboard-empty" colSpan={8}>No runs yet.</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </main>
                <Footer/>
            </div>
        </>
    )
}

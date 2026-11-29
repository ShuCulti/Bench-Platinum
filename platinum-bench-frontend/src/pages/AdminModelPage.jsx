import { Footer } from "../components/Footer";
import { Navbar } from "../components/NavBar";
import { useEffect } from "react";
import { useState } from "react";
import api from "../services/api";
import { ModelForm } from "../components/ModelForm";

import "../components/Components.css"
import "./AdminModelPage.css"

export default function AdminModelPage(){

    const [models, setModels] = useState([]);

    const [editingModel, setEditingModel] = useState(null);

    const [isAdding, setIsAdding] = useState(false);

    useEffect(() => {
        api.get("/models")
            .then((res) => {setModels(res.data),
                console.log(res)})
            .catch((err) => console.error("failed to fetch models", err));

    },[]) 

    function handleDelete(id){
            console.log("1: handleDelete starts")
            api.delete(`/models/${id}`)
            .then(() => {
                console.log("3: response arrived, now the GET"),
                api.get("/models")
                    .then((res) => setModels(res.data))
                    .catch((err) => console.error("failed to fetch models", err))
    })
            .catch((err) => console.error("Failed to delete model", err));
            console.log("2: handleDelete is finished")
    }

    function handleSave(id, form){
        api.put(`/models/${id}`, form)
        .then(() => {
            api.get("/models")
            .then((res) => setModels(res.data))
            .catch((err) => console.error("failed to fetch models", err))
            setEditingModel(null)
        })
        .catch((err) => console.error("failed to update model", err))
    }

    function handleCreate(form){
        api.post("/models", form)
        .then(() => {
            api.get("/models")
            .then((res) => setModels(res.data))
            .catch((err) => console.error("failed to fetch models", err))
            setIsAdding(false)
        })
        .catch((err) => console.error("failed to post model", err))
    }

    return (
        <>
            <div className = "page">
                <Navbar/>
                    <main className="page-main">
                        <h1 className= "page-title">Admin: Models</h1>
                            <button className="btn-primary" onClick={()=> setIsAdding(true)}>Add</button>
                            {editingModel !== null && (
                                <ModelForm
                                    key={editingModel.id}
                                    initialValues={editingModel}
                                    onSubmit={(form) => handleSave(editingModel.id, form)}
                                    onCancel={() => setEditingModel(null)}
                                />
                            )}
                            {isAdding !== false && (
                                <ModelForm
                                    initialValues={{name: "", family: "", parameterB: ""}}
                                    onSubmit={((form) => handleCreate(form))}
                                    onCancel={() => setIsAdding(false)}
                                />
                            ) }
                        <div className="table-wrapper">
                            <table className="table">
                                <thead>
                                    <tr>
                                        <th>Model</th>
                                        <th>Family</th>
                                        <th className="table-right">Parameters</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    {models.map((model) => {
                                        return(
                                        <tr key={model.id}>
                                            <td>{model.name}</td>
                                            <td>{model.family}</td>
                                            <td className="table-right">{model.parameterB}B</td>
                                            <td><button className="btn-secondary" onClick={() => setEditingModel(model)}>Edit</button><button className="btn-secondary" onClick={() => handleDelete(model.id)}>Delete</button></td>
                                        </tr>
                                        )
                                    })}
                            
                                </tbody>
                            </table>
                        </div>
                    </main>
                
                <Footer/>
            </div>
        </>
    )
}
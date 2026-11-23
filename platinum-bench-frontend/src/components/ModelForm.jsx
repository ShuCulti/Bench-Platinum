import { useState } from "react"

export function ModelForm({initialValues, onSubmit, onCancel}){

    const [form, setForm] = useState(initialValues)

    function handleSubmit(event){
        event.preventDefault()
        onSubmit(form)
    }

    return(
        <>
            <form action="" onSubmit={handleSubmit}>
                <label className="select-label" > NAME
                    <input className="select" type="text" required value={form.name} onChange={(e) => setForm({...form, name: e.target.value})}/>
                </label>
                <label className="select-label" > FAMILY
                    <input className="select"  type="text" required value={form.family} onChange={(e) => setForm({...form, family: e.target.value})}/>
                </label>
                <label className="select-label" > PARAMETERS IN BILLIONS
                    <input className="select" type="number" required value={form.parameterB} step="0.01" onChange={(e) => setForm({...form, parameterB: e.target.value})}/>
                </label>
                
                <button className="btn-primary" type="submit">Save</button>
                <button className="btn-secondary" type="button" onClick={onCancel}>Cancel</button>
            </form>
        </>
    )
}
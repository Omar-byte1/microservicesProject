import { useState, useEffect } from 'react'
import './App.css'

function App() {
    const [configValue, setConfigValue] = useState(null)
    const [businessBHello, setBusinessBHello] = useState(null)

    useEffect(() => {
        // Fetch from MS-A via Gateway
        fetch('/api/business-a/config')
            .then(res => res.json())
            .then(data => setConfigValue(data))
            .catch(err => console.error("Failed to fetch config", err));

        // Fetch from MS-B via Gateway
        fetch('/api/business-b/hello-from-a')
            .then(res => res.text())
            .then(data => setBusinessBHello(data))
            .catch(err => console.error("Failed to fetch business b", err));
    }, [])

    return (
        <div className="container">
            <h1>Microservices Dashboard</h1>
            <div className="card">
                <h2>Configuration (MS-A)</h2>
                <p>Commandes Last: {configValue !== null ? configValue : 'Loading...'}</p>
            </div>
            <div className="card">
                <h2>Inter-Service Communication (MS-B &rarr; MS-A)</h2>
                <p>{businessBHello ? businessBHello : 'Loading...'}</p>
            </div>
        </div>
    )
}

export default App

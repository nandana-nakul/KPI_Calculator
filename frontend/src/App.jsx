
import './App.css'
import { useState, useEffect } from "react"
import { getEmployees } from './api';

function App() {

  const [employees, setEmployees] = useState([]);



  useEffect(() => {
    getEmployees().then((data) => {
      console.log("data fetched", data);
      setEmployees(data);
    }).catch((err) => console.error(err));
  }, []);

  return (
    <div>
      <pre>{JSON.stringify(employees, null, 2)}</pre>
    </div>
  );
}

export default App

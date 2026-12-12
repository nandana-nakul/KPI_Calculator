
import './App.css'
import { useState, useEffect } from "react"
import { getEmployees } from './api';
import EmployeeTable from './components/EmployeeTable';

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
      <EmployeeTable employees={employees} />
    </div>
  );
}

export default App

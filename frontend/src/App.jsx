
import './App.css'
import { useState, useEffect } from "react"
import { getEmployees } from './api';
import EmployeeTable from './components/EmployeeTable';
import Box from '@mui/material/Box';


function App() {

  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");



  useEffect(() => {
    console.log("SETTING LOADING TO TRUE");
    setLoading(true);
    getEmployees().then((data) => {
      setEmployees(data);
      setLoading(false);
      setError("");
    }).catch((error) => {
      console.log("GOT ERROR", error.message)
      setLoading(false);
      setError(error.message);
    });
    console.log("SETTING LOADING TO FALSE");
  }, []);

  return (
    <Box sx={{ padding: 4 }}>
      <EmployeeTable employees={employees} loading={loading} error={error} />
    </Box>
  );
}



export default App

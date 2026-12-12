import Paper from '@mui/material/Paper';
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell from '@mui/material/TableCell';
import TableContainer from '@mui/material/TableContainer';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import BasicChip from './Chip';

function EmployeeTable({ employees = [] }) {
    return (
        <TableContainer component={Paper}>
            <Table sx={{ minWidth: 650 }} aria-label="simple table">
                <TableHead>
                    <TableRow>
                        <TableCell>Name</TableCell>
                        <TableCell align="right">email</TableCell>
                        <TableCell align="right">team</TableCell>
                        <TableCell align="right">role</TableCell>
                        <TableCell align="right">latestMonth</TableCell>
                        <TableCell align="right">latestOverallScore</TableCell>
                    </TableRow>
                </TableHead>
                <TableBody>
                    {employees.map((employee) => (
                        <TableRow
                            key={employee.id}
                            sx={{ '&:last-child td, &:last-child th': { border: 0 } }}
                        >
                            <TableCell >{employee.name}</TableCell>
                            <TableCell align="right">{employee.email}</TableCell>
                            <TableCell align="right">{employee.team}</TableCell>
                            <TableCell align="right">{employee.role}</TableCell>
                            <TableCell align="right">{employee.latestMonth}</TableCell>
                            <TableCell align="right">
                                <BasicChip employeeScore={employee.latestOverallScore} />
                            </TableCell>

                        </TableRow>
                    ))}
                </TableBody>
            </Table>
        </TableContainer>
    );
}

export default EmployeeTable;



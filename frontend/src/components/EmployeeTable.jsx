import Paper from '@mui/material/Paper';
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell from '@mui/material/TableCell';
import TableContainer from '@mui/material/TableContainer';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import BasicChip from './Chip';
import Chip from '@mui/material/Chip';
import CircularProgress from '@mui/material/CircularProgress';
import Typography from '@mui/material/Typography';

function EmployeeTable({ employees = [], loading, error }) {
    return (
        (loading || error) ?
            <>
                {loading && <CircularProgress />}
                {error && <Typography>{error}</Typography>}
            </>
            :
            <TableContainer component={Paper}>
                <Table sx={{ width: "100%" }} aria-label="simple table">
                    <TableHead>
                        <TableRow>
                            <TableCell>Name</TableCell>
                            <TableCell >email</TableCell>
                            <TableCell >team</TableCell>
                            <TableCell >role</TableCell>
                            <TableCell >latestMonth</TableCell>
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
                                <TableCell >{employee.email}</TableCell>
                                <TableCell >{employee.team}</TableCell>
                                <TableCell >{employee.role}</TableCell>
                                <TableCell >{employee.latestMonth}</TableCell>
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



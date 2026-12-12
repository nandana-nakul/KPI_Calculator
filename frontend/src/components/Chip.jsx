import Chip from '@mui/material/Chip';
function BasicChip({ employeeScore }) {
    if (employeeScore == null) {
        return "no score";
    }


    return (
        <Chip label={employeeScore} color="primary" />
    );
}

export default BasicChip;
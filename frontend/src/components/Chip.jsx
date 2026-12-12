import Chip from '@mui/material/Chip';
function BasicChip({ employeeScore }) {
    if (employeeScore == null) {
        return <Chip label="no score" color="secondary" />
    }

    if (employeeScore >= 80) {
        return <Chip label={employeeScore} color="primary" />
    }

    else {
        return <Chip label={employeeScore} color="error" />
    }

}

export default BasicChip;
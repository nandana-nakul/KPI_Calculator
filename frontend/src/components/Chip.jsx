import Chip from '@mui/material/Chip';
function BasicChip({ employeeScore }) {
    if (employeeScore == null) {
        return <Chip variant='outlined' label="no score" color="grey" size="small" />
    }

    if (employeeScore >= 80) {
        return <Chip label={employeeScore} color="success" size="small" />
    }

    else {
        return <Chip label={employeeScore} color="error" size="small" />
    }

}

export default BasicChip;
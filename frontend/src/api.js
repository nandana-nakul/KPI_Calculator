export async function getEmployees() {
    const response = await fetch("/api/employees");
    if (!response.ok) {
        throw new Error("could not find");
    }
    return await response.json();

}

export async function getDashboard(employeeId,months,endMonth)
{
const response = await fetch("/api/employees/" + employeeId + "dashboard");
if(!response.ok)
{
    throw new Error("could not find");
}
return await response.json();
}
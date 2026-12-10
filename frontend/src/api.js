export async function getEmployees() {
    const response = await fetch("/api/employees");
    if (!response.ok) {
        throw new Error("could not find");
    }
    return await response.json();

}
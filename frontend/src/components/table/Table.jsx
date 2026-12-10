import "./Table.css";

function Table({ columns, data }) {
    return (
        <table>
            <thead>
                <tr>
                    {columns.map((currentCol) => (
                        <th key={currentCol}>{currentCol}</th>
                    ))}
                </tr>
            </thead>

            {/* 
            1. loop through the data array vertically (per row/record)
            2. for every row, loop through the columns
            3. what is shown in <td> is the value in the current row's current column-eth field
            */}
            <tbody>
                {data.map((currentRow) => (
                    <tr key={currentRow.id}>
                        {columns.map((currentCol) => (
                            <td key={currentCol}>
                                {currentRow[currentCol.toLowerCase()]}
                            </td>
                        ))}
                    </tr>
                ))}
            </tbody>
        </table>
    );
}

export default Table;
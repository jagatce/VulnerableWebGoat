var dataFetched = false;

function selectUser() {

    var newEmployeeID = $("#UserSelect").val();
    var allowedIDs = [/* whitelist safe element IDs */];
    if (allowedIDs.includes(newEmployeeID)) {
        document.getElementById("employeeRecord").innerHTML = document.getElementById(newEmployeeID).innerHTML;
    }
}

function fetchUserData() {
    if (!dataFetched) {
        dataFetched = true;
        ajaxFunction(document.getElementById("userID").value);
    }
}

function ajaxFunction(userId) {
    $.get("clientSideFiltering/salaries?userId=" + userId, function (result, status) {
        var html = "<table border = '1' width = '90%' align = 'center'";
        html = html + '<tr>';
        html = html + '<td>UserID</td>';
        html = html + '<td>First Name</td>';
        html = html + '<td>Last Name</td>';
        html = html + '<td>SSN</td>';
        html = html + '<td>Salary</td>';

        function escapeHtml(str) {
            if (typeof str !== 'string') return str;
            return str
                .replace(/&/g, "&amp;")
                .replace(/</g, "&lt;")
                .replace(/>/g, "&gt;")
                .replace(/"/g, "&quot;")
                .replace(/'/g, "&#39;");
        }

        for (var i = 0; i < result.length; i++) {
            html = html + '<tr id = "' + escapeHtml(result[i].UserID) + '"</tr>';
            html = html + '<td>' + escapeHtml(result[i].UserID) + '</td>';
            html = html + '<td>' + escapeHtml(result[i].FirstName) + '</td>';
            html = html + '<td>' + escapeHtml(result[i].LastName) + '</td>';
            html = html + '<td>' + escapeHtml(result[i].SSN) + '</td>';
            html = html + '<td>' + escapeHtml(result[i].Salary) + '</td>';
            html = html + '</tr>';
        }
        html = html + '</tr></table>';

        var newdiv = document.createElement("div");
        // Sanitize all `result[i]` fields before updating html string
        newdiv.innerHTML = html; // (Assumes now sanitized)
        var container = document.getElementById("hiddenEmployeeRecords");
        container.appendChild(newdiv);
    });
}
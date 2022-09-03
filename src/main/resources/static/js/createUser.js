$(document).ready(function() {
	userTable();
});

var table;
function save() {

	var name = $('#name').val();
	var username = $('#username').val();
	var password = $('#password').val();
	var user = {
		name: name,
		username: username,
		password: password
	}
	var settings = {
		"url": "http://localhost:8052/admin/saveUser",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(user)
	};

	$.ajax(settings).done(function(response) {
		userTable();
	});

}

function userTable() {
	var MyList = [];
	var settings = {
		"url": "http://localhost:8052/admin/getAllUsers",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		response.forEach((data) => {
			MyList.push([data.name, data.username, data.password]);
		})

		if (table) {
			table.destroy();
		}
		table = $('#requestList').DataTable({
			data: MyList,
			columns: [
				{ title: 'Name' },
				{ title: 'UserName' },
				{ title: 'Password' },
			],
		});


	});


}
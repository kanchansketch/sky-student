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
		"url": "/admin/saveUser",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(user)
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
		if (response.status == 'failure') {
			alert(response.message);
		} else {
			userTable();
		}

	})
		.fail(function(jqXHR, textStatus) {
			alert("Request failed: " + textStatus + "--" + jqXHR);
		});

}

function userTable() {
	var MyList = [];
	var settings = {
		"url": "/admin/getAllUsers",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		response.forEach((data) => {
			MyList.push([data.name, data.username, data.password, `<a style="color:red;cursor:pointer;" onclick="deleteUser(${data.id})">delete</a>`]);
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
				{ title: 'Operation' },
			],
		});


	})
		.fail(function(jqXHR, textStatus) {
			alert("Request failed: " + textStatus + "--" + jqXHR);
		});


}
function deleteUser(id) {
	if (confirm("Do you want to delete?")) {
		var settings = {
			"url": "/admin/desableUser/" + id,
			"method": "POST",
			"timeout": 0,
		};

		$.ajax(settings).done(function(response) {
			console.log(response);
			if (response.status == 'success') {
				userTable();
			} else {
				alert(response.message);
			}

		})
			.fail(function(jqXHR, textStatus) {
				alert("Request failed: " + textStatus + "--" + jqXHR);
			});
	}
}


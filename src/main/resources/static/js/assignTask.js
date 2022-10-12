
var table;
$(document).ready(function() {
	userTable();
	$('#username1').change(function() {

		tasktable($(this));


	});
});

function save() {
	var taskId = $('#task').val();
	var user_id = $('#username').val();
	if (!taskId) {
		alert("select task");
		return;
	} else if (!user_id) {
		alert("select user");
		return;
	}
	var task_user = {
		request_id: taskId,
		user_id: user_id
	}
	var settings = {
		"url": "/admin/assignTaskToUser",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(task_user)
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
		if(response.status=='success'){
			userTable();
		}else{
			alert("something went wrong");
		}
		
	});

}

function userTable() {
	var MyList = [];
	var settings = {
		"url": "/admin/getAllUsers",
		"method": "GET",
		"timeout": 0,
	};
	var template = ``;
	$.ajax(settings).done(function(response) {
		//console.log(response);
		template += `<option value="" style="display:none;">Select User</option>`;
		response.forEach((data) => {
			template += `<option value="${data.id}">${data.name}</option>`;
		});
		$('#username').html(template);
		$('#username1').html(template);
	});


	var settings1 = {
		"url": "/admin/getAllPending",
		"method": "GET",
		"timeout": 0,
	};
	var template1 = ``;
	$.ajax(settings1).done(function(response) {
		//console.log(response);
		response.forEach((data) => {
			template1 += `<option value="${data.id}">${data.name}</option>`;
		});
		$('#task').html(template1);
	});

}

function tasktable(e) {
	var userId = $(e).val();
	if (!userId) {
		return;
	}

	var MyList = [];
	var settings = {
		"url": "/admin/getTaskListByUserId/" + userId,
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		//console.log(response);
		response.forEach((data) => {
			MyList.push([data.name, data.email, data.phone, data.service_name, data.status ? `<a style="color:green" href="javascript:void(0);">Completed</a>` : `<a style="color:red" href="javascript:void(0);">Incomplete</a>`,`<a data-toggle="modal" class="modaltoggle" data-target="#exampleModalCenter" data-id="${data.id}">View</a>`]);
		})

		if (table) {
			table.destroy();
		}
		table = $('#requestList').DataTable({
			data: MyList,
			columns: [
				{ title: 'Name' },
				{ title: 'email' },
				{ title: 'phone' },
				{ title: 'Service' },
				{ title: 'Status' },
				{ title: 'Operation' },
			],
		});


			$('.modaltoggle').click(function() {
			var id = $(this).data('id');
			var tableData = $(this).parent().parent().find('td');
			console.log(tableData);

			$('#modal_email').val($(tableData[1]).text());
			$('#modal_name').val($(tableData[0]).text());
			$('#modal_phone').val($(tableData[2]).text());
			$('#modal_service').val($(tableData[3]).text());
			$('#modal_status').val($(tableData[4]).text());

			//getFilePathByTaskId
			var settings1 = {
				"url": "/admin/getFilePathByTaskId/" + id,
				"method": "GET",
				"timeout": 0,
			};

			$.ajax(settings1).done(function(response) {
				console.log(response);
				
				var xtemp=``;
				response.forEach((filee)=>{
					xtemp+=`<label for="inputEmail4">${filee.filename}</label><a href="${filee.filepath}" class="form-control" download>Download</a><a href="${filee.filepath}" class="form-control" target="_blank">View</a>`;
				})
				$('#modal_file').html(xtemp)
			})

		});


	});




}
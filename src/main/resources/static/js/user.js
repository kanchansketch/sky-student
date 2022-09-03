$(document).ready(function() {
	tablee();
});
var table;
function updateStatus(id, status) {
	//alert("status " + status)

	var settings1 = {
		"url": "http://localhost:8052/user/saveStatus/" + id + "/" + status,
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings1).done(function(response) {
		console.log(response);
		if(response){
			tablee();
		}else{
			alert("fail");
		}
		
	})
}

function tablee() {

	var MyList = [];
	var settings = {
		"url": "http://localhost:8052/user/getTaskListByUserId",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
		response.forEach((data) => {
			console.log(data.name);
			MyList.push([data.name, data.email, data.phone, data.service_name, data.status ? `<a style="color:green" onclick="updateStatus(${data.id},0)">Completed</a>` : `<a style="color:red" onclick="updateStatus(${data.id},1)">Incomplete</a>`, `<a data-toggle="modal" class="modaltoggle" data-target="#exampleModalCenter" data-id="${data.id}">View</a>`]);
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
				"url": "http://localhost:8052/user/getFilePathByTaskId/" + id,
				"method": "GET",
				"timeout": 0,
			};

			$.ajax(settings1).done(function(response) {
				console.log(response);

				var xtemp = ``;
				response.forEach((filee) => {
					xtemp += `<label for="inputEmail4">${filee.filename}</label><a href="${filee.filepath}" class="form-control" download>Download</a><a href="${filee.filepath}" class="form-control" target="_blank">View</a>`;
				})
				$('#modal_file').html(xtemp)
			})

		});



	});
}
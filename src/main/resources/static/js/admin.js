$(document).ready(function() {
	tablee();
});
var table;
function updateStatus(id, status) {
	//alert("status " + status)

	var settings1 = {
		"url": "/admin/saveStatus/" + id + "/" + status,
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
	console.log(sstart+"..."+eenddate);
	var dateRange={
		start:sstart,
		end:eenddate
	}
	var settings = {
		"url": "/admin/getAllByDateRange",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(dateRange)
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
		response.forEach((data) => {
			console.log(data.name);
			MyList.push([data.name, data.email, data.phone, data.service_name, data.status ? `<a style="color:green" onclick="updateStatus(${data.id},0)">Completed</a>` : `<a style="color:red" onclick="updateStatus(${data.id},1)">Incomplete</a>`, `<a data-toggle="modal" class="modaltoggle" data-target="#exampleModalCenter" data-id="${data.id}">View</a>`,data.time]);
		})

		if (table) {
			table.destroy();
		}
		table = $('#requestList').DataTable({
			data: MyList,
			order: [
				[6, 'desc']
				],
			columns: [
				{ title: 'Name' },
				{ title: 'email' },
				{ title: 'phone' },
				{ title: 'Service' },
				{ title: 'Status' },
				{ title: 'Operation' },
				{ title: 'Time' }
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

				var xtemp = ``;
				response.forEach((filee) => {
					xtemp += `<label for="inputEmail4">${filee.filename}</label><a href="${filee.filepath}" class="form-control" download>Download</a><a href="${filee.filepath}" class="form-control" target="_blank">View</a>`;
				})
				$('#modal_file').html(xtemp)
			})

		});



	});
}
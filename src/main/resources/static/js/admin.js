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
		//console.log(response);
		if (response) {
			tablee();
		} else {
			alert("fail");
		}

	})
}

function tablee() {

	var MyList = [];
	//console.log(sstart + "..." + eenddate);
	var dateRange = {
		start: sstart,
		end: eenddate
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
		//console.log(response);
		response.forEach((data) => {
			//console.log(data.name);
			MyList.push([data.name, data.email, data.phone, data.service_name, data.status ? `<a style="color:green" data-toggle="modal" class="modaltoggle1" data-target="#exampleModalCenter1" data-id="${data.id}">Completed</a>` : `<a style="color:red" data-toggle="modal" class="modaltoggle1" data-target="#exampleModalCenter1" data-id="${data.id}">Incomplete</a>`, `<a data-toggle="modal" class="modaltoggle" data-target="#exampleModalCenter" data-id="${data.id}">View</a>|<a  onclick="deleteRequest(${data.id})">Delete</a>`, data.time]);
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
			//console.log(tableData);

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
				//console.log(response);

				var xtemp = ``;
				response.forEach((filee) => {
					xtemp += `<label for="inputEmail4">${filee.filename}</label><a href="${filee.filepath}" class="form-control" download>Download</a><a href="${filee.filepath}" class="form-control" target="_blank">View</a>`;
				})
				$('#modal_file').html(xtemp)
			})





		});
		$('.modaltoggle1').click(function() {
			var id = $(this).attr('data-id');

			$('#modal_email1').attr("data-id", id);

			//getFilePathByTaskId
			var settings1 = {
				"url": "/service/getFilePathByTaskId/" + id,
				"method": "GET",
				"timeout": 0,
			};

			$.ajax(settings1).done(function(response) {
				//console.log(response);
				var xtemp = ``;
				response.forEach((filee) => {
					xtemp += `<label for="inputEmail4">Receipt</label><a href="${filee.filename}" class="form-control" download>Download</a><a href="${filee.filename}" class="form-control" target="_blank">View</a>`;
				})
				$('#modal_file1').html(xtemp)
			})

		});


	});
}



var task;
function input(input, i) {
	var files = input.files[0];
	var fr = new FileReader();
	fr.onload = function() {
		var base64 = fr.result;
		task = {
			file64: base64.replace(base64.substring(0, base64.lastIndexOf(",") + 1), ''),
			fileType: files.type.replace(files.type.substring(0, files.type.lastIndexOf("/") + 1), ""),
			requestId: $(input).data("id")
		}
	}
	fr.readAsDataURL(files);
}
function save() {
	var settings1 = {
		"url": "/request_process/saveReciept",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(task),
	};

	$.ajax(settings1).done(function(response) {
		//console.log(response);
		var xtemp = ``;
		var filee = response;
		xtemp += `<label for="inputEmail4">Receipt</label><a href="${filee.filename}" class="form-control" download>Download</a><a href="${filee.filename}" class="form-control" target="_blank">View</a>`;

		$('#modal_file1').html(xtemp);
		updateStatus(filee.requestId, 1);
	})

}


function deleteRequest(id) {
	var settings1 = {
		"url": "/admin/deleteRequest/" + id,
		"method": "POST",
		"timeout": 0,
	};

	$.ajax(settings1).done(function(response) {
		tablee();
	})
}


function setPrice() {
	var price = $('#intial_price').val();
	if (price < 1 || price.length <= 0) {
		alert("Please provide valid price!");
	} else {
		console.log("updating price "+price)
		var settings1 = {
			"url": "/admin/setIntialPrice/" + price,
			"method": "POST",
			"timeout": 0,
		};

		$.ajax(settings1).done(function(response) {
			//alert("Success  "+response);
		})
	}
}
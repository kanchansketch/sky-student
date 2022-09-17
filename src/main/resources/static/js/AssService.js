$(document).ready(function() {
tasktable();
	$('#field_count').change(function() {
		var temp = ``;
		var count = $(this).val();


		for (var i = 1;  i <= count; i++) {
			if (!$('#form_row_' + i).length) {
				temp += `
			<div class="form-row" id="form_row_${i}">
				<div class="form-group col-md-6">
					<label for="username">Field name</label> 
					<input type="text" class="form-control">
				</div>
				<div class="form-group col-md-6">
					<label for="password">Filed Type</label> 
					<input type="text" class="form-control" value="file" readonly>
				</div>
			</div>
			`;
			}
		}
		for (var i =  parseFloat(count) + 1; i < 10; i++) {
			$('#form_row_' + i).remove();
		}

		$('#required_field').append(temp);

	});

});

function save() {

if($('#service').val().trim()==''){
	alert("Service name should not empty!");
	return;
}


	var fields = [];

	$('#required_field').find('input').each(function() {
		if (!$(this).attr('readonly')) {
			var field = {
				fieldName: $(this).val(),
				filedType: "file"
			}
			fields.push(field);
		}

	});

	var service = {
		service: {
			service_name: $('#service').val(),
			service_description: $('#service_desc').val()
		},
		fields: fields
	}


	console.log(JSON.stringify(service))

	var settings = {
		"url": "/admin/saveServiceWithfield",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(service),
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
		$('body input').val('');
		tasktable();
	});
}
////////////////////////////////////////////////////////////////////////
var table;
function tasktable() {
	var MyList = [];
	var settings = {
		"url": "/service/get",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		//console.log(response);
		response.forEach((data) => {
			MyList.push([data.service_name, data.service_description,`<a style="color:red;cursor:pointer;" onclick="deleteS(${data.id})">Delete</a>`]);
		})

		if (table) {
			table.destroy();
		}
		table = $('#requestList').DataTable({
			data: MyList,
			columns: [
				{ title: 'Service Name' },
				{ title: 'Description' },
				{ title: 'Operation' },
			],
		});

	});




}

function deleteS(id){
	var settings = {
		"url": "/service/delete/"+id,
		"method": "POST",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		tasktable();
	});
}
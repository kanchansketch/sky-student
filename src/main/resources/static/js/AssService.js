$(document).ready(function() {
	$('#service_end').attr("min",new Date().toISOString().split("T")[0]);
	$('#service_end').val(new Date().toISOString().split("T")[0]);
	$('#service_start').attr("min",new Date().toISOString().split("T")[0]);
	$('#service_start').val(new Date().toISOString().split("T")[0]);
	$('#service_start').change(function(){
		if((new Date($(this).val()))>(new Date($('#service_end').val()))){
			$('#service_end').attr("min",new Date($(this).val()).toISOString().split("T")[0]);
			$('#service_end').val($(this).val());
		}
		
	});
	tasktable();
	$('#field_count').change(function() {
		var temp = ``;
		var count = $(this).val();


		for (var i = 1; i <= count; i++) {
			if (!$('#form_row_' + i).length) {
				temp += `
			<div class="form-row form-field-value" id="form_row_${i}">
				<div class="form-group col-md-6">
					<label for="username">Field name</label> 
					<input type="text" class="form-control file-name-class">
				</div>
				<div class="form-group col-md-4">
					<label for="password">Filed Type</label> 
					<input type="text" class="form-control file-type-class" value="file" readonly>
				</div>
				<div class="form-group col-md-2">
					<label for="password">IsOptional</label> 
					<input type="checkbox" class="form-control is-file-optional">
				</div>
			</div>
			`;
			}
		}
		for (var i = parseFloat(count) + 1; i < 10; i++) {
			$('#form_row_' + i).remove();
		}

		$('#required_field').append(temp);

	});

});

function save() {
	var service_name = $('#service').val();
	var service_price = $('#service_price').val();
	var service_start = $('#service_start').val();
	var service_end = $('#service_end').val();
	var service_catagory=$('#service_category').val();
	if (service_name.trim() == '' || service_price.trim() == '') {
		alert("Service name and price should not empty!");
		return;
	}
	if (isNaN(service_price) || service_price < 0) {
		alert("Service price not valid!");
		return;
	}
	if (!$('#required_field').find('input').length) {
		alert("Select field.")
		return;
	}
	if (service_start == null || service_end == null) {
		alert("Service start and end date should not empty!");
		return;
	}
	if(service_catagory==null){
		alert("Please select catagory.");
		return;
	}
	var fields = [];

	$('#required_field').find('.form-field-value').each(function() {
		var field = {
			fieldName:"",
			filedType:"",
			isOptional:false
		}
		$(this).find('input').each(function() {


			if ($(this).hasClass("file-name-class")) {
				field.fieldName = $(this).val();
			}
			if ($(this).hasClass("file-type-class")) {
				field.filedType = $(this).val();
			}
			if ($(this).hasClass("is-file-optional")) {
				field.isOptional = $(this).prop('checked') == true ? true : false;
			}

		});

		fields.push(field);
	});

	var service = {
		service: {
			service_name: service_name,
			service_description: $('#service_desc').val(),
			price: service_price,
			startDate: service_start,
			endDate: service_end,
			catagory:service_catagory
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
		$('#required_field').html('');
		tasktable();
	})
		.fail(function(jqXHR, textStatus) {
			alert("Request failed: " + textStatus + "--" + jqXHR);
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
			MyList.push([data.service_name, data.service_description, data.price, `<a style="color:red;cursor:pointer;" onclick="deleteS(${data.id})">Delete</a>`]);
		})

		if (table) {
			table.destroy();
		}
		table = $('#requestList').DataTable({
			data: MyList,
			columns: [
				{ title: 'Service Name' },
				{ title: 'Description' },
				{ title: 'Price' },
				{ title: 'Operation' },
			],
		});

	}).fail(function(jqXHR, textStatus) {
		alert("Request failed: " + textStatus + "--" + jqXHR);
	});


}

function deleteS(id) {
	var settings = {
		"url": "/service/delete/" + id,
		"method": "POST",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		tasktable();
	}).fail(function(jqXHR, textStatus) {
		alert("Request failed: " + textStatus + "--" + jqXHR);
	});
}
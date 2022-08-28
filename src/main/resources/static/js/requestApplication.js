/**
 * 
 */

$(document).ready(function() {
	console.log("hello world! into resitrationApplication.js");
	var settings = {
		"url": "/service/get",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
		var template1 = ` <option value="" style="display: none;">Select Service</option>`;
		for (var i = 0; i < response.length; i++) {
			template1 += `<option value="${response[i].id}">${response[i].service_name}</option>`;
		}

		$('#service_name').html(template1)
	});


	$('#service_name').change(function() {
		console.log($(this).val());

		var settings = {
			"url": "/service/get/" + $(this).val(),
			"method": "GET",
			"timeout": 0,
		};

		$.ajax(settings).done(function(response) {
			console.log(response);
			var template = `
		<legend><span class="number">2</span>Fill required filed for service</legend>
		`;
			for (var i = 0; i < response.length; i++) {
				template += `
          <label>${response[i].fieldName}:</label>
          <input type="${response[i].filedType}" id="number${i}" name="number${i}" onchange="input(this,${i})">
		`;
			}
			$('#required_document_field').html(template);
		});

	});

	$('#finalSubmit').click(function() {
		var input = $('#applicant_details input');
		input.each(function(i, v) {
			console.log(i + "/" + $(v).val());
		});
		var inputq = $('#required_document_field input');
		inputq.each(function(i, v) {
			console.log(i + "/" + $(v).val());
		});
	});


});

function saveFiles() {
	var settings = {
		"url": "http://localhost:8052/service/saveRequestFiles/2",
		"method": "GET",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(),
	};

	$.ajax(settings).done(function(response) {
		console.log(response);
	});
}

var test = [];
function input(input, i) {
	var files = input.files[0];
	var fr = new FileReader();
	fr.onload = function() {
		var base64 = fr.result;
		if (test.length > 0) {
			test[i] = base64;
		} else {
			test.push(base64);
		}
		console.log(test);
	}
	fr.readAsDataURL(files);
}

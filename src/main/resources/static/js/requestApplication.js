/**
 * 
 */
var test = [];
$(document).ready(function() {
	//console.log("hello world! into resitrationApplication.js");
	var settings = {
		"url": "/service/get",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settings).done(function(response) {
		//console.log(response);
		var template1 = ` <option value="" style="display: none;">Select Service</option>`;
		for (var i = 0; i < response.length; i++) {
			template1 += `<option value="${response[i].id}">${response[i].service_name}</option>`;
		}

		$('#service_name').html(template1)
	});


	$('#service_name').change(function() {
		//console.log($(this).val());
		test = [];
		var settings = {
			"url": "/service/get/" + $(this).val(),
			"method": "GET",
			"timeout": 0,
		};

		$.ajax(settings).done(function(response) {
			//console.log(response);
			var template = `
		<legend><span class="number">2</span>Fill required filed for service</legend>
		`;
			for (var i = 0; i < response.length; i++) {
				template += `
          <label>${response[i].fieldName}:</label>
          <input type="${response[i].filedType}" id="number${i}" name="number${i}" onchange="input(this,${i})" data-label="${response[i].fieldName}">
          <label></label>
		`;
			}
			$('#required_document_field').html(template);
		});

	});

	$('#finalSubmit').click(function(event) {
		/*var input = $('#applicant_details input');
		input.each(function(i, v) {
			console.log(i + "/" + $(v).val());
		});
		var inputq = $('#required_document_field input');
		inputq.each(function(i, v) {
			console.log(i + "/" + $(v).val());
		});*/
		$('body').toggleClass('loading')
		event.preventDefault();
		saveFiles();
	});


});

function saveFiles() {
	var name = $('#name').val();
	var email = $('#mail').val();
	var phone = $('#number').val();
	var serviceId = $('#service_name').val();

if(!name){
	alert("Name is neccessary.");
	return;
}else if(!email){
	alert("Email is neccesary.");
	return;
}else if(!phone){
	alert("Phone is neccesary.");
	return;
}else if(!serviceId){
	alert("Please Select service.");
	return;
}else if(!test.length){
	alert("Please upload all document.");
	return;
}


	var requestTask = {
		email: email,
		phone: phone,
		service_id: serviceId,
		name: name
	}
	var settings = {
		"url": "http://localhost:8052/service/saveRequest",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(requestTask),
	};

	$.ajax(settings).done(function(response) {
		//console.log(response);

		//console.log(JSON.stringify(test));


		var settings = {
			"url": "http://localhost:8052/service/saveRequestFiles/"+response.id,
			"method": "POST",
			"timeout": 0,
			"headers": {
				"Content-Type": "application/json"
			},
			"data": JSON.stringify(test),
		};

		$.ajax(settings).done(function(response) {
			//console.log(response);
			$('input').val('');
			$('#required_document_field').children().remove();
			$('body').toggleClass('loading')
		});
	});

}


function input(input, i) {
	var files = input.files[0];
	var fr = new FileReader();
	fr.onload = function() {
		var base64 = fr.result;

		var task = {
			filename: $(input).data('label'),
			base64Data: base64.replace(base64.substring(0, base64.lastIndexOf(",") + 1), ''),
			fileType: files.type.replace(files.type.substring(0, files.type.lastIndexOf("/") + 1), "")
		}

		if (test.length > 0) {
			test[i] = task;
		} else {
			test.push(task);
		}
		//console.log(test);
		//console.log(task);
	}
	fr.readAsDataURL(files);
}



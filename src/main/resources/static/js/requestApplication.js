/**
 * 
 */

 var isTesing=isTest=="dev"?true:false;
 var noOfDocuments=0;
var test = [];

var acceptDoc=`image/*,application/msword,application/vnd.openxmlformats-officedocument.wordprocessingml.document,application/pdf,application/vnd.ms-powerpoint,application/vnd.openxmlformats-officedocument.presentationml.presentation,application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet`;
var acceptDocArray=[
	'image','application/msword','application/vnd.openxmlformats-officedocument.wordprocessingml.document',
	'application/pdf','application/vnd.ms-powerpoint','application/vnd.openxmlformats-officedocument.presentationml.presentation',
	'application/vnd.ms-excel','application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'];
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
		$('#service_name').change(function() {
			for (var i = 0; i < response.length; i++) {
				if(response[i].id==$(this).val()){
					//$('#price_id').text(`इस सेवा की कीमत ${response[i].price} है, लेकिन पहले 50 रुपये के रूप में प्रारंभिक भुगतान लेंगे। अंतिम फ़ॉर्म सबमिशन शुरू होने पर हम भुगतान के लिए आपसे संपर्क करेंगे।`);
					$('#price_id').text(`फॉर्म भरने के लिए ${firstPrice/100} रुपए चार्ज किए जा रहे हैं। और बाकी असली फॉर्म शुल्क ${response[i].price} रुपए फॉर्म भरे जाने के अंतिम चरण में संपर्क करके लिया जाएगा।`);
					//`फॉर्म भरने के लिए 50 रुपए चार्ज किए जा रहे हैं। और बाकी असली फॉर्म शुल्क ${response[i].price} रुपए फॉर्म भरे जाने के समय संपर्क करके लिया जाएगा।`
					
				}
			}
		});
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
			noOfDocuments=0;
			var template = `
							<legend><span class="number">2</span>Fill required fields for service</legend>
							`;
			for (var i = 0; i < response.length; i++) {
				template += `
					          <label>${response[i].fieldName}: ${response[i].isOptional==true?"(optional)":""}</label>
					          <input type="${response[i].filedType}" id="number${i}" name="number${i}" onchange="input(this,${i})" data-label="${response[i].fieldName}" accept="${acceptDoc}" isOptional="${response[i].isOptional}">
					          <label></label>
							`;
							noOfDocuments++;
			}
			$('#required_document_field').html(template);
		});

	});

	$('#finalSubmit').click(function(event) {
		event.preventDefault();
		saveFiles();
	});


});

function saveFiles() {
	var name = $('#name').val();
	var email = $('#mail').val();
	var phone = $('#number').val();
	var serviceId = $('#service_name').val();
	var pattern = new RegExp("^[7-9][0-9]{9}$");
  	var mailformat = /^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(?:\.[a-zA-Z0-9-]+)*$/;
  	
  	var allModetoryDocumentFilled=true;
  	$('#required_document_field').find('input').each(function(){
	console.log(($(this).attr("isoptional")!=="true")+"........"+($(this).val()==''));
		if($(this).attr("isoptional")!=="true" && $(this).val()==''){
			allModetoryDocumentFilled=false;	
		}
});
  	
	if (!name) {
		
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Name is neccessary.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(5000);
		}
		return;
	} else if (!email) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Email is neccesary.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	}else if (!mailformat.test(email)) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Email should valid.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	} else if (!phone) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Phone is neccesary.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	}else if (!pattern.test(phone)) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Phone should be valid.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	} else if (!serviceId) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Please Select service.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	} /*else if (!test.length) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Please upload all document.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	} else if (test.length<noOfDocuments) {
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Please upload all document.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	}*/
	else if(!allModetoryDocumentFilled){
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Please upload all document.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	}
	else if(!$('#privacyAndPolicy').is(":checked")){
		if (!$('.warning-msg').is(':visible')) {
			$('.warning-msg').text("Please check privacy and policy!");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		}
		return;
	}

	//$('body').toggleClass('loading')
$('#finalSubmit').attr("disabled",true);
if(isTesing)
{
	testing(email, phone, serviceId, name);
}else{
	
	var settingspay = {
		"url": "/request_process/generateOrderId",
		"method": "GET",
		"timeout": 0,
	};

	$.ajax(settingspay).done(function(response) {
		if (response) {
			var responseObj = JSON.parse(response);
			console.log(responseObj);
			var options = {
				"key": "rzp_live_J9bnZBGPHoUG4C", // Enter the Key ID generated from the Dashboard
				"amount": responseObj.amount, // Amount is in currency subunits. Default currency is INR. Hence, 50000 refers to 50000 paise
				"currency": "INR",
				"name": "Kishan Kumar Sharma",
				"description": "  Processing fee.",
				"order_id": responseObj.id, //This is a sample Order ID. Pass the `id` obtained in the response of Step 1
				"prefill": {
					"name": name,
					"email": email,
					"contact": phone
				},
				"notes": {
					"address": "Razorpay Corporate Office"
				},
				"theme": {
					"color": "#3399cc"
				},
				"handler": function(response) {
					$('body').toggleClass('loading')
					testing(email, phone, serviceId, name);
					
				},


			};
			var rzp1 = new Razorpay(options);
			
				$('#finalSubmit').attr("disabled",false);
			rzp1.open();
			rzp1.on('payment.failed', function(response) {
					$('.error-msg').text("File failed reason:="+response.error.reason);
					$('.error-msg').fadeIn("fast");
					$('.error-msg').fadeOut(8000);
			});
			

		} else {
			console.log("retry");
		}
	});

}


	
}

function testing(email, phone, serviceId, name) {
	var requestTask = {
		email: email,
		phone: phone,
		service_id: serviceId,
		name: name
	}
	var once={
		request:requestTask,
		files:test
	}
	var settings = {
		"url": "/service/saveRequestOnce",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify(once),
	};

	$.ajax(settings).done(function(response) {
		console.log(response)
		$('input').val('');
			$('#required_document_field').children().remove();
			$('#price_id').text('');
			$('#service_name').find(":selected").removeAttr('selected');
			test = [];
			$('body').toggleClass('loading')
			$('#finalSubmit').attr("disabled",false);
					$('.success-msg').text("Sucessfully submited application.");
					$('.success-msg').fadeIn("fast");
					$('.success-msg').fadeOut(8000);
	});
}



function input(input, i) {
	var files = input.files[0];
	
	if(!files.type.includes('image')){
		if(!acceptDocArray.includes(files.type)){
		$(input).val(null);
		$('.warning-msg').text("File type not accepted.");
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		return;
	}
	}
	else if(files.size>6280970){
		$(input).val(null);
		$('.warning-msg').text("File size greater than 5 MB."+files.type);
			$('.warning-msg').fadeIn("fast");
			$('.warning-msg').fadeOut(8000);
		return;
	}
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



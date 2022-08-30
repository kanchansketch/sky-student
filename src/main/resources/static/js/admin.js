$(document).ready(function(){
	 var MyList=[];
	var settings = {
			  "url": "http://localhost:8052/admin/getAll",
			  "method": "GET",
			  "timeout": 0,
			};

			$.ajax(settings).done(function (response) {
			  console.log(response);
			  response.forEach((data)=>{
				console.log(data.name);
				MyList.push([data.name,data.email,data.phone,`<a href="/admin/viewRequest/${data.id}">View</a>`]);
			})
			 
				$('#requestList').DataTable({
					 data: MyList,
				        columns: [
				            { title: 'Name' },
				            { title: 'email' },
				             { title: 'phone' },
				              { title: 'Operation' },
				        ],
				});
			  
			  
			});
	
	
	
});
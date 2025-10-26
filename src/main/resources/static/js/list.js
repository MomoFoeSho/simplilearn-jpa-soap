$(document).ready(function() {
  $.ajax({
    type: "GET",
    url: "/users",
    dataType: "json"
  }).done(function(users) {
    $.each(users, function(i, user) {
      $('<tr>').append(
        $('<td>').text(user.idUser),
        $('<td>').text(user.firstName + ' ' + user.lastName),
        $('<td>').text(user.username.toUpperCase()),
        $('<td>').text(user.birthDate),
        $('<td>').text(user.status),
        $('<td>').text('Update').wrapInner('<a href="#" class="update" data-id=' + user.idUser + '></a>'),
        $('<td>').text('Delete').wrapInner('<a href="#" class="delete" data-id=' + user.idUser + '></a>'),
      ).appendTo('tbody');
    });
  }).fail(function(xhr) {
    console.log(xhr.responseText);
    alert("Error loading users");
  });

  $('tbody').on('click', 'a.update', function() {
    $(location).attr('href', `/edit/${$(this).data('id')}`);
  });

  $('tbody').on('click', 'a.delete', function() {

       if (!confirm('Are you sure you want to delete this user?')) {
           return;
       }

       $.ajax({
           type: "DELETE",
           url: `/users/${$(this).data('id')}`
       })
       .done(function() {
           $(location).attr('href', '/list');
       })
       .fail(function(xhr, textStatus) {
           console.log(xhr.responseText);
           alert("Request failed: " + textStatus);
       });
   });

});
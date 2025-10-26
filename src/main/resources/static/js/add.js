$(document).ready(function() {

  $('#add').submit(function(event) {
    event.preventDefault(); // Prevent the form from submitting normally

    var formData = {
      firstName: $('#firstName').val(),
      lastName: $('#lastName').val(),
      username: $('#username').val(),
      password: $('#password').val(),
      birthDate: $('#birthDate').val()
    };

    if (usernameExists(formData.username)) {
      return; // Stop submission if username exists
    }

    $.ajax({
      type: "POST",
      url: "/users",
      data: JSON.stringify(formData),
      contentType: "application/json",
    }).done(function() {
      $(location).attr('href', '/list');
    }).fail(function(xhr, textStatus) {
      console.log("Error:" + xhr.responseText);
      alert("Error adding user: " + textStatus);
    });
  });

  function usernameExists(username) {
    var exists = false;

    $.ajax({
      type: "GET",
      url: "/users/0/" + username,
      dataType: "json",
      async: false // Make the request synchronous
    }).done(function(response) {
      if (response) {
        exists = true;

        alert("Username already exists");
        $('#username').focus();
      }
    }).fail(function(xhr) {
      if (xhr.status !== 200) {
        console.log(xhr.responseText);
        alert("Error checking username");
      }
    });

    return exists;
  }

});
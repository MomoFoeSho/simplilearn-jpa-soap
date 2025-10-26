$(document).ready(function() {

  var userId = $('#idUser').val();

  // Load user data
  $.ajax({
    type: "GET",
    url: "/users/" + userId,
    dataType: "json"
  }).done(function(user) {
    $('#firstName').val(user.firstName);
    $('#lastName').val(user.lastName);
    $('#username').val(user.username);
    $('#birthDate').val(user.birthDate);
  }).fail(function(xhr) {

    if (xhr.status === 200) {
      alert("User not found");
    }
    else {
      console.log("Error:" + xhr.responseText);
      alert("Error loading user data");
    }
  });


  $('#edit').submit(function(event) {
    event.preventDefault(); // Prevent the form from submitting normally

    var formData = {
      idUser: userId,
      firstName: $('#firstName').val(),
      lastName: $('#lastName').val(),
      username: $('#username').val(),
      birthDate: $('#birthDate').val()
    };

    if (usernameExists(formData.username)) {
      return; // Stop submission if username exists
    }

    $.ajax({
      type: "PUT",
      url: "/users",
      data: JSON.stringify(formData),
      contentType: "application/json",
    }).done(function() {
      $(location).attr('href', '/list');
    }).fail(function(xhr, textStatus) {
      console.log("Error:" + xhr.responseText);
      alert("Error updating user: " + textStatus);
    });
  });

  function usernameExists(username) {
    var exists = false;

    $.ajax({
      type: "GET",
      url: "/users/" + userId + "/" + username,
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
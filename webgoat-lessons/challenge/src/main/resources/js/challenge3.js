$(document).ready(function () {
    $("#postComment").on("click", function () {
        var commentInput = $("#commentInput").val();
        $.ajax({
            type: 'POST',
            url: 'challenge/3',
            data: JSON.stringify({text: commentInput}),
            contentType: "application/json",
            dataType: 'json'
        }).then(
            function () {
                getChallenges();
                $("#commentInput").val('');
            }
        )
    })

    var html = '<li class="comment">' +
        '<div class="pull-left">' +
        '<img class="avatar" src="images/avatar1.png" alt="avatar"/>' +
        '</div>' +
        '<div class="comment-body">' +
        '<div class="comment-heading">' +
        '<h4 class="user">USER</h4>' +
        '<h5 class="time">DATETIME</h5>' +
        '</div>' +
        '<p>COMMENT</p>' +
        '</div>' +
        '</li>';

    getChallenges();

    function getChallenges() {
        $("#list").empty();
        $.get("challenge/3", function (result, status) {
            for (var i = 0; i < result.length; i++) {
                var userSafe = $('<div>').text(result[i].user).html();
                var commentSafe = $('<div>').text(result[i].text).html();
                var comment = html.replace('USER', userSafe);
                comment = comment.replace('DATETIME', result[i].dateTime);
                comment = comment.replace('COMMENT', commentSafe);
                $("#list").append(comment);
            }

        });
    }
})
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Digital Clock</title>
    <script>
        function updateTime() {
            fetch('/clock/current-time')
                .then(response => response.json())
                .then(data => {
                    document.getElementById('clock').innerText = data.time;
                });
        }

        setInterval(updateTime, 1000);
        window.onload = updateTime;
    </script>
</head>
<body>
    <h1>Digital Clock</h1>
    <div id="clock"></div>
</body>
</html>
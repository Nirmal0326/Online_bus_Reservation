

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2> oooh boopyy</h2>



<c:forEach var="noticez" items = "${allnoticez}">

${noticez.id}
<br><br>
${noticez.notices}


</c:forEach>
</body>
</html>
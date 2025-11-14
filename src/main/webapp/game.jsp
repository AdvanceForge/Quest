<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Кровавый барон — квест</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/game.css">
</head>


<body>

<div class="bg">
    <img src="images/2.jpg" alt="">
</div>

<div class="container">

    <h3>${node.text}</h3>

    <c:choose>
        <c:when test="${empty node.options}">
            <form method="post" action="${pageContext.request.contextPath}/game">
                <input type="hidden" name="restart" value="true">
                <button type="submit">Начать заново</button>
            </form>
        </c:when>
        <c:otherwise>
            <form method="post" action="${pageContext.request.contextPath}/game">
                <c:forEach var="opt" items="${node.options}" varStatus="st">
                    <div class="option">
                        <label>
                            <input type="radio" name="optionIndex" value="${st.index}" required>
                            ${opt.text}
                        </label>
                    </div>
                </c:forEach>

                <button type="submit">Ответить</button>
            </form>
        </c:otherwise>
    </c:choose>

    <div class="stats">
        Игрок: ${state.playerName}
        | Игр: ${state.gamesPlayed}
        | Побед: ${state.wins}
        | Поражений: ${state.losses}
        | Нейтрально: ${state.neutrals}
    </div>

</div>
</body>
</html>
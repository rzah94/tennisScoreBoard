<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Match Score</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">

    <script src="js/app.js"></script>
</head>
<body>
<%@include file="header.jsp" %>
<main>
    <div class="container">
        <h1>Current match</h1>
        <div class="current-match-image"></div>

        <section class="score">
            <table class="table">
                <thead class="result">
                <tr>
                    <th class="table-text">Player</th>
                    <th class="table-text">Sets</th>
                    <th class="table-text">Games</th>
                    <th class="table-text">Points</th>
                </tr>
                </thead>
                <tbody>
                <tr class="playerOne">
                    <td class="table-text">${match.playerOne.name}</td>
                    <td class="table-text">${match.playerOne.sets}</td>
                    <td class="table-text">${match.playerOne.games}</td>
                    <td class="table-text">
                        <c:if test="${not empty match and not empty match.playerOne}">
                            <c:if test="${match.tieBreak}">
                                ${match.playerOne.tieBreakPoints}
                            </c:if>
                            <c:if test="${not match.tieBreak}">
                                ${match.playerOne.points.toString()}
                            </c:if>
                        </c:if>
                    </td>
                    <td class="table-text">
                        <form action="${pageContext.request.contextPath}/match-score" method="post">
                            <input type="hidden" value="playerOne" name="player">
                            <input type="hidden" value="${match.playerOne.id}" name="playerId">
                            <input type="hidden" value="${match.id}" name="matchId">
                            <button type="submit" class="score-btn">Score</button>
                        </form>
                    </td>
                </tr>
                <tr class="playerTwo">
                    <td class="table-text">${match.playerTwo.name}</td>
                    <td class="table-text">${match.playerTwo.sets}</td>
                    <td class="table-text">${match.playerTwo.games}</td>
                    <td class="table-text">
                        <c:if test="${match.tieBreak}">
                            ${match.playerTwo.tieBreakPoints}
                        </c:if>
                        <c:if test="${not match.tieBreak}">
                            ${match.playerTwo.points.toString()}
                        </c:if>
                    </td>
                    <td class="table-text">
                        <form action="${pageContext.request.contextPath}/match-score" method="post">
                            <input type="hidden" value="playerTwo" name="player">
                            <input type="hidden" value="${match.playerTwo.id}" name="playerId">
                            <input type="hidden" value="${match.id}" name="matchId">
                            <button type="submit" class="score-btn">Score</button>
                        </form>
                    </td>
                </tr>
                </tbody>
            </table>
        </section>
    </div>
</main>
<%@include file="footer.jsp"%>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Finished Matches</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">

    <script src="js/app.js"></script>
</head>
<body>
<%@include file="header.jsp" %>
<main>
    <div class="container">
        <h1>Matches</h1>
        <form id="search-form" class="input-container" method="get" action="${pageContext.request.contextPath}/matches">
                <input class="input-filter" value="${filterByPlayerName}" placeholder="Filter by name" type="text"
                       name="filter_by_player_name"/>
                <button type="submit" style="display: none;"></button>
                <div>
                    <button id="reset-filter-button" type="button" class="btn-filter">Reset Filter</button>
                </div>
        </form>

        <table class="table-matches">
            <tr>
                <th>Player One</th>
                <th>Player Two</th>
                <th>Winner</th>
            </tr>
            <c:forEach var="match" items="${matchPage.matchesOnPage}">
                <tr>
                    <td>${match.playerOne.name}</td>
                    <td>${match.playerTwo.name}</td>
                    <td><span class="winner-name-td">${match.winner.name}</span></td>
                </tr>
            </c:forEach>
        </table>

        <div class="pagination">
            <c:if test="${matchPage.currentPage > 1}">
                <a class="prev" href="${pageContext.request.contextPath}/matches?page=${matchPage.currentPage - 1}&filter_by_player_name=${filterByPlayerName}"> < </a>
            </c:if>

            <c:forEach begin="1" end="${matchPage.totalPages}" var="page">
                <c:choose>
                    <c:when test="${page == matchPage.currentPage}">
                        <a class="num-page current" href="#">${page}</a>
                    </c:when>
                    <c:otherwise>
                        <a class="num-page" href="${pageContext.request.contextPath}/matches?page=${page}&filter_by_player_name=${filterByPlayerName}">${page}</a>
                    </c:otherwise>
                </c:choose>
            </c:forEach>

            <c:if test="${matchPage.currentPage < matchPage.totalPages}">
                <a class="next" href="${pageContext.request.contextPath}/matches?page=${matchPage.currentPage + 1}&filter_by_player_name=${param.filter_by_player_name}"> > </a>
            </c:if>
        </div>
    </div>
</main>
<%@include file="footer.jsp"%>
</body>
</html>

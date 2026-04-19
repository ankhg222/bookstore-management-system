<%-- Redirect to /home to avoid 404 on context root --%>
<%
    response.sendRedirect(request.getContextPath() + "/home");
%>


<%
    String error = request.getParameter("error");

    boolean emailNotFound = "emailNotFound".equals(error);
    boolean wrongPassword = "wrongPassword".equals(error);
%>
<!DOCTYPE html>
<html lang = 'en'>
<head>
        <meta charset="UTF-8">
        <title>LMS-sign in</title>

        <style>
                body {
                        margin: 0;
                        height: 100vh;
                        display: flex;
                        justify-content: center;
                        align-items: center;

                        background-color: #f5f5f2;
                        font-family: Inter, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
                }
                .login-container {
                        background-color:white;
                        width: 380px;
                        padding: 40px;
                        border-radius: 24px;
                        border: 1px solid #dcdcdc;
                }
                .login-container h1 {
                        text-align: center;
                        font-size: 35px;
                        color: #17243a;
                        margin-bottom: 10px;
                }
                .subtitle {
                        text-align: center;
                        color: #6f6f6f;
                        font-size: 20px;
                        margin-bottom: 50px;

                }

                .signup-text {
                        color: #888;
                        font-size: 16px;
                }
                .login-container label {
                        font-size: 18px;
                        display: block;
                        margin-bottom: 8px;
                }
                .login-container input {
                        display: block;
                        width: 100%;
                        padding: 14px;
                        font-size: 15px;
                        box-sizing: border-box;
                        margin-bottom: 20px;
                        border-radius: 15px;
                        border: 1px solid #d1d1d1;
                        outline: none;
                }
                .signin-btn {
                        display: block;
                        width: 100%;
                        padding: 14px;
                        border: none;
                        border-radius: 15px;

                        background-color: black;
                        color: white;

                        font-size: 16px;
                        font-weight: 600;
                        cursor: pointer;
                }
                .signin-btn:hover {
                        background-color: rgb(40, 39, 39);
                }
                .login-container input:focus {
                        border-color: #17243a;
                } 
                .signup-btn {
                        background: none;
                        border: none;
                        cursor: pointer;
                        font-size: inherit;
                        font-weight: 600;
                        padding: 0;
                        margin-left: 8px;
                        color: #17243a;
                        
                        display: inline;
                        text-decoration: none;
                } 
                .signup-btn:hover {
                        text-decoration: underline;
                }
                .input-error {
                border: 1px solid #e53935 !important;
                margin-bottom: 0 !important;
                }

                .error-text {
                color: #e53935;
                font-size: 12px;
                display: block;
                margin-top: 5px;
                margin-bottom: 15px;
                }             
        </style>
</head>



<body>
        <div class="login-container">
                <h1>Welcome back</h1>
                <p class="subtitle">Please enter your details to sign in.</p>

                <form action="login" method="POST">
                <label for="email">E-Mail address</label>
                <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Enter your email"
                        class="<%= emailNotFound ? "input-error" : "" %>"
                        required
                >
                <% if (emailNotFound) { %>
                        <small class="error-text">Email do not exist</small>
                <% } %>
                <label for="password">Password</label>
                <input
                        type="password"
                        id="password"
                        name="password"
                        placeholder="Password@123"
                        class="<%= wrongPassword ? "input-error" : "" %>"
                        required
                >
                <% if (wrongPassword) { %>
                        <small class="error-text">Incorrect password</small>
                <% } %>
                <button class="signin-btn" type="submit">Sign in</button>
                </form>
                <p class="signup-text">
                        New user?
                        <a href="register.jsp" class="signup-btn">Sign up</a>
                </p>
        </div>
</body>
</html>
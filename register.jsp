<%
    String error = request.getParameter("error");
    boolean emailExists = "emailExists".equals(error);
    boolean passwordMismatch = "passwordMismatch".equals(error);
%>
<!DOCTYPE html>
<html lang='en'>
<head>
    <meta charset="UTF-8">
    <title>LMS-signup</title>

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
        .register-container {
            background-color:white;
            width: 380px;
            padding: 40px;
            border-radius: 24px;
            border: 1px solid #dcdcdc;
        }
        .register-container h1 {
            text-align: center;
            font-size: 35px;
            color: #17243a;
            margin-bottom: 50px;
        }
        .register-container label {
            display: block;
            font-size: 18px;
            margin-bottom: 8px;
        }
        .register-container input {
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
        .register-container input:focus {
            border-color: #17243a;
        }
        .signup-btn {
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
        .signup-btn:hover {
            background-color: rgb(40, 39, 39);
        }
        .signup-container input:focus {
            border-color:#17243a;
        }
        .signin-btn {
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
        .signin-btn:hover {
            text-decoration: underline;
        }
        .register-container p {
            color: #888;
            font-size: 16px;
        }
        .input-error {
            border: 1px solid #e53935 !important;
            margin-bottom: 0;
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
    <div class="register-container">
        <h1>Create account</h1>
    
        <form action="register" method="POST">
            <label for="fullname">Full name</label>
            <input
                type="text"
                id="fullname"
                name="fullname"
                placeholder="Enter full name"
                required
            >
            <label for="email">Email address</label>

            <input
                type="email"
                id="email"
                name="email"
                placeholder="Enter your email"
                class="<%= emailExists ? "input-error" : "" %>"
                required
            >
            <% if(emailExists) { %>
                <small class="error-text">Email already exist</small>
            <% } %>

            <label for="password">Password</label>
            <input
                type="password"
                id="password"
                name="password"
                placeholder="Create password"
                class="<%= passwordMismatch ? "input-error" : "" %>"
                required
            >
            <input
                type="password"
                id="confirmPassword"
                name="confirmPassword"
                placeholder="Confirm password"
                class="<%= passwordMismatch ? "input-error" : "" %>"
                required
            >
            <% if(passwordMismatch) { %>
                <small class="error-text">Passwords do not match</small>
            <% } %>

            <button class="signup-btn" type="submit">Sign up</button>
        </form>

        <p>Already have an account?
            <a href="login.jsp" class="signin-btn">Sign in</a>
        </p>
        
    </div>
</body>
</html>
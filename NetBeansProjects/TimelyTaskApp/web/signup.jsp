<!DOCTYPE html>
<html>
<head>
    <title>Signup - TimelyTask</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(120deg, #2980b9, #6dd5fa);
            font-family: 'Segoe UI', sans-serif;
        }

        .center-card {
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card {
            border-radius: 20px;
            padding: 30px;
            width: 400px;
            animation: slideIn 1s ease;
        }

        @keyframes slideIn {
            from {
                transform: translateY(60px);
                opacity: 0;
            }
            to {
                transform: translateY(0);
                opacity: 1;
            }
        }

        .btn:hover {
            transform: scale(1.05);
        }
    </style>
</head>

<body>

<div class="center-card">
    <div class="card shadow">
        <h3 class="text-center mb-4">Create Account</h3>

        <form action="signup" method="post">
            <div class="mb-3">
                <label>Name</label>
                <input type="text" name="name" class="form-control" required>
            </div>

            <div class="mb-3">
                <label>Email</label>
                <input type="email" name="email" class="form-control" required>
            </div>

            <div class="mb-3">
                <label>Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>

            <button class="btn btn-primary w-100">Signup</button>
        </form>

        <p class="text-center mt-3">
            Already have account? <a href="login.jsp">Login</a>
        </p>
    </div>
</div>

</body>
</html>

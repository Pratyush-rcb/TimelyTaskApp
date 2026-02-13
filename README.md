# TimelyTask ⏰
A Full Stack Task Management Web Application using **Jakarta Servlet, JSP, MySQL and Apache Tomcat**

---

## 🚀 Features

- User Signup & Login (Session Management)
- Add Tasks with Title, Description, Deadline, Priority
- View Tasks sorted by Deadline
- Mark Task as Completed (removes from DB)
- Email Reminder before 30 minutes of deadline
- Clean UI with JSP & CSS
- JDBC + MySQL integration
- GitHub version control

---

## 🛠️ Tech Stack

- Java (Jakarta Servlet)
- JSP
- MySQL
- Apache Tomcat 10
- JDBC
- Jakarta Mail API
- HTML, CSS

---

## 📂 Project Structure

```text
src/
 └── com.timelytask
      ├── servlet
      ├── db
      └── util

web/
 ├── dashboard.jsp
 ├── addTask.jsp
 ├── viewTasks.jsp
 └── WEB-INF/lib (mail jars)
```

---

## ⚙️ How It Works

1. User registers and logs in.
2. Session stores `userId`.
3. User adds tasks.
4. Tasks are stored with deadline & priority.
5. Tasks displayed sorted by deadline.
6. Checkbox marks task complete → deletes from DB.
7. On login, system checks tasks due within 30 mins and sends email reminder.

---

## 📧 Email Reminder

Uses Jakarta Mail API and Gmail App Password to send reminders automatically.

---

## 🧠 Learning Outcomes

- Session handling
- JDBC connectivity
- Servlet–JSP interaction
- Real-time email integration
- MVC pattern understanding
- Git & GitHub usage

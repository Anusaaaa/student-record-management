STUDENT RECORD MANAGEMENT SYSTEM — ONLINE DEMO PACKAGE

This package is prepared for deployment as a Java web service on Render.

FILES
- src/Main.java: Java backend
- web/index.html: HTML/CSS frontend
- Dockerfile: instructions for the hosting service

DEPLOYMENT OVERVIEW
1. Create/sign in to a GitHub account.
2. Create a new PUBLIC repository, for example: student-record-management.
3. Upload all files and folders from this package to the repository root.
   Make sure Dockerfile is at the top level.
4. Create/sign in to Render: https://render.com/
5. In Render choose New +, then Web Service.
6. Connect the GitHub repository.
7. Choose Docker as the runtime/environment.
8. Choose the Free instance plan and deploy.
9. When deployment finishes, Render gives a public URL ending in onrender.com.
10. Open that URL once to check the website. Put that exact URL in the PPT.

IMPORTANT
- The free Render service may sleep after 15 minutes without visitors. Open the link a few minutes before the presentation so it can wake up.
- This demo saves records in a text file on the server. Free hosting has temporary storage; records can disappear after a restart or sleep. Do not enter real/private student information. Use sample data for the presentation.
- The service may take about a minute to wake from sleep.
- The smart board needs internet and a browser.
- Do not put the localhost URL in the PPT. Use the public onrender.com URL generated after deployment.

JAVA CONCEPTS
Classes, main method, variables, arrays, loops, methods, if conditions, file handling, exception handling, and Java's built-in HTTP server.

FRONTEND/BACKEND
Frontend: HTML and CSS.
Backend: Java.
Storage: text file (temporary on free hosting).

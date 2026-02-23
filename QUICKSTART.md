# 🚀 QUICK START GUIDE

## Current Status ✅

- ✅ **ML Service** - Running on http://localhost:5000
- ✅ **Frontend** - Running on http://localhost:3000  
- ⏳ **Backend** - Needs to be started

## How to Start the Backend

### Option 1: Using Maven (if installed)
```bash
cd backend
mvn spring-boot:run
```

### Option 2: Using IDE (Recommended for beginners)

1. **Open IntelliJ IDEA / Eclipse / VS Code**
2. **Import** the `backend` folder as a **Maven project**
3. **Wait** for dependencies to download
4. **Run** `ResumeScreeningApplication.java`
5. Backend will start on **http://localhost:8080**

### Option 3: Using Spring Tool Suite (STS)
1. **File → Import → Maven → Existing Maven Projects**
2. Select the `backend` folder
3. Right-click on project → **Run As → Spring Boot App**

## Database Setup (MySQL)

Run this in **MySQL Workbench** or **MySQL Command Line**:

```sql
CREATE DATABASE IF NOT EXISTS resume_screening_db;
```

**Update credentials** in `backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

## Testing the Application

1. Open browser: http://localhost:3000
2. Go to "Create Job" tab → Create a job
3. Go to "Upload Resume" tab → Upload a resume (PDF/TXT)
4. Go to "Rankings" tab → Select job → See ranked candidates!

## Troubleshooting

### Frontend can't connect to backend
- Make sure backend is running on port 8080
- Check browser console for errors

### ML Service errors
- Already running ✅ on port 5000
- If stopped, run: `cd ml-service && python app.py`

### Database connection failed
- Check MySQL is running
- Verify username/password in application.properties
- Make sure database `resume_screening_db` exists

## Current Services Status

```
✅ ML Service:  http://localhost:5000  (Running)
✅ Frontend:    http://localhost:3000  (Running)
⏳ Backend:     http://localhost:8080  (Start this manually)
```

---

**Next Step:** Start the Spring Boot backend using one of the options above!

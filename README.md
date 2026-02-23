# 🎯 AI Resume Screening System

A full-stack intelligent resume shortlisting system built with **React.js**, **Spring Boot**, **MySQL**, and **Python ML Service**.

## 📋 Features

- ✅ Upload and parse resumes (PDF/TXT)
- ✅ AI-powered skill extraction
- ✅ Automatic experience and education detection
- ✅ Create and manage job descriptions
- ✅ Calculate matching scores using TF-IDF and ML
- ✅ Rank candidates from best to worst
- ✅ Predict best job role for candidates
- ✅ Beautiful React UI with real-time updates

## 🛠️ Technology Stack

- **Frontend:** React.js, Axios, CSS3
- **Backend:** Spring Boot 3.2.0, Java 17, Spring Data JPA
- **ML Service:** Python Flask, scikit-learn, NLTK
- **Database:** MySQL 8.0+

## 📦 Prerequisites

- Node.js (v16+)
- Java JDK 17
- Maven (v3.6+)
- Python (v3.8+)
- MySQL Server (v8.0+)

## 🚀 Quick Start

### 1. Database Setup
```bash
mysql -u root -p
CREATE DATABASE resume_screening_db;
```

### 2. Backend (Spring Boot)
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Runs on **http://localhost:8080**

### 3. ML Service (Python)
```bash
cd ml-service
python -m venv venv
venv\Scripts\activate  # Windows
pip install -r requirements.txt
python app.py
```
Runs on **http://localhost:5000**

### 4. Frontend (React)
```bash
npm install
npm start
```
Runs on **http://localhost:3000**

## 🎮 How to Use

1. **Create Job** → Enter job details and requirements
2. **Upload Resume** → Upload candidate resumes (PDF/TXT)
3. **View Rankings** → Select job and see ranked candidates!

## 🗄️ API Endpoints

**Candidates:** `/api/candidates/*`  
**Jobs:** `/api/jobs/*`  
**Scoring:** `/api/scoring/*`  
**ML Service:** `/api/analyze-resume`, `/api/match-resume`, `/api/predict-role`

## 📁 Project Structure

```
├── backend/          # Spring Boot backend
├── ml-service/       # Python ML service
├── src/              # React frontend
│   ├── components/   # UI components
│   └── services/     # API services
├── uploads/          # Resume storage
└── README.md
```

## 🐛 Troubleshooting

- **Backend:** Check MySQL is running, verify credentials in `application.properties`
- **ML Service:** Install requirements, download NLTK data
- **Frontend:** Ensure backend and ML service are running

## 🎓 Project Info

Full-stack AI application for recruitment demonstrating React, Spring Boot, MySQL, and ML integration.

---

**Created for college project | 2026**

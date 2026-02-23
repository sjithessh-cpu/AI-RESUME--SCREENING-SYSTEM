import React, { useState } from 'react';
import './App.css';
import UploadResume from './components/UploadResume';
import JobForm from './components/JobForm';
import ResumeRanking from './components/ResumeRanking';

function App() {
  const [activeTab, setActiveTab] = useState('upload');

  return (
    <div className="App">
      <header className="App-header">
        <h1>🎯 AI Resume Screening System</h1>
        <p className="subtitle">Intelligent Resume Shortlisting for Recruiters</p>
      </header>

      <nav className="nav-tabs">
        <button 
          className={activeTab === 'upload' ? 'active' : ''} 
          onClick={() => setActiveTab('upload')}
        >
          📤 Upload Resume
        </button>
        <button 
          className={activeTab === 'job' ? 'active' : ''} 
          onClick={() => setActiveTab('job')}
        >
          💼 Create Job
        </button>
        <button 
          className={activeTab === 'ranking' ? 'active' : ''} 
          onClick={() => setActiveTab('ranking')}
        >
          📊 Rankings
        </button>
      </nav>

      <main className="main-content">
        {activeTab === 'upload' && <UploadResume />}
        {activeTab === 'job' && <JobForm />}
        {activeTab === 'ranking' && <ResumeRanking />}
      </main>

      <footer className="App-footer">
        <p>AI Resume Screening System © 2026 | College Project</p>
      </footer>
    </div>
  );
}

export default App;

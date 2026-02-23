// Resume Ranking Component
import React, { useState, useEffect } from 'react';
import { getAllJobs, scoreAllResumes, getRankedResumes } from '../services/api';
import './ResumeRanking.css';

function ResumeRanking() {
  const [jobs, setJobs] = useState([]);
  const [selectedJob, setSelectedJob] = useState(null);
  const [rankedResumes, setRankedResumes] = useState([]);
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ type: '', text: '' });

  useEffect(() => {
    fetchJobs();
  }, []);

  const fetchJobs = async () => {
    try {
      const response = await getAllJobs();
      if (response.success) {
        setJobs(response.data);
      }
    } catch (error) {
      console.error('Error fetching jobs:', error);
    }
  };

  const handleJobSelect = async (jobId) => {
    setSelectedJob(jobId);
    setLoading(true);
    setMessage({ type: '', text: '' });

    try {
      // Try to get existing rankings first
      const response = await getRankedResumes(jobId);
      
      if (response.success && response.data.length > 0) {
        setRankedResumes(response.data);
        setMessage({ type: 'success', text: 'Rankings loaded successfully!' });
      } else {
        // If no rankings exist, score all resumes
        setMessage({ type: 'info', text: 'No rankings found. Scoring all resumes...' });
        await scoreAllResumesForJob(jobId);
      }
    } catch (error) {
      setMessage({ type: 'error', text: 'Error loading rankings' });
    } finally {
      setLoading(false);
    }
  };

  const scoreAllResumesForJob = async (jobId) => {
    setLoading(true);
    setMessage({ type: 'info', text: 'Scoring resumes... This may take a moment.' });

    try {
      const response = await scoreAllResumes(jobId);
      
      if (response.success) {
        setRankedResumes(response.data);
        setMessage({ type: 'success', text: 'All resumes scored successfully!' });
      } else {
        setMessage({ type: 'error', text: response.message });
      }
    } catch (error) {
      setMessage({ 
        type: 'error', 
        text: error.response?.data?.message || 'Error scoring resumes' 
      });
    } finally {
      setLoading(false);
    }
  };

  const getRecommendationClass = (recommendation) => {
    switch (recommendation) {
      case 'Highly Recommended':
        return 'highly-recommended';
      case 'Recommended':
        return 'recommended';
      case 'Maybe':
        return 'maybe';
      default:
        return 'not-suitable';
    }
  };

  return (
    <div className="ranking-container">
      <h2>Resume Ranking & Scoring</h2>

      <div className="job-selector">
        <label>Select Job Description:</label>
        <select 
          onChange={(e) => handleJobSelect(e.target.value)}
          value={selectedJob || ''}
        >
          <option value="">-- Select a Job --</option>
          {jobs.map((job) => (
            <option key={job.id} value={job.id}>
              {job.title}
            </option>
          ))}
        </select>
      </div>

      {message.text && (
        <div className={`message ${message.type}`}>
          {message.text}
        </div>
      )}

      {loading && (
        <div className="loading">
          <div className="spinner"></div>
          <p>Processing...</p>
        </div>
      )}

      {!loading && rankedResumes.length > 0 && (
        <div className="rankings-table-container">
          <h3>Ranked Candidates</h3>
          <table className="rankings-table">
            <thead>
              <tr>
                <th>Rank</th>
                <th>Name</th>
                <th>Email</th>
                <th>Match Score</th>
                <th>Skill Match</th>
                <th>Experience Match</th>
                <th>Predicted Role</th>
                <th>Recommendation</th>
              </tr>
            </thead>
            <tbody>
              {rankedResumes.map((resume, index) => (
                <tr key={resume.candidateId}>
                  <td className="rank">#{index + 1}</td>
                  <td>{resume.candidateName}</td>
                  <td>{resume.email || 'N/A'}</td>
                  <td className="score">
                    <div className="score-bar">
                      <div 
                        className="score-fill" 
                        style={{ width: `${resume.matchingScore}%` }}
                      ></div>
                      <span>{resume.matchingScore}%</span>
                    </div>
                  </td>
                  <td className="score-small">{resume.skillMatchScore}%</td>
                  <td className="score-small">{resume.experienceMatchScore}%</td>
                  <td>{resume.predictedRole || 'N/A'}</td>
                  <td>
                    <span className={`recommendation ${getRecommendationClass(resume.recommendation)}`}>
                      {resume.recommendation}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {!loading && selectedJob && rankedResumes.length === 0 && !message.text && (
        <div className="no-data">
          <p>No resumes available for ranking.</p>
          <p>Please upload some resumes first.</p>
        </div>
      )}
    </div>
  );
}

export default ResumeRanking;

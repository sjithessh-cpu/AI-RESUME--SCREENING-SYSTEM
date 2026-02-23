// Job Description Form Component
import React, { useState } from 'react';
import { createJob } from '../services/api';
import './JobForm.css';

function JobForm({ onJobCreated }) {
  const [formData, setFormData] = useState({
    title: '',
    description: '',
    requiredSkills: '',
    experienceRequired: 0,
  });
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ type: '', text: '' });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setMessage({ type: '', text: '' });

    try {
      const response = await createJob(formData);
      
      if (response.success) {
        setMessage({ type: 'success', text: '✓ Job created successfully!' });
        setFormData({
          title: '',
          description: '',
          requiredSkills: '',
          experienceRequired: 0,
        });
        if (onJobCreated) onJobCreated(response.data);
      } else {
        setMessage({ type: 'error', text: response.message });
      }
    } catch (error) {
      setMessage({ 
        type: 'error', 
        text: '✗ ' + (error.response?.data?.message || 'Error creating job')
      });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="job-form-container">
      <h2>📋 Create Job Description</h2>
      <form onSubmit={handleSubmit} className="job-form">
        <div className="form-group">
          <label>💼 Job Title *</label>
          <input
            type="text"
            name="title"
            value={formData.title}
            onChange={handleChange}
            required
            placeholder="e.g., Senior Software Engineer"
          />
        </div>

        <div className="form-group">
          <label>📝 Job Description *</label>
          <textarea
            name="description"
            value={formData.description}
            onChange={handleChange}
            required
            rows="6"
            placeholder="Enter detailed job description, responsibilities, and requirements..."
          />
        </div>

        <div className="form-group">
          <label>🛠️ Required Skills (comma-separated)</label>
          <input
            type="text"
            name="requiredSkills"
            value={formData.requiredSkills}
            onChange={handleChange}
            placeholder="e.g., Java, Spring Boot, MySQL, React"
          />
        </div>

        <div className="form-group">
          <label>⏱️ Experience Required (years)</label>
          <input
            type="number"
            name="experienceRequired"
            value={formData.experienceRequired}
            onChange={handleChange}
            min="0"
            max="30"
          />
        </div>

        {message.text && (
          <div className={`${message.type}-message`}>
            {message.text}
          </div>
        )}

        <button type="submit" disabled={loading} className="submit-btn">
          {loading ? '⏳ Creating...' : '✨ Create Job'}
        </button>
      </form>
    </div>
  );
}

export default JobForm;

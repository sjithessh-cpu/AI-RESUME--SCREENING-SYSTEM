// Upload Resume Component
import React, { useState } from 'react';
import { uploadResume } from '../services/api';
import './UploadResume.css';

function UploadResume({ onUploadSuccess }) {
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    phone: '',
    file: null,
  });
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ type: '', text: '' });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleFileChange = (e) => {
    setFormData({ ...formData, file: e.target.files[0] });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setMessage({ type: '', text: '' });

    try {
      const data = new FormData();
      data.append('name', formData.name);
      data.append('email', formData.email);
      data.append('phone', formData.phone);
      data.append('file', formData.file);

      const response = await uploadResume(data);
      
      if (response.success) {
        setMessage({ type: 'success', text: 'Resume uploaded successfully!' });
        setFormData({ name: '', email: '', phone: '', file: null });
        if (onUploadSuccess) onUploadSuccess();
      } else {
        setMessage({ type: 'error', text: response.message });
      }
    } catch (error) {
      setMessage({ 
        type: 'error', 
        text: error.response?.data?.message || 'Error uploading resume' 
      });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="upload-resume-container">
      <h2>📄 Upload Resume</h2>
      <form onSubmit={handleSubmit} className="upload-form">
        <div className="form-group">
          <label>👤 Name *</label>
          <input
            type="text"
            name="name"
            value={formData.name}
            onChange={handleChange}
            required
            placeholder="Enter candidate full name"
          />
        </div>

        <div className="form-group">
          <label>📧 Email</label>
          <input
            type="email"
            name="email"
            value={formData.email}
            onChange={handleChange}
            placeholder="candidate@email.com"
          />
        </div>

        <div className="form-group">
          <label>📞 Phone</label>
          <input
            type="tel"
            name="phone"
            value={formData.phone}
            onChange={handleChange}
            placeholder="+1 (555) 123-4567"
          />
        </div>

        <div className="form-group">
          <label>📎 Resume File (PDF or TXT) *</label>
          <input
            type="file"
            accept=".pdf,.txt"
            onChange={handleFileChange}
            required
          />
          {formData.file && (
            <span className="file-name">✓ {formData.file.name}</span>
          )}
        </div>

        {message.text && (
          <div className={`message ${message.type}`}>
            {message.text}
          </div>
        )}

        <button type="submit" disabled={loading} className="submit-btn">
          {loading ? '⏳ Uploading & Analyzing...' : '🚀 Upload & Analyze Resume'}
        </button>
      </form>
    </div>
  );
}

export default UploadResume;

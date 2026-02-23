// API Configuration and Service
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Candidate APIs
export const uploadResume = async (formData) => {
  const response = await axios.post(`${API_BASE_URL}/candidates/upload`, formData, {
    headers: {
      'Content-Type': 'multipart/form-data',
    },
  });
  return response.data;
};

export const getAllCandidates = async () => {
  const response = await api.get('/candidates');
  return response.data;
};

export const getCandidateById = async (id) => {
  const response = await api.get(`/candidates/${id}`);
  return response.data;
};

export const getResumeAnalysis = async (id) => {
  const response = await api.get(`/candidates/${id}/analysis`);
  return response.data;
};

// Job APIs
export const createJob = async (jobData) => {
  const response = await api.post('/jobs', jobData);
  return response.data;
};

export const getAllJobs = async () => {
  const response = await api.get('/jobs');
  return response.data;
};

export const getJobById = async (id) => {
  const response = await api.get(`/jobs/${id}`);
  return response.data;
};

export const updateJob = async (id, jobData) => {
  const response = await api.put(`/jobs/${id}`, jobData);
  return response.data;
};

export const deleteJob = async (id) => {
  const response = await api.delete(`/jobs/${id}`);
  return response.data;
};

// Scoring APIs
export const scoreResume = async (candidateId, jobId) => {
  const response = await api.post('/scoring/score', null, {
    params: { candidateId, jobId },
  });
  return response.data;
};

export const scoreAllResumes = async (jobId) => {
  const response = await api.post(`/scoring/score-all/${jobId}`);
  return response.data;
};

export const getRankedResumes = async (jobId) => {
  const response = await api.get(`/scoring/ranked/${jobId}`);
  return response.data;
};

export default api;

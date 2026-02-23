"""
ML Model for Resume Matching and Scoring
Uses TF-IDF and cosine similarity
"""

import numpy as np
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity
from sklearn.preprocessing import LabelEncoder
from sklearn.naive_bayes import MultinomialNB
import joblib
import os
from typing import Dict, List


class ResumeMLModel:
    """ML Model for resume analysis"""
    
    def __init__(self):
        self.tfidf_vectorizer = TfidfVectorizer(
            max_features=100,
            stop_words='english',
            ngram_range=(1, 2)
        )
        self.job_classifier = MultinomialNB()
        self.label_encoder = LabelEncoder()
        self.is_trained = False
        
        # Job roles for classification
        self.job_roles = [
            'Software Engineer',
            'Data Scientist',
            'Web Developer',
            'ML Engineer',
            'Backend Developer',
            'Frontend Developer',
            'Full Stack Developer',
            'DevOps Engineer',
            'Data Analyst'
        ]
    
    def calculate_matching_score(self, resume_text: str, job_description: str) -> Dict:
        """
        Calculate matching score between resume and job description
        
        Returns:
            Dictionary with matching scores
        """
        try:
            # Create TF-IDF vectors
            documents = [resume_text, job_description]
            tfidf_matrix = self.tfidf_vectorizer.fit_transform(documents)
            
            # Calculate cosine similarity
            similarity = cosine_similarity(tfidf_matrix[0:1], tfidf_matrix[1:2])[0][0]
            
            # Convert to percentage
            matching_score = round(similarity * 100, 2)
            
            # Calculate skill match
            skill_match = self._calculate_skill_match(resume_text, job_description)
            
            return {
                'matching_score': matching_score,
                'skill_match_score': skill_match,
                'similarity_coefficient': round(similarity, 4)
            }
        except Exception as e:
            print(f"Error calculating match score: {e}")
            return {
                'matching_score': 0.0,
                'skill_match_score': 0.0,
                'similarity_coefficient': 0.0
            }
    
    def _calculate_skill_match(self, resume_text: str, job_description: str) -> float:
        """Calculate skill-specific match score"""
        # Common skills to look for
        skills = [
            'python', 'java', 'javascript', 'react', 'angular', 'nodejs',
            'machine learning', 'deep learning', 'sql', 'aws', 'docker',
            'kubernetes', 'git', 'agile', 'scrum'
        ]
        
        resume_lower = resume_text.lower()
        job_lower = job_description.lower()
        
        required_skills = [skill for skill in skills if skill in job_lower]
        if not required_skills:
            return 75.0  # Default if no specific skills found
        
        matched_skills = [skill for skill in required_skills if skill in resume_lower]
        
        score = (len(matched_skills) / len(required_skills)) * 100
        return round(score, 2)
    
    def predict_job_role(self, resume_text: str) -> str:
        """
        Predict best job role based on resume content
        Simple keyword-based approach
        """
        resume_lower = resume_text.lower()
        
        # Keyword-based role prediction
        if any(word in resume_lower for word in ['data scientist', 'data science', 'machine learning', 'deep learning']):
            if 'engineer' in resume_lower:
                return 'ML Engineer'
            return 'Data Scientist'
        elif any(word in resume_lower for word in ['data analyst', 'analytics', 'tableau', 'power bi']):
            return 'Data Analyst'
        elif any(word in resume_lower for word in ['react', 'angular', 'vue', 'frontend']):
            return 'Frontend Developer'
        elif any(word in resume_lower for word in ['backend', 'api', 'database', 'server']):
            return 'Backend Developer'
        elif any(word in resume_lower for word in ['full stack', 'fullstack']):
            return 'Full Stack Developer'
        elif any(word in resume_lower for word in ['devops', 'kubernetes', 'ci/cd', 'jenkins']):
            return 'DevOps Engineer'
        elif any(word in resume_lower for word in ['web develop', 'html', 'css', 'javascript']):
            return 'Web Developer'
        else:
            return 'Software Engineer'
    
    def train_model(self, resumes: List[str], labels: List[str]):
        """
        Train the job classification model
        (For demonstration - requires training data)
        """
        try:
            # Encode labels
            encoded_labels = self.label_encoder.fit_transform(labels)
            
            # Create TF-IDF features
            X = self.tfidf_vectorizer.fit_transform(resumes)
            
            # Train classifier
            self.job_classifier.fit(X, encoded_labels)
            
            self.is_trained = True
            
            # Save model
            self.save_model()
            
            return True
        except Exception as e:
            print(f"Error training model: {e}")
            return False
    
    def save_model(self, path='models/'):
        """Save trained model"""
        os.makedirs(path, exist_ok=True)
        joblib.dump(self.tfidf_vectorizer, f'{path}tfidf_vectorizer.pkl')
        joblib.dump(self.job_classifier, f'{path}job_classifier.pkl')
        joblib.dump(self.label_encoder, f'{path}label_encoder.pkl')
    
    def load_model(self, path='models/'):
        """Load trained model"""
        try:
            self.tfidf_vectorizer = joblib.load(f'{path}tfidf_vectorizer.pkl')
            self.job_classifier = joblib.load(f'{path}job_classifier.pkl')
            self.label_encoder = joblib.load(f'{path}label_encoder.pkl')
            self.is_trained = True
            return True
        except:
            return False

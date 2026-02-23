"""
Resume Parser for ML Service
Extracts text and information from resumes
"""

import re
import PyPDF2
import pdfplumber
from typing import Dict, List
import nltk

# Download NLTK data
try:
    nltk.data.find('tokenizers/punkt')
except LookupError:
    nltk.download('punkt')
    nltk.download('stopwords')


class ResumeParser:
    """Parse resumes and extract information"""
    
    def __init__(self):
        # Common skill keywords
        self.skills_keywords = {
            'python', 'java', 'javascript', 'c++', 'c#', 'sql', 'html', 'css', 
            'react', 'angular', 'nodejs', 'django', 'flask', 'spring boot',
            'machine learning', 'deep learning', 'nlp', 'tensorflow', 'pytorch',
            'scikit-learn', 'pandas', 'numpy', 'git', 'docker', 'kubernetes',
            'aws', 'azure', 'gcp', 'mysql', 'postgresql', 'mongodb',
            'rest api', 'microservices', 'agile', 'scrum'
        }
        
        # Education keywords
        self.education_keywords = {
            'bachelor', 'master', 'phd', 'b.tech', 'm.tech', 'mba', 'bca', 'mca',
            'engineering', 'computer science', 'information technology',
            'university', 'college', 'degree', 'diploma'
        }
    
    def extract_text_from_pdf(self, pdf_path: str) -> str:
        """Extract text from PDF"""
        text = ""
        try:
            with pdfplumber.open(pdf_path) as pdf:
                for page in pdf.pages:
                    page_text = page.extract_text()
                    if page_text:
                        text += page_text + "\n"
        except:
            try:
                with open(pdf_path, 'rb') as file:
                    pdf_reader = PyPDF2.PdfReader(file)
                    for page in pdf_reader.pages:
                        text += page.extract_text() + "\n"
            except Exception as e:
                print(f"Error extracting PDF: {e}")
        return text
    
    def extract_text_from_txt(self, txt_path: str) -> str:
        """Extract text from text file"""
        try:
            with open(txt_path, 'r', encoding='utf-8') as file:
                return file.read()
        except:
            return ""
    
    def extract_skills(self, text: str) -> List[str]:
        """Extract skills from text"""
        text_lower = text.lower()
        found_skills = []
        for skill in self.skills_keywords:
            if skill in text_lower:
                found_skills.append(skill)
        return found_skills
    
    def extract_education(self, text: str) -> List[str]:
        """Extract education information"""
        text_lower = text.lower()
        found_education = []
        for edu in self.education_keywords:
            if edu in text_lower:
                found_education.append(edu)
        return found_education
    
    def extract_experience_years(self, text: str) -> int:
        """Extract years of experience"""
        patterns = [
            r'(\d+)\+?\s*years?\s+(?:of\s+)?experience',
            r'experience\s+of\s+(\d+)\+?\s*years?',
            r'(\d+)\+?\s*years?\s+in',
        ]
        years = []
        for pattern in patterns:
            matches = re.findall(pattern, text.lower())
            years.extend([int(m) for m in matches])
        return max(years) if years else 0
    
    def parse_resume(self, file_path: str) -> Dict:
        """Parse resume and extract information"""
        # Extract text
        if file_path.lower().endswith('.pdf'):
            text = self.extract_text_from_pdf(file_path)
        else:
            text = self.extract_text_from_txt(file_path)
        
        # Extract information
        result = {
            'extracted_text': text,
            'skills': ', '.join(self.extract_skills(text)),
            'education': ', '.join(self.extract_education(text)),
            'experience_years': self.extract_experience_years(text)
        }
        
        return result

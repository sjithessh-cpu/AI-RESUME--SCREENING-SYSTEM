"""
Flask API for ML Service
Provides REST endpoints for resume analysis
"""

from flask import Flask, request, jsonify
from flask_cors import CORS
from resume_parser import ResumeParser
from ml_model import ResumeMLModel
import os
from werkzeug.utils import secure_filename

app = Flask(__name__)
CORS(app)

# Configuration
UPLOAD_FOLDER = 'temp_uploads'
ALLOWED_EXTENSIONS = {'pdf', 'txt'}

os.makedirs(UPLOAD_FOLDER, exist_ok=True)

# Initialize components
parser = ResumeParser()
ml_model = ResumeMLModel()

# Try to load pre-trained model
ml_model.load_model()


def allowed_file(filename):
    """Check if file extension is allowed"""
    return '.' in filename and filename.rsplit('.', 1)[1].lower() in ALLOWED_EXTENSIONS


@app.route('/api/health', methods=['GET'])
def health_check():
    """Health check endpoint"""
    return jsonify({
        'status': 'healthy',
        'service': 'ML Service',
        'version': '1.0.0'
    })


@app.route('/api/analyze-resume', methods=['POST'])
def analyze_resume():
    """
    Analyze uploaded resume
    Extracts text, skills, education, and experience
    """
    try:
        # Check if file is present
        if 'file' not in request.files:
            return jsonify({'error': 'No file provided'}), 400
        
        file = request.files['file']
        
        if file.filename == '':
            return jsonify({'error': 'No file selected'}), 400
        
        if file and allowed_file(file.filename):
            # Save file temporarily
            filename = secure_filename(file.filename)
            filepath = os.path.join(UPLOAD_FOLDER, filename)
            file.save(filepath)
            
            # Parse resume
            result = parser.parse_resume(filepath)
            
            # Clean up
            os.remove(filepath)
            
            return jsonify(result)
        else:
            return jsonify({'error': 'Invalid file type. Use PDF or TXT'}), 400
            
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/match-resume', methods=['POST'])
def match_resume():
    """
    Calculate matching score between resume and job description
    """
    try:
        data = request.get_json()
        
        if not data or 'resume_text' not in data or 'job_description' not in data:
            return jsonify({'error': 'Missing resume_text or job_description'}), 400
        
        resume_text = data['resume_text']
        job_description = data['job_description']
        
        # Calculate matching score
        scores = ml_model.calculate_matching_score(resume_text, job_description)
        
        return jsonify(scores)
        
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/predict-role', methods=['POST'])
def predict_role():
    """
    Predict best job role for resume
    """
    try:
        data = request.get_json()
        
        if not data or 'resume_text' not in data:
            return jsonify({'error': 'Missing resume_text'}), 400
        
        resume_text = data['resume_text']
        
        # Predict role
        predicted_role = ml_model.predict_job_role(resume_text)
        
        return jsonify({'predicted_role': predicted_role})
        
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/bulk-analyze', methods=['POST'])
def bulk_analyze():
    """
    Analyze multiple resumes at once
    """
    try:
        files = request.files.getlist('files')
        
        if not files:
            return jsonify({'error': 'No files provided'}), 400
        
        results = []
        
        for file in files:
            if file and allowed_file(file.filename):
                filename = secure_filename(file.filename)
                filepath = os.path.join(UPLOAD_FOLDER, filename)
                file.save(filepath)
                
                # Parse resume
                result = parser.parse_resume(filepath)
                result['filename'] = filename
                results.append(result)
                
                # Clean up
                os.remove(filepath)
        
        return jsonify({'results': results})
        
    except Exception as e:
        return jsonify({'error': str(e)}), 500


if __name__ == '__main__':
    print("=" * 50)
    print("ML Service Starting...")
    print("API running on: http://localhost:5000")
    print("Endpoints:")
    print("  - POST /api/analyze-resume")
    print("  - POST /api/match-resume")
    print("  - POST /api/predict-role")
    print("  - POST /api/bulk-analyze")
    print("=" * 50)
    
    app.run(host='0.0.0.0', port=5000, debug=False)

🤖 AI Resume Analyzer

A Spring Boot REST API that analyzes resume text against a job description and returns a match percentage with feedback.

🚀 Tech Stack
	•	Java 17
	•	Spring Boot
	•	Spring Validation
	•	REST APIs

📌 Features
	•	Resume and job description comparison
	•	Match percentage calculation
	•	Feedback generation
	•	Clean layered architecture

🧪 API Endpoint

POST /api/resume/analyze

Request Body:
{
  "candidateName": "Karan Bisht",
  "email": "karan@example.com",
  "resumeText": "Java Spring Boot MySQL REST API Hibernate",
  "jobDescription": "Java Spring Boot Developer with MySQL experience"
}

Response:
{
  "candidateName": "Karan Bisht",
  "email": "karan@example.com",
  "matchPercentage": 57,
  "feedback": "Moderate match. Improve skill alignment."
}

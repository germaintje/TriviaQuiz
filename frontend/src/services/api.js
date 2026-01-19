import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

export const triviaApi = {
    // Get questions
    getQuestions() {
        return axios.get(`${API_BASE_URL}/questions`)
    },

    // Check answers
    checkAnswers(answers) {
        return axios.post(`${API_BASE_URL}/checkanswers`, answers)
    }
}

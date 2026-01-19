<template>
  <div class="min-h-screen bg-white">
    <!-- Start Screen -->
    <StartScreen
        v-if="gameState === 'start'"
        @start="startGame"
        :totalQuestions="10"
    />

    <!-- Loading -->
    <div v-else-if="gameState === 'loading'" class="min-h-screen flex items-center justify-center">
      <div class="text-gray-600 text-2xl">Loading...</div>
    </div>

    <!-- Playing -->
    <div v-else-if="gameState === 'playing'" class="min-h-screen flex items-center justify-center px-8">
      <div class="w-full max-w-4xl">
        <QuestionCard
            :question="questions[currentQuestionIndex]"
            :questionNumber="currentQuestionIndex + 1"
            :totalQuestions="questions.length"
            :selectedAnswer="userAnswers[currentQuestionIndex]"
            :isFirstQuestion="currentQuestionIndex === 0"
            :isLastQuestion="currentQuestionIndex === questions.length - 1"
            @answer="selectAnswer"
            @next="nextQuestion"
            @previous="previousQuestion"
            @submit="submitAnswers"
        />
      </div>
    </div>

    <!-- Results -->
    <div v-else-if="gameState === 'results'" class="min-h-screen py-16 px-8">
      <div class="w-full max-w-4xl mx-auto">
        <ResultsScreen
            :results="results"
            :questions="questions"
            :userAnswers="userAnswers"
            @playAgain="resetGame"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { triviaApi } from '../services/api'
import StartScreen from '../components/StartScreen.vue'
import QuestionCard from '../components/QuestionCard.vue'
import ResultsScreen from '../components/ResultsScreen.vue'

const gameState = ref('start')
const questions = ref([])
const currentQuestionIndex = ref(0)
const userAnswers = ref([]) // Nu: [null, 2, null, 1, ...] (index = vraag, waarde = antwoord)
const results = ref(null)

async function startGame() {
  try {
    gameState.value = 'loading'
    const response = await triviaApi.getQuestions()
    questions.value = response.data

    // Initialiseer lege antwoorden array
    userAnswers.value = new Array(response.data.length).fill(null)

    currentQuestionIndex.value = 0
    gameState.value = 'playing'
  } catch (error) {
    console.error('Error fetching questions:', error)
    alert('Failed to load questions. Please try again.')
    gameState.value = 'start'
  }
}

function selectAnswer(answerIndex) {
  // Sla antwoord op bij huidige vraag index
  userAnswers.value[currentQuestionIndex.value] = answerIndex
}

function nextQuestion() {
  if (currentQuestionIndex.value < questions.value.length - 1) {
    currentQuestionIndex.value++
  }
}

function previousQuestion() {
  if (currentQuestionIndex.value > 0) {
    currentQuestionIndex.value--
  }
}

async function submitAnswers() {
  const unanswered = userAnswers.value.filter(a => a === null).length
  if (unanswered > 0) {
    alert(`Please answer all questions. You have ${unanswered} unanswered.`)
    return
  }

  try {
    gameState.value = 'loading'

    const answers = userAnswers.value
        .map((answer, index) => ({
          questionIndex: index,
          selectedAnswer: answer
        }))
        .filter(a => a.selectedAnswer !== null)

    const response = await triviaApi.checkAnswers(answers)
    results.value = response.data
    gameState.value = 'results'
  } catch (error) {
    console.error('Error submitting answers:', error)
    alert('Failed to submit answers. Please try again.')
    gameState.value = 'playing'
  }
}

function resetGame() {
  gameState.value = 'start'
  questions.value = []
  currentQuestionIndex.value = 0
  userAnswers.value = []
  results.value = null
}
</script>

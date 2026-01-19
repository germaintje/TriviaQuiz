<template>
  <div>
    <!-- Progress -->
    <div class="mb-12">
      <p class="text-sm text-gray-500 mb-2">
        Question {{ questionNumber }} of {{ totalQuestions }}
      </p>
      <div class="w-full bg-gray-200 rounded-full h-2">
        <div
            class="bg-blue-500 h-2 rounded-full transition-all"
            :style="{ width: `${(questionNumber / totalQuestions) * 100}%` }"
        ></div>
      </div>
    </div>

    <!-- Question -->
    <h2 class="text-3xl font-semibold text-gray-900 mb-12" v-html="question.question"></h2>

    <!-- Answers -->
    <div class="space-y-4 mb-12">
      <button
          v-for="(answer, index) in question.answers"
          :key="index"
          @click="$emit('answer', index)"
          class="w-full border-2 font-medium text-lg py-4 px-6 rounded-lg transition-all text-left"
          :class="selectedAnswer === index
            ? 'bg-blue-500 border-blue-500 text-white'
            : 'bg-white border-gray-200 hover:border-blue-500 hover:bg-blue-50 text-gray-900'"
          v-html="answer"
      ></button>
    </div>

    <!-- Navigation Buttons -->
    <div class="flex justify-between items-center gap-4">
      <!-- Previous Button -->
      <button
          v-if="!isFirstQuestion"
          @click="$emit('previous')"
          class="px-6 py-3 bg-gray-200 hover:bg-gray-300 text-gray-700 font-semibold rounded-lg transition-colors"
      >
        ← Previous
      </button>
      <div v-else></div>

      <!-- Next or Submit Button -->
      <button
          v-if="!isLastQuestion"
          @click="$emit('next')"
          :disabled="selectedAnswer === null"
          class="px-6 py-3 font-semibold rounded-lg transition-colors"
          :class="selectedAnswer === null
            ? 'bg-gray-300 text-gray-500 cursor-not-allowed'
            : 'bg-blue-500 hover:bg-blue-600 text-white'"
      >
        Next →
      </button>
      <button
          v-else
          @click="$emit('submit')"
          :disabled="selectedAnswer === null"
          class="px-8 py-3 font-bold rounded-lg transition-colors"
          :class="selectedAnswer === null
            ? 'bg-gray-300 text-gray-500 cursor-not-allowed'
            : 'bg-green-500 hover:bg-green-600 text-white'"
      >
        Submit Quiz
      </button>
    </div>
  </div>
</template>

<script setup>
defineProps({
  question: Object,
  questionNumber: Number,
  totalQuestions: Number,
  selectedAnswer: Number, // null = niet beantwoord
  isFirstQuestion: Boolean,
  isLastQuestion: Boolean
})

defineEmits(['answer', 'next', 'previous', 'submit'])
</script>

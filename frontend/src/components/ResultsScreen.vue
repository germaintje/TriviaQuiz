<template>
  <div>
    <!-- Score -->
    <div class="text-center mb-16">
      <h1 class="text-5xl font-bold text-gray-900 mb-4">
        Your Score
      </h1>
      <p class="text-6xl font-bold text-blue-500">
        {{ results.score }}/{{ results.total }}
      </p>
      <p class="text-xl text-gray-600 mt-4">
        {{ Math.round((results.score / results.total) * 100) }}% correct
      </p>
    </div>

    <!-- Results List -->
    <div class="space-y-6 mb-12">
      <div
          v-for="(result, index) in results.results"
          :key="index"
          class="border-2 rounded-lg p-6"
          :class="result.correct ? 'border-green-500 bg-green-50' : 'border-red-500 bg-red-50'"
      >
        <div class="flex items-start gap-4">
          <div class="text-2xl">
            {{ result.correct ? '✓' : '✗' }}
          </div>
          <div class="flex-1">
            <p class="font-semibold text-gray-900 mb-2" v-html="questions[result.questionIndex].question"></p>
            <p class="text-gray-700">
              <span class="font-medium">Your answer:</span>
              <span v-html="result.selectedAnswer"></span>
            </p>
            <p v-if="!result.correct" class="text-gray-700">
              <span class="font-medium">Correct answer:</span>
              <span v-html="result.correctAnswer"></span>
            </p>
          </div>
        </div>
      </div>
    </div>

    <!-- Play Again -->
    <div class="text-center">
      <button
          @click="$emit('playAgain')"
          class="bg-green-500 hover:bg-green-600 text-white font-semibold text-xl py-4 px-12 rounded-full transition-colors shadow-lg"
      >
        Play Again
      </button>
    </div>
  </div>
</template>

<script setup>
defineProps({
  results: Object,
  questions: Array,
  userAnswers: Array
})

defineEmits(['playAgain'])
</script>

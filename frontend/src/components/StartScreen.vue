<template>
  <div class="min-h-screen flex items-center justify-center">
    <div class="text-center max-w-2xl mx-auto px-8">
      <h1 class="text-7xl md:text-8xl font-bold text-gray-900 mb-6">
        Trivia Quiz
      </h1>
      <p class="text-2xl md:text-3xl text-gray-600 mb-20">
        Answer 10 questions and test your knowledge
      </p>

      <button
          @click="$emit('start')"
          class="bg-green-500 hover:bg-green-600 text-white font-bold text-2xl py-6 px-20 rounded-full transition-all hover:scale-105 shadow-xl"
      >
        Start Quiz
      </button>
    </div>
  </div>
</template>

<script setup>
defineEmits(['start'])
</script>

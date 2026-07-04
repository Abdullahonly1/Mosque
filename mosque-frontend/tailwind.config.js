/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  darkMode: 'class', // dark mode support (যদি চাও)
  theme: {
    extend: {
      // Islamic Theme Colors
      colors: {
        'islamic-green': {
          50: '#ecfdf5',
          100: '#d1fae5',
          200: '#a7f3d0',
          300: '#6ee7b7',
          400: '#34d399',
          500: '#10b981',   // Primary emerald green
          600: '#059669',
          700: '#047857',
          800: '#065f46',
          900: '#064e3b',
          950: '#022c22',
        },
        'islamic-gold': {
          50: '#fffbeb',
          100: '#fef3c7',
          200: '#fde68a',
          300: '#fcd34d',
          400: '#fbbf24',
          500: '#d4af37',   // Main gold
          600: '#b45309',
          700: '#92400e',
          800: '#78350f',
          900: '#451a03',
        },
        'deep-navy': {
          900: '#0f172a',
          950: '#020617',
        },
        'soft-beige': '#f5f5f4',
        'text-light': '#e2e8f0',
        'text-muted': '#94a3b8',
      },

      // Fonts
      fontFamily: {
        sans: ['Inter', 'system-ui', 'sans-serif'],
        heading: ['Playfair Display', 'serif'],
        arabic: ['Amiri', 'Traditional Arabic', 'serif'], // Quran/Arabic text
        urdu: ['Noto Nastaliq Urdu', 'serif'], // Urdu text support
      },

      // Custom Shadows
      boxShadow: {
        'islamic-sm': '0 4px 15px -5px rgba(16, 185, 129, 0.15)',
        'islamic': '0 10px 25px -5px rgba(16, 185, 129, 0.25)',
        'islamic-lg': '0 20px 50px -12px rgba(16, 185, 129, 0.4)',
        'glow-green': '0 0 25px rgba(16, 185, 129, 0.5)',
        'glow-gold': '0 0 25px rgba(212, 175, 55, 0.4)',
      },

      // Animations
      animation: {
        'fade-in': 'fadeIn 0.8s ease-out forwards',
        'fade-in-up': 'fadeInUp 0.8s ease-out forwards',
        'pulse-slow': 'pulse 4s cubic-bezier(0.4, 0, 0.6, 1) infinite',
        'scale-in': 'scaleIn 0.5s ease-out forwards',
      },

      keyframes: {
        fadeIn: {
          '0%': { opacity: '0' },
          '100%': { opacity: '1' },
        },
        fadeInUp: {
          '0%': { opacity: '0', transform: 'translateY(20px)' },
          '100%': { opacity: '1', transform: 'translateY(0)' },
        },
        scaleIn: {
          '0%': { transform: 'scale(0.95)', opacity: '0' },
          '100%': { transform: 'scale(1)', opacity: '1' },
        },
      },

      // Spacing & Border Radius
      spacing: {
        '18': '4.5rem',
        '22': '5.5rem',
      },
      borderRadius: {
        '4xl': '2rem',
        '5xl': '3rem',
      },

      // Transitions
      transitionProperty: {
        'height': 'height',
        'spacing': 'margin, padding',
      },
    },
  },
  plugins: [
    // Optional plugins (যদি npm install করে থাকো তাহলে যোগ করো)
    // require('@tailwindcss/typography'),
    // require('@tailwindcss/forms'),
  ],
}
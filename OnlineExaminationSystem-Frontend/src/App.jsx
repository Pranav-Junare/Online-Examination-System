import { useState } from 'react'
import AuthForm from './components/AuthForm'
import Dashboard from './components/Dashboard'
import ExamForm from './components/ExamForm'
import Result from './components/Result'
import { request } from './services/api'
import './App.css'

function App() {
  // These values are shared by more than one screen, so they live here.
  const [page, setPage] = useState('auth')
  const [message, setMessage] = useState('')
  const [isLoading, setIsLoading] = useState(false)
  const [questions, setQuestions] = useState([])
  const [answers, setAnswers] = useState([])

  // Sign in or create an account using the selected account type.
  async function handleAuth({ role, mode, form }) {
    setIsLoading(true)
    setMessage('')

    let accountDetails

    if (role === 'admin') {
      accountDetails = {
        adminName: form.name,
        adminEmail: form.email,
        adminPassword: form.password,
      }
    } else {
      accountDetails = {
        userName: form.name,
        userEmail: form.email,
        userPassword: form.password,
      }
    }

    try {
      const responseMessage = await request(
        `/auth/${role}/${mode}`,
        'POST',
        JSON.stringify(accountDetails),
      )

      setMessage(responseMessage)

      // Students go to the dashboard after authentication. Admin routes only
      // provide sign-in and sign-up in the current backend.
      if (role === 'user') {
        setPage('dashboard')
        await loadDashboard()
      }
    } catch (error) {
      setMessage(error.message)
    } finally {
      setIsLoading(false)
    }
  }

  // Ask the backend for the student's name and latest exam score.
  async function loadDashboard() {
    try {
      const dashboardMessage = await request('/dashboard/infoAbtUser')
      setMessage(dashboardMessage)
    } catch (error) {
      setMessage(error.message)
    }
  }

  // Check exam eligibility, then load questions for the exam screen.
  async function startTest() {
    setIsLoading(true)
    setMessage('')

    try {
      const eligibilityMessage = await request('/dashboard/takeTest', 'POST')
      const questionResponse = await request('/questionsDisplay')

      let examQuestions = []
      if (Array.isArray(questionResponse)) {
        examQuestions = questionResponse
      }

      setQuestions(examQuestions)
      setAnswers(examQuestions.map(() => ''))
      setMessage(eligibilityMessage)
      setPage('test')
    } catch (error) {
      setMessage(error.message)
    } finally {
      setIsLoading(false)
    }
  }

  // Save the student's selected option for one question.
  function selectAnswer(questionIndex, selectedOption) {
    const updatedAnswers = answers.map((currentAnswer, index) => {
      if (index === questionIndex) {
        return selectedOption
      }

      return currentAnswer
    })

    setAnswers(updatedAnswers)
  }

  // Send the completed answers and display the score returned by Spring.
  async function submitTest(event) {
    event.preventDefault()
    setIsLoading(true)

    try {
      const resultMessage = await request(
        '/submit',
        'POST',
        JSON.stringify(answers),
      )

      setMessage(resultMessage)
      setPage('result')
    } catch (error) {
      setMessage(error.message)
    } finally {
      setIsLoading(false)
    }
  }

  // Clear the exam data and return to the sign-in screen.
  function signOut() {
    setPage('auth')
    setMessage('')
    setQuestions([])
    setAnswers([])
  }

  // Show one screen at a time and pass it the values and actions it needs.
  return (
    <main>
      <h1>Online Examination System</h1>

      {page === 'auth' && (
        <AuthForm
          onSubmit={handleAuth}
          busy={isLoading}
          message={message}
        />
      )}

      {page === 'dashboard' && (
        <Dashboard
          message={message}
          busy={isLoading}
          onStart={startTest}
          onSignOut={signOut}
        />
      )}

      {page === 'test' && (
        <ExamForm
          questions={questions}
          answers={answers}
          busy={isLoading}
          onSubmit={submitTest}
          onAnswer={selectAnswer}
        />
      )}

      {page === 'result' && (
        <Result
          message={message}
          onRefresh={loadDashboard}
          onSignOut={signOut}
        />
      )}
    </main>
  )
}

export default App

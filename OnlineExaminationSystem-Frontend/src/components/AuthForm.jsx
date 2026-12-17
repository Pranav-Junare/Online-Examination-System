import { useState } from 'react'

function AuthForm({ onSubmit, busy, message }) {
  // Form choices and text fields are local because only this component uses them.
  const [role, setRole] = useState('user')
  const [mode, setMode] = useState('login')
  const [form, setForm] = useState({ name: '', email: '', password: '' })

  function updateField(field, value) {
    // Copy the existing object, then replace only the field that changed.
    setForm(currentForm => ({ ...currentForm, [field]: value }))
  }

  function handleSubmit(event) {
    // Prevent a browser page reload and pass the form data to the app.
    event.preventDefault()
    onSubmit({ role, mode, form })
  }

  return (
    <>
      <form onSubmit={handleSubmit}>
        <fieldset>
          <legend>Account</legend>

          <label>
            Account type
            <select
              value={role}
              onChange={event => setRole(event.target.value)}
            >
              <option value="user">Student</option>
              <option value="admin">Admin</option>
            </select>
          </label>

          <label>
            Action
            <select
              value={mode}
              onChange={event => setMode(event.target.value)}
            >
              <option value="login">Sign in</option>
              <option value="signup">Create account</option>
            </select>
          </label>

          {mode === 'signup' && (
            <label>
              Name
              <input
                required
                value={form.name}
                onChange={event => updateField('name', event.target.value)}
              />
            </label>
          )}

          <label>
            Email
            <input
              type="email"
              required
              value={form.email}
              onChange={event => updateField('email', event.target.value)}
            />
          </label>

          <label>
            Password
            <input
              type="password"
              required
              value={form.password}
              onChange={event => updateField('password', event.target.value)}
            />
          </label>

          <button disabled={busy}>
            {busy ? 'Please wait…' : mode === 'login' ? 'Sign in' : 'Create account'}
          </button>
        </fieldset>
      </form>
      {message && <p role="status">{message}</p>}
    </>
  )
}

export default AuthForm

// Override this value with VITE_API_URL when the backend runs elsewhere.
const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

// Send a request to Spring and preserve the session cookie between calls.
// Use the default GET method for requests that only read information.
export async function request(path, method = 'GET', body = null) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: method,
    credentials: 'include',
    headers: {
      'Content-Type': 'application/json',
    },
    body: body,
  })

  const responseText = await response.text()

  if (!response.ok) {
    throw new Error(responseText || `Request failed (${response.status})`)
  }

  if (!responseText) {
    return null
  }

  // Endpoints may return either plain text or JSON.
  try {
    return JSON.parse(responseText)
  } catch {
    return responseText
  }
}

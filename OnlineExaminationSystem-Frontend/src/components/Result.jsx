function Result({ message, onRefresh, onSignOut }) {
  // Show the submission response and offer dashboard or sign-out actions.
  return (
    <section>
      <h2>Result</h2>
      <p>{message}</p>
      <button onClick={onRefresh}>Refresh dashboard</button>{' '}
      <button onClick={onSignOut}>Sign out</button>
    </section>
  )
}

export default Result

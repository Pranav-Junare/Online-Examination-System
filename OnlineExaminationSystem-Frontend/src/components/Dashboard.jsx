function Dashboard({ message, busy, onStart, onSignOut }) {
  // The app supplies the latest account information and dashboard actions.
  return (
    <section>
      <h2>Student dashboard</h2>
      <p>{message}</p>
      <button onClick={onStart} disabled={busy}>Take examination</button>{' '}
      <button onClick={onSignOut}>Sign out</button>
    </section>
  )
}

export default Dashboard

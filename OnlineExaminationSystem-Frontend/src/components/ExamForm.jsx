const OPTION_LETTERS = ['A', 'B', 'C', 'D']

function ExamForm({ questions, answers, onAnswer, onSubmit, busy }) {
  // Each question shares a radio group so only one option can be selected.
  return (
    <form onSubmit={onSubmit}>
      <h2>Examination</h2>

      {questions.map((question, index) => (
        <fieldset key={question.questionId ?? index}>
          <legend>Question {index + 1}</legend>
          <p>{question.questionParagraph ?? question.questionPassage}</p>

          {OPTION_LETTERS.map(letter => (
            <label className="choice" key={letter}>
              <input
                type="radio"
                name={`question-${index}`}
                required
                checked={answers[index] === letter}
                onChange={() => onAnswer(index, letter)}
              />
              {' '}{letter}. {question[`questionOption${letter}`]}
            </label>
          ))}
        </fieldset>
      ))}

      <button disabled={busy || questions.length === 0}>
        Submit examination
      </button>
    </form>
  )
}

export default ExamForm

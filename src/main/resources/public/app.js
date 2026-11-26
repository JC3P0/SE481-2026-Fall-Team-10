const form = document.getElementById("ask-form");
const questionInput = document.getElementById("question");
const ball = document.getElementById("ball");
const triangle = document.getElementById("triangle");
const answerText = document.getElementById("answer");
const errorText = document.getElementById("error");

// Start with the classic "8" showing.
triangle.classList.add("idle");

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    errorText.hidden = true;

    const question = questionInput.value.trim();
    if (!question) {
        showError("Ask a yes-or-no question first.");
        return;
    }

    // Shake the ball and hide the old answer.
    triangle.classList.add("hidden");
    ball.classList.remove("shaking");
    void ball.offsetWidth; // restart the animation
    ball.classList.add("shaking");

    try {
        const response = await fetch("/api/ask?question=" + encodeURIComponent(question));
        if (!response.ok) {
            throw new Error("The Magic 8 Ball is cloudy (HTTP " + response.status + ").");
        }
        const data = await response.json();
        setTimeout(() => showAnswer(data.answer), 600);
    } catch (err) {
        showError(err.message);
    }
});

function showAnswer(text) {
    triangle.classList.remove("idle");
    answerText.textContent = text;
    triangle.classList.remove("hidden");
}

function showError(message) {
    errorText.textContent = message;
    errorText.hidden = false;
}

// Show which build is running (Jenkins will set this later).
fetch("/api/version")
    .then((response) => response.json())
    .then((data) => { document.getElementById("build").textContent = data.build; })
    .catch(() => { document.getElementById("build").textContent = "unknown"; });

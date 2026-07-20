const scoreEl = document.getElementById('score');
const attemptsEl = document.getElementById('attempts');
const messageEl = document.getElementById('message');
const guessInput = document.getElementById('guessInput');
const guessBtn = document.getElementById('guessBtn');
const guessArea = document.getElementById('guessArea');
const playAgainBtn = document.getElementById('playAgainBtn');

function bump(el) {
    el.classList.remove('bump');
    void el.offsetWidth; // restart animation
    el.classList.add('bump');
}

function updateStats(score, attemptsLeft) {
    scoreEl.textContent = score;
    attemptsEl.textContent = attemptsLeft;
    bump(scoreEl);
    bump(attemptsEl);
}

function showMessage(text, type) {
    messageEl.textContent = text;
    messageEl.classList.remove('win', 'lose');
    if (type) {
        messageEl.classList.add(type);
    }
}

function endGame(won) {
    guessArea.classList.add('hidden');
    playAgainBtn.classList.remove('hidden');
    showMessage(messageEl.textContent, won ? 'win' : 'lose');
}

async function submitGuess() {
    const value = guessInput.value;

    if (value === '' || Number(value) < 0 || Number(value) > 10) {
        showMessage('⚠️ Please enter a number between 0 and 10.');
        return;
    }

    guessBtn.disabled = true;
    try {
        const response = await fetch('/api/game/guess?number=' + encodeURIComponent(value), {
            method: 'POST'
        });
        const data = await response.json();

        updateStats(data.score, data.attemptsLeft);
        showMessage(data.message);
        guessInput.value = '';
        guessInput.focus();

        if (data.gameOver) {
            endGame(data.won);
        }
    } catch (err) {
        showMessage('⚠️ Something went wrong. Please try again.');
    } finally {
        guessBtn.disabled = false;
    }
}

async function startNewGame() {
    try {
        const response = await fetch('/api/game/new', { method: 'POST' });
        const data = await response.json();

        updateStats(data.score, data.attemptsLeft);
        showMessage(data.message);
        guessInput.value = '';
        guessArea.classList.remove('hidden');
        playAgainBtn.classList.add('hidden');
        guessInput.focus();
    } catch (err) {
        showMessage('⚠️ Could not start a new game. Please refresh the page.');
    }
}

guessBtn.addEventListener('click', submitGuess);
guessInput.addEventListener('keydown', (e) => {
    if (e.key === 'Enter') {
        submitGuess();
    }
});
playAgainBtn.addEventListener('click', startNewGame);

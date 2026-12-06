const expressionEl = document.querySelector('#expression');
const resultEl = document.querySelector('#result');
let expression = '';

function render() { expressionEl.textContent = expression || '\u00a0'; resultEl.textContent = expression ? expression : '0'; }
function calculate() {
  if (!expression) return;
  const normalized = expression.replaceAll('×','*').replaceAll('÷','/').replaceAll('−','-');
  if (!/^[0-9+\-*/%.()\s]+$/.test(normalized)) return;
  try { const value = Function(`"use strict"; return (${normalized})`)(); if (Number.isFinite(value)) { expression = String(Number(value.toFixed(10))); resultEl.textContent = expression; } }
  catch { resultEl.textContent = 'Error'; }
}
function add(value) { if (value === '.' && /(?:^|[+\-×÷])\d*\.\d*$/.test(expression)) return; if ('+−×÷'.includes(value) && (!expression || '+−×÷'.includes(expression.at(-1)))) return; expression += value; render(); }
document.querySelector('.keys').addEventListener('click', e => { const button=e.target.closest('button'); if (!button) return; const {action}=button.dataset; if (action==='clear') expression=''; else if (action==='delete') expression=expression.slice(0,-1); else if (action==='percent') expression += '%'; else if (action==='equals') calculate(); else add(button.dataset.value); render(); });
document.addEventListener('keydown', e => { const map={'*':'×','/':'÷','-':'−','Enter':'=','Escape':'AC','Backspace':'DEL'}; const key=map[e.key]||e.key; if (/^[0-9.]$/.test(key)||'+−×÷'.includes(key)) add(key); else if(key==='=') calculate(); else if(key==='AC') expression=''; else if(key==='DEL') expression=expression.slice(0,-1); else return; e.preventDefault(); render(); });
document.querySelector('#themeToggle').addEventListener('click', () => { document.body.classList.toggle('light'); document.querySelector('#themeToggle').textContent = document.body.classList.contains('light') ? '☀' : '☾'; });
render();

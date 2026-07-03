/**
 * UniClass — Student Portal Integration
 * Spring Boot REST API: http://localhost:8080
 */

const API = 'http://localhost:8080';

/* ── DOM refs ─────────────────────────────────────── */
const $ = id => document.getElementById(id);
const toastContainer = $('toast-container');

/* ── Utilities ────────────────────────────────────── */
function showToast(msg, type = 'success') {
  const t = document.createElement('div');
  t.className = `toast ${type}`;
  t.innerHTML = `<span>${type === 'success' ? '✓' : '✕'}</span> ${msg}`;
  toastContainer.appendChild(t);
  setTimeout(() => t.remove(), 4000);
}

function esc(str) {
  if (!str && str !== 0) return '';
  return String(str)
      .replace(/&/g, '&amp;').replace(/</g, '&lt;')
      .replace(/>/g, '&gt;').replace(/"/g, '&quot;');
}

function toArray(data) {
  if (Array.isArray(data)) return data;
  if (data && typeof data === 'object') return [data];
  return [];
}

/* ── API helpers ──────────────────────────────────── */
async function apiFetch(path, opts = {}) {
  // Προσθήκη credentials: 'include' αν χρησιμοποιείς HTTP Sessions μεταξύ διαφορετικών domains
  const res = await fetch(API + path, {
    headers: { 'Content-Type': 'application/json' },
    ...opts,
  });
  if (!res.ok) {
    const txt = await res.text().catch(() => 'Σφάλμα');
    try {
      const parsed = JSON.parse(txt);
      throw new Error(parsed.message || txt || res.statusText);
    } catch (e) {
      if (e instanceof SyntaxError) throw new Error(txt || res.statusText);
      throw e;
    }
  }
  const text = await res.text();
  if (!text) return null;
  try { return JSON.parse(text); }
  catch { return text; }
}

/* ── Navigation ───────────────────────────────────── */
document.querySelectorAll('.nav-item').forEach(btn => {
  btn.addEventListener('click', () => {
    const panel = btn.dataset.panel;
    if (panel) activatePanel(panel);
  });
});

function activatePanel(name) {
  // Έλεγχος και φόρτωση αναλόγως το Panel που πατήθηκε
  if (name === 'all-grades') loadStudentGrades();
  if (name === 'semester-grades') loadStudentGradesBySemester();

  document.querySelectorAll('.nav-item').forEach(b =>
      b.classList.toggle('active', b.dataset.panel === name)
  );
  document.querySelectorAll('.panel').forEach(p => p.classList.remove('active'));
  const target = $(`panel-${name}`);
  if (target) target.classList.add('active');

  const titles = {
    'all-grades':       ['Συνολική Βαθμολογία', 'Προβολή της συνολικής σας βαθμολογίας'],
    'semester-grades':  ['Βαθμοί ανά Εξάμηνο',   'Προβολή βαθμών φιλτραρισμένων ανά εξάμηνο'],
    'course-search':    ['Αναζήτηση ανά Μάθημα', 'Εύρεση βαθμολογίας συγκεκριμένου μαθήματος']
  };
  const [title, sub] = titles[name] || ['—', ''];
  $('topbar-title-text').textContent = title;
  $('topbar-sub-text').textContent   = sub;
}

/* ── 1. Φόρτωση Συνολικής Βαθμολογίας ──────────────── */
async function loadStudentGrades() {
  const tbody = $('all-grades-body');
  if (!tbody) return;
  tbody.innerHTML = `<tr><td colspan="3" style="padding:24px;text-align:center">Φόρτωση βαθμολογίας…</td></tr>`;

  try {
    const grades = await apiFetch('/student/my-grades');
    const gradesArray = toArray(grades);

    if (!gradesArray.length) {
      tbody.innerHTML = `<tr><td colspan="3"><div class="empty-state"><div class="icon">📊</div><p>Δεν βρέθηκαν βαθμολογίες.</p></div></td></tr>`;
      return;
    }

    // Σημείωση: Στο backend η οντότητα Grades έχει g.getCourse().getName() κλπ.
    tbody.innerHTML = gradesArray.map(g => `
      <tr>
        <td class="course-name">${esc(g.course?.name || 'Άγνωστο Μάθημα')}</td>
        <td>${esc(g.course?.semester || '—')}ο</td>
        <td><span class="badge ${g.grade >= 5 ? 'badge-blue' : 'badge-danger'}">${esc(g.grade)}</span></td>
      </tr>
    `).join('');
  } catch (err) {
    tbody.innerHTML = `<tr><td colspan="3" style="color:var(--danger);padding:20px;text-align:center">Σφάλμα φόρτωσης: ${esc(err.message)}</td></tr>`;
  }
}

/* ── 2. Φόρτωση Βαθμολογίας ανά Εξάμηνο ────────────── */
async function loadStudentGradesBySemester() {
  const tbody = $('semester-grades-body');
  const select = $('semester-select');
  if (!tbody || !select) return;

  const semester = select.value;
  tbody.innerHTML = `<tr><td colspan="2" style="padding:24px;text-align:center">Φόρτωση εξαμήνου…</td></tr>`;

  try {
    const grades = await apiFetch(`/student/my-grades-per-semester?semester=${semester}`);
    const gradesArray = toArray(grades);

    if (!gradesArray.length) {
      tbody.innerHTML = `<tr><td colspan="2"><div class="empty-state"><div class="icon">📅</div><p>Δεν υπάρχουν βαθμοί για το ${semester}ο εξάμηνο.</p></div></td></tr>`;
      return;
    }

    tbody.innerHTML = gradesArray.map(g => `
      <tr>
        <td class="course-name">${esc(g.course?.name || 'Άγνωστο Μάθημα')}</td>
        <td><span class="badge ${g.grade >= 5 ? 'badge-blue' : 'badge-danger'}">${esc(g.grade)}</span></td>
      </tr>
    `).join('');
  } catch (err) {
    tbody.innerHTML = `<tr><td colspan="2" style="color:var(--danger);padding:20px;text-align:center">Σφάλμα φόρτωσης: ${esc(err.message)}</td></tr>`;
  }
}

// Event Listener για την αλλαγή εξαμήνου στο drop-down
if ($('semester-select')) {
  $('semester-select').addEventListener('change', loadStudentGradesBySemester);
}

/* ── 3. Αναζήτηση Βαθμού ανά Μάθημα (Course Search) ── */
if ($('course-search-form')) {
  $('course-search-form').addEventListener('submit', async e => {
    e.preventDefault();
    const courseId = $('search-course-id').value.trim();
    const tbody = $('course-search-body');
    const resultBox = $('search-result-box');

    if (!courseId) {
      showToast('Παρακαλώ εισάγετε ένα έγκυρο ID μαθήματος.', 'error');
      return;
    }

    try {
      const grades = await apiFetch(`/student/my-grades-per-course?courseId=${courseId}`);
      const gradesArray = toArray(grades);

      resultBox.classList.remove('hidden');

      if (!gradesArray.length) {
        tbody.innerHTML = `<tr><td colspan="2" style="text-align:center; color:var(--muted);">Δεν βρέθηκε βαθμολογία για αυτό το μάθημα.</td></tr>`;
        return;
      }

      tbody.innerHTML = gradesArray.map(g => `
        <tr>
          <td class="course-name">${esc(g.course?.name || 'Άγνωστο Μάθημα')}</td>
          <td><span class="badge ${g.grade >= 5 ? 'badge-blue' : 'badge-danger'}">${esc(g.grade)}</span></td>
        </tr>
      `).join('');

      showToast('Η αναζήτηση ολοκληρώθηκε!');
    } catch (err) {
      showToast('Σφάλμα κατά την αναζήτηση: ' + err.message, 'error');
    }
  });
}

/* ── Αρχική Φόρτωση ───────────────────────────────── */
// Φορτώνει αυτόματα την πρώτη καρτέλα κατά την εκκίνηση
document.addEventListener('DOMContentLoaded', () => {
  loadStudentGrades();
});
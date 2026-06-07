const userSelect = document.querySelector("#userSelect");
const profileEl = document.querySelector("#profile");
const recommendationsEl = document.querySelector("#recommendations");
const movieGridEl = document.querySelector("#movieGrid");
const metricsBodyEl = document.querySelector("#metricsBody");

async function fetchJson(url) {
    const response = await fetch(url);
    if (!response.ok) {
        throw new Error(`Error HTTP ${response.status} al consultar ${url}`);
    }
    return response.json();
}

function formatPercent(value) {
    return `${Math.round(value * 100)}%`;
}

function formatMetric(metric, value) {
    if (metric === "Cobertura" || metric === "Satisfaccion") {
        return formatPercent(value);
    }
    if (metric === "Tiempo de visualizacion") {
        return `${value} min/sesion`;
    }
    if (metric === "Latencia promedio") {
        return `${value} ms`;
    }
    return Number(value).toFixed(2);
}

function renderProfile(profile) {
    const genreText = Object.entries(profile.preferredGenres)
        .slice(0, 4)
        .map(([genre, weight]) => `${genre} (${formatPercent(weight)})`)
        .join(", ");
    const tagText = Object.entries(profile.preferredTags)
        .slice(0, 4)
        .map(([tag, weight]) => `${tag} (${formatPercent(weight)})`)
        .join(", ");

    profileEl.innerHTML = `
        <div class="profile-value"><span>Nombre</span><strong>${profile.userName}</strong></div>
        <div class="profile-value"><span>Rating promedio</span><strong>${profile.averageRating.toFixed(2)}</strong></div>
        <div class="profile-value"><span>Tiempo visto promedio</span><strong>${profile.averageWatchMinutes.toFixed(0)} min</strong></div>
        <div class="profile-value"><span>Frecuencia mensual</span><strong>${profile.monthlyFrequency} vistas</strong></div>
        <div class="profile-value"><span>Generos preferidos</span><strong>${genreText}</strong></div>
        <div class="profile-value"><span>Tags preferidos</span><strong>${tagText}</strong></div>
        <div class="profile-value"><span>Actores asociados</span><strong>${profile.preferredActors.join(", ")}</strong></div>
    `;
}

function renderRecommendations(items) {
    recommendationsEl.innerHTML = items.map((item, index) => `
        <article class="recommendation">
            <div class="rank">${index + 1}</div>
            <div>
                <h3>${item.title} <span class="movie-meta">(${item.year})</span></h3>
                <p class="reason">${item.explanation}</p>
            </div>
            <div class="score">${item.score.toFixed(1)}</div>
        </article>
    `).join("");
}

function renderMovies(movies) {
    movieGridEl.innerHTML = movies.map(movie => `
        <article class="movie-card">
            <div class="poster" style="--poster:${movie.posterColor}">
                <span>${movie.averageRating.toFixed(1)}</span>
            </div>
            <div class="movie-info">
                <h3>${movie.title}</h3>
                <p class="movie-meta">${movie.year} | ${movie.genres.join(", ")}</p>
                <div class="tags">${movie.tags.slice(0, 3).map(tag => `<span class="tag">${tag}</span>`).join("")}</div>
            </div>
        </article>
    `).join("");
}

function renderMetrics(report) {
    metricsBodyEl.innerHTML = report.comparison.map(row => `
        <tr>
            <td>${row.metric}</td>
            <td>${formatMetric(row.metric, row.baseline)}</td>
            <td class="better">${formatMetric(row.metric, row.proposed)}</td>
            <td>${row.interpretation}</td>
        </tr>
    `).join("");
}

async function loadUser(userId) {
    const [profile, recommendations] = await Promise.all([
        fetchJson(`/api/users/${userId}/profile`),
        fetchJson(`/api/recommendations/${userId}`)
    ]);
    renderProfile(profile);
    renderRecommendations(recommendations);
}

async function boot() {
    const [users, movies, metrics] = await Promise.all([
        fetchJson("/api/users"),
        fetchJson("/api/movies"),
        fetchJson("/api/metrics")
    ]);

    userSelect.innerHTML = users.map(user => `<option value="${user.id}">${user.name}</option>`).join("");
    userSelect.addEventListener("change", event => loadUser(event.target.value));

    renderMovies(movies);
    renderMetrics(metrics);
    await loadUser(users[0].id);
}

boot().catch(error => {
    document.body.innerHTML = `<main class="layout"><section class="profile-panel"><h1>Error</h1><p>${error.message}</p></section></main>`;
});

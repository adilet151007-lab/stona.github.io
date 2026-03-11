public class gym { ... }
const grid = document.getElementById('videoGrid');

// Данные о твоих похождениях
const videos = [
    { title: "Как выжить в C++ Dungeon", author: "Master Stona", views: "300k", time: "2 дня назад" },
    { title: "Billy vs Compiler: Финальная битва", author: "Danger GM", views: "1M", time: "5 часов назад" },
    { title: "Узкие проходы в Java", author: "Jabroni Dev", views: "50k", time: "1 год назад" },
    { title: "300 Bucks за чистый код", author: "Master Stona", views: "800k", time: "1 неделю назад" }
];

videos.forEach(v => {
    grid.innerHTML += `
        <div class="video-card">
            <div class="thumbnail"></div>
            <div class="v-info">
                <h4>${v.title}</h4>
                <p>${v.author}</p>
                <p>${v.views} просмотров • ${v.time}</p>
            </div>
        </div>
    `;
});


// LOGOUT

function logout() {
    localStorage.removeItem("loggedInUser");
    window.location.href = "index.html";
}


// LOAD PROFILE

function loadProfile() {
    const name = document.getElementById("profileName");
    const email = document.getElementById("profileEmail");
    if (!name) return;
    const user = JSON.parse(localStorage.getItem("loggedInUser"));
    if (user) {
        name.innerHTML = user.fullname || "User";
        email.innerHTML = user.email || "";
    } else {
        name.innerHTML = "Guest";
    }
}


// PAGE LOAD

window.onload = function () {
    loadLatest();
    loadStats();
    async function loadFeed() {
        let feed = document.getElementById("feed");
        if (!feed) return;
        feed.innerHTML = "";
        try {
            let response = await fetch("http://localhost:8080/api/scams");
            let scams = await response.json();
            if (scams.length === 0) {
                feed.innerHTML = "<div class='feed-item'>No reports yet. Be the first to report!</div>";
                return;
            }
            scams.slice(-5).reverse().forEach(scam => {
                feed.innerHTML += `<div class="feed-item">⚠ ${scam.category || "Scam"} reported in ${scam.location}</div>`;
            });
        } catch (error) {
            feed.innerHTML = "<div class='feed-item'>Could not load feed.</div>";
        }
    }
    showLocationAlert();
    loadProfile();
    if (document.getElementById("map")) {
        loadMap();
    }
};
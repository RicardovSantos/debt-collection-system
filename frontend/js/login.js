/* js/login.js — login real contra a API (POST /api/auth/login) */
document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("loginForm");
    const status = document.getElementById("loginStatus");

    form.addEventListener("submit", async function (evento) {
        evento.preventDefault();
        status.textContent = "";

        const login = document.getElementById("login").value;
        const senha = document.getElementById("senha").value;

        try {
            const resposta = await fetch(API_URL + "/auth/login", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ login, senha })
            });

            if (resposta.status === 429) {
                status.textContent = "Muitas tentativas. Aguarde alguns minutos.";
                return;
            }
            if (!resposta.ok) {
                status.textContent = "Login ou senha inválidos.";
                return;
            }

            const dados = await resposta.json();
            // sessionStorage: some ao fechar a aba. Limite conhecido (XSS): ver SECURITY.md.
            sessionStorage.setItem("token", dados.token);
            status.textContent = "Login realizado. (Este projeto de demonstração não inclui o painel.)";
        } catch (erro) {
            status.textContent = "Não foi possível falar com a API.";
        }
    });
});

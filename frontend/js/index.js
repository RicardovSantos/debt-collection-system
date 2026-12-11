/* js/index.js */

// Garantir que o JS só execute após o HTML estar pronto
document.addEventListener("DOMContentLoaded", function () {

    // ---------------------------------------------------------
    // 1. Lógica da Sessão de Consulta (Redirecionamento)
    // ---------------------------------------------------------
    const btnConsultar = document.getElementById("btn-consultar");

    btnConsultar.addEventListener("click", function () {
        // Pega todos os inputs do tipo radio com o name "tipoDocumento"
        const radiosDocumento = document.getElementsByName("tipoDocumento");
        let tipoSelecionado = "";

        // Percorre os radios para descobrir qual está marcado (checked)
        for (const radio of radiosDocumento) {
            if (radio.checked) {
                tipoSelecionado = radio.value;
                break;
            }
        }

        // Demonstração: a área do devedor não faz parte deste projeto público.
        let aviso = document.getElementById("aviso-consulta");
        if (!aviso) {
            aviso = document.createElement("p");
            aviso.id = "aviso-consulta";
            aviso.setAttribute("role", "status");
            btnConsultar.insertAdjacentElement("afterend", aviso);
        }
        aviso.textContent = "Demonstração: a área do devedor não está implementada neste projeto (tipo: " + (tipoSelecionado || "não escolhido") + ").";
    });


    // ---------------------------------------------------------
    // 2. Lógica do Formulário de Contato Direto (WhatsApp)
    // ---------------------------------------------------------
    const formWhatsapp = document.getElementById("form-whatsapp");

    formWhatsapp.addEventListener("submit", function (evento) {
        // Impede o recarregamento da página
        evento.preventDefault();

        // Captura os valores digitados no formulário
        const nome = document.getElementById("nomeContato").value;
        const servico = document.getElementById("servicoDesejado").value;

        // Monta a mensagem pré-definida
        const mensagem = `Olá, equipe Cobrança de Digital! Sou *${nome}* e tenho interesse em saber mais sobre: *${servico}*. Podem me ajudar?`;

        // Codifica a mensagem para o formato de URL (substitui espaços por %20, etc.)
        const mensagemCodificada = encodeURIComponent(mensagem);

        // Número de telefone de destino (apenas números, com código do país)
        const numeroWhatsApp = "5500000000000"; // placeholder fictício: troque pelo número da sua empresa

        // Cria a URL da API do WhatsApp
        const urlWhatsApp = `https://api.whatsapp.com/send?phone=${numeroWhatsApp}&text=${mensagemCodificada}`;

        // Abre o link do WhatsApp em uma nova aba
        window.open(urlWhatsApp, "_blank");
    });

});
const API_URL = "http://localhost:8080/eventos";

let eventos = [];
let eventoEmEdicaoId = null;

const formulario = document.querySelector("#form-evento");
const listaEventos = document.querySelector("#lista-eventos");
const contadorEventos = document.querySelector("#contador-eventos");
const mensagemErro = document.querySelector("#mensagem-erro");
const mensagemSucesso = document.querySelector("#mensagem-sucesso");

const botaoSubmit = document.querySelector("#botao-submit");
const botaoCancelar = document.querySelector("#botao-cancelar");
const tituloFormulario = document.querySelector("#titulo-formulario");
const rotuloFormulario = document.querySelector("#rotulo-formulario");
const textoApoio = document.querySelector("#texto-apoio");


async function carregarEventos() {
  try {
    const resposta = await fetch(API_URL);

    if (!resposta.ok) {
      throw new Error("Não foi possível carregar os eventos.");
    }

    eventos = await resposta.json();

    exibirEventos();

  } catch (erro) {
    console.error("Erro ao carregar eventos:", erro);
    mensagemErro.textContent = "Não foi possível carregar os eventos.";
  }
}

function formatarData(data) {
  return new Date(`${data}T00:00:00`).toLocaleDateString("pt-BR", {
    day: "2-digit",
    month: "short",
    year: "numeric"
  });
}

function criarCartaoEvento(evento) {
  const data = new Date(`${evento.data}T00:00:00`);
  const dia = String(data.getDate()).padStart(2, "0");
  const mes = data.toLocaleDateString("pt-BR", {
    month: "short"
  }).replace(".", "");

  const cartao = document.createElement("article");
  cartao.className = "cartao-evento";

  const dataEvento = document.createElement("div");
  dataEvento.className = "data-evento";

  const numeroDia = document.createElement("strong");
  numeroDia.textContent = dia;

  const nomeMes = document.createElement("span");
  nomeMes.textContent = mes;

  dataEvento.append(numeroDia, nomeMes);

  const conteudo = document.createElement("div");
  conteudo.className = "conteudo-evento";

  const titulo = document.createElement("h3");
  titulo.textContent = evento.titulo;

  const detalhes = document.createElement("div");
  detalhes.className = "detalhes-evento";

  const horario = document.createElement("span");
  horario.className = "hora";
  horario.textContent = `${formatarData(evento.data)} às ${evento.horario}`;

  const local = document.createElement("span");
  local.className = "local";
  local.textContent = evento.local;

  detalhes.append(horario, local);


  const acoes = document.createElement("div");
  acoes.className = "acoes-evento";

  const botaoEditar = document.createElement("button");
  botaoEditar.type = "button";
  botaoEditar.className = "botao-editar";
  botaoEditar.textContent = "Editar";

  botaoEditar.addEventListener("click", () => {
    iniciarEdicao(evento);
  });

  const botaoExcluir = document.createElement("button");
  botaoExcluir.type = "button";
  botaoExcluir.className = "botao-excluir";
  botaoExcluir.textContent = "Excluir";

  botaoExcluir.addEventListener("click", () => {
    excluirEvento(evento.id);
  });

  acoes.append(botaoEditar, botaoExcluir);

  conteudo.append(titulo, detalhes, acoes);
  cartao.append(dataEvento, conteudo);

  return cartao;
}

function exibirEventos() {
  listaEventos.innerHTML = "";

  contadorEventos.textContent =
    `${eventos.length} ${eventos.length === 1 ? "evento" : "eventos"}`;

  if (eventos.length === 0) {
    listaEventos.innerHTML =
      '<p class="estado-vazio">Nenhum evento cadastrado ainda.</p>';
    return;
  }

  [...eventos]
    .sort((a, b) =>
      `${a.data}${a.horario}`.localeCompare(`${b.data}${b.horario}`)
    )
    .forEach((evento) => {
      listaEventos.appendChild(criarCartaoEvento(evento));
    });
}

formulario.addEventListener("submit", async (evento) => {
  evento.preventDefault();

  mensagemErro.textContent = "";
  mensagemSucesso.textContent = "";

  const dadosEvento = {
    titulo: formulario.titulo.value.trim(),
    data: formulario.data.value,
    horario: formulario.horario.value,
    local: formulario.local.value.trim()
  };

  if (
    !dadosEvento.titulo ||
    !dadosEvento.data ||
    !dadosEvento.horario ||
    !dadosEvento.local
  ) {
    mensagemErro.textContent =
      "Preencha todos os campos para continuar.";
    return;
  }

  const estaEditando = eventoEmEdicaoId !== null;

  try {
    const resposta = await fetch(
      estaEditando
        ? `${API_URL}/${eventoEmEdicaoId}`
        : API_URL,
      {
        method: estaEditando ? "PUT" : "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify(dadosEvento)
      }
    );

    if (!resposta.ok) {
      throw new Error(
        estaEditando
          ? "Não foi possível editar o evento."
          : "Não foi possível cadastrar o evento."
      );
    }

    formulario.reset();
    voltarParaCadastro();

    await carregarEventos();

    mensagemSucesso.textContent = estaEditando
      ? "Evento atualizado com sucesso!"
      : "Evento cadastrado com sucesso!";

    formulario.titulo.focus();

  } catch (erro) {
    console.error("Erro ao salvar evento:", erro);
    mensagemErro.textContent =
      "Não foi possível salvar o evento. Tente novamente.";
  }
});

function iniciarEdicao(evento) {
  eventoEmEdicaoId = evento.id;

  formulario.titulo.value = evento.titulo;
  formulario.data.value = evento.data;
  formulario.horario.value = evento.horario;
  formulario.local.value = evento.local;

  tituloFormulario.textContent = "Editar evento";
  rotuloFormulario.textContent = "EDITAR EVENTO";
  textoApoio.textContent =
    "Altere os dados do evento e salve as modificações.";

  botaoSubmit.textContent = "Salvar alterações";
  botaoCancelar.hidden = false;

  mensagemErro.textContent = "";
  mensagemSucesso.textContent = "";

  formulario.scrollIntoView({
    behavior: "smooth",
    block: "start"
  });

  formulario.titulo.focus();
}

function voltarParaCadastro() {
  eventoEmEdicaoId = null;

  tituloFormulario.textContent = "Cadastre um evento";
  rotuloFormulario.textContent = "NOVO EVENTO";
  textoApoio.textContent =
    "Preencha os dados para adicionar um encontro à agenda.";

  botaoSubmit.textContent = "Cadastrar evento →";
  botaoCancelar.hidden = true;
}

botaoCancelar.addEventListener("click", () => {
  formulario.reset();
  voltarParaCadastro();

  mensagemErro.textContent = "";
  mensagemSucesso.textContent = "";

  formulario.titulo.focus();
});

async function excluirEvento(id) {
  const confirmar = window.confirm(
    "Tem certeza de que deseja excluir este evento?"
  );

  if (!confirmar) {
    return;
  }

  mensagemErro.textContent = "";
  mensagemSucesso.textContent = "";

  try {
    const resposta = await fetch(`${API_URL}/${id}`, {
      method: "DELETE"
    });

    if (!resposta.ok) {
      throw new Error("Não foi possível excluir o evento.");
    }

    if (eventoEmEdicaoId === id) {
      formulario.reset();
      voltarParaCadastro();
    }

    await carregarEventos();

    mensagemSucesso.textContent =
      "Evento excluído com sucesso!";

  } catch (erro) {
    console.error("Erro ao excluir evento:", erro);
    mensagemErro.textContent =
      "Não foi possível excluir o evento. Tente novamente.";
  }
}

carregarEventos();

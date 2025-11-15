const API_URL = "http://localhost:8080/api/users";

async function carregarUsuarios() {
    try {
        const resposta = await fetch(API_URL);
        if (!resposta.ok) {
            throw new Error('Erro ao listar: ' + resposta.status);
        }

        const usuarios = await resposta.json();
        const tbody = document.querySelector("#tabela-usuarios tbody");
        tbody.innerHTML = "";

        usuarios.forEach(u => {
            const tr = document.createElement("tr");
            tr.innerHTML = `
                <td>${escapeHtml(u.name)}</td>
                <td>${escapeHtml(u.email)}</td>
                <td>${u.age === null ? '-' : u.age}</td>
                <td>
                    <button class="btn btn-sm btn-warning me-1" onclick="editarUsuario('${u.id}')">Editar</button>
                    <button class="btn btn-sm btn-danger" onclick="excluirUsuario('${u.id}')">Excluir</button>
                </td>`;
            tbody.appendChild(tr);
        });

    } catch (err) {
        console.error(err);
        showError('Erro ao carregar usuários.');
    }
}

function showError(msg) {
    const el = document.getElementById('erro-msg');
    el.textContent = msg;
    el.classList.remove('d-none');
}

function hideError() {
    const el = document.getElementById('erro-msg');
    el.classList.add('d-none');
    el.textContent = '';
}

document.addEventListener("DOMContentLoaded", () => {
    carregarUsuarios();
    document.getElementById('btn-new').addEventListener('click', novoUsuario);
    document.getElementById('btn-save').addEventListener('click', salvarUsuario);
});

function novoUsuario() {
    document.getElementById("userId").value = "";
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("age").value = "";
    hideError();
    document.getElementById('modal-title').innerText = 'Novo usuário';
    const modal = new bootstrap.Modal(document.getElementById('userModal'));
    modal.show();
}

async function salvarUsuario() {
    hideError();

    const id = document.getElementById("userId").value;

    const usuario = {
        name: document.getElementById("name").value.trim(),
        email: document.getElementById("email").value.trim(),
        age: document.getElementById("age").value === '' ? null : Number(document.getElementById("age").value)
    };

    const url = id ? `${API_URL}/${id}` : API_URL;
    const metodo = id ? "PUT" : "POST";

    try {
        const resposta = await fetch(url, {
            method: metodo,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(usuario)
        });

        if (!resposta.ok) {
            const texto = await resposta.text();
            showError(texto || ('Erro: ' + resposta.status));
            return;
        }

        const modalEl = document.getElementById('userModal');
        const modal = bootstrap.Modal.getInstance(modalEl);
        modal.hide();

        carregarUsuarios();

    } catch (e) {
        console.error(e);
        showError('Erro de comunicação com o servidor.');
    }
}

async function editarUsuario(id) {
    try {
        const resposta = await fetch(`${API_URL}/${id}`);
        if (!resposta.ok) {
            showError('Erro ao buscar usuário.');
            return;
        }

        const u = await resposta.json();

        document.getElementById("userId").value = u.id;
        document.getElementById("name").value = u.name;
        document.getElementById("email").value = u.email;
        document.getElementById("age").value = u.age === null ? '' : u.age;

        hideError();
        document.getElementById('modal-title').innerText = 'Editar usuário';
        new bootstrap.Modal(document.getElementById('userModal')).show();

    } catch (e) {
        console.error(e);
        showError('Erro ao carregar dados do usuário.');
    }
}

async function excluirUsuario(id) {
    if (!confirm('Deseja excluir este usuário?')) return;

    try {
        const resposta = await fetch(`${API_URL}/${id}`, { method: 'DELETE' });

        if (!resposta.ok) {
            showError('Erro ao excluir: ' + resposta.status);
            return;
        }

        carregarUsuarios();

    } catch (e) {
        console.error(e);
        showError('Erro ao excluir usuário.');
    }
}

function escapeHtml(unsafe) {
    if (unsafe === null || unsafe === undefined) return '';
    return unsafe.replace(/[&<"']/g, function (m) {
        switch (m) {
            case '&': return '&amp;';
            case '<': return '&lt;';
            case '"': return '&quot;';
            case "'": return '&#039;';
            default: return m;
        }
    });
}

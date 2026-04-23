// Camada Model — responsável pelos dados e regras de negócio

class UserModel {
  constructor() {
    // Simulação de banco de dados em memória
    this.usuarios = [];
    this.nextId = 1;
  }

  // Retorna todos os usuários
  findAll() {
    return this.usuarios;
  }

  // Busca usuário por ID
  findById(id) {
    return this.usuarios.find((u) => u.id === parseInt(id));
  }

  // Verifica se e-mail já existe
  emailExiste(email) {
    return this.usuarios.some((u) => u.email === email);
  }

  // Cria um novo usuário
  create({ nome, email, senha }) {
    const novoUsuario = {
      id: this.nextId++,
      nome,
      email,
      senha,
      criadoEm: new Date().toISOString(),
    };
    this.usuarios.push(novoUsuario);
    return novoUsuario;
  }

  // Atualiza um usuário existente
  update(id, dados) {
    const index = this.usuarios.findIndex((u) => u.id === parseInt(id));
    if (index === -1) return null;
    this.usuarios[index] = { ...this.usuarios[index], ...dados };
    return this.usuarios[index];
  }

  // Remove um usuário
  delete(id) {
    const index = this.usuarios.findIndex((u) => u.id === parseInt(id));
    if (index === -1) return false;
    this.usuarios.splice(index, 1);
    return true;
  }
}

module.exports = new UserModel();

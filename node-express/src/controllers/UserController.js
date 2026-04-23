// Camada Controller — ponte entre a requisição (Route) e os dados (Model)

const UserModel = require('../models/UserModel');

class UserController {
  // GET /usuarios
  listarTodos(req, res) {
    const usuarios = UserModel.findAll();
    return res.status(200).json(usuarios);
  }

  // GET /usuarios/:id
  buscarPorId(req, res) {
    const usuario = UserModel.findById(req.params.id);
    if (!usuario) {
      return res.status(404).json({ mensagem: 'Usuário não encontrado.' });
    }
    return res.status(200).json(usuario);
  }

  // POST /usuarios
  criar(req, res) {
    const { nome, email, senha } = req.body;

    if (!nome || !email || !senha) {
      return res.status(400).json({ mensagem: 'Nome, e-mail e senha são obrigatórios.' });
    }

    if (UserModel.emailExiste(email)) {
      return res.status(409).json({ mensagem: 'E-mail já cadastrado.' });
    }

    const novoUsuario = UserModel.create({ nome, email, senha });
    return res.status(201).json(novoUsuario);
  }

  // PUT /usuarios/:id
  atualizar(req, res) {
    const atualizado = UserModel.update(req.params.id, req.body);
    if (!atualizado) {
      return res.status(404).json({ mensagem: 'Usuário não encontrado.' });
    }
    return res.status(200).json(atualizado);
  }

  // DELETE /usuarios/:id
  deletar(req, res) {
    const removido = UserModel.delete(req.params.id);
    if (!removido) {
      return res.status(404).json({ mensagem: 'Usuário não encontrado.' });
    }
    return res.status(200).json({ mensagem: 'Usuário removido com sucesso.' });
  }
}

module.exports = new UserController();

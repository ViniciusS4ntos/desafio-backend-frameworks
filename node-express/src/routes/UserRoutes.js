// Camada Routes — define os endpoints e direciona ao Controller correto

const express = require('express');
const router = express.Router();
const UserController = require('../controllers/UserController');

// Rotas CRUD de Usuários
router.get('/', UserController.listarTodos);
router.get('/:id', UserController.buscarPorId);
router.post('/', UserController.criar);
router.put('/:id', UserController.atualizar);
router.delete('/:id', UserController.deletar);

module.exports = router;

const express = require('express');
const userRoutes = require('./routes/UserRoutes');

const app = express();
const PORT = 3000;

app.use(express.json());
app.use('/usuarios', userRoutes);

app.listen(PORT, () => {
  console.log(`Servidor rodando em http://localhost:${PORT}`);
});

module.exports = app;

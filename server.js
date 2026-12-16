const net = require('net');

const HOST = '127.0.0.1';
const PORT = 3000;

const server = net.createServer((socket) => {
  const clientInfo = `${socket.remoteAddress}:${socket.remotePort}`;
  console.log(`[+] Client connesso: ${clientInfo}`);

  socket.on('data', (data) => {
    const messaggio = data.toString().trim();
    console.log(`[${clientInfo}] Messaggio ricevuto: ${messaggio}`);

    // Rimanda al client lo stesso messaggio ricevuto
    socket.write(`Echo: ${messaggio}\n`);
  });

  socket.on('end', () => {
    console.log(`[-] Client disconnesso: ${clientInfo}`);
  });

  socket.on('error', (err) => {
    console.error(`[!] Errore socket (${clientInfo}): ${err.message}`);
  });
});

server.listen(PORT, HOST, () => {
  console.log(`Echo Server TCP attivo su ${HOST}:${PORT}`);
});

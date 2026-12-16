const net = require('net');
const readline = require('readline');

const HOST = '127.0.0.1';
const PORT = 3000;

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

const client = new net.Socket();

client.connect(PORT, HOST, () => {
  console.log(`Connesso al server ${HOST}:${PORT}`);
  console.log('Scrivi un messaggio (digita "exit" per chiudere):');
  rl.prompt();
});

rl.on('line', (line) => {
  const messaggio = line.trim();

  if (messaggio.toLowerCase() === 'exit') {
    client.end();
    rl.close();
    return;
  }

  if (messaggio.length > 0) {
    client.write(messaggio);
  }
  rl.prompt();
});

client.on('data', (data) => {
  console.log(`\nRisposta server -> ${data.toString().trim()}`);
  rl.prompt();
});

client.on('close', () => {
  console.log('Connessione terminata.');
  process.exit(0);
});

client.on('error', (err) => {
  console.error(`Errore di connessione: ${err.message}`);
  rl.close();
});

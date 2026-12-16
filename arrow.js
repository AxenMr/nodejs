const somma = (a,b) => a + b;
const sottrazione = (a,b) => a - b;
const moltiplicazione = (a,b) => a * b;
const divisione = (a,b) => a / b;

const operazioni = [somma, sottrazione, moltiplicazione, divisione];

for(let i=0; i<operazioni.length; i++){console.log(operazioni[i](10,2))}

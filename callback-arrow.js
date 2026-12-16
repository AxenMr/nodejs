const hoFinito = () => {console.log("lavoro completato!");};

const nonRiesco = () => {console.log("non sonono capace!");};

const pippo = (callback) => {
 for(let i=0; i<= 10; i++){console.log(i);}
 if(typeof callback === "function"){callback();}
};

console.log("---Primo test con hoFinito---");
pippo(hoFinito);

console.log("\n---Secondo test con nonRiesco---");
pippo(nonRiesco);

const arrayDiFunzioni = [
  () => {
    console.log("lavoro completato!");
  },
  () => {
    console.log("Non sono capace!");
  }
];
for (let i = 0; i < arrayDiFunzioni.length; i++) {
  arrayDiFunzioni[i]();
}

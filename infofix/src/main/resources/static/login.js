'use strict';
const msg=document.getElementById('mensagem');
const params=new URLSearchParams(location.search);
if(params.has('erro'))msg.textContent='Usuário ou senha inválidos.';
if(params.has('saiu'))msg.textContent='Sessão encerrada.';
fetch('/api/csrf',{cache:'no-store'}).then(r=>{if(!r.ok)throw Error();return r.json();}).then(t=>{const input=document.getElementById('csrf');input.name=t.parameterName;input.value=t.token;document.getElementById('entrar').disabled=false;}).catch(()=>{msg.textContent='Não foi possível iniciar o acesso. Recarregue a página.';});

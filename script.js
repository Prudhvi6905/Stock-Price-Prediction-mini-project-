function sendMessage(){
let input=document.getElementById('userInput');
let message=input.value.trim().toLowerCase();
if(message==='') return;

let chatbox=document.getElementById('chatbox');

chatbox.innerHTML += `<div class="user-message">${message}</div>`;

let reply='';
if(message.includes('hi')||message.includes('hello'))
reply='Hello! How can I help you?';
else if(message.includes('working hours'))
reply='Our working hours are 9 AM to 6 PM.';
else if(message.includes('order'))
reply='Please provide your Order ID.';
else if(message.includes('contact'))
reply='Contact us at support@example.com.';
else if(message.includes('bye'))
reply='Thank you for visiting!';
else
reply='Sorry, I did not understand your question.';

setTimeout(()=>{
chatbox.innerHTML += `<div class="bot-message">${reply}</div>`;
chatbox.scrollTop=chatbox.scrollHeight;
},500);

input.value='';
}

document.getElementById('userInput').addEventListener('keypress',function(e){
if(e.key==='Enter') sendMessage();
});
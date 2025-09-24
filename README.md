<div align="center">
<h1><strong>Real-Time Notifier API 💬</strong></h1>
<img src="https://i.blogs.es/3969af/pager-in-hand/450_1000.jpg" alt="multiweather" width="500"/>
</div>

<div align="center">
<br/>
<strong>A real-time notification service built with Java, Spring Boot, and WebSockets.</strong>
<br/>
<br/>
Demonstrates real-time, bidirectional communication using the STOMP protocol over WebSockets,</br>
including a REST endpoint to trigger broadcasts.
<br/>
</div>
<br/>

📡 Features
----------

<br/>
<strong>Real-Time Communication:</strong> Uses WebSockets for instant, bidirectional communication between the server and connected clients.
<br/>
<strong>Topic-Based Messaging:</strong> Implements a publish-subscribe model with a /topic/notifications channel for broadcasting messages via the STOMP protocol.
<br/>
<strong>REST Trigger:</strong> Includes a standard REST endpoint (/api/broadcast) to allow any external service to trigger a real-time notification to all clients.
<br/>
<strong>Interactive Testing:</strong> Comes with a local HTML/JavaScript test client for easy connection and message testing.
<br/>

⚠️ Prerequisites
------------
<br/>

Java Development Kit (JDK 21 or newer).

Apache Maven.

A WebSocket client capable of using the STOMP protocol (the included stomp-client.html is provided) or an API client like Insomnia for the REST endpoint.
<br/>
<br/>

💻 Tools & Technologies
------------

<br/>
<p align="center">
<a href="#"><img src="https://img.shields.io/badge/macOS-000000?logo=apple&logoColor=F0F0F0" alt="macOS"></a>
<a href="#"><img src="https://img.shields.io/badge/Spotify-1ED760?logo=spotify&logoColor=white" alt="Spotify"></a> 
<a href="#"><img src="https://custom-icon-badges.demolab.com/badge/Visual%20Studio%20Code-0078d7.svg?logo=vsc&logoColor=white" alt="VSC"></a>
<a href="#"><img src="https://img.shields.io/badge/Insomnia-5849be?logo=insomnia&logoColor=white" alt="Insomnia"></a>
<a href="#"><img src="https://img.shields.io/badge/Apache%20Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven"></a>
<a href="#"><img src="https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white" alt="Git"></a>
<a href="#"><img src="https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white" alt="GitHub"></a>
</p>
<br/>

🛠️ Tech Stack
------------
<br/>
<strong>Java 21:</strong> The core programming language.
<br/>
<strong>Spring Boot:</strong> The main framework for building the application.
<br/>
<strong>Spring WebSocket:</strong> The core dependency for real-time, STOMP-based messaging capabilities.
<br/>
<strong>SimpMessagingTemplate:</strong> The Spring component used to programmatically send messages to WebSocket clients.
<br/>
<strong>Lombok:</strong> To reduce boilerplate code.
<br/>
<strong>Maven:</strong> The project build and dependency management tool.
<br/>
<br/>

▶️ Running the Application
-----------

<br/>

Clone this repository to your local machine.
<br/>
<br/>

Navigate to the project's root directory in your terminal.
<br/>
<br/>

Run the application using the Maven command:
</br>

<strong>Bash</strong>
</br>
mvn spring-boot:run
<br/>
</br>
Once started, the server will be running on localhost:8080.
<br/>
<br/>

🧑‍💻 Testing the Application
-------------

</br>
This application has two main functionalities to test.
<br/>
<br/>
Test the Real-Time WebSocket Connection
<br/>
Use the included stomp-client.html found at the bottom of this description to act as a real-time client.
<br/>

Open stomp-client.html in your browser.

Click Connect. The status will change to "Connected".

Click Subscribe. You are now listening to the /topic/notifications channel.

In the "Send" section, type a message and click Send. You will see your message sent and a response received from the server in the log.
<br/>
<br/>
Test the REST Endpoint Trigger:
<br/>

Use an API client like Insomnia to broadcast a message to all connected clients.
<br/>

Request: POST http://localhost:8080/api/broadcast
</br>
</br>

Body (JSON):

<strong>JSON</strong>

{
    &quot;content&quot;: &quot;API REST notification here, dude!&quot;
}

<br/>

Result: The message will instantly appear in the log of any stomp-client.html windows that are connected and subscribed.
</br>
</br>


<div>

  
STOMP HTML to copy:
-------------------

<!DOCTYPE html>
<html>
<head>
    <title>STOMP WebSocket Client</title>
    <script src="https://cdn.jsdelivr.net/npm/stompjs@2.3.3/lib/stomp.min.js"></script>
    <style>
        body { font-family: sans-serif; background-color: #f4f4f9; color: #333; }
        #wrapper { max-width: 800px; margin: 20px auto; padding: 20px; background-color: #fff; box-shadow: 0 0 10px rgba(0,0,0,0.1); border-radius: 8px; }
        button { padding: 10px 15px; margin: 5px; border: none; border-radius: 5px; cursor: pointer; background-color: #007bff; color: white; font-size: 16px; }
        button:disabled { background-color: #ccc; }
        #controls, #sender, #subscriber { margin-bottom: 20px; padding-bottom: 20px; border-bottom: 1px solid #eee; }
        h2 { border-bottom: 2px solid #007bff; padding-bottom: 5px; color: #007bff;}
        #messages { margin-top: 10px; padding: 10px; border: 1px solid #ddd; height: 300px; overflow-y: scroll; background-color: #fafafa; border-radius: 5px; }
        .msg { padding: 8px; border-bottom: 1px solid #eee; }
        .msg-sent { color: #800080; }
        .msg-received { color: #008000; }
        input[type="text"] { width: 300px; padding: 8px; margin-right: 10px; border: 1px solid #ccc; border-radius: 4px; }
    </style>
</head>
<body>
    <div id="wrapper">
        <h1>Local Client Test STOMP by Flaco</h1>

        <div id="controls">
            <h2>1. Connecting</h2>
            <button id="connect" onclick="connect()">Connect</button>
            <button id="disconnect" onclick="disconnect()" disabled>Disconnect</button>
            <span id="status">Disconnected</span>
        </div>

        <div id="subscriber">
            <h2>2. Sign Up</h2>
            <input type="text" id="topic" value="/topic/notifications" disabled/>
            <button id="subscribe" onclick="subscribeToTopic()" disabled>Subscribe</button>
        </div>

        <div id="sender">
            <h2>3. Send Message</h2>
            <input type="text" id="destination" value="/app/notify" disabled/>
            <input type="text" id="message" placeholder="Write sumthin' here, G..." disabled/>
            <button id="send" onclick="sendMessage()" disabled>Send</button>
        </div>
        
        <h2>Messages Logs</h2>
        <div id="messages"></div>
    </div>

    <script type="text/javascript">
        let stompClient = null;
        const statusEl = document.getElementById('status');
        const messagesEl = document.getElementById('messages');

        function setConnected(connected) {
            document.getElementById('connect').disabled = connected;
            document.getElementById('disconnect').disabled = !connected;
            document.getElementById('subscribe').disabled = !connected;
            document.getElementById('message').disabled = !connected;
            document.getElementById('send').disabled = !connected;
            statusEl.innerText = connected ? 'Connected' : 'Disconnected';
        }

        function logMessage(message, type) {
            const p = document.createElement('p');
            p.className = (type === 'sent') ? 'msg msg-sent' : 'msg msg-received';
            p.appendChild(document.createTextNode(message));
            messagesEl.appendChild(p);
            messagesEl.scrollTop = messagesEl.scrollHeight;
        }

        function connect() {
            const socket = new WebSocket('ws://localhost:8080/ws');
            stompClient = Stomp.over(socket);
            stompClient.connect({}, function (frame) {
                setConnected(true);
                logMessage('Connected: ' + frame, 'received');
            });
        }

        function disconnect() {
            if (stompClient !== null) {
                stompClient.disconnect();
            }
            setConnected(false);
            logMessage('Disconnected', 'received');
        }

        function subscribeToTopic() {
            const topic = document.getElementById('topic').value;
            stompClient.subscribe(topic, function (message) {
                logMessage('Received: ' + message.body, 'received');
            });
            logMessage(`Subscribed to ${topic}`, 'sent');
        }

        function sendMessage() {
            const destination = document.getElementById('destination').value;
            const messageContent = document.getElementById('message').value;
            const jsonMessage = JSON.stringify({'content': messageContent});
            stompClient.send(destination, {}, jsonMessage);
            logMessage(`Sent: ${jsonMessage} to ${destination}`, 'sent');
        }
    </script>
</body>
</html>
</div>

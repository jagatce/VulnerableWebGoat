function displayGreeting(name) {
	if (name != ''){
		document.getElementById("greeting").textContent = "Hello, " + name + "!";
	}
}
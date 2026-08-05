const result = document.getElementById("result");

// ----------------------
// Anonymous Function
// Addition
// ----------------------

document.getElementById("addBtn").addEventListener("click", function () {

    let num1 = Number(document.getElementById("num1").value);
    let num2 = Number(document.getElementById("num2").value);

    if (isNaN(num1) || isNaN(num2)) {
        result.innerHTML = "❌ Please enter both numbers.";
        return;
    }

    let add = function (a, b) {
        return a + b;
    };

    result.innerHTML = `
        <h3>Anonymous Function</h3>
        <p>Sum = <b>${add(num1, num2)}</b></p>
    `;

});

// ----------------------
// Arrow Function
// Multiplication
// ----------------------

document.getElementById("mulBtn").addEventListener("click", function () {

    let num1 = Number(document.getElementById("mul1").value);
    let num2 = Number(document.getElementById("mul2").value);

    if (isNaN(num1) || isNaN(num2)) {
        result.innerHTML = "❌ Please enter both numbers.";
        return;
    }

    const multiply = (a, b) => a * b;

    result.innerHTML = `
        <h3>Arrow Function</h3>
        <p>Product = <b>${multiply(num1, num2)}</b></p>
    `;

});

// ----------------------
// Arrow Function
// Reverse String
// ----------------------

document.getElementById("reverseBtn").addEventListener("click", function () {

    let text = document.getElementById("text").value;

    if (text === "") {
        result.innerHTML = "❌ Please enter some text.";
        return;
    }

    const reverse = str => str.split("").reverse().join("");

    result.innerHTML = `
        <h3>Arrow Function</h3>
        <p>Reversed Text = <b>${reverse(text)}</b></p>
    `;

});

// ----------------------
// Anonymous Function
// Random Number
// ----------------------

document.getElementById("randomBtn").addEventListener("click", function () {

    let randomNumber = function () {
        return Math.floor(Math.random() * 100) + 1;
    };

    result.innerHTML = `
        <h3>Anonymous Function</h3>
        <p>Random Number = <b>${randomNumber()}</b></p>
    `;

});
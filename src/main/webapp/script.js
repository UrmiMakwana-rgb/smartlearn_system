function validateRegister() {
    var name = document.forms["regForm"]["fullName"].value;
    var email = document.forms["regForm"]["email"].value;
    var password = document.forms["regForm"]["password"].value;

    if (name === "" || email === "" || password === "") {
        alert("All fields must be filled out");
        return false;
    }
    return true;
}
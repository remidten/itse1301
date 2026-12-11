const form = document.getElementById("contact-form");

form.addEventListener("submit", function(event) {
  event.preventDefault(); // Keep the page from reloading

  const name = document.getElementById("name").value;
  const email = document.getElementById("email").value;
  const phone = document.getElementById("phone").value;
  const message = document.getElementById("message").value;

  const subject = "Portfolio message";
  const body = "Name: " + name + "\nEmail: " + email +
               "\nPhone: " + phone + "\n\n" + message;

  const contactEmail = "";

  if (contactEmail !== "") {
    window.location.href = "mailto:" + contactEmail +
      "?subject=" + encodeURIComponent(subject) +
      "&body=" + encodeURIComponent(body);
  } else {
    document.getElementById("draft").hidden = false;
    document.getElementById("draft-text").value = subject + "\n\n" + body;
  }
});

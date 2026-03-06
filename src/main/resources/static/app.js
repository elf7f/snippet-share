const form = document.getElementById("snippet-form");
const result = document.getElementById("result");
const errorBox = document.getElementById("error");

form.addEventListener("submit", async (event) => {
  event.preventDefault();

  result.classList.add("hidden");
  errorBox.classList.add("hidden");

  const payload = {
    title: form.title.value,
    content: form.content.value,
    language: form.language.value,
    expireIn: form.expireIn.value,
  };

  try {
    const response = await fetch("/api/snippets", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(payload),
    });

    const data = await response.json();
    if (!response.ok) {
      throw new Error(data.message || "Request failed");
    }

    result.innerHTML = `
      <h2>Snippet created</h2>
      <p>Short code: <strong>${data.shortCode}</strong></p>
      <p><a href="${data.shareUrl}" target="_blank">${window.location.origin}${data.shareUrl}</a></p>
      <button id="copy-link" type="button">Copy link</button>
    `;
    result.classList.remove("hidden");

    const copyButton = document.getElementById("copy-link");
    copyButton.addEventListener("click", async () => {
      await navigator.clipboard.writeText(`${window.location.origin}${data.shareUrl}`);
      copyButton.textContent = "Copied";
    });
  } catch (error) {
    errorBox.innerHTML = `<strong>Create failed:</strong> ${error.message}`;
    errorBox.classList.remove("hidden");
  }
});

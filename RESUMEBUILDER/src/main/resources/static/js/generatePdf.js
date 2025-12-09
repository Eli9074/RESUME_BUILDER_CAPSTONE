const { chromium } = require("playwright-chromium");

(async () => {
    const browser = await chromium.launch();
    const page = await browser.newPage();

    // Read HTML from stdin
    const html = await new Promise((resolve) => {
        let data = "";
        process.stdin.on("data", chunk => data += chunk);
        process.stdin.on("end", () => resolve(data));
    });

    await page.setContent(html, { waitUntil: "networkidle" });

    const pdf = await page.pdf({
        format: "A4",
        printBackground: true
    });

    // Output PDF bytes to stdout
    process.stdout.write(pdf);
    await browser.close();
})();

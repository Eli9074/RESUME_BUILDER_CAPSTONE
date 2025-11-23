// Utility: Update indexes inside th:field, name, and id
function updateIndexes(element, oldIndex, newIndex) {
    const walker = document.createTreeWalker(element, NodeFilter.SHOW_ELEMENT);

    while (walker.nextNode()) {
        const node = walker.currentNode;

        if (node.hasAttribute("th:field")) {
            let field = node.getAttribute("th:field");
            field = field.replace(`[${oldIndex}]`, `[${newIndex}]`);
            node.setAttribute("th:field", field);
        }

        if (node.hasAttribute("name")) {
            let name = node.getAttribute("name");
            name = name.replace(`[${oldIndex}]`, `[${newIndex}]`);
            node.setAttribute("name", name);
        }

        if (node.hasAttribute("id")) {
            let id = node.getAttribute("id");
            id = id.replace(`_${oldIndex}_`, `_${newIndex}_`);
            node.setAttribute("id", id);
        }
    }
}

// Generic function to clone a section
function addSection(containerId, itemClass) {
    const container = document.getElementById(containerId);
    const firstItem = container.querySelector(`.${itemClass}`);
    const items = container.querySelectorAll(`.${itemClass}`);
    const newIndex = items.length;
    const oldIndex = 0;

    // Clone the first item
    const clone = firstItem.cloneNode(true);
    clone.setAttribute("data-index", newIndex);

    // Update indexes
    updateIndexes(clone, oldIndex, newIndex);

    // Clear inputs
    const inputs = clone.querySelectorAll("input, textarea, select");
    inputs.forEach(input => {
        if (input.type === "checkbox") {
            input.checked = false;
        } else {
            input.value = "";
        }
    });

    // Insert clone before the add button
    const addButton = container.querySelector(".add-section-btn");
    container.insertBefore(clone, addButton);
}

// Section-specific functions
function addEducation() { addSection("education-section", "education-item"); }
function addJob() { addSection("job-section", "job-item"); }
function addAward() { addSection("award-section", "award-item"); }
function addCertification() { addSection("certification-section", "certification-item"); }
function addHardSkill() { addSection("hard-skill-section", "hard-skill-item"); }
function addSoftSkill() { addSection("soft-skill-section", "soft-skill-item"); }
function addProject() { addSection("project-section", "project-item"); }
function addTechProficiency() { addSection("tech-section", "tech-item"); }

/**
 * 
 */


/* ====== SIDEBAR CONTROLS ====== */

/* Collapse toggle: narrows sidebar to icon-strip */
document.getElementById('collapse-btn').addEventListener('click', () => {
    document.getElementById('sidebar').classList.toggle('collapsed');
    updateDetailsPosition();
});

/* Collapsed nav buttons: expand sidebar and switch to the clicked tab */
document.querySelectorAll('.sb-nav-btn').forEach(btn => {
    btn.addEventListener('click', () => {
        const tab = btn.dataset.tab;
        document.getElementById('sidebar').classList.remove('collapsed');
        document.querySelectorAll('.sb-tab').forEach(t => t.classList.toggle('active', t.dataset.tab === tab));
        document.querySelectorAll('.sb-nav-btn').forEach(b => b.classList.toggle('active', b.dataset.tab === tab));
        document.querySelectorAll('.sb-tab-panel').forEach(c => c.classList.remove('active'));
        const panel = document.getElementById('panel-' + tab);
        if (panel) panel.classList.add('active');
        updateDetailsPosition();
    });
});

/* Sidebar resize drag: clamps width between 1/6 and 1/5 of screen */
const sbResizeBtn = document.getElementById('sb-resize-btn');
let sbDragging = false, sbStartX, sbStartW;
sbResizeBtn.addEventListener('mousedown', e => {
    sbDragging = true;
    sbStartX = e.clientX;
    sbStartW = document.getElementById('sidebar').offsetWidth;
    sbResizeBtn.classList.add('dragging');
    e.preventDefault();
});
document.addEventListener('mousemove', e => {
    if (!sbDragging) return;
    const minW = Math.round(window.innerWidth / 6);
    const maxW = Math.round(window.innerWidth / 5);
    const newW = Math.max(minW, Math.min(maxW, sbStartW + e.clientX - sbStartX));
    document.getElementById('sidebar').style.width = newW + 'px';
    document.documentElement.style.setProperty('--sidebar-w', newW + 'px');
    updateDetailsPosition();
});
document.addEventListener('mouseup', () => { sbDragging = false; sbResizeBtn.classList.remove('dragging'); });

/* Expanded tab strip: switch active tab and show matching panel */
document.querySelectorAll('.sb-tab').forEach(tab => {
    tab.addEventListener('click', () => {
        document.querySelectorAll('.sb-tab').forEach(t => t.classList.remove('active'));
        tab.classList.add('active');
        document.querySelectorAll('.sb-nav-btn').forEach(b => b.classList.toggle('active', b.dataset.tab === tab.dataset.tab));
        const panelId = 'panel-' + tab.dataset.tab;
        document.querySelectorAll('.sb-tab-panel').forEach(p => p.classList.toggle('active', p.id === panelId));
    });
});

/* Scope filter tabs: toggle active state (All / Book / Series) */
document.querySelectorAll('.sb-filter-tab').forEach(tab => {
    tab.addEventListener('click', () => {
        document.querySelectorAll('.sb-filter-tab').forEach(t => t.classList.remove('active'));
        tab.classList.add('active');
    });
});

/* Lores section collapse: animate max-height for smooth open/close */
document.querySelectorAll('.lores-section-header').forEach(header => {
    const sectionId = 'section-' + header.dataset.section;
    const body = document.getElementById(sectionId);
    body.style.maxHeight = body.scrollHeight + 'px';
    header.addEventListener('click', () => {
        const isCollapsed = header.classList.toggle('collapsed-section');
        body.classList.toggle('hidden', isCollapsed);
        if (!isCollapsed) body.style.maxHeight = body.scrollHeight + 'px';
    });
});

/* ====== END SIDEBAR CONTROLS ====== */


/* ====== LORE DETAILS PANEL ====== */

/* Portrait URL store: maps entry id → object URL after user uploads an image */
const cdPortraitStore = {};

let activeEntry = null;
const details = document.getElementById('lore-details');

/* updateDetailsPosition: realigns the panel to the sidebar's current right edge */
function updateDetailsPosition() {
    const sb = document.getElementById('sidebar');
    const sbTop = document.querySelector('.sb-top');
    const sbTabs = document.querySelector('.sb-tabs');
    const sbBot = document.querySelector('.sb-bottom');
    const topOff = (sbTop ? sbTop.offsetHeight : 40) + (sbTabs ? sbTabs.offsetHeight : 34);
    const botH = sbBot ? sbBot.offsetHeight : 34;
    details.style.left = sb.offsetWidth + 'px';
    details.style.top = topOff + 'px';
    details.style.height = 'calc(100% - ' + topOff + 'px - ' + botH + 'px)';
}

/* renderMentionsBar: draws a pseudo-random sparkline based on the mention count */
function renderMentionsBar(count) {
    const bar = document.getElementById('ld-mentions-bar');
    const cols = 18;
    const maxH = 18;
    document.getElementById('ld-mentions-n').textContent = count;
    bar.innerHTML = Array.from({ length: cols }, (_, i) => {
        const h = Math.max(3, Math.min(maxH, Math.round(Math.abs(Math.sin((i + count) * 0.7)) * maxH)));
        return `<div class="mb-col" style="height:${h}px"></div>`;
    }).join('');
}

/* openLoreDetails: populates and shows the lore details panel for the given entry id */
async function openLoreDetails(id) {
    try {
        const response = await fetch(`/lore/readLore
									?id=${id}`, {
            method: "GET",
            headers: { "Content-type": "application/json" }
        });

        const data = await response.json();
        const lore = data.lore;
        if (!lore) return;

        // Header fields
        document.getElementById('ld-name').value = lore.name;
        document.getElementById('ld-category').value = lore.category;
        document.getElementById('ld-role').value = lore.role;
        const ldPortrait = document.getElementById('ld-portrait-img');
        const ldPlaceholder = document.getElementById('ld-portrait-placeholder');
        if (lore.portraitPath) {
            ldPortrait.src = lore.portraitPath;
            ldPortrait.style.display = 'block';
            ldPlaceholder.style.display = 'none';
        } else {
            ldPortrait.style.display = 'none';
            ldPlaceholder.style.display = 'block';
        }

        // Stats bar
        // renderMentionsBar(lore.name) for later;
        renderMentionsBar(0);

        // Details tab fields
        document.getElementById('ld-keyword-input').value = lore.keyword || '';
        document.getElementById('ld-desc-textarea').value = lore.description || '';

        // Word count
        const wc = (lore.description || '').trim() === '' ? 0 : (lore.description || '').trim().split(/\s+/).length;
        document.getElementById('ld-word-count').textContent = wc + ' word' + (wc === 1 ? '' : 's');

        // Extra fields stub (future use)
        document.getElementById('ld-extra-fields').innerHTML = '';

        document.getElementById('ld-id').value = lore.id || 0;

        details.dataset.activeId = id;
        updateDetailsPosition();
        details.classList.add('open');
    } catch (error) {
        console.error('openLoreDetails:', error);
    }
}

/* Update lore details panel */
document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("lore-details");
    let debounceTimer;

    // Fetch API to Controller
    function saveLoreDetail() {
        const data = {
            id: document.getElementById("ld-id").value,
            category: document.getElementById("ld-category").value,
            name: document.getElementById("ld-name").value,
            role: document.getElementById("ld-role").value,
            keyword: document.getElementById("ld-keyword-input").value,
            description: document.getElementById("ld-desc-textarea").value
        };
        fetch("/lore/updateLore", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
                // CSRF token here if using Spring Security "X-CSRF-TOKEN": document.querySelector('meta[name="_csrf"]').content
            },
            body: JSON.stringify(data)
        }).then(response => {
            if (!response.ok) throw new Error("Network response was not ok");
            return response.json();
        }).then(result => {
            const savedLore = result.lore;
            if (savedLore) {
                document.getElementById("ld-id").value = savedLore.id;
                updateLoreListItem(savedLore);
            }
        }).catch(error => {
            console.error("saveLoreDetail:", error);
        });
    }

    // Debounce: Wait for input stopping in 2000ms before sending data
    function triggerAutoSave() {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(saveLoreDetail, 2000);
    }

    // Listen all event changes in input, textarea, select in form
    form.querySelectorAll("input, textarea, select").forEach(element => {
        // Not automatically trigger directly for input files using standard JSON
        if (element.type === "file") return;

        // Text input: use 'input' to catch up keypress
        if (element.tagName === "INPUT" || element.tagName === "TEXTAREA") {
            element.addEventListener("input", triggerAutoSave);
        }

        // Dropdown select: use 'change' to trigger after choosing
        if (element.tagName === "SELECT") {
            element.addEventListener("change", saveLoreDetail);
        }
    });

    // Choosing role from role-dropdown
    const roleDropdown = document.getElementById("role-dropdown");
    if (roleDropdown) {
        roleDropdown.addEventListener("click", (e) => {
            if (e.target?.tagName === "LI") {
                document.getElementById("ld-role").value = e.target.textContent;
                saveLoreDetail();
            }
        });
    }

    /* Portrait upload inside details panel: updates panel + mirrors to sidebar entry */
    document.getElementById('ld-portrait-wrap').addEventListener('click', () => {
        document.getElementById('ld-portrait-input').click();
    });
    document.getElementById('ld-portrait-input').addEventListener('change', function() {
        const file = this.files[0]; if (!file) return;
        const url = URL.createObjectURL(file);
        const id = details.dataset.activeId;
        if (id) cdPortraitStore[id] = url;
        saveLorePortrait(file);
        if (id) {
            const cePortrait = document.querySelector(`.lore[data-id="${id}"] .ce-portrait-img`);
            const cePlaceholder = document.querySelector(`.lore[data-id="${id}"] .ce-portrait-placeholder`);
            if (cePortrait) { cePortrait.src = url; cePortrait.style.display = 'block'; }
            if (cePlaceholder) { cePlaceholder.style.display = 'none'; }
        }
    });

    // Separate handling for portrait image files (AJAX image upload)
    function saveLorePortrait(file) {
        const formData = new FormData();
        formData.append("portrait", file);
        const loreId = document.getElementById("ld-id").value;
        if (loreId == null || loreId == 0) return;
        formData.append("loreId", loreId);
        fetch("/lore/updatePortrait", {
            method: "POST",
            body: formData
        }).then(res => {
            if (!res.ok) throw new Error("Upload failed");
            return res.json();
        }).then(result => {
            console.log("Portrait uploaded successfully:", result);
            // Update portrait preview immediately
            const ldPortrait = document.getElementById("ld-portrait-img");
            const ldPlaceholder = document.getElementById("ld-portrait-placeholder");
            if (result.portraitUrl && ldPortrait) {
                ldPortrait.src = result.portraitUrl;
                ldPortrait.style.display = "block";
                if (ldPlaceholder) ldPlaceholder.style.display = "none";
                const cePortrait = document.querySelector(`.lore[data-id="${id}"] .ce-portrait-img`);
                const cePlaceholder = document.querySelector(`.lore[data-id="${id}"] .ce-portrait-placeholder`);
                if (cePortrait) { cePortrait.src = url; cePortrait.style.display = 'block'; }
                if (cePlaceholder) { cePlaceholder.style.display = 'none'; }
            }
        }).catch(err => console.error("Error loading image:", err));
    }

    // update lore in lore-list after updateLore
    function updateLoreListItem(lore) {
        let item = document.querySelector(`.lore[data-id="${lore.id}"]`);
        if (!item) {
            // new lore -> create sidebar entry
            item = document.createElement("div");
            item.className = "lore";
            item.dataset.id = lore.id;

            item.innerHTML = `
	            <div class="ce-portrait">
	                <span class="ce-portrait-placeholder">&#128100;</span>
	                <img class="ce-portrait-img" style="display:none;" alt="portrait">
	            </div>
	            <div class="ce-body">
	                <div class="ce-header">
	                    <span class="ce-name"></span>
	                    <span class="ce-badge badge-role"></span>
	                </div>
	                <div class="ce-desc"></div>
	            </div>
	        `;

            const section = document.getElementById(
                `section-${lore.category.toLowerCase()}`
            );
            if (section) {
                section.appendChild(item);
            }
        }
        item.querySelector(".ce-name").textContent = lore.name || "";
        item.querySelector(".ce-badge").textContent = lore.role || "";
        item.querySelector(".ce-desc").textContent = (lore.description || "").substring(0, 50);
        const img = item.querySelector(".ce-portrait-img");
        const placeholder = item.querySelector(".ce-portrait-placeholder");
        if (lore.portraitPath) {
            img.src = lore.portraitPath;
            img.style.display = "block";
            if (placeholder) placeholder.style.display = "none";
        }
    }
});

/* Custom roleDropdown */
const roleInput = document.getElementById('ld-role');
const roleDropdown = document.getElementById("role-dropdown");
const roles = roleDropdown.getElementsByTagName("li");
// Update input value when an option is clicked
for (let role of roles) {
    role.addEventListener("click", () => {
        document.getElementById('ld-role').value = role.innerText;
        roleDropdown.classList.remove("show");
    });
}
// Show dropdown on focus
roleInput.addEventListener('focus', async () => {
    roleDropdown.classList.add("show");
});
// Hide dropdown when clicking outside
globalThis.addEventListener("click", (event) => {
    if (event.target !== roleInput && !roleDropdown.contains(event.target)) {
        roleDropdown.classList.remove("show");
    }
});

/* Copy button: copies description textarea to clipboard */
document.getElementById('ld-copy-btn').addEventListener('click', function(e) {
    e.preventDefault();
    const ta = document.getElementById('ld-desc-textarea');
    navigator.clipboard.writeText(ta.value).then(() => {
        this.classList.add('copy-success');
        this.textContent = '✓ Copied';
        setTimeout(() => { this.classList.remove('copy-success'); this.innerHTML = '&#128203; Copy'; }, 1500);
    });
});

/* Progressions / History buttons (stubs — to be developed later) */
document.getElementById('ld-progressions-btn').addEventListener('click', () => { /* stub */ });
document.getElementById('ld-history-btn').addEventListener('click', () => { /* stub */ });

/* New Lore */
document.getElementById('lore-new-btn').addEventListener('click', async () => {
    document.getElementById("ld-id").value = 0;
    await openLoreDetails(0)
});

/* Lore click: open details for the clicked lore, or close if already active */
document.querySelectorAll('.lore').forEach(lore => {
    lore.addEventListener('click', () => {
        const id = lore.dataset.id;
        if (activeEntry === id) {
            details.classList.remove('open');
            lore.classList.remove('active');
            activeEntry = null;
            return;
        }
        activeEntry = id;
        document.querySelectorAll('.lore').forEach(x => x.classList.remove('active'));
        lore.classList.add('active');
        openLoreDetails(id);
    });
});

/* Close button: hides the details panel */
document.getElementById('ld-close').addEventListener('click', () => {
    details.classList.remove('open');
    document.querySelectorAll('.lore').forEach(e => e.classList.remove('active'));
    activeEntry = null;
});

/* Details sub-tab switching (only non-disabled tabs respond) */
document.querySelectorAll('.ld-tab:not(.disabled)').forEach(tab => {
    tab.addEventListener('click', () => {
        document.querySelectorAll('.ld-tab').forEach(t => t.classList.remove('active'));
        tab.classList.add('active');
    });
});

/* Details panel resize: clamps width between 1/6 and 1/5 of screen */
const cdResizer = document.getElementById('ld-resizer');
let cdDrag = false, cdStartX, cdStartW;
cdResizer.addEventListener('mousedown', e => {
    cdDrag = true;
    cdStartX = e.clientX;
    cdStartW = details.offsetWidth;
    cdResizer.classList.add('dragging');
    e.preventDefault();
});
document.addEventListener('mousemove', e => {
    if (!cdDrag) return;
    const minW = window.innerWidth * 0.15;
    const maxW = window.innerWidth * 0.25;
    const newW = Math.max(minW, Math.min(maxW, cdStartW + e.clientX - cdStartX));
    const percentageW = (newW / window.innerWidth) * 100;
    details.style.width = percentageW + '%';
    details.style.minWidth = percentageW + '%';
    details.style.maxWidth = percentageW + '%';
});
document.addEventListener('mouseup', () => { cdDrag = false; cdResizer.classList.remove('dragging'); });

/* ====== END LORE DETAILS PANEL ====== */


/* ====== FRAME RESIZERS ====== */

const writePanel = document.getElementById('write-panel');

/* Column resizer: adjusts the left/right column split of #write-panel */
const colRes = document.getElementById('col-resizer');
let colDrag = false, colStartX, colStartPct;
colRes.addEventListener('mousedown', e => {
    colDrag = true;
    colStartX = e.clientX;
    const cols = getComputedStyle(writePanel).gridTemplateColumns.split(' ');
    colStartPct = parseFloat(cols[0]) / writePanel.offsetWidth * 100;
    colRes.classList.add('dragging');
    e.preventDefault();
});
document.addEventListener('mousemove', e => {
    if (!colDrag) return;
    const delta = e.clientX - colStartX;
    const newPct = Math.max(20, Math.min(80, colStartPct + delta / writePanel.offsetWidth * 100));
    writePanel.style.gridTemplateColumns = newPct + '% ' + (100 - newPct) + '%';
});
document.addEventListener('mouseup', () => { colDrag = false; colRes.classList.remove('dragging'); });

/* Row resizer: adjusts the top/bottom row split of #write-panel */
const rowRes = document.getElementById('row-resizer');
let rowDrag = false, rowStartY, rowStartPct;
rowRes.addEventListener('mousedown', e => {
    rowDrag = true;
    rowStartY = e.clientY;
    const rows = getComputedStyle(writePanel).gridTemplateRows.split(' ');
    rowStartPct = parseFloat(rows[0]) / writePanel.offsetHeight * 100;
    rowRes.classList.add('dragging');
    e.preventDefault();
});
document.addEventListener('mousemove', e => {
    if (!rowDrag) return;
    const delta = e.clientY - rowStartY;
    const newPct = Math.max(15, Math.min(85, rowStartPct + delta / writePanel.offsetHeight * 100));
    writePanel.style.gridTemplateRows = newPct + '% ' + (100 - newPct) + '%';
});
document.addEventListener('mouseup', () => { rowDrag = false; rowRes.classList.remove('dragging'); });

/* ====== END FRAME RESIZERS ====== */


/* ====== MAP FRAME - NAVIGATION ====== */

document.addEventListener("DOMContentLoaded", () => {
    /* Adjacency map: defines which sectors are reachable from each sector */
    const adjacency = {
        "north-gate": ["north-ext"],
        "north-ext": ["north-gate", "foyer-1f"],
        "foyer-1f": ["north-ext", "south-yard", "east-1f", "west-1f", "east-2f", "west-2f"],
        "south-yard": ["foyer-1f", "south-gate"],
        "south-gate": ["south-yard"],
        "west-1f": ["foyer-1f"],
        "east-1f": ["foyer-1f"],
        "west-2f": ["foyer-1f"],
        "east-2f": ["foyer-1f"]
    };

    const sectors = Array.from(document.querySelectorAll('.sector[id]'));
    const facilities = Array.from(document.querySelectorAll('.facility'));
    let current = "foyer-1f"; // starting location

    /* updateMap: applies enabled/disabled/selected classes based on current sector */
    function updateMap() {
        sectors.forEach(s => {
            s.classList.remove('enabled', 'selected');
            s.classList.add('disabled');
            s.querySelectorAll('.facility').forEach(f => { f.classList.remove('enabled'); f.classList.add('disabled'); });
        });
        const here = document.getElementById(current);
        here.classList.remove('disabled');
        here.classList.add('enabled', 'selected');
        here.querySelectorAll('.facility').forEach(f => { f.classList.remove('disabled'); f.classList.add('enabled'); });
        adjacency[current].forEach(id => {
            const sec = document.getElementById(id);
            if (sec) { sec.classList.remove('disabled'); sec.classList.add('enabled'); }
        });
    }

    /* addPlot: appends a paragraph to #scene-plot with an optional CSS class */
    function addPlot(txt, cls) {
        const p = document.createElement('p');
        p.textContent = txt;
        if (cls) p.className = cls;
        const scene = document.getElementById('scene-plot');
        scene.appendChild(p);
        scene.scrollTop = scene.scrollHeight;
    }

    /* Sector click: move to sector if enabled */
    sectors.forEach(s => s.addEventListener('click', e => {
        e.stopPropagation();
        if (!s.classList.contains('enabled')) return;
        current = s.id;
        const position = s.textContent.trim().split('\n')[0];
        addPlot('=> You go to ' + position, 'go-to-sector');
        updateMap();
        saveMapData(position);
    }));

    /* Facility click: plot interaction if facility is enabled */
    facilities.forEach(f => f.addEventListener('click', e => {
        e.stopPropagation();
        if (!f.classList.contains('enabled')) return;
        const position = f.textContent.trim();
        addPlot('=> You go in ' + position, 'go-in-facility');
        saveMapData(position);
    }));

    function saveMapData(position) {
        const data = {
            position: position,
            sceneId: document.getElementById("scene-id").value,
            scenePlot: document.getElementById("scene-plot").innerHTML,
        };
        fetch("/scene/updateMap", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
                // Uncomment if using Spring Security CSRF:
                // "X-CSRF-TOKEN": document.querySelector('meta[name="_csrf"]').content
            },
            body: JSON.stringify(data)
        }).then(response => {
            if (!response.ok) throw new Error("Network response was not ok");
            return response.json();
        }).then(result => {
            console.log("Plot auto-saved:", result);
        }).catch(error => {
            console.error("Auto-save failed:", error);
        });
    }

    updateMap();

    /* Send button: append player input as a plot line */
    document.querySelector('.send-btn').addEventListener('click', () => {
        const inp = document.getElementById('player-input');
        const val = inp.value.trim();
        if (!val) return;
        addPlot('> ' + val);
        inp.value = '';
    });

    /* Enter key in player input triggers send (Shift+Enter for newline) */
    document.getElementById('player-input').addEventListener('keydown', e => {
        if (e.key === 'Enter' && !e.shiftKey) { e.preventDefault(); document.querySelector('.send-btn').click(); }
    });
});

/* ====== END MAP FRAME - NAVIGATION ====== */


/* ====== PLOT FRAME - SCENE ====== */
document.addEventListener("DOMContentLoaded", () => {
    const fmtBar = document.getElementById('format-toolbar');
    const scenePlot = document.getElementById('scene-plot');
    const sceneSum = document.getElementById('scene-sum');
    let debounceTimer;

    /* positionFormatBar: shows toolbar above selected text; hides it when selection is empty */
    function positionFormatBar() {
        const sel = globalThis.getSelection();
        if (!sel || sel.isCollapsed || sel.toString().trim() === '') {
            fmtBar.classList.remove('visible'); return;
        }
        const range = sel.getRangeAt(0);
        if (!scenePlot.contains(range.commonAncestorContainer)) {
            fmtBar.classList.remove('visible'); return;
        }
        const rect = range.getBoundingClientRect();
        const barW = fmtBar.offsetWidth || 280;
        let left = rect.left + (rect.width / 2) - (barW / 2);
        let top = rect.top + window.scrollY - 44;
        // Clamp to viewport edges
        left = Math.max(8, Math.min(left, window.innerWidth - barW - 8));
        top = Math.max(8, top);
        fmtBar.style.left = left + 'px';
        fmtBar.style.top = top + 'px';
        fmtBar.classList.add('visible');
        updateFormatBtnStates();
    }

    function updateFormatBtnStates() {
        fmtBar.querySelectorAll('.fmt-btn[data-cmd]').forEach(btn => {
            try {
                btn.classList.toggle('active', document.queryCommandState(btn.dataset.cmd));
            } catch (e) {}
        });
    }

    /* --- Auto-Save Functionality --- */
    function saveSceneData() {
        // Use innerHTML because scene-plot is a div containing formatted text
        const data = {
            id: document.getElementById("scene-id").value,
            plot: document.getElementById("scene-plot").innerHTML,
            summary: document.getElementById("scene-sum").textContent // plain text, not innerHTML
        };
        fetch("/scene/updatePlot", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
                // Uncomment if using Spring Security CSRF:
                // "X-CSRF-TOKEN": document.querySelector('meta[name="_csrf"]').content
            },
            body: JSON.stringify(data)
        }).then(response => {
            if (!response.ok) throw new Error("Network response was not ok");
            return response.json();
        }).then(result => {
            console.log("Plot auto-saved:", result);
        }).catch(error => {
            console.error("Auto-save failed:", error);
        });
    }

    // Debounce: Wait 2000ms after typing stops before sending data
    function triggerAutoSave() {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(saveSceneData, 2000);
    }

    /* --- Event Listeners --- */
    // Text selection & typing events
    scenePlot.addEventListener('mouseup', positionFormatBar);
    scenePlot.addEventListener('keyup', positionFormatBar);

    // Text input event
    scenePlot.addEventListener('input', triggerAutoSave);
    sceneSum.addEventListener('input', triggerAutoSave);

    // Hide toolbar when clicking outside
    document.addEventListener('mousedown', e => {
        if (!fmtBar.contains(e.target) && !scenePlot.contains(e.target)) {
            fmtBar.classList.remove('visible');
        }
    });

    // Format button actions
    fmtBar.querySelectorAll('.fmt-btn').forEach(btn => {
        btn.addEventListener('mousedown', e => {
            e.preventDefault();
            document.execCommand(btn.dataset.cmd, false, null);
            updateFormatBtnStates();
            triggerAutoSave(); // Trigger save immediately when user formats text
        });
    });
});

/* ====== END PLOT FRAME - SCENE PLOT ====== */


/* ====== PLOT FRAME - PARAGRAPH SETUP ====== */

/* Paragraph separator: Enter creates <p> instead of <div> in contenteditable */
document.execCommand('defaultParagraphSeparator', false, 'p');

/* Empty plot: ensure at least one <p> so formatting commands have a block to act on */
if (!scenePlot.innerHTML.trim()) scenePlot.innerHTML = '<p><br></p>';

// Extra paragraph commands for the format toolbar (add buttons with these data-cmd values):
// formatBlock (arg 'p' / 'blockquote' / 'h3'), indent, outdent, justifyFull
// e.g. document.execCommand('formatBlock', false, 'blockquote');

/* ====== END PLOT FRAME - PARAGRAPH SETUP ====== */
const apiBase = '/api';
const tokenKey = 'uav_monitor_token';
const usernameKey = 'uav_monitor_username';

const state = {
  summary: null,
  drones: [],
  airspaces: [],
  flightLogs: [],
  positions: [],
  deleteContext: null,
  refreshTimer: null,
};

const bounds = {
  minLng: 116.25,
  maxLng: 116.47,
  minLat: 39.82,
  maxLat: 40.01,
};

const dom = {
  loginView: document.getElementById('loginView'),
  appView: document.getElementById('appView'),
  loginForm: document.getElementById('loginForm'),
  loginUsername: document.getElementById('loginUsername'),
  loginPassword: document.getElementById('loginPassword'),
  loginError: document.getElementById('loginError'),
  currentUserChip: document.getElementById('currentUserChip'),
  logoutBtn: document.getElementById('logoutBtn'),
  apiState: document.getElementById('apiState'),
  summaryCards: document.getElementById('summaryCards'),
  warningCountChip: document.getElementById('warningCountChip'),
  warningList: document.getElementById('warningList'),
  mapSvg: document.getElementById('mapSvg'),
  droneTableBody: document.getElementById('droneTableBody'),
  airspaceTableBody: document.getElementById('airspaceTableBody'),
  flightTableBody: document.getElementById('flightTableBody'),
  positionTableBody: document.getElementById('positionTableBody'),
  deleteModal: document.getElementById('deleteModal'),
  deleteModalTitle: document.getElementById('deleteModalTitle'),
  deleteModalDesc: document.getElementById('deleteModalDesc'),
  deleteConfirmBtn: document.getElementById('deleteConfirmBtn'),
  deleteCancelBtn: document.getElementById('deleteCancelBtn'),
  toastHost: document.getElementById('toastHost'),
};

const ref = {
  droneForm: document.getElementById('droneForm'),
  droneIdField: document.getElementById('droneIdField'),
  droneCodeField: document.getElementById('droneCodeField'),
  droneModelField: document.getElementById('droneModelField'),
  droneOwnerField: document.getElementById('droneOwnerField'),
  droneContactField: document.getElementById('droneContactField'),
  droneStatusField: document.getElementById('droneStatusField'),
  droneResetBtn: document.getElementById('droneResetBtn'),
  airspaceForm: document.getElementById('airspaceForm'),
  airspaceIdField: document.getElementById('airspaceIdField'),
  airspaceNameField: document.getElementById('airspaceNameField'),
  airspaceTypeField: document.getElementById('airspaceTypeField'),
  airspacePolygonField: document.getElementById('airspacePolygonField'),
  airspaceDescField: document.getElementById('airspaceDescField'),
  airspaceResetBtn: document.getElementById('airspaceResetBtn'),
  positionForm: document.getElementById('positionForm'),
  positionDroneField: document.getElementById('positionDroneField'),
  positionLatField: document.getElementById('positionLatField'),
  positionLngField: document.getElementById('positionLngField'),
  positionAltField: document.getElementById('positionAltField'),
  positionSpeedField: document.getElementById('positionSpeedField'),
  positionHeadingField: document.getElementById('positionHeadingField'),
  positionTimeField: document.getElementById('positionTimeField'),
  positionValidField: document.getElementById('positionValidField'),
  newPositionBtn: document.getElementById('newPositionBtn'),
  flightForm: document.getElementById('flightForm'),
  flightDroneField: document.getElementById('flightDroneField'),
  flightAreaField: document.getElementById('flightAreaField'),
  flightStartField: document.getElementById('flightStartField'),
  flightEndField: document.getElementById('flightEndField'),
  flightStatusField: document.getElementById('flightStatusField'),
  refreshBtn: document.getElementById('refreshBtn'),
};

const navLinks = Array.from(document.querySelectorAll('.sidebar-nav a[data-section]'));
const sectionRefs = {
  all: [
    document.getElementById('overviewSection'),
    document.getElementById('overview'),
    document.getElementById('warningSection'),
    document.getElementById('managementSection'),
    document.getElementById('realtimeSection'),
    document.getElementById('droneSection'),
    document.getElementById('airspaceSection'),
    document.getElementById('positionSection'),
    document.getElementById('flightSection'),
  ],
  overview: [
    document.getElementById('overviewSection'),
    document.getElementById('overview'),
  ],
  warning: [document.getElementById('warningSection')],
  drone: [document.getElementById('managementSection'), document.getElementById('droneSection')],
  airspace: [document.getElementById('managementSection'), document.getElementById('airspaceSection')],
  position: [document.getElementById('realtimeSection'), document.getElementById('positionSection')],
  flight: [document.getElementById('realtimeSection'), document.getElementById('flightSection')],
};

const groupParents = {
  drone: document.getElementById('managementSection'),
  airspace: document.getElementById('managementSection'),
  position: document.getElementById('realtimeSection'),
  flight: document.getElementById('realtimeSection'),
};

let activeSection = 'all';

function currentToken() {
  return sessionStorage.getItem(tokenKey);
}

function currentUsername() {
  return sessionStorage.getItem(usernameKey) || '管理员';
}

function setAuth(token, username) {
  sessionStorage.setItem(tokenKey, token);
  sessionStorage.setItem(usernameKey, username);
  dom.currentUserChip.textContent = username;
}

function clearAuth() {
  sessionStorage.removeItem(tokenKey);
  sessionStorage.removeItem(usernameKey);
}

function showLogin(message = '') {
  dom.loginView.classList.remove('hidden');
  dom.appView.classList.add('hidden');
  dom.loginError.textContent = message;
  dom.loginError.classList.toggle('hidden', !message);
}

function showApp() {
  dom.loginView.classList.add('hidden');
  dom.appView.classList.remove('hidden');
  dom.currentUserChip.textContent = currentUsername();
  dom.loginError.classList.add('hidden');
  setSectionView('all');
}

function cnDate(value) {
  if (!value) return '--';
  const date = new Date(value);
  if (Number.isNaN(date.getTime())) return value;
  return new Intl.DateTimeFormat('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit',
    hour12: false,
  }).format(date);
}

function fmtDuration(seconds) {
  const s = Number(seconds) || 0;
  const min = Math.floor(s / 60);
  const sec = s % 60;
  return `${min} 分 ${sec} 秒`;
}

function statusText(value) {
  const dict = {
    ACTIVE: ['启用', 'status-active'],
    INACTIVE: ['停用', 'status-inactive'],
    FORBIDDEN: ['禁飞', 'status-warning'],
    LIMITED: ['限飞', 'status-warning'],
    ALLOWED: ['可飞', 'status-active'],
    COMPLETED: ['完成', 'status-completed'],
    ABORTED: ['中止', 'status-aborted'],
  };
  return dict[value] || [value || '--', ''];
}

function showToast(title, message, type = 'info') {
  const node = document.createElement('div');
  node.className = `toast toast-${type}`;
  node.innerHTML = `<strong>${title}</strong><div>${message}</div>`;
  dom.toastHost.appendChild(node);
  setTimeout(() => node.remove(), 3200);
}

function updateNavActive(section) {
  navLinks.forEach((link) => {
    const isActive = link.dataset.section === section;
    link.classList.toggle('nav-active', isActive);
    link.setAttribute('aria-current', isActive ? 'page' : 'false');
  });
}

function setSectionView(section) {
  activeSection = section;

  Object.entries(sectionRefs).forEach(([key, nodes]) => {
    if (key === 'all') return;
    nodes.forEach((node) => {
      if (!node) return;
      node.classList.add('hidden');
    });
  });

  if (section === 'all') {
    sectionRefs.all.forEach((node) => {
      if (!node) return;
      node.classList.remove('hidden');
    });
    ['managementSection', 'realtimeSection'].forEach((id) => {
      const node = document.getElementById(id);
      if (node) node.classList.remove('single-focus');
    });
    updateNavActive('all');
    return;
  }

  const shown = sectionRefs[section] || [];
  shown.forEach((node) => {
    if (!node) return;
    node.classList.remove('hidden');
  });

  Object.entries(groupParents).forEach(([child, parent]) => {
    if (!parent) return;
    parent.classList.toggle('single-focus', child === section);
  });

  updateNavActive(section);

  const anchor = document.getElementById(
    section === 'overview' ? 'overview' : `${section}Section`,
  );
  if (anchor) {
    anchor.scrollIntoView({ behavior: 'smooth', block: 'start' });
  }
}

function setLoading(loading) {
  dom.apiState.textContent = loading ? '正在刷新数据' : '接口正常';
  dom.apiState.className = `chip ${loading ? 'chip-warning' : 'chip-success'}`;
}

async function request(path, options = {}) {
  const headers = {
    'Content-Type': 'application/json',
    ...(options.headers || {}),
  };
  const token = currentToken();
  if (token && !path.startsWith('/auth/login')) {
    headers['X-Auth-Token'] = token;
  }

  const response = await fetch(`${apiBase}${path}`, {
    ...options,
    headers,
  });

  const payload = await response.json().catch(() => null);
  if (response.status === 401) {
    logout(false);
    throw new Error(payload?.message || '登录已过期，请重新登录');
  }
  if (!response.ok || !payload?.success) {
    throw new Error(payload?.message || '请求失败');
  }
  return payload.data;
}

function polygonToPoints(polygon) {
  if (!Array.isArray(polygon)) return '';
  return polygon
    .map(([lng, lat]) => {
      const { x, y } = toCanvas(lng, lat);
      return `${x},${y}`;
    })
    .join(' ');
}

function toCanvas(lng, lat) {
  const width = 1000;
  const height = 560;
  const x = ((lng - bounds.minLng) / (bounds.maxLng - bounds.minLng)) * (width - 100) + 50;
  const y = height - (((lat - bounds.minLat) / (bounds.maxLat - bounds.minLat)) * (height - 100) + 50);
  return { x, y };
}

function renderSummary() {
  const items = [
    { label: '无人机总数', value: state.summary?.droneCount ?? 0 },
    { label: '空域总数', value: state.summary?.airspaceCount ?? 0 },
    { label: '飞行日志', value: state.summary?.flightLogCount ?? 0 },
    { label: '实时位置', value: state.summary?.positionCount ?? 0 },
  ];

  dom.summaryCards.innerHTML = items
    .map(
      (item) => `
        <div class="stat-card">
          <span>${item.label}</span>
          <strong>${item.value}</strong>
        </div>
      `,
    )
    .join('');

  dom.warningCountChip.textContent = `${state.summary?.warningCount ?? 0} 条预警`;

  const warnings = state.summary?.warningItems || [];
  if (!warnings.length) {
    dom.warningList.innerHTML = '<div class="empty-state">当前没有空域预警，系统运行状态平稳。</div>';
    return;
  }

  dom.warningList.innerHTML = warnings
    .map(
      (warning) => `
        <article class="warning-item">
          <div class="warning-icon">!</div>
          <div>
            <h4>${warning.droneId} · ${warning.airspaceName}</h4>
            <p>${warning.message}，位置：${warning.latitude.toFixed(6)} / ${warning.longitude.toFixed(6)}</p>
          </div>
          <div class="warning-time">${cnDate(warning.timestamp)}</div>
        </article>
      `,
    )
    .join('');
}

function renderMap() {
  const airspacePolygons = state.airspaces.map((airspace) => {
    let polygon = [];
    try {
      polygon = JSON.parse(airspace.polygonJson);
    } catch {
      polygon = [];
    }
    return { ...airspace, polygon };
  });

  const latestByDrone = new Map();
  state.positions.forEach((position) => {
    latestByDrone.set(position.droneId, position);
  });

  const gridLines = [];
  for (let i = 0; i <= 10; i += 1) {
    const x = 50 + (900 / 10) * i;
    const y = 50 + (460 / 10) * i;
    gridLines.push(`<line x1="${x}" y1="50" x2="${x}" y2="510" class="grid-line" />`);
    gridLines.push(`<line x1="50" y1="${y}" x2="950" y2="${y}" class="grid-line" />`);
  }

  const airspaceSvg = airspacePolygons
    .map((airspace) => {
      const cls = airspace.type === 'FORBIDDEN' ? 'poly-forbidden' : airspace.type === 'LIMITED' ? 'poly-limited' : 'poly-allowed';
      const points = polygonToPoints(airspace.polygon);
      const firstPoint = points.split(' ')[0];
      const [labelX = 60, labelY = 60] = firstPoint ? firstPoint.split(',') : [];
      return `
        <polygon points="${points}" class="${cls}" />
        <text x="${labelX}" y="${labelY}" class="poly-label">${airspace.name}</text>
      `;
    })
    .join('');

  const droneSvg = Array.from(latestByDrone.values())
    .map((position) => {
      const { x, y } = toCanvas(position.longitude, position.latitude);
      return `
        <g transform="translate(${x}, ${y})">
          <circle r="11" class="drone-dot ${position.valid ? 'dot-valid' : 'dot-invalid'}"></circle>
          <circle r="21" class="drone-pulse"></circle>
          <text x="16" y="5" class="drone-label">${position.droneId}</text>
        </g>
      `;
    })
    .join('');

  dom.mapSvg.innerHTML = `
    <defs>
      <linearGradient id="gridFade" x1="0" y1="0" x2="1" y2="1">
        <stop offset="0%" stop-color="rgba(148,163,184,0.15)" />
        <stop offset="100%" stop-color="rgba(148,163,184,0.02)" />
      </linearGradient>
    </defs>
    <rect x="30" y="30" width="940" height="500" rx="22" fill="rgba(4, 10, 24, 0.5)" stroke="url(#gridFade)" />
    ${gridLines.join('')}
    ${airspaceSvg}
    ${droneSvg}
    <text x="56" y="38" class="map-title">北</text>
  `;
}

function renderDrones() {
  dom.droneTableBody.innerHTML =
    state.drones
      .map((drone) => {
        const [text, cls] = statusText(drone.status);
        return `
          <tr>
            <td>${drone.droneId}</td>
            <td>${drone.model}</td>
            <td>${drone.ownerName}<br><span class="muted">${drone.ownerContact}</span></td>
            <td><span class="status-tag ${cls}">${text}</span></td>
            <td>
              <div class="row-actions">
                <button class="mini-btn" data-action="edit-drone" data-id="${drone.id}">编辑</button>
                <button class="mini-btn" data-action="delete-drone" data-id="${drone.id}">删除</button>
              </div>
            </td>
          </tr>
        `;
      })
      .join('') || '<tr><td colspan="5"><div class="empty-state">暂无无人机数据</div></td></tr>';
}

function renderAirspaces() {
  dom.airspaceTableBody.innerHTML =
    state.airspaces
      .map((airspace) => {
        const [text, cls] = statusText(airspace.type);
        return `
          <tr>
            <td>${airspace.name}</td>
            <td><span class="status-tag ${cls}">${text}</span></td>
            <td>${airspace.description || '--'}</td>
            <td>
              <div class="row-actions">
                <button class="mini-btn" data-action="edit-airspace" data-id="${airspace.id}">编辑</button>
                <button class="mini-btn" data-action="delete-airspace" data-id="${airspace.id}">删除</button>
              </div>
            </td>
          </tr>
        `;
      })
      .join('') || '<tr><td colspan="4"><div class="empty-state">暂无空域数据</div></td></tr>';
}

function renderFlights() {
  dom.flightTableBody.innerHTML =
    state.flightLogs
      .map((log) => {
        const [text, cls] = statusText(log.status);
        return `
          <tr>
            <td>${log.droneId}</td>
            <td>${fmtDuration(log.duration)}</td>
            <td>${log.areaId ?? '--'}</td>
            <td><span class="status-tag ${cls}">${text}</span></td>
            <td>
              <div class="row-actions">
                <button class="mini-btn" data-action="delete-flight" data-id="${log.id}">删除</button>
              </div>
            </td>
          </tr>
        `;
      })
      .join('') || '<tr><td colspan="5"><div class="empty-state">暂无飞行日志</div></td></tr>';
}

function renderPositions() {
  dom.positionTableBody.innerHTML =
    state.positions
      .map(
        (position) => `
          <tr>
            <td>${position.droneId}</td>
            <td>${position.latitude.toFixed(6)} / ${position.longitude.toFixed(6)}</td>
            <td>${position.altitude.toFixed(1)} m</td>
            <td>${cnDate(position.timestamp)}</td>
          </tr>
        `,
      )
      .join('') || '<tr><td colspan="4"><div class="empty-state">暂无实时位置</div></td></tr>';
}

function refreshView() {
  renderSummary();
  renderMap();
  renderDrones();
  renderAirspaces();
  renderFlights();
  renderPositions();
}

async function loadAll() {
  setLoading(true);
  try {
    const [summary, drones, airspaces, flightLogs, positions] = await Promise.all([
      request('/dashboard/summary'),
      request('/drones'),
      request('/airspaces'),
      request('/flight-logs'),
      request('/positions/latest'),
    ]);

    state.summary = summary;
    state.drones = drones;
    state.airspaces = airspaces;
    state.flightLogs = flightLogs;
    state.positions = positions;
    refreshView();
    setLoading(false);
  } catch (error) {
    setLoading(false);
    showToast('加载失败', error.message, 'error');
  }
}

function resetDroneForm() {
  ref.droneIdField.value = '';
  ref.droneCodeField.value = '';
  ref.droneModelField.value = '';
  ref.droneOwnerField.value = '';
  ref.droneContactField.value = '';
  ref.droneStatusField.value = 'ACTIVE';
}

function fillDroneForm(drone) {
  ref.droneIdField.value = drone.id;
  ref.droneCodeField.value = drone.droneId;
  ref.droneModelField.value = drone.model;
  ref.droneOwnerField.value = drone.ownerName;
  ref.droneContactField.value = drone.ownerContact;
  ref.droneStatusField.value = drone.status;
}

function resetAirspaceForm() {
  ref.airspaceIdField.value = '';
  ref.airspaceNameField.value = '';
  ref.airspaceTypeField.value = 'FORBIDDEN';
  ref.airspacePolygonField.value = '';
  ref.airspaceDescField.value = '';
}

function fillAirspaceForm(airspace) {
  ref.airspaceIdField.value = airspace.id;
  ref.airspaceNameField.value = airspace.name;
  ref.airspaceTypeField.value = airspace.type;
  ref.airspacePolygonField.value = airspace.polygonJson;
  ref.airspaceDescField.value = airspace.description || '';
}

function openDeleteModal({ title, desc, onConfirm }) {
  state.deleteContext = onConfirm;
  dom.deleteModalTitle.textContent = title;
  dom.deleteModalDesc.textContent = desc;
  dom.deleteModal.classList.remove('hidden');
}

function closeDeleteModal() {
  state.deleteContext = null;
  dom.deleteModal.classList.add('hidden');
}

async function handleDelete() {
  if (typeof state.deleteContext === 'function') {
    try {
      await state.deleteContext();
      closeDeleteModal();
    } catch (error) {
      showToast('删除失败', error.message, 'error');
    }
  }
}

function toIsoLocal(value) {
  const date = value instanceof Date ? value : new Date(value);
  const offset = date.getTimezoneOffset() * 60000;
  return new Date(date.getTime() - offset).toISOString().slice(0, 16);
}

async function login(username, password) {
  const data = await request('/auth/login', {
    method: 'POST',
    body: JSON.stringify({ username, password }),
  });
  setAuth(data.token, data.username);
  showApp();
  await loadAll();
}

async function initAuth() {
  const token = currentToken();
  if (!token) {
    showLogin();
    return;
  }

  try {
    const username = await request('/auth/me');
    setAuth(token, username);
    showApp();
    await loadAll();
  } catch {
    clearAuth();
    showLogin('登录已过期，请重新登录。');
  }
}

function logout(showMessage = true) {
  clearAuth();
  state.summary = null;
  state.drones = [];
  state.airspaces = [];
  state.flightLogs = [];
  state.positions = [];
  if (state.refreshTimer) {
    clearInterval(state.refreshTimer);
    state.refreshTimer = null;
  }
  showLogin(showMessage ? '你已退出登录。' : '');
}

dom.loginForm.addEventListener('submit', async (event) => {
  event.preventDefault();
  dom.loginError.classList.add('hidden');
  dom.loginError.textContent = '';

  const username = dom.loginUsername.value.trim();
  const password = dom.loginPassword.value;
  if (!username || !password) {
    dom.loginError.textContent = '账号和密码都不能为空。';
    dom.loginError.classList.remove('hidden');
    return;
  }

  try {
    await login(username, password);
  } catch (error) {
    dom.loginError.textContent = error.message;
    dom.loginError.classList.remove('hidden');
  }
});

navLinks.forEach((link) => {
  link.addEventListener('click', (event) => {
    event.preventDefault();
    setSectionView(link.dataset.section || 'all');
  });
});

ref.droneForm.addEventListener('submit', async (event) => {
  event.preventDefault();
  const id = ref.droneIdField.value;
  const body = {
    droneId: ref.droneCodeField.value.trim(),
    model: ref.droneModelField.value.trim(),
    ownerName: ref.droneOwnerField.value.trim(),
    ownerContact: ref.droneContactField.value.trim(),
    status: ref.droneStatusField.value,
  };

  try {
    await request(id ? `/drones/${id}` : '/drones', {
      method: id ? 'PUT' : 'POST',
      body: JSON.stringify(body),
    });
    showToast('保存成功', '无人机信息已写入数据库', 'success');
    resetDroneForm();
    await loadAll();
  } catch (error) {
    showToast('保存失败', error.message, 'error');
  }
});

ref.airspaceForm.addEventListener('submit', async (event) => {
  event.preventDefault();
  const id = ref.airspaceIdField.value;
  const body = {
    name: ref.airspaceNameField.value.trim(),
    type: ref.airspaceTypeField.value,
    polygonJson: ref.airspacePolygonField.value.trim(),
    description: ref.airspaceDescField.value.trim(),
  };

  try {
    JSON.parse(body.polygonJson);
    await request(id ? `/airspaces/${id}` : '/airspaces', {
      method: id ? 'PUT' : 'POST',
      body: JSON.stringify(body),
    });
    showToast('保存成功', '空域信息已更新', 'success');
    resetAirspaceForm();
    await loadAll();
  } catch (error) {
    showToast('保存失败', error.message, 'error');
  }
});

ref.positionForm.addEventListener('submit', async (event) => {
  event.preventDefault();
  const body = {
    droneId: ref.positionDroneField.value.trim(),
    latitude: Number(ref.positionLatField.value),
    longitude: Number(ref.positionLngField.value),
    altitude: Number(ref.positionAltField.value),
    speed: Number(ref.positionSpeedField.value),
    heading: Number(ref.positionHeadingField.value),
    timestamp: ref.positionTimeField.value,
    valid: ref.positionValidField.value === 'true',
  };

  try {
    await request('/positions', {
      method: 'POST',
      body: JSON.stringify(body),
    });
    showToast('上报成功', '实时位置已写入并刷新展示', 'success');
    await loadAll();
  } catch (error) {
    showToast('上报失败', error.message, 'error');
  }
});

ref.flightForm.addEventListener('submit', async (event) => {
  event.preventDefault();
  const start = new Date(ref.flightStartField.value);
  const end = new Date(ref.flightEndField.value);
  const duration = Math.max(0, Math.floor((end.getTime() - start.getTime()) / 1000));
  const body = {
    droneId: ref.flightDroneField.value.trim(),
    areaId: ref.flightAreaField.value ? Number(ref.flightAreaField.value) : null,
    startTime: ref.flightStartField.value,
    endTime: ref.flightEndField.value,
    duration,
    status: ref.flightStatusField.value,
  };

  try {
    await request('/flight-logs', {
      method: 'POST',
      body: JSON.stringify(body),
    });
    showToast('保存成功', '飞行日志已写入数据库', 'success');
    await loadAll();
  } catch (error) {
    showToast('保存失败', error.message, 'error');
  }
});

document.body.addEventListener('click', async (event) => {
  const target = event.target.closest('[data-action]');
  if (!target) return;

  const { action, id } = target.dataset;
  if (action === 'edit-drone') {
    const drone = state.drones.find((item) => String(item.id) === String(id));
    if (drone) {
      fillDroneForm(drone);
      showToast('已填入编辑表单', '请修改后点击保存无人机按钮', 'info');
    }
    return;
  }
  if (action === 'delete-drone') {
    const drone = state.drones.find((item) => String(item.id) === String(id));
    if (!drone) return;
    openDeleteModal({
      title: '确认删除无人机',
      desc: `你即将删除无人机「${drone.droneId}」。删除后该记录将从数据库移除，且无法恢复。`,
      onConfirm: async () => {
        await request(`/drones/${id}`, { method: 'DELETE' });
        showToast('删除成功', '无人机记录已移除', 'success');
        resetDroneForm();
        await loadAll();
      },
    });
    return;
  }
  if (action === 'edit-airspace') {
    const airspace = state.airspaces.find((item) => String(item.id) === String(id));
    if (airspace) {
      fillAirspaceForm(airspace);
      showToast('已填入编辑表单', '请修改后点击保存空域按钮', 'info');
    }
    return;
  }
  if (action === 'delete-airspace') {
    const airspace = state.airspaces.find((item) => String(item.id) === String(id));
    if (!airspace) return;
    openDeleteModal({
      title: '确认删除空域',
      desc: `你即将删除空域「${airspace.name}」。系统将不再对该空域进行碰撞判断。`,
      onConfirm: async () => {
        await request(`/airspaces/${id}`, { method: 'DELETE' });
        showToast('删除成功', '空域记录已移除', 'success');
        resetAirspaceForm();
        await loadAll();
      },
    });
    return;
  }
  if (action === 'delete-flight') {
    const flight = state.flightLogs.find((item) => String(item.id) === String(id));
    if (!flight) return;
    openDeleteModal({
      title: '确认删除飞行日志',
      desc: `你即将删除无人机 ${flight.droneId} 的飞行记录。删除后无法恢复。`,
      onConfirm: async () => {
        await request(`/flight-logs/${id}`, { method: 'DELETE' });
        showToast('删除成功', '飞行日志已移除', 'success');
        await loadAll();
      },
    });
  }
});

dom.deleteCancelBtn.addEventListener('click', closeDeleteModal);
dom.deleteConfirmBtn.addEventListener('click', handleDelete);
dom.deleteModal.addEventListener('click', (event) => {
  if (event.target === dom.deleteModal) closeDeleteModal();
});

dom.refreshBtn.addEventListener('click', loadAll);
dom.logoutBtn.addEventListener('click', () => logout(true));
ref.droneResetBtn.addEventListener('click', resetDroneForm);
ref.airspaceResetBtn.addEventListener('click', resetAirspaceForm);
ref.newPositionBtn.addEventListener('click', () => {
  setSectionView('position');
  document.getElementById('positionForm').scrollIntoView({ behavior: 'smooth', block: 'center' });
});

ref.positionTimeField.value = toIsoLocal(new Date());
ref.flightStartField.value = toIsoLocal(new Date(Date.now() - 18 * 60 * 1000));
ref.flightEndField.value = toIsoLocal(new Date());

initAuth();

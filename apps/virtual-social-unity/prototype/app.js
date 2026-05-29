const loginScreen = document.getElementById("login-screen");
const homeScreen = document.getElementById("home-screen");
const loginButton = document.getElementById("login-button");
const loginNativeButton = document.getElementById("login-native-button");
const logoutButton = document.getElementById("logout-button");
const loginName = document.getElementById("login-name");
const loginPassword = document.getElementById("login-password");
const actionNativeLoginButton = document.getElementById("action-native-login-button");
const actionPingBackendButton = document.getElementById("action-ping-backend-button");
const actionOpenWalletButton = document.getElementById("action-open-wallet-button");
const actionJoinRoomButton = document.getElementById("action-join-room-button");
const homeGreeting = document.getElementById("home-greeting");
const sideUsername = document.getElementById("side-username");
const sideAvatar = document.getElementById("side-avatar");
const profileUsername = document.getElementById("profile-username");
const bridgeStatusSide = document.getElementById("bridge-status-side");
const serverTime = document.getElementById("server-time");
const resourceVersion = document.getElementById("resource-version");
const metricFriends = document.getElementById("metric-friends");
const metricRooms = document.getElementById("metric-rooms");
const metricUnread = document.getElementById("metric-unread");
const metricCoins = document.getElementById("metric-coins");
const metricBridgeStatus = document.getElementById("metric-bridge-status");
const bootstrapEnvironmentWeb = document.getElementById("bootstrap-environment-web");
const bootstrapApiBaseWeb = document.getElementById("bootstrap-api-base-web");
const bootstrapResourceWeb = document.getElementById("bootstrap-resource-web");
const bootstrapHotupdateWeb = document.getElementById("bootstrap-hotupdate-web");
const bootstrapBridgeWeb = document.getElementById("bootstrap-bridge-web");
const bootstrapLoginWeb = document.getElementById("bootstrap-login-web");
const runtimeEntryWeb = document.getElementById("runtime-entry-web");
const runtimeFirstcallWeb = document.getElementById("runtime-firstcall-web");
const runtimeResourceWeb = document.getElementById("runtime-resource-web");
const runtimeNetworkWeb = document.getElementById("runtime-network-web");
const runtimeTokenWeb = document.getElementById("runtime-token-web");
const requestBlueprint1Web = document.getElementById("request-blueprint-1-web");
const requestBlueprint1PurposeWeb = document.getElementById("request-blueprint-1-purpose-web");
const requestBlueprint2Web = document.getElementById("request-blueprint-2-web");
const requestBlueprint2PurposeWeb = document.getElementById("request-blueprint-2-purpose-web");
const diagnosticsSessionWeb = document.getElementById("diagnostics-session-web");
const diagnosticsBridgeWeb = document.getElementById("diagnostics-bridge-web");
const diagnosticsResourceWeb = document.getElementById("diagnostics-resource-web");
const diagnosticsHeaderWeb = document.getElementById("diagnostics-header-web");
const actionSummary = document.getElementById("action-summary");
const feedList = document.getElementById("feed-list");
const contractChain = document.getElementById("contract-chain");
const messagesList = document.getElementById("messages-list");
const roomsList = document.getElementById("rooms-list");
const messageThreadTitle = document.getElementById("message-thread-title");
const profileRoomsJoined = document.getElementById("profile-rooms-joined");
const profileFriends = document.getElementById("profile-friends");
const profileSavedLooks = document.getElementById("profile-saved-looks");
const tabs = Array.from(document.querySelectorAll(".tab"));
const panels = Array.from(document.querySelectorAll(".tab-panel"));
let shellData = null;
let chainContracts = null;

function showLogin() {
  loginScreen.classList.add("active");
  homeScreen.classList.remove("active");
  activateTab("home");
}

function activateTab(tabName) {
  tabs.forEach((tab) => {
    tab.classList.toggle("active", tab.dataset.tab === tabName);
  });

  panels.forEach((panel) => {
    panel.classList.toggle("active", panel.dataset.panel === tabName);
  });
}

function showHome(name) {
  const resolvedName = name.trim() || "Guest";
  const avatarText = resolvedName.slice(0, 1).toUpperCase();

  homeGreeting.textContent = `Welcome back, ${resolvedName}`;
  sideUsername.textContent = resolvedName;
  profileUsername.textContent = resolvedName;
  sideAvatar.textContent = avatarText;

  if (shellData?.diagnostics) {
    shellData.diagnostics.sessionState = `logged-in / ${resolvedName}`;
    shellData.diagnostics.bridgeMode = `${shellData.bootstrapContext.nativeBridgeMode} / frontend-form`;
    shellData.diagnostics.networkHeaderPreview = "Authorization: none";
    shellData.runtimePipeline.tokenPolicy = "guest-before-login";
    shellData.actionSummary = "Entered lobby through the frontend-only login form.";
    renderShellData(shellData);
  }

  loginScreen.classList.remove("active");
  homeScreen.classList.add("active");
}

function renderShellData(model) {
  shellData = model;

  metricFriends.textContent = `${model.dashboard.onlineFriends} online`;
  metricRooms.textContent = `${model.dashboard.activeRooms} active`;
  metricUnread.textContent = `${model.dashboard.unreadMessages} messages`;
  metricCoins.textContent = `${model.dashboard.coins} coins`;
  metricBridgeStatus.textContent = model.dashboard.bridgeStatus;
  bridgeStatusSide.textContent = model.dashboard.bridgeStatus;
  serverTime.textContent = model.bootstrapPing.data.serverTime;
  resourceVersion.textContent = `Resource package version ${model.bootstrapPing.data.resourcePackageVersion}`;
  bootstrapEnvironmentWeb.textContent = model.bootstrapContext.environmentName;
  bootstrapApiBaseWeb.textContent = model.bootstrapContext.apiBaseUrl;
  bootstrapResourceWeb.textContent = model.bootstrapContext.resourcePackageVersion;
  bootstrapHotupdateWeb.textContent = model.bootstrapContext.hotUpdateMode;
  bootstrapBridgeWeb.textContent = model.bootstrapContext.nativeBridgeMode;
  bootstrapLoginWeb.textContent = "frontend-form";
  runtimeEntryWeb.textContent = model.runtimePipeline.entryPolicy;
  runtimeFirstcallWeb.textContent = model.runtimePipeline.firstRemoteCall;
  runtimeResourceWeb.textContent = model.runtimePipeline.resourcePolicy;
  runtimeNetworkWeb.textContent = model.runtimePipeline.networkTransport;
  runtimeTokenWeb.textContent = model.runtimePipeline.tokenPolicy;
  applyRequestBlueprint(model.requestBlueprints, 0, requestBlueprint1Web, requestBlueprint1PurposeWeb);
  applyRequestBlueprint(model.requestBlueprints, 1, requestBlueprint2Web, requestBlueprint2PurposeWeb);
  diagnosticsSessionWeb.textContent = model.diagnostics.sessionState;
  diagnosticsBridgeWeb.textContent = model.diagnostics.bridgeMode;
  diagnosticsResourceWeb.textContent = model.diagnostics.resourceMode;
  diagnosticsHeaderWeb.textContent = model.diagnostics.networkHeaderPreview;
  actionSummary.textContent = model.actionSummary || "Quick actions are ready for frontend-only interaction.";
  profileRoomsJoined.textContent = model.profile.roomsJoined;
  profileFriends.textContent = model.profile.friends;
  profileSavedLooks.textContent = model.profile.savedLooks;

  feedList.innerHTML = model.feed
    .map((item) => `
      <div class="feed-item">
        <span class="feed-tag">${item.category}</span>
        <span>${item.message}</span>
      </div>
    `)
    .join("");

  messagesList.innerHTML = model.messages
    .map((item, index) => `
      <div class="list-item ${index === 0 ? "active-list-item" : ""}">
        <strong>${item.title}</strong>
        <span>${item.summary}</span>
      </div>
    `)
    .join("");

  roomsList.innerHTML = model.rooms
    .map((room, index) => `
      <article class="tile room-card ${index === 0 ? "featured-room" : ""}">
        <p class="tile-label">${room.tag}</p>
        <h2>${room.name}</h2>
        <p>${room.description}</p>
        <span class="room-meta">${room.meta}</span>
      </article>
    `)
    .join("");

  if (model.messages.length > 0) {
    messageThreadTitle.textContent = model.messages[0].title;
  }
}

function renderContractChain(chain) {
  chainContracts = chain;

  contractChain.innerHTML = [
    {
      stage: "Unity Request",
      file: "phase1-auth-login-onekey-unity-request.json",
      lines: [
        `method: ${chain.unityRequest.method}`,
        `requestId: ${chain.unityRequest.requestId}`,
        `traceSource: ${chain.unityRequest.payload.traceSource}`
      ]
    },
    {
      stage: "Android Callback",
      file: "phase1-auth-login-onekey-android-callback.json",
      lines: [
        `channel: ${chain.androidCallback.payload.channel}`,
        `sdkCode: ${chain.androidCallback.payload.sdkCode}`,
        `deviceId: ${chain.androidCallback.payload.deviceId}`
      ]
    },
    {
      stage: "Backend Exchange",
      file: "phase1-auth-login-exchange-request.json",
      lines: [
        `channel: ${chain.backendExchangeRequest.channel}`,
        `sdkCode: ${chain.backendExchangeRequest.sdkCode}`,
        `deviceInfo.platform: ${chain.backendExchangeRequest.deviceInfo.platform}`
      ]
    },
    {
      stage: "Backend Success",
      file: "phase1-auth-login-exchange-success-response.json",
      lines: [
        `accessToken: ${chain.backendExchangeSuccess.data.accessToken}`,
        `nickname: ${chain.backendExchangeSuccess.data.user.nickname}`,
        `isNewUser: ${chain.backendExchangeSuccess.data.isNewUser}`
      ]
    }
  ].map((item) => `
      <div class="contract-stage">
        <div class="contract-stage-head">
          <strong>${item.stage}</strong>
          <span>${item.file}</span>
        </div>
        ${item.lines.map((line) => `<div class="contract-line">${line}</div>`).join("")}
      </div>
    `).join("");
}

function applyRequestBlueprint(items, index, nameElement, purposeElement) {
  if (!nameElement || !purposeElement) {
    return;
  }

  if (!items || items.length <= index) {
    nameElement.textContent = "";
    purposeElement.textContent = "";
    return;
  }

  const item = items[index];
  nameElement.textContent = `${item.method} ${item.path}`;
  purposeElement.textContent = `${item.name}: ${item.purpose}`;
}

function pushFeed(category, message) {
  const nextFeed = [{ category, message }, ...(shellData.feed || [])].slice(0, 3);
  shellData.feed = nextFeed;
}

function runNativeLoginAction() {
  const currentName = sideUsername.textContent || "Guest";
  shellData.diagnostics.sessionState = `logged-in / ${currentName}`;
  shellData.diagnostics.bridgeMode = `${shellData.bootstrapContext.nativeBridgeMode} / mock-one-key`;
  shellData.diagnostics.networkHeaderPreview = "Authorization: Bearer mock-native-token";
  shellData.runtimePipeline.tokenPolicy = "attached-after-login";
  shellData.actionSummary = "Native login mock completed through the bridge-ready path.";
  pushFeed("Auth", "Native login mock refreshed the session path and auth header preview.");
  renderShellData(shellData);
}

function runPingBackendAction() {
  shellData.dashboard.bridgeStatus = "Ping OK";
  shellData.actionSummary = "Simulated backend ping finished successfully.";
  pushFeed("System", "Mock bootstrap ping returned 200 and kept the current shell alive.");
  renderShellData(shellData);
}

function runOpenWalletAction() {
  shellData.dashboard.coins += 8;
  shellData.actionSummary = "Wallet mock opened and balance increased by 8 demo coins.";
  pushFeed("Wallet", "Wallet drawer mock opened and added 8 demo coins for visible feedback.");
  renderShellData(shellData);
}

function runJoinRoomAction() {
  shellData.dashboard.activeRooms += 1;
  shellData.dashboard.unreadMessages += 1;
  shellData.dashboard.onlineFriends += 2;
  shellData.actionSummary = "Featured room mock joined and lobby counters refreshed.";
  pushFeed("Room", "Joined Orbit Lounge mock flow and refreshed active room counters.");
  renderShellData(shellData);
}

async function loadShellData() {
  try {
    const response = await fetch("./data/home-shell.json", { cache: "no-store" });
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`);
    }
    const model = await response.json();
    renderShellData(model);
  } catch (error) {
    console.error("Failed to load shell data", error);
  }
}

async function loadContractChain() {
  try {
    const response = await fetch("./data/login-chain.json", { cache: "no-store" });
    if (!response.ok) {
      throw new Error(`HTTP ${response.status}`);
    }

    const model = await response.json();
    renderContractChain(model);
  } catch (error) {
    console.error("Failed to load contract chain", error);
  }
}

loginButton.addEventListener("click", () => {
  const name = loginName.value || "Guest";
  showHome(name);
});

loginNativeButton.addEventListener("click", () => {
  const name = loginName.value || "Guest";
  showHome(name);
});

actionNativeLoginButton.addEventListener("click", runNativeLoginAction);
actionPingBackendButton.addEventListener("click", runPingBackendAction);
actionOpenWalletButton.addEventListener("click", runOpenWalletAction);
actionJoinRoomButton.addEventListener("click", runJoinRoomAction);

logoutButton.addEventListener("click", () => {
  loginName.value = "";
  loginPassword.value = "";
  if (shellData?.diagnostics) {
    shellData.diagnostics.sessionState = "guest / Guest";
    shellData.diagnostics.bridgeMode = `${shellData.bootstrapContext.nativeBridgeMode} / frontend-form`;
    shellData.diagnostics.networkHeaderPreview = "Authorization: none";
    shellData.runtimePipeline.tokenPolicy = "guest-before-login";
    shellData.actionSummary = "Returned to login shell and cleared the prototype session.";
  }
  showLogin();
});

tabs.forEach((tab) => {
  tab.addEventListener("click", () => {
    activateTab(tab.dataset.tab);
  });
});

loadShellData();
loadContractChain();

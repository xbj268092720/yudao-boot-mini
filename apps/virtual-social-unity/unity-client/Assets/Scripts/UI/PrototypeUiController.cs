using UnityEngine;
using UnityEngine.UIElements;
using VirtualSocialUnity.App;
using VirtualSocialUnity.Home;
using VirtualSocialUnity.Prototype;

namespace VirtualSocialUnity.UI
{
    /// <summary>
    /// Runtime UI Toolkit controller for the placeholder login and home flow.
    /// Attach this to a GameObject with a UIDocument after the Unity project is opened.
    /// </summary>
    public sealed class PrototypeUiController : MonoBehaviour
    {
        private AppContext _appContext;
        private PrototypeState _state;
        private readonly PrototypeScreenPresentationAssembler _screenPresentationAssembler = new PrototypeScreenPresentationAssembler();
        private VisualElement _loginScreen;
        private VisualElement _homeScreen;
        private TextField _nameInput;
        private TextField _passwordInput;
        private Label _loginHeroTitle;
        private Label _loginHeroSubtitle;
        private Label _loginEntryHint;
        private Label _homeGreeting;
        private Label _sideUserName;
        private Label _sideAvatar;
        private Label _profileUserName;
        private Label _summaryBridgeStatus;
        private Label _bootstrapServerTime;
        private Label _bootstrapResourcePing;
        private Label _friendsMetric;
        private Label _roomsMetric;
        private Label _inboxMetric;
        private Label _walletMetric;
        private Label _statusMetric;
        private Label _feedTag1;
        private Label _feedTag2;
        private Label _feedTag3;
        private Label _feedMessage1;
        private Label _feedMessage2;
        private Label _feedMessage3;
        private Label _messageTitle1;
        private Label _messageTitle2;
        private Label _messageTitle3;
        private Label _messageSummary1;
        private Label _messageSummary2;
        private Label _messageSummary3;
        private Label _messageThreadTitle;
        private Label _roomTag1;
        private Label _roomTag2;
        private Label _roomTag3;
        private Label _roomName1;
        private Label _roomName2;
        private Label _roomName3;
        private Label _roomDescription1;
        private Label _roomDescription2;
        private Label _roomDescription3;
        private Label _roomMeta1;
        private Label _roomMeta2;
        private Label _roomMeta3;
        private Label _profileRoomsJoined;
        private Label _profileFriends;
        private Label _profileSavedLooks;
        private Label _bootstrapEnvironment;
        private Label _bootstrapApiBase;
        private Label _bootstrapResourceVersion;
        private Label _bootstrapLoginChannel;
        private Label _runtimeEntryPolicy;
        private Label _runtimeFirstCall;
        private Label _runtimeResourcePolicy;
        private Label _runtimeTokenPolicy;
        private Label _requestBlueprint1Name;
        private Label _requestBlueprint1Purpose;
        private Label _requestBlueprint2Name;
        private Label _requestBlueprint2Purpose;
        private Label _diagnosticsSessionState;
        private Label _diagnosticsBridgeMode;
        private Label _diagnosticsResourceMode;
        private Label _diagnosticsHeaderPreview;
        private Label _actionSummary;
        private Button _tabPlazaButton;
        private Button _tabDiscoverButton;
        private Button _tabChatButton;
        private Button _tabNotificationsButton;
        private Button _tabMeButton;
        private Button _actionNativeLoginButton;
        private Button _actionPingBackendButton;
        private Button _actionOpenWalletButton;
        private Button _actionJoinRoomButton;
        private VisualElement _loginChainList;
        private VisualElement _tabPlazaPanel;
        private VisualElement _tabDiscoverPanel;
        private VisualElement _tabChatPanel;
        private VisualElement _tabNotificationsPanel;
        private VisualElement _tabMePanel;

        private void Awake()
        {
            _appContext = AppBootstrap.CreateAppContext();
            _state = _appContext.PrototypeState;
        }

        private void OnEnable()
        {
            var document = GetComponent<UIDocument>();
            if (document == null)
            {
                return;
            }

            var root = document.rootVisualElement;
            _loginScreen = root.Q<VisualElement>("login-screen");
            _homeScreen = root.Q<VisualElement>("home-screen");
            _nameInput = root.Q<TextField>("login-name-input");
            _passwordInput = root.Q<TextField>("login-password-input");
            _loginHeroTitle = root.Q<Label>("login-hero-title");
            _loginHeroSubtitle = root.Q<Label>("login-hero-subtitle");
            _loginEntryHint = root.Q<Label>("login-entry-hint");
            _homeGreeting = root.Q<Label>("home-greeting");
            _sideUserName = root.Q<Label>("side-username");
            _sideAvatar = root.Q<Label>("side-avatar");
            _profileUserName = root.Q<Label>("profile-username");
            _summaryBridgeStatus = root.Q<Label>("summary-bridge-status");
            _bootstrapServerTime = root.Q<Label>("bootstrap-server-time");
            _bootstrapResourcePing = root.Q<Label>("bootstrap-resource-ping");
            _friendsMetric = root.Q<Label>("metric-friends");
            _roomsMetric = root.Q<Label>("metric-rooms");
            _inboxMetric = root.Q<Label>("metric-inbox");
            _walletMetric = root.Q<Label>("metric-wallet");
            _statusMetric = root.Q<Label>("metric-status");
            _feedTag1 = root.Q<Label>("feed-tag-1");
            _feedTag2 = root.Q<Label>("feed-tag-2");
            _feedTag3 = root.Q<Label>("feed-tag-3");
            _feedMessage1 = root.Q<Label>("feed-message-1");
            _feedMessage2 = root.Q<Label>("feed-message-2");
            _feedMessage3 = root.Q<Label>("feed-message-3");
            _messageTitle1 = root.Q<Label>("message-title-1");
            _messageTitle2 = root.Q<Label>("message-title-2");
            _messageTitle3 = root.Q<Label>("message-title-3");
            _messageSummary1 = root.Q<Label>("message-summary-1");
            _messageSummary2 = root.Q<Label>("message-summary-2");
            _messageSummary3 = root.Q<Label>("message-summary-3");
            _messageThreadTitle = root.Q<Label>("message-thread-title");
            _roomTag1 = root.Q<Label>("room-tag-1");
            _roomTag2 = root.Q<Label>("room-tag-2");
            _roomTag3 = root.Q<Label>("room-tag-3");
            _roomName1 = root.Q<Label>("room-name-1");
            _roomName2 = root.Q<Label>("room-name-2");
            _roomName3 = root.Q<Label>("room-name-3");
            _roomDescription1 = root.Q<Label>("room-description-1");
            _roomDescription2 = root.Q<Label>("room-description-2");
            _roomDescription3 = root.Q<Label>("room-description-3");
            _roomMeta1 = root.Q<Label>("room-meta-1");
            _roomMeta2 = root.Q<Label>("room-meta-2");
            _roomMeta3 = root.Q<Label>("room-meta-3");
            _profileRoomsJoined = root.Q<Label>("profile-rooms-joined");
            _profileFriends = root.Q<Label>("profile-friends");
            _profileSavedLooks = root.Q<Label>("profile-saved-looks");
            _bootstrapEnvironment = root.Q<Label>("bootstrap-environment");
            _bootstrapApiBase = root.Q<Label>("bootstrap-api-base");
            _bootstrapResourceVersion = root.Q<Label>("bootstrap-resource-version");
            _bootstrapLoginChannel = root.Q<Label>("bootstrap-login-channel");
            _runtimeEntryPolicy = root.Q<Label>("runtime-entry-policy");
            _runtimeFirstCall = root.Q<Label>("runtime-first-call");
            _runtimeResourcePolicy = root.Q<Label>("runtime-resource-policy");
            _runtimeTokenPolicy = root.Q<Label>("runtime-token-policy");
            _requestBlueprint1Name = root.Q<Label>("request-blueprint-1-name");
            _requestBlueprint1Purpose = root.Q<Label>("request-blueprint-1-purpose");
            _requestBlueprint2Name = root.Q<Label>("request-blueprint-2-name");
            _requestBlueprint2Purpose = root.Q<Label>("request-blueprint-2-purpose");
            _diagnosticsSessionState = root.Q<Label>("diagnostics-session-state");
            _diagnosticsBridgeMode = root.Q<Label>("diagnostics-bridge-mode");
            _diagnosticsResourceMode = root.Q<Label>("diagnostics-resource-mode");
            _diagnosticsHeaderPreview = root.Q<Label>("diagnostics-header-preview");
            _actionSummary = root.Q<Label>("action-summary");
            _tabPlazaButton = root.Q<Button>("tab-plaza-button");
            _tabDiscoverButton = root.Q<Button>("tab-discover-button");
            _tabChatButton = root.Q<Button>("tab-chat-button");
            _tabNotificationsButton = root.Q<Button>("tab-notifications-button");
            _tabMeButton = root.Q<Button>("tab-me-button");
            _actionNativeLoginButton = root.Q<Button>("action-native-login-button");
            _actionPingBackendButton = root.Q<Button>("action-ping-backend-button");
            _actionOpenWalletButton = root.Q<Button>("action-open-wallet-button");
            _actionJoinRoomButton = root.Q<Button>("action-join-room-button");
            _loginChainList = root.Q<VisualElement>("login-chain-list");
            _tabPlazaPanel = root.Q<VisualElement>("tab-plaza-panel");
            _tabDiscoverPanel = root.Q<VisualElement>("tab-discover-panel");
            _tabChatPanel = root.Q<VisualElement>("tab-chat-panel");
            _tabNotificationsPanel = root.Q<VisualElement>("tab-notifications-panel");
            _tabMePanel = root.Q<VisualElement>("tab-me-panel");

            root.Q<Button>("login-submit-button").clicked += HandleLogin;
            root.Q<Button>("login-native-button").clicked += HandleNativeLogin;
            root.Q<Button>("home-logout-button").clicked += HandleLogout;
            BindTabButton(_tabPlazaButton, PrototypeTabs.Plaza);
            BindTabButton(_tabDiscoverButton, PrototypeTabs.Discover);
            BindTabButton(_tabChatButton, PrototypeTabs.Chat);
            BindTabButton(_tabNotificationsButton, PrototypeTabs.Notifications);
            BindTabButton(_tabMeButton, PrototypeTabs.Me);
            BindActionButton(_actionNativeLoginButton, HandleActionNativeLogin);
            BindActionButton(_actionPingBackendButton, HandleActionPingBackend);
            BindActionButton(_actionOpenWalletButton, HandleActionOpenWallet);
            BindActionButton(_actionJoinRoomButton, HandleActionJoinRoom);

            Render();
        }

        private void HandleLogin()
        {
            _state.Login(_nameInput?.value ?? string.Empty, _passwordInput?.value ?? string.Empty);
            Render();
        }

        private void HandleLogout()
        {
            _state.Logout();
            if (_nameInput != null)
            {
                _nameInput.value = string.Empty;
            }
            if (_passwordInput != null)
            {
                _passwordInput.value = string.Empty;
            }

            Render();
        }

        private void HandleNativeLogin()
        {
            _state.LoginThroughNativeBridge(_nameInput?.value ?? string.Empty);
            Render();
        }

        private void HandleActionNativeLogin()
        {
            _state.TriggerMockNativeLogin();
            Render();
        }

        private void HandleActionPingBackend()
        {
            _state.TriggerMockPingBackend();
            Render();
        }

        private void HandleActionOpenWallet()
        {
            _state.TriggerMockOpenWallet();
            Render();
        }

        private void HandleActionJoinRoom()
        {
            _state.TriggerMockJoinFeaturedRoom();
            Render();
        }

        private void Render()
        {
            var isLogin = _state.CurrentRoute == Navigation.Routes.Login;
            var loginShell = _state.BuildLoginShellSnapshot();
            var homeShell = _state.BuildHomeShellSnapshot();
            var runtimeSnapshot = AppBootstrap.CreateRuntimeSnapshot();
            var screen = _screenPresentationAssembler.BuildSnapshot(
                isLogin,
                loginShell,
                homeShell,
                runtimeSnapshot.PresentationSnapshot);

            if (_loginScreen != null)
            {
                _loginScreen.style.display = screen.IsLoginRoute ? DisplayStyle.Flex : DisplayStyle.None;
            }

            if (_homeScreen != null)
            {
                _homeScreen.style.display = screen.IsLoginRoute ? DisplayStyle.None : DisplayStyle.Flex;
            }

            RenderLoginShell(screen.LoginShell);
            RenderTabs(screen.HomeShell.CurrentTab);
            RenderHomeShell(screen.HomeShell);
            RenderRuntimePresentation(screen.RuntimePresentation);
            RenderActionSummary(screen.HomeShell.LastActionMessage);
            RenderLoginChain(screen.HomeShell.LoginChainStages);
        }

        private void RenderLoginShell(LoginShellSnapshot loginShell)
        {
            if (_loginHeroTitle != null)
            {
                _loginHeroTitle.text = loginShell.Title;
            }

            if (_loginHeroSubtitle != null)
            {
                _loginHeroSubtitle.text = loginShell.Subtitle;
            }

            if (_loginEntryHint != null)
            {
                _loginEntryHint.text = loginShell.EntryHint;
            }
        }

        private void RenderHomeShell(HomeShellSnapshot homeShell)
        {
            if (_homeGreeting != null)
            {
                _homeGreeting.text = homeShell.Greeting;
            }

            if (_sideUserName != null)
            {
                _sideUserName.text = homeShell.UserName;
            }

            if (_profileUserName != null)
            {
                _profileUserName.text = homeShell.UserName;
            }

            if (_sideAvatar != null)
            {
                _sideAvatar.text = homeShell.AvatarText;
            }

            RenderBootstrapPing(homeShell.BootstrapPing);
            RenderDashboard(homeShell.Dashboard);
            RenderFeed(homeShell.FeedItems);
            RenderMessages(homeShell.Messages);
            RenderRooms(homeShell.Rooms);
            RenderProfileSummary(homeShell.ProfileSummary, homeShell.UserName);
        }

        private void RenderBootstrapPing(BootstrapPingModel bootstrapPing)
        {
            if (_bootstrapServerTime != null)
            {
                _bootstrapServerTime.text = bootstrapPing.ServerTime;
            }

            if (_bootstrapResourcePing != null)
            {
                _bootstrapResourcePing.text = "Resource package version " + bootstrapPing.ResourcePackageVersion;
            }
        }

        private void RenderTabs(string currentTab)
        {
            SetTabState(_tabPlazaButton, _tabPlazaPanel, PrototypeTabs.Plaza, currentTab);
            SetTabState(_tabDiscoverButton, _tabDiscoverPanel, PrototypeTabs.Discover, currentTab);
            SetTabState(_tabChatButton, _tabChatPanel, PrototypeTabs.Chat, currentTab);
            SetTabState(_tabNotificationsButton, _tabNotificationsPanel, PrototypeTabs.Notifications, currentTab);
            SetTabState(_tabMeButton, _tabMePanel, PrototypeTabs.Me, currentTab);
        }

        private void BindTabButton(Button button, string tabName)
        {
            if (button == null)
            {
                return;
            }

            button.clicked += () =>
            {
                _state.SelectTab(tabName);
                Render();
            };
        }

        private void BindActionButton(Button button, System.Action handler)
        {
            if (button == null || handler == null)
            {
                return;
            }

            button.clicked += handler;
        }

        private void SetTabState(Button button, VisualElement panel, string tabName, string currentTab)
        {
            var active = currentTab == tabName;

            if (button != null)
            {
                button.EnableInClassList("tab-active", active);
            }

            if (panel != null)
            {
                panel.style.display = active ? DisplayStyle.Flex : DisplayStyle.None;
            }
        }

        private void RenderDashboard(HomeDashboardModel dashboard)
        {
            if (_friendsMetric != null)
            {
                _friendsMetric.text = dashboard.OnlineFriends + " online";
            }
            if (_roomsMetric != null)
            {
                _roomsMetric.text = dashboard.ActiveRooms + " active";
            }
            if (_inboxMetric != null)
            {
                _inboxMetric.text = dashboard.UnreadMessages + " unread";
            }
            if (_walletMetric != null)
            {
                _walletMetric.text = dashboard.Coins + " coins";
            }
            if (_statusMetric != null)
            {
                _statusMetric.text = dashboard.BridgeStatus;
            }
            if (_summaryBridgeStatus != null)
            {
                _summaryBridgeStatus.text = dashboard.BridgeStatus;
            }
        }

        private void RenderFeed(System.Collections.Generic.IReadOnlyList<HomeFeedItem> items)
        {
            ApplyFeedItem(items, 0, _feedTag1, _feedMessage1);
            ApplyFeedItem(items, 1, _feedTag2, _feedMessage2);
            ApplyFeedItem(items, 2, _feedTag3, _feedMessage3);
        }

        private void RenderMessages(System.Collections.Generic.IReadOnlyList<MessageListItemModel> items)
        {
            ApplyMessageItem(items, 0, _messageTitle1, _messageSummary1);
            ApplyMessageItem(items, 1, _messageTitle2, _messageSummary2);
            ApplyMessageItem(items, 2, _messageTitle3, _messageSummary3);

            if (_messageThreadTitle != null)
            {
                _messageThreadTitle.text = items.Count > 0 ? items[0].Title : string.Empty;
            }
        }

        private void RenderRooms(System.Collections.Generic.IReadOnlyList<RoomListItemModel> items)
        {
            ApplyRoomItem(items, 0, _roomTag1, _roomName1, _roomDescription1, _roomMeta1);
            ApplyRoomItem(items, 1, _roomTag2, _roomName2, _roomDescription2, _roomMeta2);
            ApplyRoomItem(items, 2, _roomTag3, _roomName3, _roomDescription3, _roomMeta3);
        }

        private void RenderProfileSummary(ProfileSummaryModel profileSummary, string userName)
        {
            if (_profileUserName != null)
            {
                _profileUserName.text = userName;
            }

            if (_profileRoomsJoined != null)
            {
                _profileRoomsJoined.text = profileSummary.RoomsJoined.ToString();
            }

            if (_profileFriends != null)
            {
                _profileFriends.text = profileSummary.Friends.ToString();
            }

            if (_profileSavedLooks != null)
            {
                _profileSavedLooks.text = profileSummary.SavedLooks.ToString();
            }
        }

        private void RenderRuntimePresentation(AppRuntimePresentationSnapshot presentationSnapshot)
        {
            if (_bootstrapEnvironment != null)
            {
                _bootstrapEnvironment.text = presentationSnapshot.BootstrapEnvironmentLine;
            }

            if (_bootstrapApiBase != null)
            {
                _bootstrapApiBase.text = presentationSnapshot.BootstrapApiBaseLine;
            }

            if (_bootstrapResourceVersion != null)
            {
                _bootstrapResourceVersion.text = presentationSnapshot.BootstrapResourceLine;
            }

            if (_bootstrapLoginChannel != null)
            {
                _bootstrapLoginChannel.text = presentationSnapshot.BootstrapLoginLine;
            }

            if (_runtimeEntryPolicy != null)
            {
                _runtimeEntryPolicy.text = presentationSnapshot.RuntimeEntryLine;
            }

            if (_runtimeFirstCall != null)
            {
                _runtimeFirstCall.text = presentationSnapshot.RuntimeFirstCallLine;
            }

            if (_runtimeResourcePolicy != null)
            {
                _runtimeResourcePolicy.text = presentationSnapshot.RuntimeResourceLine;
            }

            if (_runtimeTokenPolicy != null)
            {
                _runtimeTokenPolicy.text = presentationSnapshot.RuntimeTokenLine;
            }

            if (_requestBlueprint1Name != null)
            {
                _requestBlueprint1Name.text = presentationSnapshot.RequestBlueprint1Name;
            }

            if (_requestBlueprint1Purpose != null)
            {
                _requestBlueprint1Purpose.text = presentationSnapshot.RequestBlueprint1Purpose;
            }

            if (_requestBlueprint2Name != null)
            {
                _requestBlueprint2Name.text = presentationSnapshot.RequestBlueprint2Name;
            }

            if (_requestBlueprint2Purpose != null)
            {
                _requestBlueprint2Purpose.text = presentationSnapshot.RequestBlueprint2Purpose;
            }

            if (_diagnosticsSessionState != null)
            {
                _diagnosticsSessionState.text = presentationSnapshot.DiagnosticsSessionLine;
            }

            if (_diagnosticsBridgeMode != null)
            {
                _diagnosticsBridgeMode.text = presentationSnapshot.DiagnosticsBridgeLine;
            }

            if (_diagnosticsResourceMode != null)
            {
                _diagnosticsResourceMode.text = presentationSnapshot.DiagnosticsResourceLine;
            }

            if (_diagnosticsHeaderPreview != null)
            {
                _diagnosticsHeaderPreview.text = presentationSnapshot.DiagnosticsHeaderLine;
            }
        }

        private void RenderActionSummary(string message)
        {
            if (_actionSummary != null)
            {
                _actionSummary.text = message;
            }
        }

        private void RenderLoginChain(System.Collections.Generic.IReadOnlyList<LoginChainStageModel> stages)
        {
            if (_loginChainList == null)
            {
                return;
            }

            _loginChainList.Clear();

            foreach (var stage in stages)
            {
                var stageElement = new VisualElement();
                stageElement.AddToClassList("contract-stage");

                var header = new VisualElement();
                header.AddToClassList("contract-stage-head");

                var title = new Label(stage.StageName);
                title.AddToClassList("contract-stage-title");
                header.Add(title);

                var file = new Label(stage.FileName);
                file.AddToClassList("contract-stage-file");
                header.Add(file);

                stageElement.Add(header);

                foreach (var line in stage.Lines)
                {
                    var lineLabel = new Label(line);
                    lineLabel.AddToClassList("contract-line");
                    stageElement.Add(lineLabel);
                }

                _loginChainList.Add(stageElement);
            }
        }

        private static void ApplyFeedItem(
            System.Collections.Generic.IReadOnlyList<HomeFeedItem> items,
            int index,
            Label tagLabel,
            Label messageLabel)
        {
            if (tagLabel == null || messageLabel == null)
            {
                return;
            }

            if (items.Count <= index)
            {
                tagLabel.text = string.Empty;
                messageLabel.text = string.Empty;
                return;
            }

            tagLabel.text = items[index].Category;
            messageLabel.text = items[index].Message;
        }

        private static void ApplyMessageItem(
            System.Collections.Generic.IReadOnlyList<MessageListItemModel> items,
            int index,
            Label titleLabel,
            Label summaryLabel)
        {
            if (titleLabel == null || summaryLabel == null)
            {
                return;
            }

            if (items.Count <= index)
            {
                titleLabel.text = string.Empty;
                summaryLabel.text = string.Empty;
                return;
            }

            titleLabel.text = items[index].Title;
            summaryLabel.text = items[index].Summary;
        }

        private static void ApplyRoomItem(
            System.Collections.Generic.IReadOnlyList<RoomListItemModel> items,
            int index,
            Label tagLabel,
            Label nameLabel,
            Label descriptionLabel,
            Label metaLabel)
        {
            if (tagLabel == null || nameLabel == null || descriptionLabel == null || metaLabel == null)
            {
                return;
            }

            if (items.Count <= index)
            {
                tagLabel.text = string.Empty;
                nameLabel.text = string.Empty;
                descriptionLabel.text = string.Empty;
                metaLabel.text = string.Empty;
                return;
            }

            var item = items[index];
            tagLabel.text = item.Tag;
            nameLabel.text = item.Name;
            descriptionLabel.text = item.Description;
            metaLabel.text = item.Meta;
        }

    }
}


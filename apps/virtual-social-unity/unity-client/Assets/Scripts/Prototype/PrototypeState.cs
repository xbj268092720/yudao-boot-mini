using System.Collections.Generic;
using VirtualSocialUnity.Home;
using VirtualSocialUnity.Navigation;

namespace VirtualSocialUnity.Prototype
{
    public sealed class PrototypeState
    {
        private readonly AppNavigator _navigator;
        private readonly PrototypeLoginShellCoordinator _loginShellCoordinator;
        private readonly PrototypeHomeShellCoordinator _homeShellCoordinator;
        private readonly PrototypeShellSnapshotAssembler _shellSnapshotAssembler;

        public PrototypeState(
            AppNavigator navigator,
            PrototypeLoginShellCoordinator loginShellCoordinator,
            PrototypeHomeShellCoordinator homeShellCoordinator,
            PrototypeShellSnapshotAssembler shellSnapshotAssembler,
            BootstrapPingModel bootstrapPing,
            HomeDashboardModel dashboard,
            List<HomeFeedItem> feedItems,
            List<LoginChainStageModel> loginChainStages,
            List<MessageListItemModel> messages,
            List<RoomListItemModel> rooms,
            ProfileSummaryModel profileSummary)
        {
            _navigator = navigator;
            _loginShellCoordinator = loginShellCoordinator;
            _homeShellCoordinator = homeShellCoordinator;
            _shellSnapshotAssembler = shellSnapshotAssembler;
            BootstrapPing = bootstrapPing;
            Dashboard = dashboard;
            FeedItems = feedItems;
            LoginChainStages = loginChainStages;
            Messages = messages;
            Rooms = rooms;
            ProfileSummary = profileSummary;
        }

        public string UserName { get; private set; } = "Guest";
        public BootstrapPingModel BootstrapPing { get; }
        public HomeDashboardModel Dashboard { get; }
        public List<HomeFeedItem> FeedItems { get; }
        public List<LoginChainStageModel> LoginChainStages { get; }
        public List<MessageListItemModel> Messages { get; }
        public List<RoomListItemModel> Rooms { get; }
        public ProfileSummaryModel ProfileSummary { get; }
        public string CurrentTab { get; private set; } = PrototypeTabs.Plaza;
        public string LastActionMessage { get; private set; } = "Quick actions are ready for frontend-only interaction.";

        public string CurrentRoute => _navigator.CurrentRoute;

        public LoginShellSnapshot BuildLoginShellSnapshot()
        {
            return _shellSnapshotAssembler.BuildLoginShellSnapshot();
        }

        public HomeShellSnapshot BuildHomeShellSnapshot()
        {
            return _shellSnapshotAssembler.BuildHomeShellSnapshot(
                UserName,
                CurrentTab,
                BootstrapPing,
                Dashboard,
                FeedItems,
                LoginChainStages,
                Messages,
                Rooms,
                ProfileSummary,
                LastActionMessage);
        }

        public void Login(string userName, string password = "")
        {
            var result = _loginShellCoordinator.Login(userName, password);
            ApplyLoginResult(result);
        }

        public void LoginThroughNativeBridge(string userName)
        {
            var result = _loginShellCoordinator.LoginThroughNativeBridge(userName);
            ApplyLoginResult(result);
        }

        public void Logout()
        {
            var result = _loginShellCoordinator.Logout();
            ApplyLoginResult(result);
        }

        public void SelectTab(string tabName)
        {
            CurrentTab = _homeShellCoordinator.SelectTab(CurrentTab, tabName);
        }

        public void TriggerMockNativeLogin()
        {
            LoginThroughNativeBridge(UserName);
        }

        public void TriggerMockPingBackend()
        {
            LastActionMessage = _homeShellCoordinator.TriggerMockPingBackend(Dashboard, FeedItems);
        }

        public void TriggerMockOpenWallet()
        {
            LastActionMessage = _homeShellCoordinator.TriggerMockOpenWallet(Dashboard, FeedItems);
        }

        public void TriggerMockJoinFeaturedRoom()
        {
            LastActionMessage = _homeShellCoordinator.TriggerMockJoinFeaturedRoom(Dashboard, FeedItems);
        }

        private void ApplyLoginResult(PrototypeLoginResult result)
        {
            UserName = result.UserName;
            CurrentTab = result.CurrentTab;
            LastActionMessage = result.ActionMessage;
        }
    }
}


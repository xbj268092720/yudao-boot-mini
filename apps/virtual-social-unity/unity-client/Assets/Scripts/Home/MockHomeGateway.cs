using System.Collections.Generic;

namespace VirtualSocialUnity.Home
{
    public sealed class MockHomeGateway
    {
        private readonly MockHomeAssetLoader _assetLoader = new MockHomeAssetLoader();
        private bool _shellLoaded;
        private MockShellDto _cachedShell;

        public string DashboardAssetPath => MockAssetPaths.DashboardJson;
        public string FeedAssetPath => MockAssetPaths.FeedJson;
        public string LoginChainAssetPath => MockAssetPaths.LoginChainJson;
        public string HomeShellAssetPath => MockAssetPaths.HomeShellJson;

        public HomeDashboardModel LoadDashboard()
        {
            if (TryLoadShell(out var shellDto))
            {
                return shellDto.ToDashboardModel();
            }

            if (_assetLoader.TryLoadDashboard(DashboardAssetPath, out var model))
            {
                return model;
            }

            return new HomeDashboardModel
            {
                OnlineFriends = 12,
                ActiveRooms = 3,
                UnreadMessages = 5,
                Coins = 128,
                BridgeStatus = "Bridge Ready"
            };
        }

        public BootstrapPingModel LoadBootstrapPing()
        {
            if (TryLoadShell(out var shellDto))
            {
                return shellDto.ToBootstrapPingModel();
            }

            return new BootstrapPingModel
            {
                ServerTime = "2026-05-29T11:00:00+08:00",
                ResourcePackageVersion = "2026-05-25-698",
                ClientMinimumVersion = "0.1.0"
            };
        }

        public List<HomeFeedItem> LoadFeed()
        {
            if (TryLoadShell(out var shellDto))
            {
                return shellDto.ToFeedModels();
            }

            if (_assetLoader.TryLoadFeed(FeedAssetPath, out var items))
            {
                return items;
            }

            return new List<HomeFeedItem>
            {
                new HomeFeedItem { Category = "System", Message = "Bootstrap scene and bridge contract are ready for Unity Editor hookup." },
                new HomeFeedItem { Category = "Design", Message = "Login flow is frontend-only and prepared for auth exchange integration." },
                new HomeFeedItem { Category = "SDK", Message = "Android bridge modules are reserved for auth, media, pay, webview, push, and upload capabilities." }
            };
        }

        public List<LoginChainStageModel> LoadLoginChainStages()
        {
            if (_assetLoader.TryLoadLoginChainStages(LoginChainAssetPath, out var stages))
            {
                return stages;
            }

            return new List<LoginChainStageModel>
            {
                new LoginChainStageModel
                {
                    StageName = "Unity Request",
                    FileName = "phase1-auth-login-onekey-unity-request.json",
                    Lines = new List<string>
                    {
                        "method: auth.login.oneKey",
                        "requestId: login-20260529-0001",
                        "traceSource: unity-client"
                    }
                },
                new LoginChainStageModel
                {
                    StageName = "Android Callback",
                    FileName = "phase1-auth-login-onekey-android-callback.json",
                    Lines = new List<string>
                    {
                        "channel: mock-one-key",
                        "sdkCode: mock-sdk-auth-code",
                        "deviceId: mock-android-id"
                    }
                },
                new LoginChainStageModel
                {
                    StageName = "Backend Exchange",
                    FileName = "phase1-auth-login-exchange-request.json",
                    Lines = new List<string>
                    {
                        "channel: mock-one-key",
                        "sdkCode: mock-sdk-auth-code",
                        "deviceInfo.platform: android"
                    }
                },
                new LoginChainStageModel
                {
                    StageName = "Backend Success",
                    FileName = "phase1-auth-login-exchange-success-response.json",
                    Lines = new List<string>
                    {
                        "accessToken: demo-access-token",
                        "nickname: guest-demo",
                        "isNewUser: false"
                    }
                }
            };
        }

        public List<MessageListItemModel> LoadMessages()
        {
            if (TryLoadShell(out var dto))
            {
                return dto.ToMessageModels();
            }

            return new List<MessageListItemModel>
            {
                new MessageListItemModel { Title = "System Assistant", Summary = "Bridge contract checklist is ready for the first Android callback test." },
                new MessageListItemModel { Title = "Room Owner", Summary = "Tonight's featured room is prepared for a Unity 3D entrance card." },
                new MessageListItemModel { Title = "Operations", Summary = "Push registration and upload ticket APIs still need real backend endpoints." }
            };
        }

        public List<RoomListItemModel> LoadRooms()
        {
            if (TryLoadShell(out var dto))
            {
                return dto.ToRoomModels();
            }

            return new List<RoomListItemModel>
            {
                new RoomListItemModel { Tag = "Featured", Name = "Orbit Lounge", Description = "Unity-first social room with 3D entrance, featured banner, and live-seat layout placeholder.", Meta = "128 seats | 37 online" },
                new RoomListItemModel { Tag = "Casual", Name = "Tea Table", Description = "Low-pressure chat room shell for quick matching and voice entrance demo.", Meta = "32 seats | 12 online" },
                new RoomListItemModel { Tag = "Event", Name = "Weekend Stage", Description = "Reserved for performance scene, RTC switch, and premium gifting integration.", Meta = "256 seats | 64 online" }
            };
        }

        public ProfileSummaryModel LoadProfileSummary()
        {
            if (TryLoadShell(out var dto))
            {
                return dto.ToProfileModel();
            }

            return new ProfileSummaryModel
            {
                RoomsJoined = 9,
                Friends = 18,
                SavedLooks = 3
            };
        }

        private bool TryLoadShell(out MockShellDto dto)
        {
            if (_shellLoaded)
            {
                dto = _cachedShell;
                return dto != null;
            }

            _shellLoaded = true;
            if (_assetLoader.TryLoadShell(HomeShellAssetPath, out dto))
            {
                _cachedShell = dto;
                return true;
            }

            _cachedShell = null;
            return false;
        }
    }
}

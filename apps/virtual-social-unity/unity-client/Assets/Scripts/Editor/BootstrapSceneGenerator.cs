#if UNITY_EDITOR
using System.IO;
using UnityEditor;
using UnityEditor.SceneManagement;
using UnityEngine;
using UnityEngine.SceneManagement;
using UnityEngine.UIElements;
using VirtualSocialUnity.Bridge;
using VirtualSocialUnity.UI;

namespace VirtualSocialUnity.Editor
{
    public static class BootstrapSceneGenerator
    {
        private const string ScenePath = "Assets/Scenes/Bootstrap.unity";
        private const string UxmlPath = "Assets/UI/UXML/AppShell.uxml";
        private const string UssPath = "Assets/UI/USS/AppShell.uss";
        private const string PanelSettingsPath = "Assets/UI/RuntimePanelSettings.asset";
        private static readonly Vector2Int ReferenceResolution = new Vector2Int(1080, 1920);
        private static readonly Color PanelClearColor = new Color(0.031f, 0.063f, 0.106f, 1f);

        [MenuItem("Virtual Social/Generate Bootstrap Scene")]
        public static void GenerateBootstrapScene()
        {
            EnsureParentDirectory(ScenePath);

            var scene = EditorSceneManager.NewScene(NewSceneSetup.EmptyScene, NewSceneMode.Single);

            var appRoot = new GameObject("AppRoot");
            var uiDocument = appRoot.AddComponent<UIDocument>();
            appRoot.AddComponent<PrototypeUiController>();

            var panelSettings = CreateOrLoadPanelSettings();
            if (panelSettings != null)
            {
                uiDocument.panelSettings = panelSettings;
            }

            var visualTree = AssetDatabase.LoadAssetAtPath<VisualTreeAsset>(UxmlPath);
            if (visualTree != null)
            {
                uiDocument.visualTreeAsset = visualTree;
            }

            var dispatcher = new GameObject("NativeBridgeDispatcher");
            dispatcher.AddComponent<NativeBridgeDispatcher>();

            EditorSceneManager.MarkSceneDirty(scene);
            EditorSceneManager.SaveScene(scene, ScenePath);
            AssetDatabase.SaveAssets();
            AssetDatabase.Refresh();

            EditorUtility.DisplayDialog(
                "Bootstrap Scene Generated",
                "Created Bootstrap.unity with AppRoot, UIDocument, and NativeBridgeDispatcher.",
                "OK");
        }

        private static PanelSettings CreateOrLoadPanelSettings()
        {
            var existing = AssetDatabase.LoadAssetAtPath<PanelSettings>(PanelSettingsPath);
            if (existing != null)
            {
                EnsurePanelSettingsConfigured(existing);
                return existing;
            }

            EnsureParentDirectory(PanelSettingsPath);

            var panelSettings = ScriptableObject.CreateInstance<PanelSettings>();
            EnsurePanelSettingsConfigured(panelSettings);

            AssetDatabase.CreateAsset(panelSettings, PanelSettingsPath);
            return panelSettings;
        }

        private static void EnsurePanelSettingsConfigured(PanelSettings panelSettings)
        {
            panelSettings.scaleMode = PanelScaleMode.ScaleWithScreenSize;
            panelSettings.referenceResolution = ReferenceResolution;
            ConfigurePanelClear(panelSettings);

            var theme = AssetDatabase.LoadAssetAtPath<ThemeStyleSheet>(UssPath);
            if (theme != null)
            {
                panelSettings.themeStyleSheet = theme;
            }

            EditorUtility.SetDirty(panelSettings);
        }

        private static void ConfigurePanelClear(PanelSettings panelSettings)
        {
            var serialized = new SerializedObject(panelSettings);

            // Unity versions differ: clear flag/color may be stored as bool/color fields with different API surfaces.
            var clearFlag = serialized.FindProperty("m_ClearColor");
            if (clearFlag != null && clearFlag.propertyType == SerializedPropertyType.Boolean)
            {
                clearFlag.boolValue = true;
            }
            else if (clearFlag != null && clearFlag.propertyType == SerializedPropertyType.Color)
            {
                clearFlag.colorValue = PanelClearColor;
            }

            var clearColor = serialized.FindProperty("m_ColorClearValue");
            if (clearColor != null && clearColor.propertyType == SerializedPropertyType.Color)
            {
                clearColor.colorValue = PanelClearColor;
            }

            serialized.ApplyModifiedPropertiesWithoutUndo();
        }

        private static void EnsureParentDirectory(string assetPath)
        {
            var directoryPath = Path.GetDirectoryName(assetPath);
            if (string.IsNullOrEmpty(directoryPath))
            {
                return;
            }

            var segments = directoryPath.Split('/');
            var currentPath = segments[0];
            for (var i = 1; i < segments.Length; i++)
            {
                var nextPath = currentPath + "/" + segments[i];
                if (!AssetDatabase.IsValidFolder(nextPath))
                {
                    AssetDatabase.CreateFolder(currentPath, segments[i]);
                }
                currentPath = nextPath;
            }
        }
    }
}
#endif

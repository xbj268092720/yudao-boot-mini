#if UNITY_EDITOR
using System.Collections.Generic;
using UnityEditor;
using UnityEditor.SceneManagement;
using UnityEngine;
using UnityEngine.UIElements;
using VirtualSocialUnity.Bridge;
using VirtualSocialUnity.UI;

namespace VirtualSocialUnity.Editor
{
    public static class BootstrapSceneValidator
    {
        private const string ScenePath = "Assets/Scenes/Bootstrap.unity";
        private const string PanelSettingsPath = "Assets/UI/RuntimePanelSettings.asset";
        private const string UxmlPath = "Assets/UI/UXML/AppShell.uxml";
        private const string UssPath = "Assets/UI/USS/AppShell.uss";
        private static readonly Vector2Int ExpectedReferenceResolution = new Vector2Int(1080, 1920);

        [MenuItem("Virtual Social/Generate And Open Bootstrap Scene")]
        public static void GenerateAndOpenBootstrapScene()
        {
            BootstrapSceneGenerator.GenerateBootstrapScene();
            OpenBootstrapScene();
        }

        [MenuItem("Virtual Social/Open Bootstrap Scene")]
        public static void OpenBootstrapScene()
        {
            if (AssetDatabase.LoadAssetAtPath<SceneAsset>(ScenePath) == null)
            {
                EditorUtility.DisplayDialog(
                    "Bootstrap Scene Missing",
                    "Bootstrap.unity does not exist yet. Run Generate Bootstrap Scene first.",
                    "OK");
                return;
            }

            EditorSceneManager.OpenScene(ScenePath);
        }

        [MenuItem("Virtual Social/Validate Bootstrap Scene")]
        public static void ValidateBootstrapScene()
        {
            var failures = new List<string>();

            var sceneAsset = AssetDatabase.LoadAssetAtPath<SceneAsset>(ScenePath);
            if (sceneAsset == null)
            {
                failures.Add("Missing Assets/Scenes/Bootstrap.unity");
            }

            var panelSettings = AssetDatabase.LoadAssetAtPath<PanelSettings>(PanelSettingsPath);
            if (panelSettings == null)
            {
                failures.Add("Missing Assets/UI/RuntimePanelSettings.asset");
            }
            else
            {
                if (panelSettings.scaleMode != PanelScaleMode.ScaleWithScreenSize)
                {
                    failures.Add("PanelSettings scaleMode should be ScaleWithScreenSize for phone-style preview");
                }

                if (panelSettings.referenceResolution != ExpectedReferenceResolution)
                {
                    failures.Add("PanelSettings referenceResolution should be 1080x1920 for the mobile shell baseline");
                }

                var expectedTheme = AssetDatabase.LoadAssetAtPath<ThemeStyleSheet>(UssPath);
                if (expectedTheme == null)
                {
                    failures.Add("Missing Assets/UI/USS/AppShell.uss");
                }
                else if (panelSettings.themeStyleSheet != expectedTheme)
                {
                    failures.Add("PanelSettings should use AppShell.uss as the theme style sheet");
                }
            }

            var visualTree = AssetDatabase.LoadAssetAtPath<VisualTreeAsset>(UxmlPath);
            if (visualTree == null)
            {
                failures.Add("Missing Assets/UI/UXML/AppShell.uxml");
            }

            if (sceneAsset != null)
            {
                var scene = EditorSceneManager.OpenScene(ScenePath, OpenSceneMode.Single);

                var appRoot = GameObject.Find("AppRoot");
                if (appRoot == null)
                {
                    failures.Add("Missing GameObject: AppRoot");
                }
                else
                {
                    var uiDocument = appRoot.GetComponent<UIDocument>();
                    if (uiDocument == null)
                    {
                        failures.Add("AppRoot is missing UIDocument");
                    }
                    else
                    {
                        if (uiDocument.panelSettings == null)
                        {
                            failures.Add("UIDocument is missing PanelSettings");
                        }

                        if (uiDocument.visualTreeAsset == null)
                        {
                            failures.Add("UIDocument is missing AppShell.uxml assignment");
                        }
                    }

                    if (appRoot.GetComponent<PrototypeUiController>() == null)
                    {
                        failures.Add("AppRoot is missing PrototypeUiController");
                    }
                }

                var dispatcher = GameObject.Find("NativeBridgeDispatcher");
                if (dispatcher == null)
                {
                    failures.Add("Missing GameObject: NativeBridgeDispatcher");
                }
                else if (dispatcher.GetComponent<NativeBridgeDispatcher>() == null)
                {
                    failures.Add("NativeBridgeDispatcher object is missing NativeBridgeDispatcher component");
                }

                EditorSceneManager.MarkSceneDirty(scene);
            }

            if (failures.Count > 0)
            {
                EditorUtility.DisplayDialog(
                    "Bootstrap Scene Validation Failed",
                    string.Join("\n", failures.ToArray()),
                    "OK");
                return;
            }

            EditorUtility.DisplayDialog(
                "Bootstrap Scene Validation Passed",
                "Bootstrap scene, mobile PanelSettings, UIDocument, PrototypeUiController, and NativeBridgeDispatcher are all present.",
                "OK");
        }
    }
}
#endif

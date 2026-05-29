package com.unity3d.player;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.signer.SignVersion;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.blueshield.TrustedErrorCode;
import com.alipay.face.api.ZIMCallback;
import com.alipay.face.api.ZIMFacade;
import com.alipay.face.api.ZIMFacadeBuilder;
import com.alipay.face.api.ZIMResponse;
import com.alipay.sdk.app.PayTask;
import com.dtf.face.ToygerConst;
import com.dtf.face.ocr.OCRConst;
import com.github.gzuliyujiang.oaid.DeviceID;
import com.github.gzuliyujiang.oaid.DeviceIdentifier;
import com.mobile.auth.gatewayauth.AuthUIConfig;
import com.mobile.auth.gatewayauth.AuthUIControlClickListener;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.TokenResultListener;
import com.mobile.auth.gatewayauth.model.TokenRet;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.vasdolly.helper.ChannelReaderUtil;
import com.ypx.imagepicker.ImagePicker;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.MimeType;
import com.ypx.imagepicker.bean.PickerError;
import com.ypx.imagepicker.bean.selectconfig.CropConfig;
import com.ypx.imagepicker.data.OnImagePickCompleteListener2;
import com.ypx.imagepicker.style.WeChatPresenter;
import io.agora.rtc2.internal.AudioRoutingController;
import io.rong.imlib.DataBuriedHelper;
import io.rong.imlib.IRongCallback;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.RongCoreClient;
import io.rong.imlib.RongIMClient;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.listener.OnReceiveMessageWrapperListener;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.model.ReceivedProfile;
import io.rong.imlib.model.UserInfo;
import io.rong.imlib.model.UserProfile;
import io.rong.imlib.stats.StatsDataManager;
import io.rong.message.TextMessage;
import io.rong.push.common.PushConst;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UnityPlayerActivity extends Activity implements IUnityPlayerLifecycleEvents {
    private static final int CROP_HEIGHT = 400;
    private static final int CROP_WIDTH = 400;
    private static final long MAX_IMAGE_SIZE = 307200;
    public static final int PAY_ALIPAY_RESULT = 2;
    public static final int PAY_TYPE_ALIPAY = 2;
    public static final int PAY_TYPE_WECHAT = 1;
    public static final int PAY_WECHAT_RESULT = 1;
    private static final int REQUEST_CAMERA_PERMISSION = 1002;
    private static final int REQUEST_IMAGE_CROP = 1004;
    private static final int REQUEST_IMAGE_PICKER = 1001;
    private static final int REQUEST_PERMISSION = 1002;
    private static final int REQUEST_STORAGE_PERMISSION = 1003;
    private static final String TAG = "[IM]";
    private static final String TAG_CHANNEL = "[CHANNEL]";
    public static final String TAG_DEVICE = "[DEVICE][INFO]";
    private static final String TAG_FACE_VER = "[FaceVer]";
    public static final String TAG_PAY = "[PAY]";
    private static final int WAVEFORM_UPDATE_INTERVAL = 100;
    public static final String WX_APP_ID = "wx24b6a77af1f478ae";
    private ViewTreeObserver.OnGlobalLayoutListener layoutListener;
    private TokenResultListener mCheckListener;
    private Uri mCropImageOutputUri;
    private PhoneNumberAuthHelper mPhoneNumberAuthHelper;
    private Runnable mStatusBarCheckRunnable;
    private Handler mStatusBarHandler;
    private TokenResultListener mTokenResultListener;
    protected UnityPlayer mUnityPlayer;
    private WebView mWebView;
    private AlertDialog mWebViewDialog;
    private IWXAPI wxApi;
    private String mOutputFileName = "unimgpicker";
    private boolean mAllowsEditing = false;
    private String mPendingOptions = null;
    private Uri mCroppedImageUri = null;
    private int actualWidth = 800;
    private int actualHeight = 800;
    private boolean isRongIMInitialized = false;
    private String currentUserName = "";
    private String currentUserHeaderUrl = "";
    private String mLastImagePickerJson = null;
    boolean mLastNeedCrop = true;
    int mLastCropRatioX = 1;
    int mLastCropRatioY = 1;
    private Uri mSelectedImageUri = null;
    private File mTempCompressedFile = null;
    private File mTempCroppedFile = null;
    private Map<String, MediaPlayer> mMediaPlayerPool = new HashMap();
    private String mCurrentPlayingUrl = null;
    private String mCurrentPlayingUrlForAutoPlay = null;
    private HandlerThread mAudioHandlerThread = null;
    private Handler mAudioHandler = null;
    private ScheduledExecutorService mWaveformExecutor = null;
    private OSSClient mOssClient = null;
    private String mWebViewResult = "closed";
    private String mWebViewConfirmResult = "confirmed";
    private RongIMClient.ConnectionStatusListener mConnectionStatusListener = null;
    private OnReceiveMessageWrapperListener mOnReceiveMessageWrapperListener = null;
    private final Handler mPermissionHandler = new Handler();
    private String mLastWebUrl = "";
    public int keyboardHeightMax = 0;
    private int keyboardHeight = 0;
    private int lastKeyboardHeight = 0;
    private boolean lastIsKeyboardVisible = false;
    private boolean isKeyboardVisible = false;
    private boolean mIsPaying = false;
    private Handler mPayHandler = new Handler() { // from class: com.unity3d.player.UnityPlayerActivity.45
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 2) {
                return;
            }
            PayResult payResult = new PayResult((Map) message.obj);
            payResult.getResult();
            if (TextUtils.equals(payResult.getResultStatus(), "9000")) {
                UnityPlayerActivity.this.sendPayResult(2, true);
            } else {
                UnityPlayerActivity.this.sendPayResult(2, false);
            }
        }
    };

    private void doOpenAudioRecorder() {
    }

    private void doOpenCamera() {
    }

    private void startProgressUpdate() {
    }

    protected String updateUnityCommandLineArguments(String str) {
        return str;
    }

    public void setStatusBarNightMode() {
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.1
            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
                UnityPlayerActivity unityPlayerActivity = UnityPlayerActivity.this;
                unityPlayerActivity.setStatusBarNightMode(unityPlayerActivity, false);
            }
        });
    }

    public void setStatusBarDarkMode() {
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.2
            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
                UnityPlayerActivity unityPlayerActivity = UnityPlayerActivity.this;
                unityPlayerActivity.setStatusBarNightMode(unityPlayerActivity, true);
            }
        });
    }

    public void setStatusBarNightMode(Activity activity, boolean z) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(AudioRoutingController.DEVICE_OUT_USB_HEADSET);
        activity.getWindow().addFlags(androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE);
        activity.getWindow().setStatusBarColor(0);
        setMIUIStatusBarDarkIcon(activity, z);
        if (z) {
            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(1024);
        }
    }

    private static void setMIUIStatusBarDarkIcon(Activity activity, boolean z) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Window window = activity.getWindow();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window, objArr);
        } catch (Exception unused) {
        }
    }

    private void setImmersiveStatusBar() {
        Window window = getWindow();
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(1280);
        window.addFlags(512);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setImmersiveStatusBar();
        getIntent().putExtra("unity", updateUnityCommandLineArguments(getIntent().getStringExtra("unity")));
        UnityPlayer unityPlayer = new UnityPlayer(this, this);
        this.mUnityPlayer = unityPlayer;
        setContentView(unityPlayer);
        this.mUnityPlayer.requestFocus();
        sdkInit("pqD7iKZ9RdwuMKOKUmdtwPxqX4DBcAlnN1zQ1fEuSH7NvnSdQtkstggFESoRNkHiArqBrTWuTo1TpXR2Worta+5y3bLMmyGZoxxHscjl5Wve46Glff52aem3AJajqSkOKHLoPUGlQM9rf/LgZmhHsPEkIHhWc/qSHtRQkTKafSqhzfwVpAOsxzbAg8MxYRZCyit9KTDe4iv5MQhc82FwA1/2+OznFObmxkBB5+cZArepCI5vRYFohZK4cKneqSrK3NbOqtSbKf/6qIFFjKWKExJltEGiL169wXHDl6u9OlU=");
        configLoginTokenPort();
        initAudioHandler();
        try {
            RongCoreClient.init(this, "e0x9wycferhsq", new InitOption.Builder().build());
            this.isRongIMInitialized = true;
            Log.d(TAG, "融云SDK初始化成功");
        } catch (Exception e) {
            Log.e(TAG, "融云SDK初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
        init();
        initPay();
        ShowDeviceInfo();
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerUnloaded() {
        moveTaskToBack(true);
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerQuitted() {
        destroyAudioPlayer();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        setIntent(intent);
        this.mUnityPlayer.newIntent(intent);
    }

    @Override // android.app.Activity
    protected void onDestroy() throws InterruptedException {
        Runnable runnable;
        Handler handler = this.mStatusBarHandler;
        if (handler != null && (runnable = this.mStatusBarCheckRunnable) != null) {
            handler.removeCallbacks(runnable);
            this.mStatusBarHandler = null;
            this.mStatusBarCheckRunnable = null;
        }
        if (this.mOssClient != null) {
            this.mOssClient = null;
        }
        destroyAudioPlayer();
        stopAudioHandler();
        this.mUnityPlayer.destroy();
        Handler handler2 = this.mPayHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.mPayHandler = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mUnityPlayer.onStop();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.mUnityPlayer.onStart();
    }

    @Override // android.app.Activity
    protected void onPause() {
        Runnable runnable;
        super.onPause();
        Handler handler = this.mStatusBarHandler;
        if (handler != null && (runnable = this.mStatusBarCheckRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
        this.mUnityPlayer.onPause();
        if (Build.VERSION.SDK_INT < 30) {
            removeOnGlobalLayoutListener();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.mUnityPlayer.onResume();
        addOnGlobalLayoutListener();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mUnityPlayer.lowMemory();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 15) {
            this.mUnityPlayer.lowMemory();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getRCIMConverstionOperationJsonObjectString(String str, int i, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("targetId", str);
            jSONObject.put("status", i);
            jSONObject.put(PushConst.MESSAGE, str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public void clearRongIMHistoryMessage(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String string = jSONObject.getString("targetId");
            final Conversation.ConversationType value = Conversation.ConversationType.setValue(jSONObject.optInt("conversationType", Conversation.ConversationType.PRIVATE.getValue()));
            RongIMClient.getInstance().cleanHistoryMessages(value, string, 0L, true, new RongIMClient.OperationCallback() { // from class: com.unity3d.player.UnityPlayerActivity.3
                @Override // io.rong.imlib.RongIMClient.Callback
                public void onSuccess() {
                    Log.d(UnityPlayerActivity.TAG, "清除会话历史消息成功！会话类型: " + value + ", 目标ID: " + string);
                    try {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMClearHistoryMessage", UnityPlayerActivity.this.getRCIMConverstionOperationJsonObjectString(string, 1, ""));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // io.rong.imlib.RongIMClient.Callback
                public void onError(RongIMClient.ErrorCode errorCode) {
                    Log.e(UnityPlayerActivity.TAG, "清除会话历史消息失败！错误码: " + errorCode);
                    try {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMClearHistoryMessage", UnityPlayerActivity.this.getRCIMConverstionOperationJsonObjectString(string, 0, errorCode.toString()));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void removeRongIMConversation(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String string = jSONObject.getString("targetId");
            final Conversation.ConversationType value = Conversation.ConversationType.setValue(jSONObject.optInt("conversationType", Conversation.ConversationType.PRIVATE.getValue()));
            RongIMClient.getInstance().removeConversation(value, string, new RongIMClient.ResultCallback<Boolean>() { // from class: com.unity3d.player.UnityPlayerActivity.4
                @Override // io.rong.imlib.RongIMClient.ResultCallback
                public void onSuccess(Boolean bool) {
                    Log.d(UnityPlayerActivity.TAG, "删除会话成功！会话类型: " + value + ", 目标ID: " + string);
                    try {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMRemoveRongIMConversation", UnityPlayerActivity.this.getRCIMConverstionOperationJsonObjectString(string, 1, ""));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // io.rong.imlib.RongIMClient.ResultCallback
                public void onError(RongIMClient.ErrorCode errorCode) {
                    Log.e(UnityPlayerActivity.TAG, "删除会话失败！错误码: " + errorCode);
                    try {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMRemoveRongIMConversation", UnityPlayerActivity.this.getRCIMConverstionOperationJsonObjectString(string, 0, errorCode.toString()));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void getRongIMTotalUnreadCount() {
        RongIMClient.getInstance().getTotalUnreadCount(new RongIMClient.ResultCallback<Integer>() { // from class: com.unity3d.player.UnityPlayerActivity.5
            @Override // io.rong.imlib.RongIMClient.ResultCallback
            public void onSuccess(Integer num) {
                Log.d(UnityPlayerActivity.TAG, "获取融云IM总未读消息数成功！未读消息数: " + num);
                try {
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetTotalUnreadCountSuccess", num.toString());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // io.rong.imlib.RongIMClient.ResultCallback
            public void onError(RongIMClient.ErrorCode errorCode) {
                Log.e(UnityPlayerActivity.TAG, "获取融云IM总未读消息数失败！错误码: " + errorCode);
            }
        });
    }

    public void getRongIMConversation(String str) {
        RongIMClient.getInstance().getConversation(Conversation.ConversationType.PRIVATE, str, new RongIMClient.ResultCallback<Conversation>() { // from class: com.unity3d.player.UnityPlayerActivity.6
            @Override // io.rong.imlib.RongIMClient.ResultCallback
            public void onError(RongIMClient.ErrorCode errorCode) {
            }

            @Override // io.rong.imlib.RongIMClient.ResultCallback
            public void onSuccess(Conversation conversation) {
                Log.d(UnityPlayerActivity.TAG, "获取会话信息成功！会话类型: " + conversation.getConversationType() + ", 目标ID: " + conversation.getTargetId());
                try {
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetConversationInfoSuccess", UnityPlayerActivity.this.ConversationToJson(conversation).toString());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void updateRongIMConversationInfo(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String string = jSONObject.getString("targetId");
            final String strOptString = jSONObject.optString(com.alipay.sdk.m.c0.d.w, "");
            final String strOptString2 = jSONObject.optString("portrait", "");
            RongCoreClient.getInstance().updateConversationInfo(Conversation.ConversationType.PRIVATE, string, strOptString, strOptString2, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: com.unity3d.player.UnityPlayerActivity.7
                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onSuccess(Boolean bool) {
                    Log.d(UnityPlayerActivity.TAG, "更新会话信息成功！用户ID: " + string + ", 标题: " + strOptString + ", 头像URL: " + strOptString2);
                }

                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    Log.d(UnityPlayerActivity.TAG, "更新会话信息失败！用户ID: " + string + ", 标题: " + strOptString + ", 头像URL: " + strOptString2);
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void UpdateRongIMConversationInfo(final String str, final String str2, final String str3) {
        RongCoreClient.getInstance().updateConversationInfo(Conversation.ConversationType.PRIVATE, str, str2, str3, new IRongCoreCallback.ResultCallback<Boolean>() { // from class: com.unity3d.player.UnityPlayerActivity.8
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(Boolean bool) throws JSONException {
                Log.d(UnityPlayerActivity.TAG, "更新会话信息成功！用户ID: " + str + ", 用户名: " + str2 + ", 头像URL: " + str3);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("targetId", str);
                    jSONObject.put("conversationTitle", str2);
                    jSONObject.put("portraitUrl", str3);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetConversationBaseInfoUpdateSuccess", jSONObject.toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                Log.d(UnityPlayerActivity.TAG, "更新会话信息失败！用户ID: " + str + ", 用户名: " + str2 + ", 头像URL: " + str3);
            }
        });
    }

    public void FetchRongIMUserProfile(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        RongCoreClient.getInstance().getUserProfiles(arrayList, new IRongCoreCallback.ResultCallback<List<UserProfile>>() { // from class: com.unity3d.player.UnityPlayerActivity.9
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<UserProfile> list) throws JSONException {
                if (list.isEmpty()) {
                    return;
                }
                UserProfile userProfile = list.get(0);
                String userId = userProfile.getUserId();
                String name = userProfile.getName();
                String portraitUri = userProfile.getPortraitUri();
                Log.d(UnityPlayerActivity.TAG, "获取用户信息成功！用户ID: " + userId + ", 用户名: " + name + ", 头像URL: " + portraitUri);
                UnityPlayerActivity.this.UpdateRongIMConversationInfo(userId, name, portraitUri);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("userId", userId);
                    jSONObject.put("name", name);
                    jSONObject.put("portrait", portraitUri);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetUserProfileSuccess", jSONObject.toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    public void UpdateRongIMUserProfile(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String string = jSONObject.getString("userId");
            this.currentUserName = jSONObject.optString("name", "");
            this.currentUserHeaderUrl = jSONObject.optString("headerUrl", "");
            UserProfile userProfile = new UserProfile();
            userProfile.setUserId(string);
            userProfile.setName(this.currentUserName);
            userProfile.setPortraitUri(this.currentUserHeaderUrl);
            RongCoreClient.getInstance().updateMyUserProfile(userProfile, new IRongCoreCallback.ExamineOperationCallback() { // from class: com.unity3d.player.UnityPlayerActivity.10
                @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
                public void onSuccess() {
                    Log.d(UnityPlayerActivity.TAG, "修改用户信息成功！用户ID: " + string + ", 用户名: " + UnityPlayerActivity.this.currentUserName + ", 头像URL: " + UnityPlayerActivity.this.currentUserHeaderUrl);
                }

                @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
                public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode, List<String> list) {
                    Log.d(UnityPlayerActivity.TAG, "修改用户信息失败: ");
                }
            });
        } catch (JSONException e) {
            Log.e(TAG, "UpdateRongIMUserProfile JSONException: " + e.getMessage());
        }
    }

    public void disconnectRongIM() {
        Log.d(TAG, "disconnectRongIM called!");
        RongIMClient.getInstance().logout();
    }

    public void connectRongIM(String str) throws JSONException {
        Log.d(TAG, "connectRongIM called with params: " + str);
        if (!this.isRongIMInitialized) {
            Log.e(TAG, "融云SDK未初始化");
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnectFailed", "融云SDK未初始化");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("token");
            this.currentUserName = jSONObject.optString("name", "");
            this.currentUserHeaderUrl = jSONObject.optString("headerUrl", "");
            RongIMClient.connect(string, 0, new RongIMClient.ConnectCallback() { // from class: com.unity3d.player.UnityPlayerActivity.11
                @Override // io.rong.imlib.RongIMClient.ConnectCallback
                public void onSuccess(final String str2) throws JSONException {
                    Log.d(UnityPlayerActivity.TAG, "融云连接成功，用户ID: " + str2);
                    try {
                        if (!UnityPlayerActivity.this.currentUserName.isEmpty()) {
                            RongCoreClient.getInstance().getMyUserProfile(new IRongCoreCallback.ResultCallback<UserProfile>() { // from class: com.unity3d.player.UnityPlayerActivity.11.1
                                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                public void onSuccess(UserProfile userProfile) {
                                    Log.d(UnityPlayerActivity.TAG, "融云连接成功，查询用户信息成功: ");
                                    userProfile.setUserId(str2);
                                    userProfile.setName(UnityPlayerActivity.this.currentUserName);
                                    userProfile.setPortraitUri(UnityPlayerActivity.this.currentUserHeaderUrl);
                                    RongCoreClient.getInstance().updateMyUserProfile(userProfile, new IRongCoreCallback.ExamineOperationCallback() { // from class: com.unity3d.player.UnityPlayerActivity.11.1.1
                                        @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
                                        public void onSuccess() {
                                            Log.d(UnityPlayerActivity.TAG, "融云连接成功，修改用户信息成功: ");
                                        }

                                        @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
                                        public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode, List<String> list) {
                                            Log.d(UnityPlayerActivity.TAG, "融云连接成功，修改用户信息失败: ");
                                        }
                                    });
                                }

                                @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
                                public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                                    Log.d(UnityPlayerActivity.TAG, "融云连接成功，查询用户信息成功: ");
                                }
                            });
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("userId", str2);
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnectSuccess", jSONObject2.toString());
                    } catch (Exception e) {
                        Log.e(UnityPlayerActivity.TAG, "设置用户信息或构建连接成功响应失败: " + e.getMessage());
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnectSuccess", "{}");
                    }
                }

                @Override // io.rong.imlib.RongIMClient.ConnectCallback
                public void onError(RongIMClient.ConnectionErrorCode connectionErrorCode) {
                    Log.e(UnityPlayerActivity.TAG, "融云连接失败: " + connectionErrorCode);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnectFailed", String.valueOf(connectionErrorCode));
                }

                @Override // io.rong.imlib.RongIMClient.ConnectCallback
                public void onDatabaseOpened(RongIMClient.DatabaseOpenStatus databaseOpenStatus) {
                    Log.d(UnityPlayerActivity.TAG, "融云数据库打开状态: " + databaseOpenStatus);
                    if (databaseOpenStatus == RongIMClient.DatabaseOpenStatus.DATABASE_OPEN_SUCCESS) {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMDbOpened", String.valueOf(databaseOpenStatus));
                    } else {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMDbOpenFailed", String.valueOf(databaseOpenStatus));
                    }
                }
            });
        } catch (JSONException e) {
            Log.e(TAG, "解析连接参数失败: " + e.getMessage());
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnectFailed", "解析参数失败: " + e.getMessage());
        }
    }

    public void sendRongIMTextMessage(String str) throws JSONException {
        Log.d(TAG, "sendRongIMTextMessage called with params: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            io.rong.imlib.model.Message messageObtain = io.rong.imlib.model.Message.obtain(jSONObject.getString("targetId"), jSONObject.getInt("conversationType") == 2 ? Conversation.ConversationType.GROUP : Conversation.ConversationType.PRIVATE, TextMessage.obtain(jSONObject.getString("text")));
            messageObtain.getContent().setUserInfo(new UserInfo(RongIMClient.getInstance().getCurrentUserId(), this.currentUserName, Uri.parse(this.currentUserHeaderUrl)));
            RongIMClient.getInstance().sendMessage(messageObtain, null, null, new IRongCallback.ISendMessageCallback() { // from class: com.unity3d.player.UnityPlayerActivity.12
                @Override // io.rong.imlib.IRongCallback.ISendMessageCallback
                public void onAttached(io.rong.imlib.model.Message message) {
                    Log.d(UnityPlayerActivity.TAG, "消息已附加到本地数据库");
                }

                @Override // io.rong.imlib.IRongCallback.ISendMessageCallback
                public void onSuccess(io.rong.imlib.model.Message message) throws JSONException {
                    Log.d(UnityPlayerActivity.TAG, "消息发送成功，消息ID: " + message.getMessageId());
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("messageId", message.getMessageId());
                        jSONObject2.put("senderUserId", message.getSenderUserId());
                        jSONObject2.put("sentTime", message.getSentTime());
                        jSONObject2.put("conversationType", message.getConversationType() == Conversation.ConversationType.GROUP ? 2 : 1);
                        jSONObject2.put("targetId", message.getTargetId());
                        if (message.getContent() instanceof TextMessage) {
                            jSONObject2.put("content", ((TextMessage) message.getContent()).getContent());
                            jSONObject2.put("objectName", "RC:TxtMsg");
                        } else {
                            jSONObject2.put("content", message.getContent().toString());
                            jSONObject2.put("objectName", message.getObjectName());
                        }
                        jSONObject2.put("direction", message.getMessageDirection().getValue());
                        jSONObject2.put("receivedTime", message.getReceivedTime());
                        String string = "";
                        jSONObject2.put("userId", (message.getContent().getUserInfo() == null || message.getContent().getUserInfo().getUserId() == null) ? "" : message.getContent().getUserInfo().getUserId());
                        jSONObject2.put("name", (message.getContent().getUserInfo() == null || message.getContent().getUserInfo().getName() == null) ? "" : message.getContent().getUserInfo().getName());
                        if (message.getContent().getUserInfo() != null && message.getContent().getUserInfo().getPortraitUri() != null) {
                            string = message.getContent().getUserInfo().getPortraitUri().toString();
                        }
                        jSONObject2.put("headUrl", string);
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendMessageSuccess", jSONObject2.toString());
                    } catch (JSONException e) {
                        Log.e(UnityPlayerActivity.TAG, "构建发送成功响应失败: " + e.getMessage());
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendMessageSuccess", "{}");
                    }
                }

                @Override // io.rong.imlib.IRongCallback.ISendMessageCallback
                public void onError(io.rong.imlib.model.Message message, RongIMClient.ErrorCode errorCode) {
                    Log.e(UnityPlayerActivity.TAG, "消息发送失败: " + errorCode.getMessage());
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendMessageFailed", errorCode.getMessage());
                }
            });
        } catch (JSONException e) {
            Log.e(TAG, "解析消息参数失败: " + e.getMessage());
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendMessageFailed", "解析参数失败: " + e.getMessage());
        }
    }

    public void getRongIMHistoryMessages(String str) throws JSONException {
        Log.d(TAG, "getRongIMHistoryMessages called with params: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            RongIMClient.getInstance().getHistoryMessages(jSONObject.getInt("conversationType") == 2 ? Conversation.ConversationType.GROUP : Conversation.ConversationType.PRIVATE, jSONObject.getString("targetId"), (int) jSONObject.optLong("oldestMessageId", 0L), jSONObject.getInt(StatsDataManager.COUNT), new RongIMClient.ResultCallback<List<io.rong.imlib.model.Message>>() { // from class: com.unity3d.player.UnityPlayerActivity.13
                @Override // io.rong.imlib.RongIMClient.ResultCallback
                public void onSuccess(List<io.rong.imlib.model.Message> list) throws JSONException {
                    Log.d(UnityPlayerActivity.TAG, "获取历史消息成功，消息数量: " + list.size());
                    try {
                        JSONArray jSONArray = new JSONArray();
                        for (io.rong.imlib.model.Message message : list) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("messageId", message.getMessageId());
                            jSONObject2.put("senderUserId", message.getSenderUserId());
                            jSONObject2.put("sentTime", message.getSentTime());
                            jSONObject2.put("conversationType", message.getConversationType() == Conversation.ConversationType.GROUP ? 2 : 1);
                            jSONObject2.put("targetId", message.getTargetId());
                            if (message.getContent() instanceof TextMessage) {
                                jSONObject2.put("content", ((TextMessage) message.getContent()).getContent());
                                jSONObject2.put("objectName", "RC:TxtMsg");
                            } else {
                                jSONObject2.put("content", message.getContent().toString());
                                jSONObject2.put("objectName", message.getObjectName());
                            }
                            jSONObject2.put("direction", message.getMessageDirection().getValue());
                            jSONObject2.put("receivedTime", message.getReceivedTime());
                            String string = "";
                            jSONObject2.put("userId", (message.getContent().getUserInfo() == null || message.getContent().getUserInfo().getUserId() == null) ? "" : message.getContent().getUserInfo().getUserId());
                            jSONObject2.put("name", (message.getContent().getUserInfo() == null || message.getContent().getUserInfo().getName() == null) ? "" : message.getContent().getUserInfo().getName());
                            if (message.getContent().getUserInfo() != null && message.getContent().getUserInfo().getPortraitUri() != null) {
                                string = message.getContent().getUserInfo().getPortraitUri().toString();
                            }
                            jSONObject2.put("headUrl", string);
                            jSONArray.put(jSONObject2);
                        }
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetHistoryMessagesSuccess", jSONArray.toString());
                    } catch (JSONException e) {
                        Log.e(UnityPlayerActivity.TAG, "构建历史消息响应失败: " + e.getMessage());
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetHistoryMessagesFailed", "构建响应失败: " + e.getMessage());
                    }
                }

                @Override // io.rong.imlib.RongIMClient.ResultCallback
                public void onError(RongIMClient.ErrorCode errorCode) {
                    Log.e(UnityPlayerActivity.TAG, "获取历史消息失败: " + errorCode.getMessage());
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetHistoryMessagesFailed", errorCode.getMessage());
                }
            });
        } catch (JSONException e) {
            Log.e(TAG, "解析历史消息参数失败: " + e.getMessage());
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetHistoryMessagesFailed", "解析参数失败: " + e.getMessage());
        }
    }

    public void sendRongIMReadReceipt(String str) throws JSONException {
        Log.d(TAG, "sendRongIMReadReceipt called with params: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("targetId");
            int i = jSONObject.getInt("conversationType");
            long j = jSONObject.getLong("time");
            Conversation.ConversationType conversationType = i == 2 ? Conversation.ConversationType.GROUP : Conversation.ConversationType.PRIVATE;
            Log.d(TAG, "准备发送已读回执 - targetId: " + string + ", conversationType: " + conversationType + ", timestamp: " + j);
            RongCoreClient.getInstance().sendReadReceiptMessage(conversationType, string, j, new IRongCoreCallback.ISendMessageCallback() { // from class: com.unity3d.player.UnityPlayerActivity.14
                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onAttached(io.rong.imlib.model.Message message) {
                    Log.d(UnityPlayerActivity.TAG, "已读回执消息已附加: " + message.getMessageId());
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onSuccess(io.rong.imlib.model.Message message) {
                    Log.d(UnityPlayerActivity.TAG, "发送已读回执成功: " + message.getMessageId());
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendReadReceiptSuccess", String.valueOf(message.getMessageId()));
                }

                @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
                public void onError(io.rong.imlib.model.Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
                    Log.e(UnityPlayerActivity.TAG, "发送已读回执失败: " + coreErrorCode.getCode() + " - " + coreErrorCode.getMessage());
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendReadReceiptFailed", "错误码: " + coreErrorCode.getCode() + " - 错误信息: " + coreErrorCode.getMessage());
                }
            });
        } catch (JSONException e) {
            Log.e(TAG, "解析阅读回执参数失败: " + e.getMessage());
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMSendReadReceiptFailed", "解析参数失败: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ConversationToJson(Conversation conversation) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String targetId = conversation.getTargetId();
            jSONObject.put("conversationType", conversation.getConversationType().getValue());
            jSONObject.put("targetId", targetId);
            jSONObject.put("unreadMessageCount", conversation.getUnreadMessageCount());
            jSONObject.put("sentStatus", conversation.getSentStatus().getValue());
            jSONObject.put("receivedStatus", conversation.getReceivedStatus().getFlag());
            jSONObject.put("receivedTime", conversation.getReceivedTime());
            jSONObject.put("messageId", conversation.getLatestMessageId());
            jSONObject.put("senderUserId", conversation.getSenderUserId());
            jSONObject.put("sentTime", conversation.getSentTime());
            if (conversation.getLatestMessage() instanceof TextMessage) {
                jSONObject.put("content", ((TextMessage) conversation.getLatestMessage()).getContent());
                jSONObject.put("objectName", "RC:TxtMsg");
            } else {
                jSONObject.put("content", conversation.getLatestMessage().toString());
                jSONObject.put("objectName", conversation.getObjectName());
            }
            jSONObject.put("direction", conversation.getMessage().getMessageDirection().getValue());
            String string = "";
            String userId = (conversation.getLatestMessage() == null || conversation.getLatestMessage().getUserInfo() == null || conversation.getLatestMessage().getUserInfo().getUserId() == null) ? "" : conversation.getLatestMessage().getUserInfo().getUserId();
            jSONObject.put("userId", userId);
            String name = (conversation.getLatestMessage() == null || conversation.getLatestMessage().getUserInfo() == null || conversation.getLatestMessage().getUserInfo().getName() == null) ? "" : conversation.getLatestMessage().getUserInfo().getName();
            jSONObject.put("name", name);
            if (conversation.getLatestMessage() != null && conversation.getLatestMessage().getUserInfo() != null && conversation.getLatestMessage().getUserInfo().getPortraitUri() != null) {
                string = conversation.getLatestMessage().getUserInfo().getPortraitUri().toString();
            }
            jSONObject.put("headUrl", string);
            String conversationTitle = conversation.getConversationTitle();
            String portraitUrl = conversation.getPortraitUrl();
            if (TextUtils.isEmpty(conversationTitle) || TextUtils.isEmpty(portraitUrl)) {
                if (targetId.equals(userId)) {
                    jSONObject.put("conversationTitle", name);
                    jSONObject.put("portraitUrl", string);
                } else {
                    FetchRongIMUserProfile(targetId);
                }
            } else {
                jSONObject.put("conversationTitle", conversationTitle);
                jSONObject.put("portraitUrl", portraitUrl);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void getRongIMConversationList() {
        Log.d(TAG, "getRongIMConversationList called");
        new ArrayList();
        RongCoreClient.getInstance().getConversationListByPage(new IRongCoreCallback.ResultCallback<List<Conversation>>() { // from class: com.unity3d.player.UnityPlayerActivity.15
            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onSuccess(List<Conversation> list) throws JSONException {
                Log.d(UnityPlayerActivity.TAG, "获取会话列表成功，共" + list.size() + "个会话");
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<Conversation> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(UnityPlayerActivity.this.ConversationToJson(it.next()));
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("conversations", jSONArray);
                    jSONObject.put(StatsDataManager.COUNT, list.size());
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetConversationListSuccess", jSONObject.toString());
                } catch (JSONException e) {
                    Log.e(UnityPlayerActivity.TAG, "构建会话列表JSON失败: " + e.getMessage());
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetConversationListFailed", "构建JSON失败: " + e.getMessage());
                }
            }

            @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
            public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
                Log.e(UnityPlayerActivity.TAG, "获取会话列表失败: " + coreErrorCode + " - ");
                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMGetConversationListFailed", coreErrorCode + " - ");
            }
        }, 0L, 100, Conversation.ConversationType.PRIVATE, Conversation.ConversationType.GROUP, Conversation.ConversationType.SYSTEM);
    }

    public void clearRongIMMessagesUnreadStatus(String str) throws JSONException {
        Log.d(TAG, "清除融云指定会话未读数，参数: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String string = jSONObject.getString("targetId");
            final int i = jSONObject.getInt("conversationType");
            long j = jSONObject.getLong("timestamp");
            Conversation.ConversationType conversationType = Conversation.ConversationType.PRIVATE;
            try {
                RongIMClient.getInstance().clearMessagesUnreadStatus(Conversation.ConversationType.setValue(i), string, j, new RongIMClient.OperationCallback() { // from class: com.unity3d.player.UnityPlayerActivity.17
                    @Override // io.rong.imlib.RongIMClient.Callback
                    public void onSuccess() {
                        Log.d(UnityPlayerActivity.TAG, "清除指定会话未读数成功: " + string);
                        UnityPlayerActivity.this.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.17.1
                            @Override // java.lang.Runnable
                            public void run() {
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMClearMessagesUnreadStatusSuccess", "");
                            }
                        });
                    }

                    @Override // io.rong.imlib.RongIMClient.Callback
                    public void onError(final RongIMClient.ErrorCode errorCode) {
                        Log.e(UnityPlayerActivity.TAG, "清除指定会话未读数失败: " + errorCode.getMessage());
                        UnityPlayerActivity.this.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.17.2
                            @Override // java.lang.Runnable
                            public void run() {
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMClearMessagesUnreadStatusFailed", errorCode.getMessage());
                            }
                        });
                    }
                });
            } catch (IllegalArgumentException e) {
                Log.e(TAG, "无效的会话类型: " + i, e);
                runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.16
                    @Override // java.lang.Runnable
                    public void run() {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMClearMessagesUnreadStatusFailed", "Invalid conversation type: " + i);
                    }
                });
            }
        } catch (JSONException e2) {
            Log.e(TAG, "解析JSON参数失败: " + e2.getMessage(), e2);
            runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.18
                @Override // java.lang.Runnable
                public void run() {
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMClearMessagesUnreadStatusFailed", "JSON parse error: " + e2.getMessage());
                }
            });
        }
    }

    public void registerRongIMListener() {
        Log.d(TAG, "registerRongIMListener called");
        try {
            if (this.mConnectionStatusListener != null) {
                RongIMClient.setConnectionStatusListener(null);
                this.mConnectionStatusListener = null;
            }
            OnReceiveMessageWrapperListener onReceiveMessageWrapperListener = this.mOnReceiveMessageWrapperListener;
            if (onReceiveMessageWrapperListener != null) {
                RongCoreClient.removeOnReceiveMessageListener(onReceiveMessageWrapperListener);
                this.mOnReceiveMessageWrapperListener = null;
            }
            if (this.mConnectionStatusListener == null) {
                this.mConnectionStatusListener = new RongIMClient.ConnectionStatusListener() { // from class: com.unity3d.player.UnityPlayerActivity.19
                    @Override // io.rong.imlib.RongIMClient.ConnectionStatusListener
                    public void onChanged(RongIMClient.ConnectionStatusListener.ConnectionStatus connectionStatus) throws JSONException {
                        Log.d(UnityPlayerActivity.TAG, "融云连接状态变化: " + connectionStatus.name());
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status", connectionStatus.name());
                            jSONObject.put(PushConst.MESSAGE, connectionStatus.getMessage());
                            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnectionStatusChanged", jSONObject.toString());
                        } catch (JSONException e) {
                            Log.e(UnityPlayerActivity.TAG, "构建连接状态响应失败: " + e.getMessage());
                        }
                        switch (AnonymousClass47.$SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus[connectionStatus.ordinal()]) {
                            case 1:
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnected", connectionStatus.getMessage());
                                break;
                            case 2:
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMConnecting", connectionStatus.getMessage());
                                break;
                            case 3:
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMKickedByOtherClient", connectionStatus.getMessage());
                                break;
                            case 4:
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMNetworkUnavailable", connectionStatus.getMessage());
                                break;
                            case 5:
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMTokenIncorrect", connectionStatus.getMessage());
                                break;
                            case 6:
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMDisconnException", connectionStatus.getMessage());
                                break;
                        }
                    }
                };
            }
            RongIMClient.setConnectionStatusListener(this.mConnectionStatusListener);
            if (this.mOnReceiveMessageWrapperListener == null) {
                this.mOnReceiveMessageWrapperListener = new OnReceiveMessageWrapperListener() { // from class: com.unity3d.player.UnityPlayerActivity.20
                    @Override // io.rong.imlib.listener.OnReceiveMessageWrapperListener
                    public void onReceivedMessage(io.rong.imlib.model.Message message, ReceivedProfile receivedProfile) throws JSONException {
                        try {
                            int left = receivedProfile.getLeft();
                            boolean zIsOffline = receivedProfile.isOffline();
                            boolean zHasPackage = receivedProfile.hasPackage();
                            Log.d(UnityPlayerActivity.TAG, "接收到消息: " + message.getMessageId() + ", 离线消息: " + zIsOffline + ", 剩余消息数: " + left + ", 还有消息包: " + zHasPackage);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("messageId", message.getMessageId());
                            jSONObject.put("targetId", message.getTargetId());
                            jSONObject.put("conversationType", message.getConversationType() == Conversation.ConversationType.GROUP ? 2 : 1);
                            jSONObject.put("sentTime", message.getSentTime());
                            jSONObject.put("senderUserId", message.getSenderUserId());
                            jSONObject.put("sentStatus", message.getSentStatus().name());
                            jSONObject.put("direction", message.getMessageDirection().getValue());
                            String string = "";
                            jSONObject.put("userId", (message.getContent().getUserInfo() == null || message.getContent().getUserInfo().getUserId() == null) ? "" : message.getContent().getUserInfo().getUserId());
                            jSONObject.put("name", (message.getContent().getUserInfo() == null || message.getContent().getUserInfo().getName() == null) ? "" : message.getContent().getUserInfo().getName());
                            if (message.getContent().getUserInfo() != null && message.getContent().getUserInfo().getPortraitUri() != null) {
                                string = message.getContent().getUserInfo().getPortraitUri().toString();
                            }
                            jSONObject.put("headUrl", string);
                            if (message.getContent() instanceof TextMessage) {
                                jSONObject.put("content", ((TextMessage) message.getContent()).getContent());
                                jSONObject.put("objectName", "RC:TxtMsg");
                            } else {
                                jSONObject.put("content", message.getContent().toString());
                                jSONObject.put("objectName", message.getObjectName());
                            }
                            jSONObject.put("isOffline", zIsOffline);
                            jSONObject.put("leftMessages", left);
                            jSONObject.put("hasPackage", zHasPackage);
                            UnityPlayer.UnitySendMessage("NativeInterface", "_OnRongIMNewMessageReceived", jSONObject.toString());
                            if (zHasPackage || left != 0) {
                                return;
                            }
                            Log.d(UnityPlayerActivity.TAG, "离线消息收取完毕");
                        } catch (JSONException e) {
                            Log.e(UnityPlayerActivity.TAG, "处理接收到的消息时发生JSON异常: " + e.getMessage());
                        } catch (Exception e2) {
                            Log.e(UnityPlayerActivity.TAG, "处理接收到的消息时发生异常: " + e2.getMessage());
                        }
                    }
                };
            }
            RongCoreClient.addOnReceiveMessageListener(this.mOnReceiveMessageWrapperListener);
            Log.d(TAG, "融云监听器注册成功");
        } catch (Exception e) {
            Log.e(TAG, "注册融云监听器失败: " + e.getMessage());
        }
    }

    /* renamed from: com.unity3d.player.UnityPlayerActivity$47, reason: invalid class name */
    static /* synthetic */ class AnonymousClass47 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus;

        static {
            int[] iArr = new int[RongIMClient.ConnectionStatusListener.ConnectionStatus.values().length];
            $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus = iArr;
            try {
                iArr[RongIMClient.ConnectionStatusListener.ConnectionStatus.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus[RongIMClient.ConnectionStatusListener.ConnectionStatus.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus[RongIMClient.ConnectionStatusListener.ConnectionStatus.KICKED_OFFLINE_BY_OTHER_CLIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus[RongIMClient.ConnectionStatusListener.ConnectionStatus.NETWORK_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus[RongIMClient.ConnectionStatusListener.ConnectionStatus.TOKEN_INCORRECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$rong$imlib$RongIMClient$ConnectionStatusListener$ConnectionStatus[RongIMClient.ConnectionStatusListener.ConnectionStatus.CONN_USER_BLOCKED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mUnityPlayer.configurationChanged(configuration);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            getWindow().clearFlags(1024);
            getWindow().addFlags(2048);
            getWindow().getDecorView().setSystemUiVisibility(1792);
        }
        this.mUnityPlayer.windowFocusChanged(z);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 2) {
            return this.mUnityPlayer.injectEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.mUnityPlayer.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.mUnityPlayer.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mUnityPlayer.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return this.mUnityPlayer.onGenericMotionEvent(motionEvent);
    }

    public void initFileUpload(final String str) {
        Log.d("UnityPlayerActivity", "initFileUpload called with params: " + str);
        new Thread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.21
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                try {
                    String str2 = str;
                    if (str2 != null && !str2.isEmpty()) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("endpoint");
                        String string2 = jSONObject.getString("accessKeyId");
                        String string3 = jSONObject.getString("accessKeySecret");
                        String string4 = jSONObject.getString("securityToken");
                        String string5 = jSONObject.getString(TtmlNode.TAG_REGION);
                        ClientConfiguration clientConfiguration = new ClientConfiguration();
                        OSSStsTokenCredentialProvider oSSStsTokenCredentialProvider = new OSSStsTokenCredentialProvider(string2, string3, string4);
                        clientConfiguration.setSignVersion(SignVersion.V4);
                        if (UnityPlayerActivity.this.mOssClient != null) {
                            UnityPlayerActivity.this.mOssClient = null;
                        }
                        UnityPlayerActivity.this.mOssClient = new OSSClient(UnityPlayerActivity.this.getApplicationContext(), string, oSSStsTokenCredentialProvider);
                        UnityPlayerActivity.this.mOssClient.setRegion(string5);
                        Log.d("UnityPlayerActivity", "OSS客户端初始化成功");
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadInitSuccess", "{\"status\":\"success\"}");
                        return;
                    }
                    Log.e("UnityPlayerActivity", "初始化参数不能为空");
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadInitFail", "初始化参数不能为空");
                } catch (JSONException e) {
                    Log.e("UnityPlayerActivity", "解析JSON参数失败: " + e.getMessage(), e);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadInitFail", "解析参数失败: " + e.getMessage());
                } catch (Exception e2) {
                    Log.e("UnityPlayerActivity", "初始化OSS客户端失败: " + e2.getMessage(), e2);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadInitFail", "初始化失败: " + e2.getMessage());
                }
            }
        }).start();
    }

    public void uploadFile(final String str) {
        Log.d("UnityPlayerActivity", "uploadFile called with params: " + str);
        if (this.mOssClient == null) {
            Log.e("UnityPlayerActivity", "OSS客户端未初始化");
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadFail", "OSS客户端未初始化");
        } else {
            new Thread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.22
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        String str2 = str;
                        if (str2 != null && !str2.isEmpty()) {
                            JSONObject jSONObject = new JSONObject(str);
                            String string = jSONObject.getString("bucketName");
                            String string2 = jSONObject.getString("objectKey");
                            String string3 = jSONObject.getString("filePath");
                            File file = new File(string3);
                            if (file.exists() && file.isFile()) {
                                PutObjectRequest putObjectRequest = new PutObjectRequest(string, string2, string3);
                                putObjectRequest.setProgressCallback(new OSSProgressCallback<PutObjectRequest>() { // from class: com.unity3d.player.UnityPlayerActivity.22.1
                                    @Override // com.alibaba.sdk.android.oss.callback.OSSProgressCallback
                                    public void onProgress(PutObjectRequest putObjectRequest2, long j, long j2) throws JSONException {
                                        Log.d("PutObject", "currentSize: " + j + " totalSize: " + j2);
                                        int i = (int) ((100 * j) / j2);
                                        JSONObject jSONObject2 = new JSONObject();
                                        try {
                                            jSONObject2.put(NotificationCompat.CATEGORY_PROGRESS, i);
                                            jSONObject2.put("currentSize", j);
                                            jSONObject2.put("totalSize", j2);
                                        } catch (JSONException e) {
                                            Log.e("UnityPlayerActivity", "创建进度JSON失败", e);
                                        }
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadProgress", jSONObject2.toString());
                                    }
                                });
                                UnityPlayerActivity.this.mOssClient.asyncPutObject(putObjectRequest, new OSSCompletedCallback<PutObjectRequest, PutObjectResult>() { // from class: com.unity3d.player.UnityPlayerActivity.22.2
                                    @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
                                    public void onSuccess(PutObjectRequest putObjectRequest2, PutObjectResult putObjectResult) throws JSONException {
                                        Log.d("PutObject", "UploadSuccess");
                                        Log.d("ETag", putObjectResult.getETag());
                                        Log.d("RequestId", putObjectResult.getRequestId());
                                        JSONObject jSONObject2 = new JSONObject();
                                        try {
                                            jSONObject2.put("status", DataBuriedHelper.SUCCESS);
                                            jSONObject2.put("bucket", putObjectRequest2.getBucketName());
                                            jSONObject2.put("objectKey", putObjectRequest2.getObjectKey());
                                            jSONObject2.put("etag", putObjectResult.getETag());
                                            jSONObject2.put("requestId", putObjectResult.getRequestId());
                                        } catch (JSONException e) {
                                            Log.e("UnityPlayerActivity", "创建结果JSON失败", e);
                                        }
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadSuccess", jSONObject2.toString());
                                    }

                                    @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
                                    public void onFailure(PutObjectRequest putObjectRequest2, ClientException clientException, ServiceException serviceException) {
                                        StringBuilder sb = new StringBuilder();
                                        if (clientException != null) {
                                            clientException.printStackTrace();
                                            sb.append("ClientError: ").append(clientException.getMessage());
                                        }
                                        if (serviceException != null) {
                                            Log.e("ErrorCode", serviceException.getErrorCode());
                                            Log.e("RequestId", serviceException.getRequestId());
                                            Log.e("HostId", serviceException.getHostId());
                                            Log.e("RawMessage", serviceException.getRawMessage());
                                            sb.append(" ServiceError: ").append(serviceException.getErrorCode()).append(" (").append(serviceException.getRawMessage()).append(")");
                                        }
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadFail", sb.toString());
                                    }
                                });
                                return;
                            }
                            Log.e("UnityPlayerActivity", "文件不存在: " + string3);
                            UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadFail", "文件不存在: " + string3);
                            return;
                        }
                        Log.e("UnityPlayerActivity", "上传参数不能为空");
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadFail", "上传参数不能为空");
                    } catch (JSONException e) {
                        Log.e("UnityPlayerActivity", "解析JSON参数失败: " + e.getMessage(), e);
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadFail", "解析参数失败: " + e.getMessage());
                    } catch (Exception e2) {
                        Log.e("UnityPlayerActivity", "上传文件失败: " + e2.getMessage(), e2);
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnUploadFail", "上传失败: " + e2.getMessage());
                    }
                }
            }).start();
        }
    }

    public void showDatePicker(final String str) {
        Log.d("UnityPlayerActivity", "showDatePicker called with params: " + str);
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.23
            /* JADX WARN: Removed duplicated region for block: B:100:0x030f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0124 A[Catch: Exception -> 0x034f, TryCatch #0 {Exception -> 0x034f, blocks: (B:3:0x003e, B:6:0x004c, B:8:0x0052, B:10:0x0056, B:12:0x0061, B:15:0x006d, B:17:0x0073, B:20:0x007f, B:22:0x0085, B:24:0x008f, B:26:0x0095, B:28:0x009f, B:31:0x00a6, B:33:0x00bd, B:49:0x00ec, B:51:0x010c, B:53:0x0124, B:54:0x012d, B:56:0x01ba, B:58:0x01c2, B:60:0x01d2, B:61:0x01de, B:64:0x0214, B:66:0x0228, B:68:0x0230, B:71:0x02a4, B:73:0x02b8, B:74:0x0301, B:86:0x0349, B:85:0x0344, B:69:0x024e, B:70:0x0261, B:62:0x01fc, B:63:0x020f, B:23:0x008a, B:18:0x0078, B:13:0x0066, B:50:0x0101, B:76:0x030f, B:80:0x0332, B:82:0x033d), top: B:91:0x003e, inners: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x01ba A[Catch: Exception -> 0x034f, TryCatch #0 {Exception -> 0x034f, blocks: (B:3:0x003e, B:6:0x004c, B:8:0x0052, B:10:0x0056, B:12:0x0061, B:15:0x006d, B:17:0x0073, B:20:0x007f, B:22:0x0085, B:24:0x008f, B:26:0x0095, B:28:0x009f, B:31:0x00a6, B:33:0x00bd, B:49:0x00ec, B:51:0x010c, B:53:0x0124, B:54:0x012d, B:56:0x01ba, B:58:0x01c2, B:60:0x01d2, B:61:0x01de, B:64:0x0214, B:66:0x0228, B:68:0x0230, B:71:0x02a4, B:73:0x02b8, B:74:0x0301, B:86:0x0349, B:85:0x0344, B:69:0x024e, B:70:0x0261, B:62:0x01fc, B:63:0x020f, B:23:0x008a, B:18:0x0078, B:13:0x0066, B:50:0x0101, B:76:0x030f, B:80:0x0332, B:82:0x033d), top: B:91:0x003e, inners: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:63:0x020f A[Catch: Exception -> 0x034f, TryCatch #0 {Exception -> 0x034f, blocks: (B:3:0x003e, B:6:0x004c, B:8:0x0052, B:10:0x0056, B:12:0x0061, B:15:0x006d, B:17:0x0073, B:20:0x007f, B:22:0x0085, B:24:0x008f, B:26:0x0095, B:28:0x009f, B:31:0x00a6, B:33:0x00bd, B:49:0x00ec, B:51:0x010c, B:53:0x0124, B:54:0x012d, B:56:0x01ba, B:58:0x01c2, B:60:0x01d2, B:61:0x01de, B:64:0x0214, B:66:0x0228, B:68:0x0230, B:71:0x02a4, B:73:0x02b8, B:74:0x0301, B:86:0x0349, B:85:0x0344, B:69:0x024e, B:70:0x0261, B:62:0x01fc, B:63:0x020f, B:23:0x008a, B:18:0x0078, B:13:0x0066, B:50:0x0101, B:76:0x030f, B:80:0x0332, B:82:0x033d), top: B:91:0x003e, inners: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0228 A[Catch: Exception -> 0x034f, TryCatch #0 {Exception -> 0x034f, blocks: (B:3:0x003e, B:6:0x004c, B:8:0x0052, B:10:0x0056, B:12:0x0061, B:15:0x006d, B:17:0x0073, B:20:0x007f, B:22:0x0085, B:24:0x008f, B:26:0x0095, B:28:0x009f, B:31:0x00a6, B:33:0x00bd, B:49:0x00ec, B:51:0x010c, B:53:0x0124, B:54:0x012d, B:56:0x01ba, B:58:0x01c2, B:60:0x01d2, B:61:0x01de, B:64:0x0214, B:66:0x0228, B:68:0x0230, B:71:0x02a4, B:73:0x02b8, B:74:0x0301, B:86:0x0349, B:85:0x0344, B:69:0x024e, B:70:0x0261, B:62:0x01fc, B:63:0x020f, B:23:0x008a, B:18:0x0078, B:13:0x0066, B:50:0x0101, B:76:0x030f, B:80:0x0332, B:82:0x033d), top: B:91:0x003e, inners: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0261 A[Catch: Exception -> 0x034f, TryCatch #0 {Exception -> 0x034f, blocks: (B:3:0x003e, B:6:0x004c, B:8:0x0052, B:10:0x0056, B:12:0x0061, B:15:0x006d, B:17:0x0073, B:20:0x007f, B:22:0x0085, B:24:0x008f, B:26:0x0095, B:28:0x009f, B:31:0x00a6, B:33:0x00bd, B:49:0x00ec, B:51:0x010c, B:53:0x0124, B:54:0x012d, B:56:0x01ba, B:58:0x01c2, B:60:0x01d2, B:61:0x01de, B:64:0x0214, B:66:0x0228, B:68:0x0230, B:71:0x02a4, B:73:0x02b8, B:74:0x0301, B:86:0x0349, B:85:0x0344, B:69:0x024e, B:70:0x0261, B:62:0x01fc, B:63:0x020f, B:23:0x008a, B:18:0x0078, B:13:0x0066, B:50:0x0101, B:76:0x030f, B:80:0x0332, B:82:0x033d), top: B:91:0x003e, inners: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x02b8 A[Catch: Exception -> 0x034f, TryCatch #0 {Exception -> 0x034f, blocks: (B:3:0x003e, B:6:0x004c, B:8:0x0052, B:10:0x0056, B:12:0x0061, B:15:0x006d, B:17:0x0073, B:20:0x007f, B:22:0x0085, B:24:0x008f, B:26:0x0095, B:28:0x009f, B:31:0x00a6, B:33:0x00bd, B:49:0x00ec, B:51:0x010c, B:53:0x0124, B:54:0x012d, B:56:0x01ba, B:58:0x01c2, B:60:0x01d2, B:61:0x01de, B:64:0x0214, B:66:0x0228, B:68:0x0230, B:71:0x02a4, B:73:0x02b8, B:74:0x0301, B:86:0x0349, B:85:0x0344, B:69:0x024e, B:70:0x0261, B:62:0x01fc, B:63:0x020f, B:23:0x008a, B:18:0x0078, B:13:0x0066, B:50:0x0101, B:76:0x030f, B:80:0x0332, B:82:0x033d), top: B:91:0x003e, inners: #5 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws JSONException, NoSuchFieldException {
                String str2;
                String str3;
                String string;
                String string2;
                Calendar calendarFromDateString;
                long minDate;
                long maxDate;
                JSONException jSONException;
                try {
                    String str4 = str;
                    final String str5 = "day";
                    String string3 = null;
                    if (str4 != null && !str4.isEmpty()) {
                        try {
                            str2 = "Creating DatePickerDialog with context: ";
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("initialDate")) {
                                    string2 = jSONObject.getString("initialDate");
                                } else {
                                    Log.d("UnityPlayerActivity", "JSON does not contain initialDate field");
                                    string2 = null;
                                }
                                try {
                                    if (jSONObject.has("minDate")) {
                                        string = jSONObject.getString("minDate");
                                    } else {
                                        Log.d("UnityPlayerActivity", "JSON does not contain minDate field");
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject.has("maxDate")) {
                                            string3 = jSONObject.getString("maxDate");
                                        } else {
                                            Log.d("UnityPlayerActivity", "JSON does not contain maxDate field");
                                        }
                                        if (jSONObject.has("type")) {
                                            String string4 = jSONObject.getString("type");
                                            if ("day".equals(string4) || "month".equals(string4)) {
                                                try {
                                                    Log.d("UnityPlayerActivity", "Date type set to: " + string4);
                                                    str5 = string4;
                                                } catch (JSONException e) {
                                                    jSONException = e;
                                                    str5 = string4;
                                                    str3 = string3;
                                                    string3 = string2;
                                                    Log.e("UnityPlayerActivity", "Failed to parse JSON params: " + str, jSONException);
                                                    string2 = string3;
                                                    Log.d("UnityPlayerActivity", "Processing initial date. String value: " + string2);
                                                    calendarFromDateString = UnityPlayerActivity.this.getCalendarFromDateString(string2);
                                                    if (calendarFromDateString == null) {
                                                    }
                                                    int i = calendarFromDateString.get(1);
                                                    int i2 = calendarFromDateString.get(2);
                                                    int i3 = calendarFromDateString.get(5);
                                                    Log.d("UnityPlayerActivity", "Using initial date: " + i + "-" + (i2 + 1) + "-" + i3);
                                                    Log.d("UnityPlayerActivity", str2 + UnityPlayerActivity.this.getClass().getName());
                                                    DatePickerDialog datePickerDialog = new DatePickerDialog(UnityPlayerActivity.this, android.R.style.Theme.Holo.Light.Dialog, new DatePickerDialog.OnDateSetListener() { // from class: com.unity3d.player.UnityPlayerActivity.23.1
                                                        @Override // android.app.DatePickerDialog.OnDateSetListener
                                                        public void onDateSet(DatePicker datePicker, int i4, int i5, int i6) {
                                                            String str6 = "month".equals(str5) ? String.format("%d-%02d", Integer.valueOf(i4), Integer.valueOf(i5 + 1)) : String.format("%d-%02d-%02d", Integer.valueOf(i4), Integer.valueOf(i5 + 1), Integer.valueOf(i6));
                                                            Log.d("UnityPlayerActivity", "Date selected: " + str6 + ", type: " + str5);
                                                            UnityPlayer.UnitySendMessage("NativeInterface", "_OnDateSelected", str6);
                                                            Log.d("UnityPlayerActivity", "UnitySendMessage sent:  date=" + str6);
                                                        }
                                                    }, i, i2, i3);
                                                    datePickerDialog.setCancelable(true);
                                                    datePickerDialog.setCanceledOnTouchOutside(true);
                                                    datePickerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                                                    Log.d("UnityPlayerActivity", "Setting min date: " + string);
                                                    if (string != null) {
                                                    }
                                                    Log.d("UnityPlayerActivity", "Setting max date: " + str3);
                                                    if (str3 != null) {
                                                    }
                                                    minDate = datePickerDialog.getDatePicker().getMinDate();
                                                    maxDate = datePickerDialog.getDatePicker().getMaxDate();
                                                    if (minDate > maxDate) {
                                                    }
                                                    Log.d("UnityPlayerActivity", "Showing date picker dialog");
                                                    datePickerDialog.show();
                                                    if ("month".equals(str5)) {
                                                    }
                                                    Log.d("UnityPlayerActivity", "Date picker dialog shown successfully");
                                                }
                                            } else {
                                                Log.w("UnityPlayerActivity", "Invalid date type: " + string4 + ", using default 'day'");
                                            }
                                        }
                                        str3 = string3;
                                    } catch (JSONException e2) {
                                        jSONException = e2;
                                    }
                                } catch (JSONException e3) {
                                    jSONException = e3;
                                    str3 = null;
                                    string = null;
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                jSONException = e;
                                str3 = null;
                                string = null;
                                Log.e("UnityPlayerActivity", "Failed to parse JSON params: " + str, jSONException);
                                string2 = string3;
                                Log.d("UnityPlayerActivity", "Processing initial date. String value: " + string2);
                                calendarFromDateString = UnityPlayerActivity.this.getCalendarFromDateString(string2);
                                if (calendarFromDateString == null) {
                                }
                                int i4 = calendarFromDateString.get(1);
                                int i22 = calendarFromDateString.get(2);
                                int i32 = calendarFromDateString.get(5);
                                Log.d("UnityPlayerActivity", "Using initial date: " + i4 + "-" + (i22 + 1) + "-" + i32);
                                Log.d("UnityPlayerActivity", str2 + UnityPlayerActivity.this.getClass().getName());
                                DatePickerDialog datePickerDialog2 = new DatePickerDialog(UnityPlayerActivity.this, android.R.style.Theme.Holo.Light.Dialog, new DatePickerDialog.OnDateSetListener() { // from class: com.unity3d.player.UnityPlayerActivity.23.1
                                    @Override // android.app.DatePickerDialog.OnDateSetListener
                                    public void onDateSet(DatePicker datePicker, int i42, int i5, int i6) {
                                        String str6 = "month".equals(str5) ? String.format("%d-%02d", Integer.valueOf(i42), Integer.valueOf(i5 + 1)) : String.format("%d-%02d-%02d", Integer.valueOf(i42), Integer.valueOf(i5 + 1), Integer.valueOf(i6));
                                        Log.d("UnityPlayerActivity", "Date selected: " + str6 + ", type: " + str5);
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnDateSelected", str6);
                                        Log.d("UnityPlayerActivity", "UnitySendMessage sent:  date=" + str6);
                                    }
                                }, i4, i22, i32);
                                datePickerDialog2.setCancelable(true);
                                datePickerDialog2.setCanceledOnTouchOutside(true);
                                datePickerDialog2.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                                Log.d("UnityPlayerActivity", "Setting min date: " + string);
                                if (string != null) {
                                }
                                Log.d("UnityPlayerActivity", "Setting max date: " + str3);
                                if (str3 != null) {
                                }
                                minDate = datePickerDialog2.getDatePicker().getMinDate();
                                maxDate = datePickerDialog2.getDatePicker().getMaxDate();
                                if (minDate > maxDate) {
                                }
                                Log.d("UnityPlayerActivity", "Showing date picker dialog");
                                datePickerDialog2.show();
                                if ("month".equals(str5)) {
                                }
                                Log.d("UnityPlayerActivity", "Date picker dialog shown successfully");
                            }
                        } catch (JSONException e5) {
                            e = e5;
                            str2 = "Creating DatePickerDialog with context: ";
                        }
                    } else {
                        str2 = "Creating DatePickerDialog with context: ";
                        Log.d("UnityPlayerActivity", "Params is null or empty");
                        str3 = null;
                        string = null;
                        string2 = null;
                    }
                    Log.d("UnityPlayerActivity", "Processing initial date. String value: " + string2);
                    calendarFromDateString = UnityPlayerActivity.this.getCalendarFromDateString(string2);
                    if (calendarFromDateString == null) {
                        Log.d("UnityPlayerActivity", "Initial date parsing failed, using current date");
                        calendarFromDateString = Calendar.getInstance();
                    }
                    int i42 = calendarFromDateString.get(1);
                    int i222 = calendarFromDateString.get(2);
                    int i322 = calendarFromDateString.get(5);
                    Log.d("UnityPlayerActivity", "Using initial date: " + i42 + "-" + (i222 + 1) + "-" + i322);
                    Log.d("UnityPlayerActivity", str2 + UnityPlayerActivity.this.getClass().getName());
                    DatePickerDialog datePickerDialog22 = new DatePickerDialog(UnityPlayerActivity.this, android.R.style.Theme.Holo.Light.Dialog, new DatePickerDialog.OnDateSetListener() { // from class: com.unity3d.player.UnityPlayerActivity.23.1
                        @Override // android.app.DatePickerDialog.OnDateSetListener
                        public void onDateSet(DatePicker datePicker, int i422, int i5, int i6) {
                            String str6 = "month".equals(str5) ? String.format("%d-%02d", Integer.valueOf(i422), Integer.valueOf(i5 + 1)) : String.format("%d-%02d-%02d", Integer.valueOf(i422), Integer.valueOf(i5 + 1), Integer.valueOf(i6));
                            Log.d("UnityPlayerActivity", "Date selected: " + str6 + ", type: " + str5);
                            UnityPlayer.UnitySendMessage("NativeInterface", "_OnDateSelected", str6);
                            Log.d("UnityPlayerActivity", "UnitySendMessage sent:  date=" + str6);
                        }
                    }, i42, i222, i322);
                    datePickerDialog22.setCancelable(true);
                    datePickerDialog22.setCanceledOnTouchOutside(true);
                    datePickerDialog22.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                    Log.d("UnityPlayerActivity", "Setting min date: " + string);
                    if (string != null) {
                        Calendar calendarFromDateString2 = UnityPlayerActivity.this.getCalendarFromDateString(string);
                        if (calendarFromDateString2 != null) {
                            Calendar calendar = Calendar.getInstance();
                            if (calendarFromDateString2.getTimeInMillis() > calendar.getTimeInMillis()) {
                                Log.w("UnityPlayerActivity", "Min date is larger than current date, adjusting");
                                calendarFromDateString2.setTime(calendar.getTime());
                            }
                            datePickerDialog22.getDatePicker().setMinDate(calendarFromDateString2.getTimeInMillis());
                            Log.d("UnityPlayerActivity", "Min date set successfully: " + string);
                        } else {
                            Log.w("UnityPlayerActivity", "Failed to parse min date: " + string);
                        }
                    } else {
                        Log.d("UnityPlayerActivity", "No min date specified");
                    }
                    Log.d("UnityPlayerActivity", "Setting max date: " + str3);
                    if (str3 != null) {
                        Calendar calendarFromDateString3 = UnityPlayerActivity.this.getCalendarFromDateString(str3);
                        if (calendarFromDateString3 != null) {
                            datePickerDialog22.getDatePicker().setMaxDate(calendarFromDateString3.getTimeInMillis());
                            Log.d("UnityPlayerActivity", "Max date set successfully: " + str3);
                        } else {
                            Log.w("UnityPlayerActivity", "Failed to parse max date: " + str3);
                        }
                    } else {
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.add(1, 10);
                        datePickerDialog22.getDatePicker().setMaxDate(calendar2.getTimeInMillis());
                        Log.d("UnityPlayerActivity", "No max date specified, using default: " + calendar2.get(1) + "-" + (calendar2.get(2) + 1) + "-" + calendar2.get(5));
                    }
                    minDate = datePickerDialog22.getDatePicker().getMinDate();
                    maxDate = datePickerDialog22.getDatePicker().getMaxDate();
                    if (minDate > maxDate) {
                        Log.e("UnityPlayerActivity", "Invalid date range: minDate > maxDate. min=" + minDate + ", max=" + maxDate);
                        datePickerDialog22.getDatePicker().setMaxDate(86400000 + minDate);
                        Log.d("UnityPlayerActivity", "Fixed date range: min=" + minDate + ", max=" + datePickerDialog22.getDatePicker().getMaxDate());
                    }
                    Log.d("UnityPlayerActivity", "Showing date picker dialog");
                    datePickerDialog22.show();
                    if ("month".equals(str5)) {
                        try {
                            DatePicker datePicker = datePickerDialog22.getDatePicker();
                            try {
                                Field declaredField = datePicker.getClass().getDeclaredField("mDaySpinner");
                                declaredField.setAccessible(true);
                                ((View) declaredField.get(datePicker)).setVisibility(8);
                                Log.d("UnityPlayerActivity", "Day picker hidden using reflection");
                            } catch (Exception e6) {
                                Log.w("UnityPlayerActivity", "Reflection failed, trying to hide day picker by finding child views", e6);
                                if (datePicker.getChildCount() > 0) {
                                    UnityPlayerActivity.this.hideDayPicker(datePicker);
                                }
                            }
                        } catch (Exception e7) {
                            Log.e("UnityPlayerActivity", "Failed to hide day picker", e7);
                        }
                    }
                    Log.d("UnityPlayerActivity", "Date picker dialog shown successfully");
                } catch (Exception e8) {
                    Log.e("UnityPlayerActivity", "Error showing date picker: " + e8.getMessage(), e8);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideDayPicker(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof NumberPicker) {
                NumberPicker numberPicker = (NumberPicker) childAt;
                try {
                    if (((numberPicker.getDisplayedValues() == null || numberPicker.getDisplayedValues().length <= 0) ? "" : numberPicker.getDisplayedValues()[0]).contains("日") || (numberPicker.getMinValue() >= 1 && numberPicker.getMaxValue() <= 31)) {
                        childAt.setVisibility(8);
                        Log.d("UnityPlayerActivity", "Day picker hidden by finding child view");
                        return;
                    }
                } catch (Exception unused) {
                    continue;
                }
            } else if (childAt instanceof ViewGroup) {
                hideDayPicker((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Calendar getCalendarFromDateString(String str) throws NumberFormatException {
        Log.d("UnityPlayerActivity", "Parsing date string: " + str);
        if (str == null || str.isEmpty()) {
            Log.d("UnityPlayerActivity", "Date string is null or empty");
            return null;
        }
        try {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length != 3) {
                Log.w("UnityPlayerActivity", "Invalid date format (expected yyyy-MM-dd): " + str);
                return null;
            }
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]) - 1;
            int i3 = Integer.parseInt(strArrSplit[2]);
            Log.d("UnityPlayerActivity", "Parsed date components: year=" + i + ", month=" + i2 + ", day=" + i3);
            if (i >= 1900 && i2 >= 0 && i2 <= 11 && i3 >= 1 && i3 <= 31) {
                Calendar calendar = Calendar.getInstance();
                calendar.set(1, i);
                calendar.set(2, i2);
                calendar.set(5, i3);
                if (calendar.get(5) != i3) {
                    Log.w("UnityPlayerActivity", "Invalid date (e.g. February 30th): " + i + "-" + (i2 + 1) + "-" + i3);
                    return null;
                }
                Log.d("UnityPlayerActivity", "Date parsing successful: " + i + "-" + (i2 + 1) + "-" + i3);
                return calendar;
            }
            Log.w("UnityPlayerActivity", "Date components out of range: year=" + i + ", month=" + i2 + ", day=" + i3);
            return null;
        } catch (NumberFormatException e) {
            Log.e("UnityPlayerActivity", "Failed to parse date string: " + str, e);
            return null;
        }
    }

    public void sdkInit(String str) {
        TokenResultListener tokenResultListener = new TokenResultListener() { // from class: com.unity3d.player.UnityPlayerActivity.24
            @Override // com.mobile.auth.gatewayauth.TokenResultListener
            public void onTokenSuccess(String str2) {
                UnityPlayerActivity.this.mPhoneNumberAuthHelper.hideLoginLoading();
                Log.d("sdk", "onTokenSuccess=" + str2);
                try {
                    TokenRet tokenRetFromJson = TokenRet.fromJson(str2);
                    String code = tokenRetFromJson.getCode();
                    if (ResultCode.CODE_ERROR_ENV_CHECK_SUCCESS.equals(code)) {
                        Log.d("sdkk", "终端支持认证s=" + str2);
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnSupportOneKeyLogin", "1");
                    }
                    if (ResultCode.CODE_START_AUTHPAGE_SUCCESS.equals(code)) {
                        Log.d("sdkk", "succ" + str2);
                    }
                    if ("600000".equals(code)) {
                        Log.d("sdkk", "tokenSucc" + str2);
                        String token = tokenRetFromJson.getToken();
                        Log.d("UnityPlayerActivity", "token值: " + token);
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnLoginSuccess", token);
                        UnityPlayerActivity.this.mPhoneNumberAuthHelper.quitLoginPage();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mobile.auth.gatewayauth.TokenResultListener
            public void onTokenFailed(String str2) {
                Log.d("sdk", "onTokenFailed=" + str2);
                UnityPlayerActivity.this.mPhoneNumberAuthHelper.hideLoginLoading();
                try {
                    String code = TokenRet.fromJson(str2).getCode();
                    if (!ResultCode.CODE_ERROR_USER_CANCEL.equals(code) && !ResultCode.CODE_ERROR_USER_SWITCH.equals(code)) {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnLoginFail", "其他号码登录");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                UnityPlayerActivity.this.mPhoneNumberAuthHelper.quitLoginPage();
            }
        };
        this.mTokenResultListener = tokenResultListener;
        PhoneNumberAuthHelper phoneNumberAuthHelper = PhoneNumberAuthHelper.getInstance(this, tokenResultListener);
        this.mPhoneNumberAuthHelper = phoneNumberAuthHelper;
        phoneNumberAuthHelper.setAuthSDKInfo(str);
        this.mPhoneNumberAuthHelper.checkEnvAvailable(2);
        this.mPhoneNumberAuthHelper.userControlAuthPageCancel();
        this.mPhoneNumberAuthHelper.setAuthPageUseDayLight(true);
        this.mPhoneNumberAuthHelper.keepAuthPageLandscapeFullSreen(true);
        this.mPhoneNumberAuthHelper.closeAuthPageReturnBack(false);
    }

    public void quitOneKeyLoginPage() {
        try {
            PhoneNumberAuthHelper phoneNumberAuthHelper = this.mPhoneNumberAuthHelper;
            if (phoneNumberAuthHelper != null) {
                phoneNumberAuthHelper.quitLoginPage();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getLoginToken(int i) {
        Log.d("sdk", "getLoginToken timeout=" + i);
        this.mPhoneNumberAuthHelper.getLoginToken(this, i);
    }

    public void oneKeyLogin() {
        Log.d("UnityPlayerActivity", "Unity调用一键登录");
        getLoginToken(8000);
    }

    private void configLoginTokenPort() {
        this.mPhoneNumberAuthHelper.removeAuthRegisterXmlConfig();
        this.mPhoneNumberAuthHelper.removeAuthRegisterViewConfig();
        int i = Build.VERSION.SDK_INT == 26 ? 3 : 7;
        int iPx2dp = (int) ScreenSizeUtils.px2dp(this, 761);
        int iPx2dp2 = (int) ScreenSizeUtils.px2dp(this, 684);
        this.mPhoneNumberAuthHelper.setAuthUIConfig(new AuthUIConfig.Builder().setAppPrivacyOne("《用户协议》", "http://more.gyxc.top/some/UserAgreement.html").setAppPrivacyTwo("《隐私政策》", "http://more.gyxc.top/some/PrivacyPolicy.html").setAppPrivacyColor(Color.parseColor("#666666"), Color.parseColor("#FCA52F")).setPrivacyState(false).setCheckboxHidden(false).setStatusBarColor(0).setStatusBarUIFlag(512).setNavHidden(true).setNavReturnHidden(true).setLightColor(true).setNumberColor(Color.parseColor("#333333")).setNumberSizeDp((int) ScreenSizeUtils.px2dp(this, 108)).setSwitchAccTextColor(Color.parseColor("#666666")).setSloganOffsetY(iPx2dp2).setNumFieldOffsetY(iPx2dp).setLogBtnOffsetY((int) ScreenSizeUtils.px2dp(this, 1010)).setSwitchOffsetY((int) ScreenSizeUtils.px2dp(this, 1240)).setPageBackgroundDrawable(getDrawable(R.drawable.bg_page)).setLogBtnHeight((int) ScreenSizeUtils.px2dp(this, 171)).setLogBtnWidth((int) ScreenSizeUtils.px2dp(this, ToygerConst.TOYGER_UI_MSG_BASE)).setLogBtnBackgroundDrawable(getDrawable(R.drawable.bg_btn_login)).setSwitchAccText("使用其他手机号登录").setSwitchTypeface(Typeface.DEFAULT_BOLD).setNumberTypeface(Typeface.DEFAULT_BOLD).setSloganTypeface(Typeface.DEFAULT_BOLD).setLogBtnTypeface(Typeface.DEFAULT_BOLD).setAuthPageActIn("in_activity", "out_activity").setAuthPageActOut("in_activity", "out_activity").setProtocolShakePath("protocol_shake").setVendorPrivacyPrefix("《").setVendorPrivacySuffix("》").setScreenOrientation(i).create());
        this.mPhoneNumberAuthHelper.setUIClickListener(new AuthUIControlClickListener() { // from class: com.unity3d.player.UnityPlayerActivity.25
            @Override // com.mobile.auth.gatewayauth.AuthUIControlClickListener
            public void onClick(String str, Context context, String str2) {
                Log.d("sdkk", "setUIClickListener s=" + str + " s1=" + str2);
                if (str.equals(ResultCode.CODE_ERROR_USER_SWITCH)) {
                    UnityPlayer.UnitySendMessage("NativeInterface", "SwitchToPhoneNumLogin", "1");
                }
            }
        });
    }

    public void openCamera() {
        if (!checkCameraPermission()) {
            PermissionUtils.requestCameraPermission(this);
        } else {
            doOpenCamera();
        }
    }

    public boolean checkCameraPermission() {
        return PermissionUtils.hasCameraPermission(this);
    }

    public boolean checkMediaAndStoragePermission() {
        return PermissionUtils.hasMediaAndStoragePermission(this);
    }

    public boolean checkAudioPermission() {
        return PermissionUtils.hasAudioPermission(this);
    }

    public void requestAudioPermission() {
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 102);
    }

    public boolean checkNotificationPermission() {
        return Build.VERSION.SDK_INT < 33 || PermissionUtils.hasNotificationPermission(this);
    }

    public void requestNotificationPermission() {
        Log.d("[权限]", "requestNotificationPermission");
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
                Log.d("[权限]", "requestNotificationPermission 通知权限未授予");
                this.mPermissionHandler.postDelayed(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.26
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d("[权限]", "requestNotificationPermission 申请通知权限");
                        try {
                            ActivityCompat.requestPermissions(UnityPlayerActivity.this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 103);
                        } catch (Exception e) {
                            Log.e("[权限]", "requestNotificationPermission 申请通知权限失败", e);
                        }
                    }
                }, 1000L);
                return;
            } else {
                Log.d("[权限]", "requestNotificationPermission 通知权限已授予");
                return;
            }
        }
        Log.d("[权限]", "Android 13 以下，无需动态权限，可直接发送或检查通知开关 ");
    }

    private void sendPermissionRejectEvent(int i) {
        switch (i) {
            case 101:
                UnityPlayer.UnitySendMessage("NativeInterface", "OnPermissionReject", "CAMERA");
                break;
            case 102:
                UnityPlayer.UnitySendMessage("NativeInterface", "OnPermissionReject", "AUDIO");
                break;
            case 103:
                UnityPlayer.UnitySendMessage("NativeInterface", "OnPermissionReject", "NOTIFICATION");
                break;
        }
    }

    private void handlePermissionResult(int i, boolean z, boolean z2) {
        if (i == 101) {
            if (z) {
                takePhotoAndCrop(this.mLastCropRatioX, this.mLastCropRatioY);
            }
        } else if (i == 102 && z) {
            doOpenAudioRecorder();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        boolean z = false;
        if (i == 101 || i == 102 || i == 103) {
            boolean z2 = false;
            boolean z3 = true;
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr[i2] != 0) {
                    if (ActivityCompat.shouldShowRequestPermissionRationale(this, strArr[i2])) {
                        z3 = false;
                    } else {
                        z3 = false;
                        z2 = true;
                    }
                }
            }
            handlePermissionResult(i, z3, z2);
            return;
        }
        if (i == 1003) {
            try {
                getWindow().clearFlags(32);
                findViewById(android.R.id.content).requestFocus();
            } catch (Exception e) {
                e.printStackTrace();
            }
            int length = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (iArr[i3] == 0) {
                    z = true;
                    break;
                }
                i3++;
            }
            if (z && this.mLastImagePickerJson != null) {
                this.mPermissionHandler.removeCallbacksAndMessages(null);
                this.mPermissionHandler.postDelayed(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.27
                    @Override // java.lang.Runnable
                    public void run() {
                        if (UnityPlayerActivity.this.mLastNeedCrop) {
                            UnityPlayerActivity unityPlayerActivity = UnityPlayerActivity.this;
                            unityPlayerActivity.showImagePickerWithCrop(unityPlayerActivity.mLastCropRatioX, UnityPlayerActivity.this.mLastCropRatioY);
                        } else {
                            UnityPlayerActivity.this.showImagePickerNoCrop();
                        }
                        UnityPlayerActivity.this.mLastImagePickerJson = null;
                    }
                }, 1000L);
            } else {
                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "permission_denied");
            }
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001) {
            try {
                if (i2 == -1) {
                    if (intent != null) {
                        try {
                            Bundle extras = intent.getExtras();
                            if (extras != null && extras.containsKey("data")) {
                                Bitmap bitmap = (Bitmap) extras.get("data");
                                if (bitmap != null) {
                                    String strSaveCompressedImage = saveCompressedImage(bitmap);
                                    if (strSaveCompressedImage != null) {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelected", strSaveCompressedImage);
                                    } else {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "save_failed");
                                    }
                                } else {
                                    Log.e("UnityPlayerActivity", "获取裁剪后的图片失败");
                                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "bitmap_error");
                                }
                            } else if (intent.getData() != null) {
                                Uri data = intent.getData();
                                Log.d("UnityPlayerActivity", "选择的图片URI: " + data.toString());
                                Bitmap bitmapFromUri = getBitmapFromUri(data);
                                if (bitmapFromUri != null) {
                                    String strSaveCompressedImage2 = saveCompressedImage(bitmapFromUri);
                                    if (strSaveCompressedImage2 != null) {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelected", strSaveCompressedImage2);
                                    } else {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "save_failed");
                                    }
                                } else {
                                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "bitmap_error");
                                }
                            } else {
                                Log.e("UnityPlayerActivity", "没有有效的图片数据");
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "no_valid_data");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.e("UnityPlayerActivity", "处理裁剪图片时出错", e);
                            UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "crop_error:" + e.getMessage());
                        }
                    } else {
                        Log.e("UnityPlayerActivity", "没有有效的数据");
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "no_valid_data");
                    }
                } else if (i2 == 0) {
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "cancelled");
                } else {
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "result_error");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                Log.e("UnityPlayerActivity", "处理图片选择结果时出错", e2);
                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:" + e2.getMessage());
            }
        }
    }

    private void showGoToSettingsDialog() {
        new AlertDialog.Builder(this).setTitle("需要权限").setMessage("部分权限被永久拒绝，请到应用设置中手动开启权限").setPositiveButton("去设置", new DialogInterface.OnClickListener() { // from class: com.unity3d.player.UnityPlayerActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m265xbbbb591c(dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* renamed from: lambda$showGoToSettingsDialog$0$com-unity3d-player-UnityPlayerActivity, reason: not valid java name */
    /* synthetic */ void m265xbbbb591c(DialogInterface dialogInterface, int i) {
        PermissionUtils.openAppSettings(this);
    }

    public void openAppSettings() {
        PermissionUtils.openAppSettings(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void openImagePicker(String str) throws JSONException {
        int i;
        boolean z;
        JSONObject jSONObject;
        int i2 = 1;
        try {
            jSONObject = new JSONObject(str);
            z = jSONObject.has("allowsEditing") ? jSONObject.getBoolean("allowsEditing") : true;
            try {
                i = jSONObject.has("cropRatioX") ? jSONObject.getInt("cropRatioX") : 1;
            } catch (JSONException e) {
                e = e;
                i = 1;
            }
        } catch (JSONException e2) {
            e = e2;
            i = 1;
            z = true;
        }
        try {
            if (jSONObject.has("cropRatioY")) {
                i2 = jSONObject.getInt("cropRatioY");
            }
        } catch (JSONException e3) {
            e = e3;
            Log.e("UnityPlayerActivity", "解析JSON参数失败", e);
            this.mLastCropRatioX = i;
            this.mLastCropRatioY = i2;
            this.mLastNeedCrop = z;
            if (Build.VERSION.SDK_INT < 33) {
            }
            if (!z) {
            }
        }
        this.mLastCropRatioX = i;
        this.mLastCropRatioY = i2;
        this.mLastNeedCrop = z;
        if (Build.VERSION.SDK_INT < 33) {
            if (checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 1003);
                this.mLastImagePickerJson = str;
                return;
            }
        } else if (checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 1003);
            this.mLastImagePickerJson = str;
            return;
        }
        if (!z) {
            showImagePickerWithCrop(i, i2);
        } else {
            showImagePickerNoCrop();
        }
    }

    public void takePhoto(String str, int i, int i2) {
        if (PermissionUtils.hasCameraPermission(this)) {
            if (!"1".equals(str)) {
                takePhotoNoCrop();
                return;
            }
            this.mLastCropRatioX = i;
            this.mLastCropRatioY = i2;
            takePhotoAndCrop(i, i2);
            return;
        }
        PermissionUtils.requestCameraPermission(this);
    }

    private void doCrop(String str) {
        this.mUnityPlayer.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.28
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    private void takePhotoNoCrop() {
        this.mUnityPlayer.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.29
            @Override // java.lang.Runnable
            public void run() {
                ImagePicker.takePhoto(UnityPlayerActivity.this, System.currentTimeMillis() + "_photo", false, new OnImagePickCompleteListener2() { // from class: com.unity3d.player.UnityPlayerActivity.29.1
                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener2
                    public void onPickFailed(PickerError pickerError) {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:" + pickerError.getMessage());
                    }

                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener
                    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                        if (arrayList != null) {
                            try {
                                if (!arrayList.isEmpty()) {
                                    ImageItem imageItem = arrayList.get(0);
                                    if (imageItem != null) {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelected", UnityPlayerActivity.this.saveCompressedImage(imageItem.getPath()));
                                    } else {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                                    }
                                }
                            } catch (Exception unused) {
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                            }
                        }
                    }
                });
            }
        });
    }

    private void takePhotoAndCrop(final int i, final int i2) {
        this.mUnityPlayer.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.30
            @Override // java.lang.Runnable
            public void run() {
                CropConfig cropConfig = new CropConfig();
                cropConfig.setCropRatio(i, i2);
                cropConfig.setCropRectMargin(100);
                cropConfig.saveInDCIM(false);
                cropConfig.setCircle(false);
                cropConfig.setCropStyle(1);
                cropConfig.setCropGapBackgroundColor(0);
                ImagePicker.takePhotoAndCrop(UnityPlayerActivity.this, new WeChatPresenter(), cropConfig, new OnImagePickCompleteListener2() { // from class: com.unity3d.player.UnityPlayerActivity.30.1
                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener2
                    public void onPickFailed(PickerError pickerError) {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:" + pickerError.getMessage());
                    }

                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener
                    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                        if (arrayList != null) {
                            try {
                                if (!arrayList.isEmpty()) {
                                    ImageItem imageItem = arrayList.get(0);
                                    if (imageItem != null) {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelected", UnityPlayerActivity.this.saveCompressedImage(imageItem.getCropUrl()));
                                    } else {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                                    }
                                }
                            } catch (Exception unused) {
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showImagePickerNoCrop() {
        this.mUnityPlayer.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.31
            @Override // java.lang.Runnable
            public void run() {
                ImagePicker.withMulti(new WeChatPresenter()).setMaxCount(9).setColumnCount(4).mimeTypes(MimeType.ofImage()).filterMimeTypes(MimeType.GIF).showCamera(false).setPreview(false).setPreviewVideo(false).setVideoSinglePick(true).setSinglePickImageOrVideoType(true).setSinglePickWithAutoComplete(false).setOriginal(true).setDefaultOriginal(false).setSelectMode(0).setMaxVideoDuration(1200000L).setMinVideoDuration(60000L).setLastImageList(null).setShieldList(null).pick(UnityPlayerActivity.this, new OnImagePickCompleteListener2() { // from class: com.unity3d.player.UnityPlayerActivity.31.1
                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener2
                    public void onPickFailed(PickerError pickerError) {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:" + pickerError.getMessage());
                    }

                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener
                    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                        if (arrayList != null) {
                            try {
                                if (!arrayList.isEmpty()) {
                                    ImageItem imageItem = arrayList.get(0);
                                    if (imageItem != null) {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelected", UnityPlayerActivity.this.saveCompressedImage(imageItem.getPath()));
                                    } else {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                                    }
                                }
                            } catch (Exception unused) {
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showImagePickerWithCrop(final int i, final int i2) {
        this.mUnityPlayer.runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.32
            @Override // java.lang.Runnable
            public void run() {
                ImagePicker.withMulti(new WeChatPresenter()).setMaxCount(9).setColumnCount(4).mimeTypes(MimeType.ofImage()).filterMimeTypes(MimeType.GIF).showCamera(false).setPreview(false).setPreviewVideo(false).setVideoSinglePick(true).setSinglePickImageOrVideoType(true).setSinglePickWithAutoComplete(false).setOriginal(true).setDefaultOriginal(false).setSelectMode(0).setMaxVideoDuration(1200000L).setMinVideoDuration(60000L).setLastImageList(null).setShieldList(null).cropSaveInDCIM(false).setCropRatio(i, i2).cropRectMinMargin(50).cropStyle(1).cropGapBackgroundColor(0).crop(UnityPlayerActivity.this, new OnImagePickCompleteListener2() { // from class: com.unity3d.player.UnityPlayerActivity.32.1
                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener2
                    public void onPickFailed(PickerError pickerError) {
                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:" + pickerError.getMessage());
                    }

                    @Override // com.ypx.imagepicker.data.OnImagePickCompleteListener
                    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                        if (arrayList != null) {
                            try {
                                if (!arrayList.isEmpty()) {
                                    ImageItem imageItem = arrayList.get(0);
                                    if (imageItem != null) {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelected", UnityPlayerActivity.this.saveCompressedImage(imageItem.getCropUrl()));
                                    } else {
                                        UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                                    }
                                }
                            } catch (Exception unused) {
                                UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:图片剪裁失败");
                            }
                        }
                    }
                });
            }
        });
    }

    private void doOpenImagePicker(String str) {
        try {
            Log.d("UnityPlayerActivity", "打开图片选择器，参数: " + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("maxWidth")) {
                    this.actualWidth = jSONObject.getInt("maxWidth");
                }
                if (jSONObject.has("maxHeight")) {
                    this.actualHeight = jSONObject.getInt("maxHeight");
                }
                Log.d("UnityPlayerActivity", "从JSON解析的尺寸: " + this.actualWidth + "x" + this.actualHeight);
            } catch (JSONException e) {
                Log.e("UnityPlayerActivity", "解析JSON参数失败", e);
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            intent.putExtra("crop", "true");
            intent.putExtra("aspectX", 1);
            intent.putExtra("aspectY", 1);
            intent.putExtra("outputX", TrustedErrorCode.SIGN_ERROR_CODE_BASE);
            intent.putExtra("outputY", TrustedErrorCode.SIGN_ERROR_CODE_BASE);
            intent.putExtra("return-data", true);
            startActivityForResult(intent, 1001);
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.e("UnityPlayerActivity", "打开图片选择器失败", e2);
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnImageSelectFailed", "error:" + e2.getMessage());
        }
    }

    public void loadWebView(String str) {
        try {
            Log.d("[WEB]UnityPlayerActivity", "加载WebView，参数: " + str);
            JSONObject jSONObject = new JSONObject(str);
            initWebView(jSONObject.getString("url"), jSONObject.has(com.alipay.sdk.m.c0.d.w) ? jSONObject.getString(com.alipay.sdk.m.c0.d.w) : "WebView", jSONObject.has("confirmBtnText") ? jSONObject.getString("confirmBtnText") : "");
        } catch (JSONException e) {
            Log.e("[WEB]UnityPlayerActivity", "解析WebView参数失败", e);
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnWebViewClosed", "error:" + e.getMessage());
        } catch (Exception e2) {
            Log.e("[WEB]UnityPlayerActivity", "加载WebView失败", e2);
            UnityPlayer.UnitySendMessage("NativeInterface", "_OnWebViewClosed", "error:" + e2.getMessage());
        }
    }

    private void initWebView(final String str, final String str2, final String str3) {
        Log.e("[WEB]mWebViewDialog", "initWebView url=" + str);
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.33
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Log.e("[WEB]mWebViewDialog", "创建全屏对话框");
                    if (UnityPlayerActivity.this.mWebViewDialog != null) {
                        if (UnityPlayerActivity.this.mLastWebUrl.equals(str)) {
                            Log.e("[WEB]mWebViewDialog", "两次URL相同mLastWebUrl=" + UnityPlayerActivity.this.mLastWebUrl + ",url=" + str);
                            return;
                        } else {
                            UnityPlayerActivity.this.mWebViewDialog.dismiss();
                            UnityPlayerActivity.this.mWebViewDialog = null;
                        }
                    }
                    UnityPlayerActivity.this.mLastWebUrl = str;
                    UnityPlayerActivity.this.mWebViewDialog = new AlertDialog.Builder(UnityPlayerActivity.this, android.R.style.Theme.DeviceDefault).create();
                    UnityPlayerActivity.this.mWebViewDialog.setCancelable(false);
                    UnityPlayerActivity.this.mWebViewDialog.show();
                    RelativeLayout relativeLayout = new RelativeLayout(UnityPlayerActivity.this);
                    relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    relativeLayout.setBackgroundColor(Color.parseColor("#3F51B5"));
                    relativeLayout.setPadding(0, UnityPlayerActivity.this.getStatusBarHeight(), 0, 0);
                    RelativeLayout relativeLayout2 = new RelativeLayout(UnityPlayerActivity.this);
                    relativeLayout2.setBackgroundColor(Color.parseColor("#3F51B5"));
                    relativeLayout2.setPadding(16, 16, 16, 16);
                    TextView textView = new TextView(UnityPlayerActivity.this);
                    textView.setText("关闭");
                    textView.setTextColor(-1);
                    textView.setTextSize(2, 16.0f);
                    textView.setPadding(16, 8, 16, 8);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.unity3d.player.UnityPlayerActivity.33.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            UnityPlayerActivity.this.closeWebView("closed");
                        }
                    });
                    TextView textView2 = new TextView(UnityPlayerActivity.this);
                    textView2.setText(str2);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(2, 18.0f);
                    textView2.setGravity(17);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(9);
                    layoutParams.addRule(15);
                    if (!TextUtils.isEmpty(str3)) {
                        TextView textView3 = new TextView(UnityPlayerActivity.this);
                        textView3.setText(str3);
                        textView3.setTextColor(-1);
                        textView3.setTextSize(2, 16.0f);
                        textView3.setPadding(16, 8, 16, 8);
                        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.unity3d.player.UnityPlayerActivity.33.2
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                UnityPlayerActivity.this.confirmWebView("confirmed");
                            }
                        });
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams2.addRule(11);
                        layoutParams2.addRule(15);
                        relativeLayout2.addView(textView3, layoutParams2);
                    }
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams3.addRule(13);
                    layoutParams3.setMargins(80, 0, 80, 0);
                    relativeLayout2.addView(textView, layoutParams);
                    relativeLayout2.addView(textView2, layoutParams3);
                    UnityPlayerActivity.this.mWebView = new WebView(UnityPlayerActivity.this);
                    UnityPlayerActivity.this.mWebView.getSettings().setJavaScriptEnabled(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setDomStorageEnabled(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setLoadWithOverviewMode(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setUseWideViewPort(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setSupportZoom(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setBuiltInZoomControls(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setDisplayZoomControls(false);
                    UnityPlayerActivity.this.mWebView.getSettings().setAllowUniversalAccessFromFileURLs(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setAllowFileAccessFromFileURLs(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setDatabaseEnabled(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setDomStorageEnabled(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setCacheMode(-1);
                    UnityPlayerActivity.this.mWebView.getSettings().setUseWideViewPort(true);
                    UnityPlayerActivity.this.mWebView.getSettings().setLoadWithOverviewMode(true);
                    UnityPlayerActivity.this.mWebView.setVerticalScrollBarEnabled(false);
                    UnityPlayerActivity.this.mWebView.setWebViewClient(new WebViewClient() { // from class: com.unity3d.player.UnityPlayerActivity.33.3
                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView, String str4) {
                            webView.loadUrl(str4);
                            return true;
                        }

                        @Override // android.webkit.WebViewClient
                        public void onPageStarted(WebView webView, String str4, Bitmap bitmap) {
                            super.onPageStarted(webView, str4, bitmap);
                            Log.d("[WEB]UnityPlayerActivity", "WebView页面开始加载: " + str4);
                        }

                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView, String str4) {
                            super.onPageFinished(webView, str4);
                            Log.d("[WEB]UnityPlayerActivity", "WebView页面加载完成: " + str4);
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView, int i, String str4, String str5) {
                            super.onReceivedError(webView, i, str4, str5);
                            Log.e("[WEB]UnityPlayerActivity", "WebView加载错误: " + str4);
                        }
                    });
                    UnityPlayerActivity.this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.unity3d.player.UnityPlayerActivity.33.4
                        @Override // android.webkit.WebChromeClient
                        public void onProgressChanged(WebView webView, int i) {
                        }

                        @Override // android.webkit.WebChromeClient
                        public void onReceivedTitle(WebView webView, String str4) {
                            super.onReceivedTitle(webView, str4);
                            Log.d("UnityPlayerActivity", "WebView页面标题: " + str4);
                        }
                    });
                    relativeLayout2.setId(View.generateViewId());
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams4.addRule(10);
                    RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams5.addRule(3, relativeLayout2.getId());
                    relativeLayout.addView(relativeLayout2, layoutParams4);
                    relativeLayout.addView(UnityPlayerActivity.this.mWebView, layoutParams5);
                    if (UnityPlayerActivity.this.mWebViewDialog.getWindow() != null) {
                        UnityPlayerActivity.this.mWebViewDialog.getWindow().setContentView(relativeLayout);
                    }
                    UnityPlayerActivity.this.mWebView.loadUrl(str);
                    Log.e("[WEB]mWebViewDialog", "mWebViewDialog初始化=" + UnityPlayerActivity.this.mWebViewDialog);
                } catch (Exception e) {
                    Log.e("[WEB]UnityPlayerActivity", "初始化WebView失败", e);
                    UnityPlayerActivity.this.closeWebView("error:" + e.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void confirmWebView(String str) {
        Log.d("[WEB]UnityPlayerActivity", "确认WebView，结果: " + str);
        this.mWebViewConfirmResult = str;
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.34
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Log.e("[WEB]mWebViewDialog", "mWebViewDialog关闭=" + UnityPlayerActivity.this.mWebViewDialog);
                    if (UnityPlayerActivity.this.mWebViewDialog != null && UnityPlayerActivity.this.mWebViewDialog.isShowing()) {
                        UnityPlayerActivity.this.mWebViewDialog.dismiss();
                        UnityPlayerActivity.this.mWebViewDialog = null;
                    }
                    if (UnityPlayerActivity.this.mWebView != null) {
                        UnityPlayerActivity.this.mWebView.stopLoading();
                        UnityPlayerActivity.this.mWebView.clearHistory();
                        UnityPlayerActivity.this.mWebView.clearCache(true);
                        UnityPlayerActivity.this.mWebView.removeJavascriptInterface(SSEManager.PLATFORM_VALUE);
                        ViewGroup viewGroup = (ViewGroup) UnityPlayerActivity.this.mWebView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(UnityPlayerActivity.this.mWebView);
                        }
                        UnityPlayerActivity.this.mWebView.destroy();
                        UnityPlayerActivity.this.mWebView = null;
                    }
                    UnityPlayerActivity.this.mLastWebUrl = "";
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnWebViewConfirm", UnityPlayerActivity.this.mWebViewConfirmResult);
                } catch (Exception e) {
                    Log.e("[WEB]UnityPlayerActivity", "确认WebView时出错", e);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnWebViewConfirm", "error:" + e.getMessage());
                }
            }
        });
    }

    public void closeAllWebView() {
        closeWebView(BaseRequest.CONNECTION_CLOSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeWebView(String str) {
        Log.d("[WEB]UnityPlayerActivity", "关闭WebView，结果: " + str);
        this.mWebViewResult = str;
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.35
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Log.e("[WEB]mWebViewDialog", "mWebViewDialog关闭=" + UnityPlayerActivity.this.mWebViewDialog);
                    if (UnityPlayerActivity.this.mWebViewDialog != null && UnityPlayerActivity.this.mWebViewDialog.isShowing()) {
                        UnityPlayerActivity.this.mWebViewDialog.dismiss();
                        UnityPlayerActivity.this.mWebViewDialog = null;
                    }
                    if (UnityPlayerActivity.this.mWebView != null) {
                        UnityPlayerActivity.this.mWebView.stopLoading();
                        UnityPlayerActivity.this.mWebView.clearHistory();
                        UnityPlayerActivity.this.mWebView.clearCache(true);
                        UnityPlayerActivity.this.mWebView.removeJavascriptInterface(SSEManager.PLATFORM_VALUE);
                        ViewGroup viewGroup = (ViewGroup) UnityPlayerActivity.this.mWebView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(UnityPlayerActivity.this.mWebView);
                        }
                        UnityPlayerActivity.this.mWebView.destroy();
                        UnityPlayerActivity.this.mWebView = null;
                    }
                    UnityPlayerActivity.this.mLastWebUrl = "";
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnWebViewClosed", UnityPlayerActivity.this.mWebViewResult);
                } catch (Exception e) {
                    Log.e("UnityPlayerActivity", "关闭WebView时出错", e);
                    UnityPlayer.UnitySendMessage("NativeInterface", "_OnWebViewClosed", "error:" + e.getMessage());
                }
            }
        });
    }

    private Bitmap getBitmapFromUri(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return null;
            }
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            parcelFileDescriptorOpenFileDescriptor.close();
            return bitmapDecodeFileDescriptor;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("UnityPlayerActivity", "从URI获取Bitmap失败", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String saveCompressedImage(String str) {
        Log.e("UnityPlayerActivity", "压缩图片路径为: " + str);
        if (TextUtils.isEmpty(str)) {
            Log.e("UnityPlayerActivity", "图片路径为空");
            return null;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null) {
            Log.e("UnityPlayerActivity", "从URI获取Bitmap失败");
            return null;
        }
        return saveCompressedImage(bitmapDecodeFile);
    }

    private String saveCompressedImage(Bitmap bitmap) {
        try {
            File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            if (externalFilesDir == null) {
                externalFilesDir = new File(getFilesDir(), "Pictures");
            }
            if (!externalFilesDir.exists() && !externalFilesDir.mkdirs()) {
                Log.e("UnityPlayerActivity", "无法创建目录: " + externalFilesDir.getAbsolutePath());
                return null;
            }
            File file = new File(externalFilesDir, "IMG_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".jpg");
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.actualWidth, this.actualHeight, true);
            Log.d("UnityPlayerActivity", "图片已调整为目标大小: " + this.actualWidth + "x" + this.actualHeight);
            compressBitmapToFile(bitmapCreateScaledBitmap, file, MAX_IMAGE_SIZE);
            if (bitmap != bitmapCreateScaledBitmap) {
                bitmap.recycle();
            }
            String absolutePath = file.getAbsolutePath();
            Log.d("UnityPlayerActivity", "图片压缩并保存成功: " + absolutePath + ", 大小: " + file.length() + " bytes");
            return absolutePath;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("UnityPlayerActivity", "保存压缩图片失败", e);
            return null;
        }
    }

    private void initAudioHandler() {
        try {
            HandlerThread handlerThread = new HandlerThread("AudioHandlerThread");
            this.mAudioHandlerThread = handlerThread;
            handlerThread.start();
            this.mAudioHandler = new Handler(this.mAudioHandlerThread.getLooper());
        } catch (Exception e) {
            Log.e("UnityPlayerActivity", "初始化音频线程失败", e);
        }
    }

    private void stopAudioHandler() {
        try {
            HandlerThread handlerThread = this.mAudioHandlerThread;
            if (handlerThread == null || !handlerThread.isAlive()) {
                return;
            }
            this.mAudioHandlerThread.quitSafely();
            this.mAudioHandlerThread = null;
            this.mAudioHandler = null;
        } catch (Exception e) {
            Log.e("UnityPlayerActivity", "停止音频线程失败", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaPlayer getOrCreateMediaPlayer(String str) {
        MediaPlayer mediaPlayer;
        if (this.mMediaPlayerPool.containsKey(str)) {
            return this.mMediaPlayerPool.get(str);
        }
        if (this.mMediaPlayerPool.size() >= 10) {
            for (Map.Entry entry : new HashMap(this.mMediaPlayerPool).entrySet()) {
                String str2 = (String) entry.getKey();
                mediaPlayer = (MediaPlayer) entry.getValue();
                try {
                    if (!str2.equals(this.mCurrentPlayingUrl) && !mediaPlayer.isPlaying()) {
                        Log.d("UnityPlayerActivity", "回收利用MediaPlayer实例，从URL: " + str2 + " 替换为: " + str);
                        this.mMediaPlayerPool.remove(str2);
                        mediaPlayer.reset();
                        break;
                    }
                } catch (Exception unused) {
                    Log.d("UnityPlayerActivity", "回收异常的MediaPlayer实例: " + str2);
                    this.mMediaPlayerPool.remove(str2);
                    mediaPlayer.reset();
                }
            }
            mediaPlayer = null;
        } else {
            mediaPlayer = null;
        }
        if (mediaPlayer == null) {
            mediaPlayer = new MediaPlayer();
            Log.d("UnityPlayerActivity", "创建新的MediaPlayer实例: " + str);
        }
        this.mMediaPlayerPool.put(str, mediaPlayer);
        return mediaPlayer;
    }

    private void releaseMediaPlayer(String str) {
        if (this.mMediaPlayerPool.containsKey(str)) {
            try {
                this.mMediaPlayerPool.get(str).release();
                this.mMediaPlayerPool.remove(str);
            } catch (Exception e) {
                Log.e("UnityPlayerActivity", "释放媒体播放器失败: " + str, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseAllMediaPlayers() {
        Iterator it = new ArrayList(this.mMediaPlayerPool.keySet()).iterator();
        while (it.hasNext()) {
            releaseMediaPlayer((String) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAllPlayingMediaPlayers() throws IllegalStateException {
        for (Map.Entry<String, MediaPlayer> entry : this.mMediaPlayerPool.entrySet()) {
            String key = entry.getKey();
            MediaPlayer value = entry.getValue();
            try {
                if (value.isPlaying()) {
                    value.stop();
                    Log.d("UnityPlayerActivity", "已停止音频播放: " + key);
                }
            } catch (Exception e) {
                Log.e("UnityPlayerActivity", "停止音频播放失败: " + key, e);
            }
        }
        this.mCurrentPlayingUrl = null;
    }

    public void prepareAudio(String str) throws JSONException {
        try {
            final String string = new JSONObject(str).getString("url");
            Log.d("UnityPlayerActivity", "准备播放音频: " + string);
            Handler handler = this.mAudioHandler;
            if (handler == null) {
                Log.e("UnityPlayerActivity", "音频处理线程未初始化");
                UnityPlayer.UnitySendMessage("NativeInterface", "OnPrepareFailed", "音频处理线程未初始化");
            } else {
                handler.post(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.36
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                        try {
                            MediaPlayer orCreateMediaPlayer = UnityPlayerActivity.this.getOrCreateMediaPlayer(string);
                            orCreateMediaPlayer.reset();
                            orCreateMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.unity3d.player.UnityPlayerActivity.36.1
                                @Override // android.media.MediaPlayer.OnPreparedListener
                                public void onPrepared(MediaPlayer mediaPlayer) throws JSONException {
                                    int duration = mediaPlayer.getDuration();
                                    String str2 = "{\"success\":true,\"duration\":" + (duration / 1000.0d) + ",\"url\":\"" + string + "\"}";
                                    Log.d("UnityPlayerActivity", "音频准备完成，时长: " + duration + "ms, URL: " + string);
                                    UnityPlayer.UnitySendMessage("NativeInterface", "OnPrepareComplete", str2);
                                    if (string.equals(UnityPlayerActivity.this.mCurrentPlayingUrlForAutoPlay)) {
                                        UnityPlayerActivity.this.playAudio(string);
                                    }
                                }
                            });
                            orCreateMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.unity3d.player.UnityPlayerActivity.36.2
                                @Override // android.media.MediaPlayer.OnErrorListener
                                public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                                    String str2 = "音频错误: " + i + ", " + i2;
                                    Log.e("UnityPlayerActivity", str2 + ", URL: " + string);
                                    UnityPlayer.UnitySendMessage("NativeInterface", "OnPrepareFailed", "{\"error\":\"" + str2 + "\",\"url\":\"" + string + "\"}");
                                    return true;
                                }
                            });
                            orCreateMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.unity3d.player.UnityPlayerActivity.36.3
                                @Override // android.media.MediaPlayer.OnCompletionListener
                                public void onCompletion(MediaPlayer mediaPlayer) {
                                    Log.d("UnityPlayerActivity", "音频播放完成, URL: " + string);
                                    UnityPlayer.UnitySendMessage("NativeInterface", "OnPlaybackComplete", "{\"url\":\"" + string + "\"}");
                                    UnityPlayerActivity.this.mCurrentPlayingUrl = null;
                                }
                            });
                            if (string.startsWith(com.alipay.sdk.m.n.a.s)) {
                                orCreateMediaPlayer.setDataSource(string);
                            } else {
                                orCreateMediaPlayer.setDataSource(string);
                            }
                            orCreateMediaPlayer.prepareAsync();
                        } catch (IOException e) {
                            Log.e("UnityPlayerActivity", "准备音频失败, URL: " + string, e);
                            UnityPlayer.UnitySendMessage("NativeInterface", "OnPrepareFailed", "{\"error\":\"" + e.getMessage() + "\",\"url\":\"" + string + "\"}");
                        } catch (Exception e2) {
                            Log.e("UnityPlayerActivity", "准备音频异常, URL: " + string, e2);
                            UnityPlayer.UnitySendMessage("NativeInterface", "OnPrepareFailed", "{\"error\":\"" + e2.getMessage() + "\",\"url\":\"" + string + "\"}");
                        }
                    }
                });
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void playAudio(String str) throws JSONException {
        try {
            final String string = new JSONObject(str).getString("url");
            Log.d("UnityPlayerActivity", "播放音频: " + string);
            String str2 = this.mCurrentPlayingUrlForAutoPlay;
            if (str2 != null && str2.equals(string)) {
                this.mCurrentPlayingUrlForAutoPlay = null;
            }
            Handler handler = this.mAudioHandler;
            if (handler == null) {
                Log.e("UnityPlayerActivity", "音频处理线程未初始化");
                UnityPlayer.UnitySendMessage("NativeInterface", "OnPlayFailed", "音频处理线程未初始化");
            } else {
                handler.post(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.37
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException {
                        try {
                            if (!UnityPlayerActivity.this.mMediaPlayerPool.containsKey(string)) {
                                Log.d("UnityPlayerActivity", "音频未准备好，设置自动播放标志并进行准备: " + string);
                                UnityPlayerActivity.this.mCurrentPlayingUrlForAutoPlay = string;
                                UnityPlayerActivity.this.prepareAudio(string);
                                return;
                            }
                            MediaPlayer mediaPlayer = (MediaPlayer) UnityPlayerActivity.this.mMediaPlayerPool.get(string);
                            UnityPlayerActivity.this.stopAllPlayingMediaPlayers();
                            mediaPlayer.start();
                            UnityPlayerActivity.this.mCurrentPlayingUrl = string;
                            Log.d("UnityPlayerActivity", "音频开始播放: " + string);
                            UnityPlayer.UnitySendMessage("NativeInterface", "OnPlaySuccess", "{\"url\":\"" + string + "\"}");
                            UnityPlayerActivity.this.startWaveformUpdate(string);
                        } catch (Exception e) {
                            Log.e("UnityPlayerActivity", "播放音频失败", e);
                            UnityPlayer.UnitySendMessage("NativeInterface", "OnPlayFailed", "{\"error\":\"" + e.getMessage() + "\",\"url\":\"" + string + "\"}");
                        }
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWaveformUpdate(final String str) {
        ScheduledExecutorService scheduledExecutorService = this.mWaveformExecutor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.mWaveformExecutor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.38
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (UnityPlayerActivity.this.mMediaPlayerPool.containsKey(str) && ((MediaPlayer) UnityPlayerActivity.this.mMediaPlayerPool.get(str)).isPlaying() && str.equals(UnityPlayerActivity.this.mCurrentPlayingUrl)) {
                        MediaPlayer mediaPlayer = (MediaPlayer) UnityPlayerActivity.this.mMediaPlayerPool.get(str);
                        UnityPlayer.UnitySendMessage("NativeInterface", "OnAudioWaveformData", "{\"url\":\"" + str + "\",\"value\":\"" + ((((float) Math.sin(System.currentTimeMillis() / 100.0d)) * 0.5f) + 0.5f) + "\",\"position\":\"" + mediaPlayer.getCurrentPosition() + "\",\"duration\":\"" + mediaPlayer.getDuration() + "\"}");
                    } else if (UnityPlayerActivity.this.mWaveformExecutor != null) {
                        UnityPlayerActivity.this.mWaveformExecutor.shutdownNow();
                        UnityPlayerActivity.this.mWaveformExecutor = null;
                    }
                } catch (Exception e) {
                    Log.e("UnityPlayerActivity", "波形数据获取失败", e);
                }
            }
        }, 0L, 100L, TimeUnit.MILLISECONDS);
    }

    public void pauseAudio(String str) throws JSONException {
        try {
            final String string = new JSONObject(str).getString("url");
            Log.d("UnityPlayerActivity", "暂停音频");
            Handler handler = this.mAudioHandler;
            if (handler == null) {
                Log.e("UnityPlayerActivity", "音频处理线程未初始化");
                UnityPlayer.UnitySendMessage("NativeInterface", "OnPauseFailed", "音频处理线程未初始化");
            } else {
                handler.post(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.39
                    @Override // java.lang.Runnable
                    public void run() throws IllegalStateException {
                        try {
                            if (UnityPlayerActivity.this.mCurrentPlayingUrl != null && UnityPlayerActivity.this.mMediaPlayerPool.containsKey(UnityPlayerActivity.this.mCurrentPlayingUrl)) {
                                MediaPlayer mediaPlayer = (MediaPlayer) UnityPlayerActivity.this.mMediaPlayerPool.get(string);
                                if (mediaPlayer.isPlaying()) {
                                    mediaPlayer.pause();
                                    Log.d("UnityPlayerActivity", "音频已暂停");
                                    UnityPlayer.UnitySendMessage("NativeInterface", "OnPauseSuccess", "");
                                } else {
                                    Log.e("UnityPlayerActivity", "暂停音频失败");
                                    UnityPlayer.UnitySendMessage("NativeInterface", "OnPauseFailed", "");
                                }
                            }
                        } catch (Exception e) {
                            Log.e("UnityPlayerActivity", "暂停音频失败", e);
                            UnityPlayer.UnitySendMessage("NativeInterface", "OnPauseFailed", e.getMessage());
                        }
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    public void StopAudio() {
        Log.d("UnityPlayerActivity", "停止音频");
        Handler handler = this.mAudioHandler;
        if (handler == null) {
            Log.e("UnityPlayerActivity", "音频处理线程未初始化");
            UnityPlayer.UnitySendMessage("NativeInterface", "OnStopFailed", "{\"error\":\"音频处理线程未初始化\"}");
        } else {
            handler.post(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.40
                @Override // java.lang.Runnable
                public void run() throws IllegalStateException {
                    try {
                        if (UnityPlayerActivity.this.mWaveformExecutor != null) {
                            UnityPlayerActivity.this.mWaveformExecutor.shutdownNow();
                            UnityPlayerActivity.this.mWaveformExecutor = null;
                        }
                        if (UnityPlayerActivity.this.mCurrentPlayingUrl != null && UnityPlayerActivity.this.mMediaPlayerPool.containsKey(UnityPlayerActivity.this.mCurrentPlayingUrl)) {
                            MediaPlayer mediaPlayer = (MediaPlayer) UnityPlayerActivity.this.mMediaPlayerPool.get(UnityPlayerActivity.this.mCurrentPlayingUrl);
                            if (mediaPlayer.isPlaying()) {
                                mediaPlayer.stop();
                                Log.d("UnityPlayerActivity", "音频已停止播放: " + UnityPlayerActivity.this.mCurrentPlayingUrl);
                            }
                            try {
                                mediaPlayer.prepareAsync();
                            } catch (Exception e) {
                                Log.e("UnityPlayerActivity", "重置MediaPlayer失败", e);
                            }
                        }
                        String str = UnityPlayerActivity.this.mCurrentPlayingUrl != null ? UnityPlayerActivity.this.mCurrentPlayingUrl : "";
                        UnityPlayerActivity.this.mCurrentPlayingUrl = null;
                        Log.d("UnityPlayerActivity", "音频已停止");
                        UnityPlayer.UnitySendMessage("NativeInterface", "OnStopSuccess", "{\"url\":\"" + str + "\"}");
                    } catch (Exception e2) {
                        Log.e("UnityPlayerActivity", "停止音频失败", e2);
                        UnityPlayer.UnitySendMessage("NativeInterface", "OnStopFailed", "{\"error\":\"" + e2.getMessage() + "\"}");
                    }
                }
            });
        }
    }

    public void stopAudio() {
        StopAudio();
    }

    public float getAudioProgress() {
        try {
            String str = this.mCurrentPlayingUrl;
            if (str == null || !this.mMediaPlayerPool.containsKey(str)) {
                return 0.0f;
            }
            MediaPlayer mediaPlayer = this.mMediaPlayerPool.get(this.mCurrentPlayingUrl);
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = mediaPlayer.getDuration();
            if (duration > 0) {
                return currentPosition / duration;
            }
            return 0.0f;
        } catch (Exception e) {
            Log.e("UnityPlayerActivity", "获取音频进度失败", e);
            return 0.0f;
        }
    }

    public boolean isAudioPlaying() {
        try {
            String str = this.mCurrentPlayingUrl;
            if (str == null || !this.mMediaPlayerPool.containsKey(str)) {
                return false;
            }
            return this.mMediaPlayerPool.get(this.mCurrentPlayingUrl).isPlaying();
        } catch (Exception e) {
            Log.e("UnityPlayerActivity", "检查音频播放状态失败", e);
            return false;
        }
    }

    public void destroyAudioPlayer() {
        Log.d("UnityPlayerActivity", "销毁音频播放器");
        Handler handler = this.mAudioHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.41
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (UnityPlayerActivity.this.mWaveformExecutor != null) {
                            UnityPlayerActivity.this.mWaveformExecutor.shutdownNow();
                            UnityPlayerActivity.this.mWaveformExecutor = null;
                        }
                        UnityPlayerActivity.this.releaseAllMediaPlayers();
                        UnityPlayerActivity.this.mCurrentPlayingUrl = null;
                        Log.d("UnityPlayerActivity", "音频播放器已销毁");
                        UnityPlayer.UnitySendMessage("NativeInterface", "OnPlayerDestroyed", "");
                    } catch (Exception e) {
                        Log.e("UnityPlayerActivity", "销毁音频播放器失败", e);
                        UnityPlayer.UnitySendMessage("NativeInterface", "OnPlayerDestroyed", "error");
                    }
                }
            });
            return;
        }
        try {
            ScheduledExecutorService scheduledExecutorService = this.mWaveformExecutor;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
                this.mWaveformExecutor = null;
            }
            releaseAllMediaPlayers();
            this.mCurrentPlayingUrl = null;
        } catch (Exception e) {
            Log.e("UnityPlayerActivity", "销毁音频播放器失败", e);
        }
    }

    private void stopProgressUpdate() {
        Handler handler = this.mStatusBarHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void compressBitmapToFile(Bitmap bitmap, File file, long j) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            int i = 100;
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            while (file.length() > j && i > 10) {
                i -= 10;
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream2);
                fileOutputStream2.flush();
                fileOutputStream2.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("UnityPlayerActivity", "压缩图片失败", e);
        }
    }

    public void copyTextToClipboard(String str) {
        if (str.isEmpty()) {
            return;
        }
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("CopiedText", str));
        UnityPlayer.UnitySendMessage("NativeInterface", "_OnCopyTextToClipboardSuccess", str);
    }

    private void init() {
        if (Build.VERSION.SDK_INT >= 30) {
            View viewFindViewById = UnityPlayer.currentActivity.findViewById(android.R.id.content);
            viewFindViewById.addOnAttachStateChangeListener(new AnonymousClass42(viewFindViewById));
        } else {
            this.layoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.unity3d.player.UnityPlayerActivity.43
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View decorView = UnityPlayerActivity.this.getWindow().getDecorView();
                    Rect rect = new Rect();
                    decorView.getWindowVisibleDisplayFrame(rect);
                    int height = decorView.getHeight();
                    int iHeight = rect.height();
                    int i = height - iHeight;
                    Log.d("UnityPlayerActivity", "rect: " + rect.top + ", " + rect.bottom);
                    int statusBarHeight = UnityPlayerActivity.this.getStatusBarHeight();
                    int navigationBarHeight = UnityPlayerActivity.this.getNavigationBarHeight();
                    Log.d("UnityPlayerActivity", "screenHeight: " + height + ", visibleHeight: " + iHeight + ", heightDiff: " + i + ", statusBarHeight: " + statusBarHeight + ", navBarHeight: " + navigationBarHeight);
                    int i2 = (i - statusBarHeight) - navigationBarHeight;
                    boolean z = ((double) i2) > ((double) height) * 0.15d;
                    if (z != UnityPlayerActivity.this.isKeyboardVisible || (z && UnityPlayerActivity.this.keyboardHeight != i2)) {
                        UnityPlayerActivity.this.isKeyboardVisible = z;
                        UnityPlayerActivity unityPlayerActivity = UnityPlayerActivity.this;
                        if (!z) {
                            i2 = 0;
                        }
                        unityPlayerActivity.keyboardHeight = i2;
                        UnityPlayerActivity unityPlayerActivity2 = UnityPlayerActivity.this;
                        unityPlayerActivity2.keyboardHeightMax = Math.max(unityPlayerActivity2.keyboardHeightMax, UnityPlayerActivity.this.keyboardHeight);
                        UnityPlayerActivity unityPlayerActivity3 = UnityPlayerActivity.this;
                        unityPlayerActivity3.sendKeyboardHeight(unityPlayerActivity3.keyboardHeight, UnityPlayerActivity.this.isKeyboardVisible);
                    }
                }
            };
            addOnGlobalLayoutListener();
        }
    }

    /* renamed from: com.unity3d.player.UnityPlayerActivity$42, reason: invalid class name */
    class AnonymousClass42 implements View.OnAttachStateChangeListener {
        final /* synthetic */ View val$rootView;

        AnonymousClass42(View view) {
            this.val$rootView = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            final View view2 = this.val$rootView;
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.unity3d.player.UnityPlayerActivity$42$$ExternalSyntheticLambda0
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view3, WindowInsetsCompat windowInsetsCompat) {
                    return this.f$0.m266x2e6a66ce(view2, view3, windowInsetsCompat);
                }
            });
        }

        /* renamed from: lambda$onViewAttachedToWindow$0$com-unity3d-player-UnityPlayerActivity$42, reason: not valid java name */
        /* synthetic */ WindowInsetsCompat m266x2e6a66ce(View view, View view2, WindowInsetsCompat windowInsetsCompat) {
            UnityPlayerActivity.this.keyboardHeight = view.getRootWindowInsets().getInsets(WindowInsets.Type.ime()).bottom;
            if (UnityPlayerActivity.this.keyboardHeight > 50) {
                Log.d("UnityPlayerActivity", "Android 11+ 软键盘显示，高度：" + UnityPlayerActivity.this.keyboardHeight + " px");
                UnityPlayerActivity.this.isKeyboardVisible = true;
            } else {
                Log.d("UnityPlayerActivity", "Android 11+ 软键盘隐藏");
                UnityPlayerActivity.this.keyboardHeight = 0;
                UnityPlayerActivity.this.isKeyboardVisible = false;
            }
            UnityPlayerActivity unityPlayerActivity = UnityPlayerActivity.this;
            unityPlayerActivity.keyboardHeightMax = Math.max(unityPlayerActivity.keyboardHeightMax, UnityPlayerActivity.this.keyboardHeight);
            Log.d("UnityPlayerActivity", "Max软键盘高度（px）：" + UnityPlayerActivity.this.keyboardHeightMax);
            UnityPlayerActivity unityPlayerActivity2 = UnityPlayerActivity.this;
            unityPlayerActivity2.sendKeyboardHeight(unityPlayerActivity2.keyboardHeight, UnityPlayerActivity.this.isKeyboardVisible);
            return windowInsetsCompat;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewCompat.setOnApplyWindowInsetsListener(view, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", Constant.SDK_OS);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getNavigationBarHeight() {
        int identifier = getResources().getIdentifier("navigation_bar_height", "dimen", Constant.SDK_OS);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public boolean isKeyboardVisible() {
        return this.isKeyboardVisible;
    }

    public void addOnGlobalLayoutListener() {
        if (this.layoutListener == null) {
            return;
        }
        getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this.layoutListener);
    }

    public void removeOnGlobalLayoutListener() {
        if (this.layoutListener == null) {
            return;
        }
        getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.layoutListener);
    }

    public int getCurrentKeyboardHeight() {
        return this.keyboardHeightMax;
    }

    public void sendKeyboardHeight(int i, boolean z) {
        try {
            if (this.lastKeyboardHeight != i) {
                UnityPlayer.UnitySendMessage("NativeInterface", "SetKeyboardHeight", String.valueOf(i));
                this.lastKeyboardHeight = i;
            }
            if (this.lastIsKeyboardVisible != z) {
                UnityPlayer.UnitySendMessage("NativeInterface", "IsKeyboardVisible", z ? "1" : "0");
                this.lastIsKeyboardVisible = z;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initFaceVerify() {
        Log.d(TAG_FACE_VER, "实人认证SDK初始化");
        ZIMFacade.install(getApplicationContext());
    }

    public String getFaceVerifyMetaInfos() {
        initFaceVerify();
        String metaInfos = ZIMFacade.getMetaInfos(getApplicationContext());
        Log.d(TAG_FACE_VER, "获取MetaInfos=" + metaInfos);
        return metaInfos;
    }

    public void startFaceVerify(String str) {
        Log.d(TAG_FACE_VER, "开始认证 certifyId=" + str);
        if (TextUtils.isEmpty(str)) {
            Log.d(TAG_FACE_VER, "certifyId不能为空");
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("params_key_need_permission_toast", "true");
        map.put("params_key_need_permission_toast_duration", "2000");
        ZIMFacade zIMFacadeCreate = ZIMFacadeBuilder.create(getApplicationContext());
        Log.d(TAG_FACE_VER, "自定义样式设置结果=" + zIMFacadeCreate.setCustomUIConfig(0, "{\n    \"guideConfig\": {\n        \"loadingPageColor\": \"#00ffffff\",\n        \"statusBarLightTxt\": \"false\",\n        \"titleColor\": \"#111111\",\n        \"titleBackPath\": \"\",\n        \"titleBackBase64\": \"\",\n        \"titleClosePath\": \"\",\n        \"titleCloseBase64\": \"\",\n        \"bannerImg\": \"\",\n        \"agrtUnSelColor\": \"#c5c5c5\",\n        \"agrtSelBgColor\": \"#ff6a00\",\n        \"agrtAgreeColor\": \"#333333\",\n        \"agrtColor\": \"#ff6a00\",\n        \"startBtnColor\": \"#ffffff\",\n        \"agrtBotTipsColor\": \"#333333\",\n        \"startBtnDisColor\": \"#ffffff\",\n        \"startBtnBgColor\": \"#ff6a00\",\n        \"startBtnDisBgColor\": \"#d9d9d9\",\n        \"elderBtnDisColor\": \"#ffffff\",\n        \"elderBtnBgColor\": \"#f0f0f0\",\n        \"elderBtnDisBgColor\": \"#d9d9d9\",\n        \"exitBtnColor\": \"#333333\",\n        \"exitBtnBgColor\": \"#ffffff\",\n        \"elderBtnColor\": \"#ff6a00\",\n        \"rareFormEntBtnColor\": \"#ff6a00\",\n        \"permissionToastBgColor\": \"#ffffff\",\n        \"permissionToastTitleColor\": \"#000000\",\n        \"permissionToastMsgColor\": \"#000000\",\n        \"dialogExitTitleColor\": \"#000000\",\n        \"dialogExitMsgColor\": \"#000000\",\n        \"dialogExitCancelColor\": \"#0E83E6\",\n        \"dialogExitConfirmColor\": \"#0E83E6\",\n        \"dialogPermissionFailedTitleColor\": \"#000000\",\n        \"dialogPermissionFailedMsgColor\": \"#000000\",\n        \"dialogPermissionFailedConfirmColor\": \"#0E83E6\",\n        \"dialogSupportFailedTitleColor\": \"#000000\",\n        \"dialogSupportFailedMsgColor\": \"#000000\",\n        \"dialogSupportFailedConfirmColor\": \"#0E83E6\",\n        \"dialogNetworkFailedTitleColor\": \"#000000\",\n        \"dialogNetworkFailedMsgColor\": \"#000000\",\n        \"dialogNetworkFailedConfirmColor\": \"#0E83E6\"\n    },\n    \"faceConfig\": {\n        \"faceBgColor\": \"#FFFFFF\",\n        \"faceTitleColor\": \"#000000\",\n        \"circleTxtBgAlpha\": \"0.25\",\n        \"dialogBgAlpha\": \"0.25\",\n        \"faceProgressStartColor\": \"#dfe6eb\",\n        \"faceProgressEndColor\": \"#FF6A00\",\n        \"circleTxtColor\": \"#ffffff\",\n        \"exitIconPath\": \"\",\n        \"exitIconBase64\": \"\",\n        \"submitTextColor\": \"#E4E4E4\",\n        \"submitLoadingIconBase64\": \"\",\n        \"submitLoadingIconPath\": \"\",\n        \"dialogExitTitleColor\": \"#000000\",\n        \"dialogExitMsgColor\": \"#000000\",\n        \"dialogExitCancelColor\": \"#0E83E6\",\n        \"dialogExitConfirmColor\": \"#0E83E6\",\n        \"dialogTimeOutTitleColor\": \"#000000\",\n        \"dialogTimeOutMsgColor\": \"#000000\",\n        \"dialogTimeOutConfirmColor\": \"#0E83E6\",\n        \"dialogNetworkFailedTitleColor\": \"#000000\",\n        \"dialogNetworkFailedMsgColor\": \"#000000\",\n        \"dialogNetworkFailedConfirmColor\": \"#0E83E6\",\n        \"dialogArchSysFailedTitleColor\": \"#000000\",\n        \"dialogArchSysFailedMsgColor\": \"#000000\",\n        \"dialogArchSysFailedConfirmColor\": \"#0E83E6\",\n        \"dialogTooManyRetriesTitleColor\": \"#000000\",\n        \"dialogTooManyRetriesMsgColor\": \"#000000\",\n        \"dialogTooManyRetriesConfirmColor\": \"#0E83E6\",\n        \"dialogInterruptTitleColor\": \"#000000\",\n        \"dialogInterruptMsgColor\": \"#000000\",\n        \"dialogInterruptConfirmColor\": \"#0E83E6\",\n        \"dialogInterruptCancelColor\": \"#0E83E6\",\n        \"dialogSDKErrTitleColor\": \"#000000\",\n        \"dialogSDKErrMsgColor\": \"#000000\",\n        \"dialogSDKErrConfirmColor\": \"#0E83E6\",\n        \"dialogCamOpenFailedTitleColor\": \"#000000\",\n        \"dialogCamOpenFailedMsgColor\": \"#000000\",\n        \"dialogCamOpenFailedConfirmColor\": \"#0E83E6\",\n        \"dialogCamOpenFailedCancelColor\": \"#0E83E6\",\n        \"noticeIconPath\": \"\",\n        \"noticeIconBase64\": \"data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACgAAAAoCAYAAACM/rhtAAAAAXNSR0IArs4c6QAAAERlWElmTU0AKgAAAAgAAYdpAAQAAAABAAAAGgAAAAAAA6ABAAMAAAABAAEAAKACAAQAAAABAAAAKKADAAQAAAABAAAAKAAAAAB65masAAAEgElEQVRYCc1ZW2gVVxRd10d9pcVXo0arxkiKGlFr/bAgCPql+IoRW1pBabUqSqXQ74mW9qP40VJKWxFLERVFjREjih8qfuiHQUQtWiMK1sQY2oqPpL4yXevee8zM3Jm558abeDdszpmzH2fNnjP77DOTQCfJdd0ymi4iTyeXeJhdNHq4nv3aRCJxQ4IuJYIqJm8hXyLnSrKRbXHeQdJpEdkhPyS/KsmHQy7KC1A6qiTfJeeb5LOy0yBpnCA75HZyV5F8O+RETkBp0I+8j9xdpLn6WYGkoiLXneBMEDRn9khSyTEWubRtz1z3m2Ou++UB121oycXSp+sEo+hDTFUt2v1k33jQKHjd9ABYtRO4cDslKeoDfF8FLJgc1Mx67VKjijnzoNF8CYTg9No3kIcZYbb20RNgz3nguxPAg/8ytRdPAb6aC4x/O1MWM9JM2XiCfCQdL0CFt1qDQXrRDtRdAS7+BbTzHv9pBW60AFeagNanQe3M63Km5nLe9oi3gL69gSEDgGXvAUPZRlA1AW6WLAmQ0VN211YUmjx/PkPkdVLPH70/mje9PtKfoldGkPd6pFU2sg0FJ/k1BT3P9Oe9WIfCskEaBuDiWPXXI1ySBMjHq6qk4vVgiJ21QtgUQZVMXUbvDAJObQIOr+3UFIsEUPVcLPXuGSuOFJYOTQGbMDzzbbf0Ob0XvavYjKX+b8SKQ4VKLQdWA8VvAmdvAp/u8qtZ+ixRBLMCHBAC8LcVgFi7RpAmjQAOfZ4Cd/o68NEO4DGTupfCfHrl6b4dwJKBftMEs2cZd4d5k7gvMkoD+3fIp44CDq5JJeMTV4EVvwNtzzrkphf0acYDbRKg9r9YGjvYL3Zpoajc+huYJkAEqd1hxhgC/oyAWTgd5c6j/fnJc7+tuSodYnqxras1yA0LXCnRNJGPTFETMEN37gMLf02tMz3SI+uA4dzKtLZqLjLL7gOevzDama1sLKhJa7Axm+JgPkIt+iA1s4pZQpB/3AXG8Y0VuL31wPq98eDkZ2Zp0FvodaMVQJnOeTfUAVq4a1ZuSz3SH04CX+xnQcHiIo7G8vHqhiwoCZD3nJ2WTo3W+bc1td6+Pe5fBlEWVdOiJBnj9YpgbcZwyEAFk9Hs8hBBjkNKS6tmWhvV9mBJozLrso2JM4/VhW7pFWjj7Ng60Ov5srCZ6Wq8kqj+RG5Zy1lodpZGMp+unWVtncTE5KF1E1+wel0+fsrqgm/upTve0ex97Rw13F2mjMyuSw2+ep6CVZUrB7bamGqi3SsBVSm21IvFxvZPrMHJ7dY0Jt+ZpIiCBrLVoan5IbBmN3DupvxF0zAm718+BD4YF60TkKh+zzw0SYmPupINM1kHcI1HkQ5TP54GfiIHT3V6mZSaqudbvxSaRntV+LHTgCBIh/1qc23T3m9LHT/rmAtUtSgdfTwj5+Ompnp5mouclwAL+9OHkBNk4X48MqFNR9JhW3if3wzIdDQL8wNmAGThfgIOANVH9K/J3fYRPbnVeUHY9glSB36dqXVs1cHLMLv5+w3xPyaCG6DbMlfXAAAAAElFTkSuQmCC\",\n        \"noticeTxtColor\": \"#1677FF\",\n        \"noticeBgColor\": \"#0F1677FF\",\n        \"audioOnIconBase64\": \"\",\n        \"audioOnIconPath\": \"\",\n        \"audioOffIconPath\": \"\",\n        \"audioOffIconBase64\": \"\",\n        \"suitableExitBtnColor\": \"\",\n        \"suitableExitTxtColor\": \"\"\n    },\n    \"docConfig\": {\n        \"infoPageBgColor\": \"#FFFFFF\",\n        \"infoDividerColor\": \"#F6F6F6\",\n        \"exitIconPath\": \"\",\n        \"exitIconBase64\": \"\",\n        \"stageSelectedBgPath\": \"\",\n        \"stageSelectedBgBase64\": \"\",\n        \"stageDefaultBgPath\": \"\",\n        \"stageDefaultBgBase64\": \"\",\n        \"stageDoneBgPath\": \"\",\n        \"stageDoneBgBase64\": \"\",\n        \"stageLineDefaultColor\": \"#D8D8D8\",\n        \"stageLineSelectedColor\": \"#FF6A00\",\n        \"stageSelectedTxtColor\": \"#000000\",\n        \"stageDefaultTxtColor\": \"#888888\",\n        \"infoTipsColor\": \"#000000\",\n        \"bottomTipsColor\": \"#888888\",\n        \"takeRequestColor\": \"#FF6A00\",\n        \"takeRequestTitleColor\": \"#FFFFFF\",\n        \"takeRequestExitIconPath\": \"\",\n        \"takeRequestExitIconBase64\": \"\",\n        \"takeRequestImgPath\": \"\",\n        \"takeRequestImgBase64\": \"\",\n        \"takeEnterIconPath\": \"\",\n        \"takeEnterIconBase64\": \"\",\n        \"frontDefaultImgPath\": \"\",\n        \"frontDefaultImgBase64\": \"\",\n        \"backDefaultImgPath\": \"\",\n        \"backDefaultImgBase64\": \"\",\n        \"infoNoticeIconPath\": \"\",\n        \"infoNoticeIconBase64\": \"\",\n        \"infoNoticeBgColor\": \"#1FFF6A00\",\n        \"infoNoticeTxtColor\": \"#FF6A00\",\n        \"infoCertNameColor\": \"#000000\",\n        \"infoCertNoColor\": \"#000000\",\n        \"resultCertNameColor\": \"#000000\",\n        \"resultCertNoColor\": \"#000000\",\n        \"infoHintColor\": \"#E5484D\",\n        \"cleanIconPath\": \"\",\n        \"cleanIconBase64\": \"\",\n        \"nextBgColor\": \"#FF6A00\",\n        \"nextTxtColor\": \"#FFFFFF\",\n        \"nextDisableBgColor\": \"#D8D8D8\",\n        \"nextDisableTxtColor\": \"#FFFFFF\",\n        \"dialogIdentifyFailTitleColor\": \"#000000\",\n        \"dialogIdentifyFailExitIconPath\": \"\",\n        \"dialogIdentifyFailExitIconBase64\": \"\",\n        \"dialogIdentifyFailImgPath\": \"\",\n        \"dialogIdentifyFailImgBase64\": \"\",\n        \"dialogIdentifyFailTxtColor\": \"#000000\",\n        \"dialogIdentifyFailHintColor\": \"#888888\",\n        \"dialogIdentifyFailConfirmColor\": \"#FF6A00\",\n        \"dialogNetworkErrTitleColor\": \"#000000\",\n        \"dialogNetworkErrMsgColor\": \"#000000\",\n        \"dialogNetworkErrConfirmColor\": \"#0E83E6\",\n        \"dialogNetworkErrCancelColor\": \"#0E83E6\",\n        \"dialogExitTitleColor\": \"#000000\",\n        \"dialogExitMsgColor\": \"#000000\",\n        \"dialogExitConfirmColor\": \"#0E83E6\",\n        \"dialogExitCancelColor\": \"#0E83E6\",\n        \"dialogFailTooManyTitleColor\": \"#000000\",\n        \"dialogFailTooManyMsgColor\": \"#000000\",\n        \"dialogFailTooManyConfirmColor\": \"#0E83E6\",\n        \"dialogNoPermissionTitleColor\": \"#000000\",\n        \"dialogNoPermissionMsgColor\": \"#000000\",\n        \"dialogNoPermissionCancelColor\": \"#0E83E6\",\n        \"dialogNoPermissionToSetColor\": \"#0E83E6\",\n        \"takePhotoExitIconPath\": \"\",\n        \"takePhotoExitIconBase64\": \"\",\n        \"flashOnIconPath\": \"\",\n        \"flashOnIconBase64\": \"\",\n        \"flashOffIconPath\": \"\",\n        \"flashOffIconBase64\": \"\",\n        \"takePhotoTipColor\": \"#FFFFFF\",\n        \"takePhotoIconPath\": \"\",\n        \"takePhotoIconBase64\": \"\",\n        \"photoRetakeIconPath\": \"\",\n        \"photoRetakeIconBase64\": \"\",\n        \"photoConfirmIconPath\": \"\",\n        \"photoConfirmIconBase64\": \"\",\n        \"takePhotoRectPath\": \"\",\n        \"takePhotoRectBase64\": \"\",\n        \"livenessTipsColor\": \"#000000\",\n        \"livenessMsgColor\": \"#555555\",\n        \"livenessImgPath\": \"\",\n        \"livenessImgBase64\": \"\",\n        \"livenessLoadingImgPath\": \"\",\n        \"livenessLoadingImgBase64\": \"\",\n        \"livenessLoadingMsgColor\": \"#FFFFFF\",\n        \"livenessLoadingBgColor\": \"#000000\",\n        \"takePhotoCoverAlpha\": \"0.8\",\n        \"chooseTakePhotoColor\": \"#040405\",\n        \"chooseFromAlbumColor\": \"#040405\",\n        \"chooseCancelColor\": \"#838383\",\n        \"chooseEnterIconPath\": \"\",\n        \"chooseEnterIconBase64\": \"\",\n        \"ocrActionSheetMaskColor\": \"#FFFFFF\"\n    },\n    \"nfcConfig\": {\n        \"closePositionHintIconPath\": \"\",\n        \"closePositionHintIconBase64\": \"\",\n        \"positionHintColor\": \"\",\n        \"positionCheckHintColor\": \"\",\n        \"positionEntryPath\": \"\",\n        \"positionEntryBase64\": \"\"\n    }\n}"));
        zIMFacadeCreate.verify(str, true, map, new ZIMCallback() { // from class: com.unity3d.player.UnityPlayerActivity.44
            @Override // com.alipay.face.api.ZIMCallback
            public boolean response(ZIMResponse zIMResponse) {
                if (zIMResponse != null && 1000 == zIMResponse.code) {
                    Log.d(UnityPlayerActivity.TAG_FACE_VER, "认证成功\ncode: " + zIMResponse.code + "\nreason: " + zIMResponse.reason);
                    UnityPlayer.UnitySendMessage("NativeInterface", "FaceVerifyResult", OCRConst.RECOGNIZED_SUCCESS);
                    return true;
                }
                Log.d(UnityPlayerActivity.TAG_FACE_VER, "认证失败\ncode: " + zIMResponse.code + "\nreason: " + zIMResponse.reason);
                UnityPlayer.UnitySendMessage("NativeInterface", "FaceVerifyResult", String.valueOf(zIMResponse.code));
                return true;
            }
        });
    }

    private void initPay() {
        Log.d(TAG_PAY, "支付SDK初始化");
        initWXPay();
    }

    public void startPay(int i, String str) throws JSONException {
        Log.d(TAG_PAY, "支付：payType=" + i + ", orderInfo=" + str);
        if (this.mPayHandler == null) {
            this.mPayHandler = new Handler();
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG_PAY, "支付：orderInfo为空!!!!");
            sendPayResult(i, false);
        } else if (this.mIsPaying) {
            Log.d(TAG_PAY, "支付：正在支付中，payType=" + i + ", orderInfo=" + str);
        } else if (i == 1) {
            wechatPay(str);
        } else {
            if (i != 2) {
                return;
            }
            ailPay(str);
        }
    }

    private void ailPay(final String str) {
        Runnable runnable = new Runnable() { // from class: com.unity3d.player.UnityPlayerActivity.46
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Map<String, String> mapPayV2 = new PayTask(UnityPlayerActivity.this).payV2(str, true);
                    Log.d(UnityPlayerActivity.TAG_PAY, "支付宝支付结果=" + mapPayV2.toString());
                    Message message = new Message();
                    message.what = 2;
                    message.obj = mapPayV2;
                    if (UnityPlayerActivity.this.mPayHandler != null) {
                        UnityPlayerActivity.this.mPayHandler.sendMessage(message);
                    }
                    UnityPlayerActivity.this.mIsPaying = false;
                } catch (Exception e) {
                    UnityPlayerActivity.this.mIsPaying = false;
                    e.printStackTrace();
                }
            }
        };
        this.mIsPaying = true;
        new Thread(runnable).start();
    }

    private void initWXPay() {
        Log.d(TAG_PAY, "微信支付SDK初始化");
        try {
            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, WX_APP_ID, true);
            this.wxApi = iwxapiCreateWXAPI;
            iwxapiCreateWXAPI.registerApp(WX_APP_ID);
        } catch (Exception e) {
            Log.e(TAG_PAY, "微信支付SDK初始化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void wechatPay(String str) throws JSONException {
        try {
            if (this.wxApi == null) {
                initWXPay();
            }
            if (this.wxApi == null) {
                sendPayResult(1, false);
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("partnerId");
            String string2 = jSONObject.getString("prepayId");
            String string3 = jSONObject.getString("packageValue");
            String string4 = jSONObject.getString("noncestr");
            String string5 = jSONObject.getString("timestamp");
            String string6 = jSONObject.getString("sign");
            PayReq payReq = new PayReq();
            payReq.appId = WX_APP_ID;
            payReq.partnerId = string;
            payReq.prepayId = string2;
            payReq.packageValue = string3;
            payReq.nonceStr = string4;
            payReq.timeStamp = string5;
            payReq.sign = string6;
            this.wxApi.sendReq(payReq);
        } catch (Exception e) {
            sendPayResult(1, false);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPayResult(int i, boolean z) {
        Log.d(TAG_PAY, "支付结果：payType=" + i + ", success=" + z);
        UnityPlayer.UnitySendMessage("NativeInterface", "PayResult", (z ? 1 : 0) + "");
    }

    public String getChannel() {
        String channel = ChannelReaderUtil.getChannel(getApplicationContext());
        if (TextUtils.isEmpty(channel)) {
            Log.d(TAG_CHANNEL, "获取到当前渠道为null,采用默认渠道！");
            channel = "gw";
        }
        Log.d(TAG_CHANNEL, "当前渠道=" + channel);
        return channel;
    }

    public void StartKeepAliveService() {
        try {
            if (checkAudioPermission()) {
                ServiceUtils.startKeepAliveService2(this);
            } else {
                ServiceUtils.startKeepAliveService(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void StopKeepAliveService() {
        try {
            ServiceUtils.stopKeepAliveService(this);
            ServiceUtils.stopKeepAliveService2(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OpenNativeBrowser(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith(com.alipay.sdk.m.n.a.s)) {
            UnityPlayer.UnitySendMessage("NativeInterface", "OpenNativeBrowserResult", "0");
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setPackage(null);
        startActivity(intent);
    }

    public void ShowDeviceInfo() {
        Log.d(TAG_DEVICE, "当前设备信息------");
        GetOAID();
        GetIMEI();
        GetAndroidId();
        Log.d(TAG_DEVICE, "当前设备信息------");
    }

    public String GetOAID() {
        String oaid = DeviceID.supportedOAID(this) ? DeviceIdentifier.getOAID(this) : "";
        Log.d(TAG_DEVICE, "当前设备OAID=" + oaid);
        return oaid;
    }

    public String GetIMEI() {
        String imei = DeviceIdentifier.getIMEI(this);
        Log.d(TAG_DEVICE, "当前设备IMEI=" + imei);
        return imei;
    }

    public String GetAndroidId() {
        String androidID = DeviceIdentifier.getAndroidID(this);
        Log.d(TAG_DEVICE, "当前设备AndroidID=" + androidID);
        return androidID;
    }
}

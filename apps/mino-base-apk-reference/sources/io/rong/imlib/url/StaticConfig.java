package io.rong.imlib.url;

import android.text.TextUtils;
import android.util.Base64;
import com.dtf.face.config.IConstValues;
import com.mobile.auth.BuildConfig;
import io.rong.common.rlog.RLog;
import io.rong.imlib.navigation.ServerAddressData;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class StaticConfig {
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String TAG = "StaticConfig";
    private List<ServerAddressData> mActiveDataList;
    private List<ServerAddressData> mLogDataList;
    private List<ServerAddressData> mNaviDataList;
    private long version = -1;
    private final List<String> bootstrapList = new ArrayList();
    private int mAreaCode = -1;

    protected StaticConfig() {
    }

    protected void decodeCiphertext(String ciphertext) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strDecryptCbc = decryptCbc(ciphertext, "cd4936151214ce45dc1d12673a59d94c", "51ad078e5eb17a91");
        RLog.i(TAG, "decodeCiphertext: " + strDecryptCbc);
        update(strDecryptCbc);
    }

    private void update(String jsonStr) {
        if (TextUtils.isEmpty(jsonStr)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            this.version = jSONObject.optLong(IConstValues.VERSION);
            this.mAreaCode = jSONObject.optInt("areaCode", -1);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bootstrap");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.bootstrapList.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("resources");
            this.mNaviDataList = getServerAddressData(jSONObjectOptJSONObject, "navi");
            this.mActiveDataList = getServerAddressData(jSONObjectOptJSONObject, "active");
            this.mLogDataList = getServerAddressData(jSONObjectOptJSONObject, BuildConfig.FLAVOR_type);
        } catch (JSONException e) {
            RLog.w(TAG, "update: " + jsonStr + " exception:" + e);
        }
    }

    protected int getAreaCode() {
        return this.mAreaCode;
    }

    protected List<ServerAddressData> getNaviDataList() {
        return this.mNaviDataList;
    }

    protected List<ServerAddressData> getActiveDataList() {
        return this.mActiveDataList;
    }

    protected List<ServerAddressData> getLogDataList() {
        return this.mLogDataList;
    }

    private List<ServerAddressData> getServerAddressData(JSONObject resourcesObject, String key) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (resourcesObject == null || TextUtils.isEmpty(key) || (jSONArrayOptJSONArray = resourcesObject.optJSONArray(key)) == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new ServerAddressData(jSONObjectOptJSONObject.optString("addr", ""), jSONObjectOptJSONObject.optInt("protocol", 0), jSONObjectOptJSONObject.optInt("weight", 0)));
            }
        }
        return arrayList;
    }

    protected List<String> getBootstrapList() {
        return this.bootstrapList;
    }

    protected boolean isValid() {
        return this.version >= 0;
    }

    private String decryptCbc(String data, String key, String iv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrDecode = Base64.decode(data, 0);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(2, new SecretKeySpec(key.getBytes(), "AES"), new IvParameterSpec(iv.getBytes()));
            return new String(cipher.doFinal(bArrDecode));
        } catch (Exception e) {
            RLog.w(TAG, "decryptCbc: " + data + " exception:" + e);
            return null;
        }
    }
}

package io.rong.imlib.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.common.rlog.RLog;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UserOnlineStatusInfoList {
    private static final String TAG = "UserOnlineStatusInfoList";
    private ArrayList<UserOnlineStatusInfo> userStatusInfoList;

    public UserOnlineStatusInfoList(String platformInfo) {
        ArrayList<UserOnlineStatusInfo> arrayList = new ArrayList<>();
        this.userStatusInfoList = arrayList;
        arrayList.clear();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(platformInfo).optJSONArray("us");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(TtmlNode.TAG_P);
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        this.userStatusInfoList.add(new UserOnlineStatusInfo(jSONObjectOptJSONObject, i2));
                    }
                } else {
                    this.userStatusInfoList.add(new UserOnlineStatusInfo(jSONObjectOptJSONObject, 0));
                }
            }
        } catch (JSONException e) {
            RLog.e(TAG, "UserOnlineStatusInfoList e : ", e);
        }
    }

    public ArrayList<UserOnlineStatusInfo> getList() {
        return this.userStatusInfoList;
    }
}

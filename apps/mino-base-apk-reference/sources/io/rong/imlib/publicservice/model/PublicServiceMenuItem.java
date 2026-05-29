package io.rong.imlib.publicservice.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.publicservice.model.PublicServiceMenu;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PublicServiceMenuItem implements Parcelable {
    public static final Parcelable.Creator<PublicServiceMenuItem> CREATOR = new Parcelable.Creator<PublicServiceMenuItem>() { // from class: io.rong.imlib.publicservice.model.PublicServiceMenuItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceMenuItem createFromParcel(Parcel source) {
            return new PublicServiceMenuItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceMenuItem[] newArray(int size) {
            return new PublicServiceMenuItem[size];
        }
    };
    private static final String TAG = "PublicServiceMenuItem";
    private String id;
    private String name;
    private List<PublicServiceMenuItem> subMenuItems;
    private PublicServiceMenu.PublicServiceMenuItemType type;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public PublicServiceMenu.PublicServiceMenuItemType getType() {
        return this.type;
    }

    public List<PublicServiceMenuItem> getSubMenuItems() {
        return this.subMenuItems;
    }

    public String getId() {
        return this.id;
    }

    public PublicServiceMenuItem(JSONObject jsonItem) throws Exception {
        JSONArray jSONArray;
        this.subMenuItems = new ArrayList();
        try {
            if (jsonItem.has(TtmlNode.ATTR_ID)) {
                this.id = jsonItem.optString(TtmlNode.ATTR_ID);
            }
            if (jsonItem.has("name")) {
                this.name = jsonItem.optString("name");
            }
            if (jsonItem.has("url")) {
                this.url = jsonItem.optString("url");
            }
            if (jsonItem.has("type")) {
                PublicServiceMenu.PublicServiceMenuItemType value = PublicServiceMenu.PublicServiceMenuItemType.setValue(jsonItem.optInt("type"));
                this.type = value;
                if (value == null || value != PublicServiceMenu.PublicServiceMenuItemType.Group || !jsonItem.has("children") || (jSONArray = jsonItem.getJSONArray("children")) == null) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        try {
                            this.subMenuItems.add(new PublicServiceMenuItem(jSONObjectOptJSONObject));
                        } catch (Exception e) {
                            RLog.e(TAG, "PublicServiceMenuItem ", e);
                        }
                    }
                }
            }
        } catch (JSONException e2) {
            RLog.e(TAG, "PublicServiceMenuItem", e2);
            throw new Exception("PublicServiceMenuItem parse error!");
        }
    }

    private PublicServiceMenuItem() {
        this.subMenuItems = new ArrayList();
    }

    public PublicServiceMenuItem(Parcel in) {
        this.subMenuItems = new ArrayList();
        this.id = ParcelUtils.readFromParcel(in);
        this.name = ParcelUtils.readFromParcel(in);
        this.url = ParcelUtils.readFromParcel(in);
        this.type = PublicServiceMenu.PublicServiceMenuItemType.setValue(ParcelUtils.readIntFromParcel(in).intValue());
        this.subMenuItems = ParcelUtils.readListFromParcel(in, PublicServiceMenuItem.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.id);
        ParcelUtils.writeToParcel(dest, this.name);
        ParcelUtils.writeToParcel(dest, this.url);
        PublicServiceMenu.PublicServiceMenuItemType publicServiceMenuItemType = this.type;
        ParcelUtils.writeToParcel(dest, publicServiceMenuItemType != null ? Integer.valueOf(publicServiceMenuItemType.getValue()) : null);
        ParcelUtils.writeToParcel(dest, this.subMenuItems);
    }
}

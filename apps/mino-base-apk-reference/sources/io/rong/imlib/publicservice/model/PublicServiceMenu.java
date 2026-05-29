package io.rong.imlib.publicservice.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class PublicServiceMenu implements Parcelable {
    public static final Parcelable.Creator<PublicServiceMenu> CREATOR = new Parcelable.Creator<PublicServiceMenu>() { // from class: io.rong.imlib.publicservice.model.PublicServiceMenu.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceMenu createFromParcel(Parcel source) {
            return new PublicServiceMenu(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublicServiceMenu[] newArray(int size) {
            return new PublicServiceMenu[size];
        }
    };
    private static final String TAG = "PublicServiceMenu";
    private List<PublicServiceMenuItem> menuItems;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public enum PublicServiceMenuItemType {
        Group(0, "GROUP"),
        View(1, "VIEW"),
        Click(2, "CLICK"),
        Entry(3, "ENTRY");

        private String command;
        private int value;

        PublicServiceMenuItemType(int value, String command) {
            this.value = value;
            this.command = command;
        }

        public int getValue() {
            return this.value;
        }

        public String getMessage() {
            return this.command;
        }

        public static PublicServiceMenuItemType setValue(int code) {
            for (PublicServiceMenuItemType publicServiceMenuItemType : values()) {
                if (code == publicServiceMenuItemType.getValue()) {
                    return publicServiceMenuItemType;
                }
            }
            return null;
        }
    }

    public List<PublicServiceMenuItem> getMenuItems() {
        return this.menuItems;
    }

    public void setMenuItems(List<PublicServiceMenuItem> menuItems) {
        this.menuItems = menuItems;
    }

    public PublicServiceMenu(JSONArray jsonArray) {
        this.menuItems = new ArrayList();
        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                this.menuItems.add(new PublicServiceMenuItem(jsonArray.optJSONObject(i)));
            } catch (Exception e) {
                RLog.e(TAG, "PublicServiceMenu ", e);
            }
        }
    }

    private PublicServiceMenu() {
    }

    private PublicServiceMenu(Parcel in) {
        this.menuItems = ParcelUtils.readListFromParcel(in, PublicServiceMenuItem.class);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeListToParcel(dest, this.menuItems);
    }
}

package com.ypx.imagepicker.bean;

import android.content.Context;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.bean.selectconfig.BaseSelectConfig;
import com.ypx.imagepicker.presenter.IPickerPresenter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class PickerItemDisableCode {
    public static final int DISABLE_IN_SHIELD = 1;
    public static final int DISABLE_ONLY_SELECT_IMAGE = 3;
    public static final int DISABLE_ONLY_SELECT_VIDEO = 4;
    public static final int DISABLE_OVER_MAX_COUNT = 2;
    public static final int DISABLE_VIDEO_LESS_MIN_DURATION = 6;
    public static final int DISABLE_VIDEO_ONLY_SINGLE_PICK = 7;
    public static final int DISABLE_VIDEO_OVER_MAX_DURATION = 5;
    public static final int NORMAL = 0;

    public static String getMessageFormCode(Context context, int i, IPickerPresenter iPickerPresenter, BaseSelectConfig baseSelectConfig) {
        switch (i) {
            case 1:
                return context.getString(R.string.picker_str_tip_shield);
            case 2:
                iPickerPresenter.overMaxCountTip(context, baseSelectConfig.getMaxCount());
                return "";
            case 3:
                return context.getString(R.string.picker_str_tip_only_select_image);
            case 4:
                return context.getString(R.string.picker_str_tip_only_select_video);
            case 5:
                return context.getString(R.string.picker_str_str_video_over_max_duration) + baseSelectConfig.getMaxVideoDurationFormat(context);
            case 6:
                return context.getString(R.string.picker_str_tip_video_less_min_duration) + baseSelectConfig.getMinVideoDurationFormat(context);
            case 7:
                return context.getString(R.string.picker_str_tip_only_select_one_video);
            default:
                return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getItemDisableCode(ImageItem imageItem, BaseSelectConfig baseSelectConfig, ArrayList<ImageItem> arrayList, boolean z) {
        ?? r0;
        boolean zIsShieldItem = baseSelectConfig.isShieldItem(imageItem);
        boolean z2 = false;
        boolean z3 = !zIsShieldItem;
        if (imageItem.isVideo()) {
            if (z3 && baseSelectConfig.isSinglePickImageOrVideoType() && selectedFirstItemIsImage(arrayList)) {
                r0 = 3;
            } else if (z3 && imageItem.duration > baseSelectConfig.getMaxVideoDuration()) {
                r0 = 5;
            } else if (z3 && imageItem.duration < baseSelectConfig.getMinVideoDuration()) {
                r0 = 6;
            } else if (z3 && baseSelectConfig.isVideoSinglePick() && isSelectedListContainsVideo(arrayList) && !z) {
                r0 = 7;
            } else {
                z2 = z3 ? 1 : 0;
                r0 = zIsShieldItem;
            }
        } else if (baseSelectConfig.isSinglePickImageOrVideoType() && selectedFirstItemIsVideo(arrayList)) {
            r0 = 4;
        }
        if (!z2 || !hasSelectedList(arrayList) || arrayList.size() < baseSelectConfig.getMaxCount() || z) {
            return r0;
        }
        return 2;
    }

    private static boolean selectedFirstItemIsVideo(ArrayList<ImageItem> arrayList) {
        return hasSelectedList(arrayList) && arrayList.get(0) != null && arrayList.get(0).isVideo();
    }

    private static boolean selectedFirstItemIsImage(ArrayList<ImageItem> arrayList) {
        return (!hasSelectedList(arrayList) || arrayList.get(0) == null || arrayList.get(0).isVideo()) ? false : true;
    }

    private static boolean hasSelectedList(ArrayList<ImageItem> arrayList) {
        return arrayList != null && arrayList.size() > 0;
    }

    private static boolean isSelectedListContainsVideo(ArrayList<ImageItem> arrayList) {
        Iterator<ImageItem> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().isVideo()) {
                return true;
            }
        }
        return false;
    }
}

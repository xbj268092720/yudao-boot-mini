package io.rong.imlib.navigation;

import android.text.TextUtils;
import com.alipay.sdk.m.y.l;
import io.rong.imlib.common.NetUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class TokenParser {
    private String latestTokenNaviEncodeStr;
    private final List<String> latestTokenNaviList = new ArrayList(7);

    public List<String> getNaviFromToken(String token) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = token.split("@");
        if (strArrSplit.length > 1) {
            String str = strArrSplit[1];
            if (!TextUtils.isEmpty(str)) {
                if (!str.equals(this.latestTokenNaviEncodeStr)) {
                    this.latestTokenNaviList.clear();
                    this.latestTokenNaviList.addAll(NetUtils.serverStringToFormatList(str, l.b, ""));
                    this.latestTokenNaviEncodeStr = str;
                }
                arrayList.addAll(this.latestTokenNaviList);
            }
        }
        return arrayList;
    }

    public String getTokenExceptNavi(String token) {
        return (TextUtils.isEmpty(token) || !token.contains("@")) ? token : token.substring(0, token.indexOf("@") + 1);
    }
}

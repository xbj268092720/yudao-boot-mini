package io.rong.imlib.url;

import android.util.Base64;
import io.rong.imlib.navigation.ServerAddressData;
import java.util.List;

/* loaded from: classes3.dex */
abstract class AbstructUrlProfile {
    public abstract List<String> getHumanCloudConfigUrlList();

    public abstract ServerAddressData getHumanLogUrl();

    public abstract List<ServerAddressData> getHumanNaviUrlList();

    public abstract ServerAddressData getHumanStatsUrl();

    AbstructUrlProfile() {
    }

    public String getUrlFromBase64(final String stringBase64) {
        return stringBase64 == null ? "" : new String(Base64.decode(stringBase64, 0));
    }
}

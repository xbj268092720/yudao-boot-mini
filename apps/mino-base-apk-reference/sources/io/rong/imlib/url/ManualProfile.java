package io.rong.imlib.url;

import io.rong.imlib.navigation.ServerAddressData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class ManualProfile extends AbstructUrlProfile {
    private String logUrl;
    private List<String> naviUrlList = new ArrayList();
    private String statsUrl;

    ManualProfile() {
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public List<ServerAddressData> getHumanNaviUrlList() {
        List<String> list = this.naviUrlList;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.naviUrlList.size(); i++) {
            arrayList.add(new ServerAddressData(this.naviUrlList.get(i), 11, 101 - i));
        }
        return arrayList;
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public ServerAddressData getHumanLogUrl() {
        String str = this.logUrl;
        if (str == null) {
            return new ServerAddressData("", 11, 101);
        }
        return new ServerAddressData(str, 11, 101);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public ServerAddressData getHumanStatsUrl() {
        String str = this.statsUrl;
        if (str == null) {
            return new ServerAddressData("", 11, 101);
        }
        return new ServerAddressData(str, 11, 101);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public List<String> getHumanCloudConfigUrlList() {
        return new ArrayList();
    }

    public void setNaviUrl(String naviUrl) {
        ArrayList arrayList = new ArrayList();
        this.naviUrlList = arrayList;
        arrayList.add(naviUrl);
    }

    public void setNaviUrlList(List<String> naviUrlList) {
        this.naviUrlList = naviUrlList;
    }

    public void setLogUrl(String logUrl) {
        this.logUrl = logUrl;
    }

    public void setStatsUrl(String statsUrl) {
        this.statsUrl = statsUrl;
    }
}

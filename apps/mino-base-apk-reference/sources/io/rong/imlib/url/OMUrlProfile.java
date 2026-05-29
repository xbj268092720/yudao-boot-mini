package io.rong.imlib.url;

import io.rong.imlib.navigation.ServerAddressData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class OMUrlProfile extends AbstructUrlProfile {
    private final String nav1UrlBase64 = "ZHVhbHN0YWNrLW5hdi5vbS1saWdodC1lZGdlLmNvbQ==";
    private final String nav2UrlBase64 = "bmF2LWIub20tbGlnaHQtZWRnZS5jb20=";
    private final String logUrlBase64 = "ZHVhbHN0YWNrLWNvbGxlY3Rpb24ub20tbGlnaHQtZWRnZS5jb20=";
    private final String statsUrlBase64 = "ZHVhbHN0YWNrLXN0YXRzLm9tLWxpZ2h0LWVkZ2UuY29t";
    private final String cloudConfigUrl1Base64 = "ZHVhbHN0YWNrLWNsb3VkY29udHJvbC5vbS1saWdodC1lZGdlLmNvbQ==";

    OMUrlProfile() {
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public List<ServerAddressData> getHumanNaviUrlList() {
        ArrayList arrayList = new ArrayList();
        String urlFromBase64 = getUrlFromBase64("ZHVhbHN0YWNrLW5hdi5vbS1saWdodC1lZGdlLmNvbQ==");
        String urlFromBase642 = getUrlFromBase64("bmF2LWIub20tbGlnaHQtZWRnZS5jb20=");
        ServerAddressData serverAddressData = new ServerAddressData(urlFromBase64, 11, -1);
        ServerAddressData serverAddressData2 = new ServerAddressData(urlFromBase642, 11, -2);
        arrayList.add(serverAddressData);
        arrayList.add(serverAddressData2);
        return arrayList;
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public ServerAddressData getHumanLogUrl() {
        return new ServerAddressData(getUrlFromBase64("ZHVhbHN0YWNrLWNvbGxlY3Rpb24ub20tbGlnaHQtZWRnZS5jb20="), 11, -1);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public ServerAddressData getHumanStatsUrl() {
        return new ServerAddressData(getUrlFromBase64("ZHVhbHN0YWNrLXN0YXRzLm9tLWxpZ2h0LWVkZ2UuY29t"), 11, -1);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public List<String> getHumanCloudConfigUrlList() {
        String urlFromBase64 = getUrlFromBase64("ZHVhbHN0YWNrLWNsb3VkY29udHJvbC5vbS1saWdodC1lZGdlLmNvbQ==");
        ArrayList arrayList = new ArrayList();
        arrayList.add(urlFromBase64);
        return arrayList;
    }
}

package io.rong.imlib.url;

import io.rong.imlib.navigation.ServerAddressData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class SAUrlProfile extends AbstructUrlProfile {
    private final String nav1UrlBase64 = "ZHVhbHN0YWNrLW5hdi5zYXUtbGlnaHQtZWRnZS5jb20=";
    private final String nav2UrlBase64 = "bmF2LWIuc2F1LWxpZ2h0LWVkZ2UuY29t";
    private final String logUrlBase64 = "ZHVhbHN0YWNrLWNvbGxlY3Rpb24uc2F1LWxpZ2h0LWVkZ2UuY29t";
    private final String statsUrlBase64 = "ZHVhbHN0YWNrLXN0YXRzLnNhdS1saWdodC1lZGdlLmNvbQ==";
    private final String cloudConfigUrl1Base64 = "ZHVhbHN0YWNrLWNsb3VkY29udHJvbC5zYXUtbGlnaHQtZWRnZS5jb20=";

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public /* bridge */ /* synthetic */ String getUrlFromBase64(final String stringBase64) {
        return super.getUrlFromBase64(stringBase64);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public List<ServerAddressData> getHumanNaviUrlList() {
        ArrayList arrayList = new ArrayList();
        String urlFromBase64 = getUrlFromBase64("ZHVhbHN0YWNrLW5hdi5zYXUtbGlnaHQtZWRnZS5jb20=");
        String urlFromBase642 = getUrlFromBase64("bmF2LWIuc2F1LWxpZ2h0LWVkZ2UuY29t");
        ServerAddressData serverAddressData = new ServerAddressData(urlFromBase64, 11, -1);
        ServerAddressData serverAddressData2 = new ServerAddressData(urlFromBase642, 11, -2);
        arrayList.add(serverAddressData);
        arrayList.add(serverAddressData2);
        return arrayList;
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public ServerAddressData getHumanLogUrl() {
        return new ServerAddressData(getUrlFromBase64("ZHVhbHN0YWNrLWNvbGxlY3Rpb24uc2F1LWxpZ2h0LWVkZ2UuY29t"), 11, -1);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public ServerAddressData getHumanStatsUrl() {
        return new ServerAddressData(getUrlFromBase64("ZHVhbHN0YWNrLXN0YXRzLnNhdS1saWdodC1lZGdlLmNvbQ=="), 11, -1);
    }

    @Override // io.rong.imlib.url.AbstructUrlProfile
    public List<String> getHumanCloudConfigUrlList() {
        String urlFromBase64 = getUrlFromBase64("ZHVhbHN0YWNrLWNsb3VkY29udHJvbC5zYXUtbGlnaHQtZWRnZS5jb20=");
        ArrayList arrayList = new ArrayList();
        arrayList.add(urlFromBase64);
        return arrayList;
    }
}

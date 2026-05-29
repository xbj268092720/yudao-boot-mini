package io.rong.imlib.url;

import android.text.TextUtils;
import com.alipay.sdk.m.y.l;
import io.rong.imlib.NativeClient;
import io.rong.imlib.RongCoreClientImpl;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.model.InitOption;
import io.rong.imlib.navigation.NavigationConstant;
import io.rong.imlib.navigation.ServerAddressData;
import io.rong.imlib.navigation.TokenParser;
import io.rong.libcore.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class URLCenter {
    private String imToken;
    private AbstructUrlProfile innerProfile = new BJUrlProfile();
    private final ManualProfile manualProfile = new ManualProfile();
    private InitOption.AreaCode mAreaCode = InitOption.AreaCode.BJ;
    private final TokenParser tokenParser = new TokenParser();

    public synchronized void updateIntiOption(InitOption option) {
        genInnerProfile(option);
        genManualProfile(option);
    }

    public void updateIMToken(String token) {
        this.imToken = token;
    }

    public InitOption.AreaCode getAreaCode() {
        if (this.mAreaCode == null) {
            this.mAreaCode = InitOption.AreaCode.BJ;
        }
        return this.mAreaCode;
    }

    public synchronized void updateAreaCode(InitOption.AreaCode newAreaCode) {
        if (getAreaCode().equals(newAreaCode)) {
            return;
        }
        this.mAreaCode = newAreaCode;
        genInnerProfile(new InitOption.Builder().setAreaCode(newAreaCode).build());
    }

    public synchronized List<String> getNaviUrlList() {
        List<ServerAddressData> naviListFromToken;
        List<ServerAddressData> humanNaviUrlList;
        List<ServerAddressData> naviDataList;
        naviListFromToken = getNaviListFromToken();
        if (this.manualProfile.getHumanNaviUrlList() != null && this.manualProfile.getHumanNaviUrlList().size() > 0) {
            humanNaviUrlList = this.manualProfile.getHumanNaviUrlList();
        } else {
            humanNaviUrlList = this.innerProfile.getHumanNaviUrlList();
        }
        Iterator<ServerAddressData> it = humanNaviUrlList.iterator();
        while (it.hasNext()) {
            naviListFromToken.add(it.next());
        }
        StaticConfig staticConfig = StaticConfigManager.getInstance().getStaticConfig();
        if (staticConfig.getAreaCode() == this.mAreaCode.getValue() && (naviDataList = staticConfig.getNaviDataList()) != null && naviDataList.size() > 0) {
            naviListFromToken.addAll(naviDataList);
        }
        return getSortedUrlList(formatNaviUrlList(naviListFromToken));
    }

    public synchronized List<String> getLogUrlList() {
        ArrayList arrayList;
        List<ServerAddressData> logDataList;
        List<ServerAddressData> logAddressDataFromNavi = getLogAddressDataFromNavi();
        ServerAddressData humanLogUrl = this.manualProfile.getHumanLogUrl();
        ServerAddressData humanLogUrl2 = this.innerProfile.getHumanLogUrl();
        List<ServerAddressData> arrayList2 = new ArrayList<>(logAddressDataFromNavi);
        arrayList2.add(humanLogUrl);
        arrayList2.add(humanLogUrl2);
        StaticConfig staticConfig = StaticConfigManager.getInstance().getStaticConfig();
        if (staticConfig.getAreaCode() == this.mAreaCode.getValue() && (logDataList = staticConfig.getLogDataList()) != null && logDataList.size() > 0) {
            arrayList2.addAll(logDataList);
        }
        List<ServerAddressData> sortedList = getSortedList(arrayList2);
        arrayList = new ArrayList();
        for (ServerAddressData serverAddressData : getSortedList(sortedList)) {
            if (!TextUtils.isEmpty(serverAddressData.addr)) {
                arrayList.add(NetUtils.formatServerAddress(serverAddressData.addr, ""));
            }
        }
        return arrayList;
    }

    public synchronized List<String> getStatsUrlList() {
        ArrayList arrayList;
        String str;
        List<ServerAddressData> activeDataList;
        List<ServerAddressData> statsAddressDataFromNavi = getStatsAddressDataFromNavi();
        ServerAddressData humanStatsUrl = this.manualProfile.getHumanStatsUrl();
        ServerAddressData gradleStatsAddressData = getGradleStatsAddressData();
        ServerAddressData humanStatsUrl2 = this.innerProfile.getHumanStatsUrl();
        List<ServerAddressData> arrayList2 = new ArrayList<>(statsAddressDataFromNavi);
        arrayList2.add(humanStatsUrl);
        if (!arrayList2.contains(gradleStatsAddressData)) {
            arrayList2.add(gradleStatsAddressData);
        }
        if (!arrayList2.contains(humanStatsUrl2)) {
            arrayList2.add(humanStatsUrl2);
        }
        StaticConfig staticConfig = StaticConfigManager.getInstance().getStaticConfig();
        if (staticConfig.getAreaCode() == this.mAreaCode.getValue() && (activeDataList = staticConfig.getActiveDataList()) != null && activeDataList.size() > 0) {
            arrayList2.addAll(activeDataList);
        }
        List<ServerAddressData> sortedList = getSortedList(arrayList2);
        arrayList = new ArrayList();
        for (ServerAddressData serverAddressData : sortedList) {
            if (!TextUtils.isEmpty(serverAddressData.addr)) {
                String serverAddress = NetUtils.formatServerAddress(serverAddressData.addr, "");
                if (serverAddress.endsWith("/")) {
                    str = serverAddress + "active.json";
                } else {
                    str = serverAddress + "/active.json";
                }
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public synchronized String getManualNaviString() {
        List<ServerAddressData> humanNaviUrlList = this.manualProfile.getHumanNaviUrlList();
        if (humanNaviUrlList.isEmpty()) {
            return "";
        }
        return humanNaviUrlList.get(0).addr;
    }

    public synchronized String getNaviUrlListString() {
        List<String> naviUrlList = getNaviUrlList();
        if (naviUrlList.isEmpty()) {
            return "";
        }
        return naviUrlList.get(0);
    }

    public synchronized List<String> getCouldConfigUrlList() {
        return this.innerProfile.getHumanCloudConfigUrlList();
    }

    public static List<String> getDefaultNaviListFromAreaCode(InitOption.AreaCode areaCode) {
        List<ServerAddressData> humanNaviUrlList;
        if (areaCode == null) {
            areaCode = InitOption.AreaCode.BJ;
        }
        if (InitOption.AreaCode.SG == areaCode) {
            humanNaviUrlList = new SGUrlProfile().getHumanNaviUrlList();
        } else if (InitOption.AreaCode.NA == areaCode) {
            humanNaviUrlList = new NAUrlProfile().getHumanNaviUrlList();
        } else if (InitOption.AreaCode.SG_B == areaCode || InitOption.AreaCode.SG_A == areaCode) {
            humanNaviUrlList = new SGAwsUrlProfile().getHumanNaviUrlList();
        } else if (InitOption.AreaCode.SA == areaCode) {
            humanNaviUrlList = new SAUrlProfile().getHumanNaviUrlList();
        } else if (InitOption.AreaCode.OM == areaCode) {
            humanNaviUrlList = new OMUrlProfile().getHumanNaviUrlList();
        } else {
            humanNaviUrlList = new BJUrlProfile().getHumanNaviUrlList();
        }
        if (humanNaviUrlList == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ServerAddressData serverAddressData : humanNaviUrlList) {
            if (serverAddressData != null && !TextUtils.isEmpty(serverAddressData.addr)) {
                arrayList.add(serverAddressData.addr);
            }
        }
        return arrayList;
    }

    private void genInnerProfile(InitOption option) {
        InitOption.AreaCode areaCode;
        if (RongCoreClientImpl.isPrivateSDK()) {
            this.innerProfile = new PrivateUrlProfile();
            return;
        }
        if (option == null) {
            areaCode = InitOption.AreaCode.BJ;
        } else {
            areaCode = option.getAreaCode();
        }
        if (InitOption.AreaCode.SG == areaCode) {
            this.innerProfile = new SGUrlProfile();
        } else if (InitOption.AreaCode.NA == areaCode) {
            this.innerProfile = new NAUrlProfile();
        } else if (InitOption.AreaCode.SG_B == areaCode || InitOption.AreaCode.SG_A == areaCode) {
            this.innerProfile = new SGAwsUrlProfile();
        } else if (InitOption.AreaCode.SA == areaCode) {
            this.innerProfile = new SAUrlProfile();
        } else if (InitOption.AreaCode.OM == areaCode) {
            this.innerProfile = new OMUrlProfile();
        } else {
            this.innerProfile = new BJUrlProfile();
        }
        this.mAreaCode = areaCode;
    }

    private void genManualProfile(InitOption option) {
        if (option == null) {
            return;
        }
        this.manualProfile.setNaviUrlList(getManaualNaviList(option.getNaviServer()));
        this.manualProfile.setStatsUrl(option.getStatisticServer());
        this.manualProfile.setLogUrl(option.getLogServer());
    }

    protected synchronized boolean hasManualProfile() {
        return !this.manualProfile.getHumanNaviUrlList().isEmpty();
    }

    private List<String> getManaualNaviList(String manaualNavUrl) {
        if (TextUtils.isEmpty(manaualNavUrl)) {
            return new ArrayList();
        }
        List<String> listServerStringToFormatList = NetUtils.serverStringToFormatList(manaualNavUrl, l.b, "");
        ArrayList arrayList = new ArrayList();
        for (String str : listServerStringToFormatList) {
            if (NetUtils.isLegalServer(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private List<ServerAddressData> getNaviListFromToken() {
        if (this.imToken == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        List<String> naviFromToken = this.tokenParser.getNaviFromToken(this.imToken);
        int size = naviFromToken.size();
        for (int i = size - 1; i >= 0; i--) {
            arrayList.add(new ServerAddressData(naviFromToken.get(i), 11, (size - i) + 201));
        }
        return arrayList;
    }

    private List<ServerAddressData> formatNaviUrlList(final List<ServerAddressData> naviList) {
        ArrayList arrayList = new ArrayList();
        if (naviList != null && naviList.size() > 0) {
            for (ServerAddressData serverAddressData : naviList) {
                String oneNaviUrl = formatOneNaviUrl(serverAddressData.addr);
                if (!TextUtils.isEmpty(oneNaviUrl)) {
                    serverAddressData.addr = oneNaviUrl;
                    arrayList.add(serverAddressData);
                }
            }
        }
        return arrayList;
    }

    private String formatOneNaviUrl(final String naviUrl) {
        if (TextUtils.isEmpty(naviUrl)) {
            return "";
        }
        String serverAddress = NetUtils.formatServerAddress(naviUrl, "");
        String naviSuffix = getNaviSuffix();
        return serverAddress.contains(naviSuffix) ? serverAddress : serverAddress + naviSuffix;
    }

    private String getNaviSuffix() {
        return NavigationConstant.getNaviSuffix();
    }

    private List<ServerAddressData> getLogAddressDataFromNavi() {
        List<ServerAddressData> uploadLogConfigAddressDataList = NativeClient.getInstance().getUploadLogConfigAddressDataList();
        return uploadLogConfigAddressDataList.isEmpty() ? NativeClient.getInstance().getLogAddressDataFromNaviCache() : uploadLogConfigAddressDataList;
    }

    private List<ServerAddressData> getStatsAddressDataFromNavi() {
        return NativeClient.getInstance().getStatsAddressDataList();
    }

    private ServerAddressData getGradleStatsAddressData() {
        ServerAddressData serverAddressDataEmptyData = ServerAddressData.emptyData();
        serverAddressDataEmptyData.addr = BuildConfig.IMSDK_STATS_SERVER;
        return serverAddressDataEmptyData;
    }

    private List<String> getSortedUrlList(final List<ServerAddressData> list) {
        List<ServerAddressData> sortedList = getSortedList(list);
        if (sortedList == null || sortedList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ServerAddressData serverAddressData : sortedList) {
            if (serverAddressData != null && !TextUtils.isEmpty(serverAddressData.addr)) {
                arrayList.add(serverAddressData.addr);
            }
        }
        return arrayList;
    }

    private List<ServerAddressData> getSortedList(final List<ServerAddressData> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ServerAddressData serverAddressData : list) {
            if (serverAddressData != null && !TextUtils.isEmpty(serverAddressData.addr)) {
                arrayList.add(serverAddressData);
            }
        }
        Collections.sort(arrayList, new Comparator<ServerAddressData>() { // from class: io.rong.imlib.url.URLCenter.1
            @Override // java.util.Comparator
            public int compare(ServerAddressData o1, ServerAddressData o2) {
                if (o1.weight == o2.weight) {
                    return 0;
                }
                return o1.weight < o2.weight ? 1 : -1;
            }
        });
        return arrayList;
    }
}

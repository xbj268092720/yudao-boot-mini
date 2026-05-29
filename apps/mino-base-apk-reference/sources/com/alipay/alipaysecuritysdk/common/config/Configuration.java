package com.alipay.alipaysecuritysdk.common.config;

import com.alipay.alipaysecuritysdk.common.encode.Base64Encode;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Configuration {
    public static final int ENV_MODE_DAILY = 3;
    public static final int ENV_MODE_DEV = 4;
    public static final int ENV_MODE_ONLINE = 0;
    public static final int ENV_MODE_PRE = 1;
    public static final int ENV_MODE_SIT = 2;
    public int envMode;
    public String gateway;
    public Map<String, String> headers;
    public Locale locale;
    public boolean needUmid;
    public String secret;

    public static Configuration createConfiguration(String str, int i) {
        return createConfiguration(Locale.Custom, str, i, null, false, "1");
    }

    public static Configuration getConfiguration(Locale locale, int i) {
        Locale locale2 = Locale.TinyAppCloud;
        if (locale2 == locale) {
            HashMap map = new HashMap();
            map.put("x-webgw-version", "2.0");
            map.put("x-webgw-appId", "180020010001256738");
            return createConfiguration(locale2, i == 0 ? "https://twebgwnet.alipay.com/ttscenter/tscenter/report" : "https://twebgwnet.run.alipay.net/ttscenter/tscenter/report", i, map, false, "1");
        }
        Locale locale3 = Locale.FinTech;
        if (locale3 == locale) {
            HashMap map2 = new HashMap();
            map2.put("operationType", "com.alipay.tscentercore.device.report");
            map2.put("appid", "34CC82C071411");
            if (i == 0) {
                map2.put("workspaceid", "prod");
            } else {
                map2.put("workspaceid", "staging");
            }
            map2.put("gwType", "1");
            return createConfiguration(locale3, "https://mgw.mpaas.cn-hangzhou.aliyuncs.com", i, map2, false, "1");
        }
        Locale locale4 = Locale.China;
        if (locale4 == locale) {
            if (i == 0) {
                return createConfiguration(locale4, "https://mobilegw.alipay.com/mgw.htm", i, null, false, "1");
            }
            if (i == 1) {
                return createConfiguration(locale4, "https://mobilegwpre.alipay.com/mgw.htm", i, null, false, "1");
            }
            if (i == 3) {
                return createConfiguration(locale4, "http://mobilegw.stable.alipay.net/mgw.htm", i, null, false, "1");
            }
            if (i == 2) {
                return createConfiguration(locale4, "http://mobilegw-eu95-1.rz00a.test.alipay.net/mgw.htm", i, null, false, "1");
            }
            if (i == 4) {
                return createConfiguration(locale4, "http://mobilegw.aaa.alipay.net/mgw.htm", i, null, false, "1");
            }
        }
        Locale locale5 = Locale.America;
        if (locale5 == locale) {
            if (i == 0) {
                return createConfiguration(locale5, "https://iclientgw.alipay.com/igw.htm", i, null, false, "1");
            }
            if (i == 1) {
                return createConfiguration(locale5, "https://iclientgwpre.alipay.com/imgw.htm", i, null, false, "1");
            }
            if (i == 2) {
                return createConfiguration(locale5, "https://iclientgw.test.alipay.net/imgw.htm", i, null, false, "1");
            }
            if (i == 3) {
                return createConfiguration(locale5, "https://iclientgw.stable.alipay.net/imgw.htm", i, null, false, "1");
            }
            if (i == 4) {
                return createConfiguration(locale5, "http://iclientgw-d9767.alipay.net/imgw.htm", i, null, false, null);
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale6 = Locale.Singapore;
        if (locale6 == locale) {
            if (i == 0) {
                return createConfiguration(locale6, "https://iclientgw-sea.alipay.com/imgw.htm", i, null, false, "1");
            }
            if (i == 1) {
                return createConfiguration(locale6, "https://imgs-sea-pre.alipay.com/imgw.htm", i, null, false, "1");
            }
            if (i == 2) {
                return createConfiguration(locale5, "https://iclientgw.test.alipay.net/imgw.htm", i, null, false, "1");
            }
            if (i == 3) {
                return createConfiguration(locale5, "https://iclientgw.stable.alipay.net/imgw.htm", i, null, false, "1");
            }
            if (i == 4) {
                return createConfiguration(locale6, "http://iclientgw-d9767.alipay.net/imgw.htm", i, null, false, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale7 = Locale.Indonesia;
        if (locale7 == locale) {
            HashMap map3 = new HashMap();
            if (i == 0) {
                map3.put("workspaceid", "prod");
                map3.put("appid", "34CC82C280902");
                return createConfiguration(locale7, "https://mgs-gw.saas.dana.id/mgw.htm", i, map3, false, "1");
            }
            if (i == 1) {
                map3.put("workspaceid", "pre");
                map3.put("appid", "34CC82C280902");
                return createConfiguration(locale7, "https://mgs-gw.saas.dana.id/mgw.htm", i, map3, false, "1");
            }
            if (i != 4) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
            map3.put("workspaceid", "dev");
            map3.put("appid", "34CC82C091732");
            return createConfiguration(locale7, "https://mgs-gw.saas.dana.id/mgw.htm", i, map3, false, "1");
        }
        Locale locale8 = Locale.Malaysia;
        if (locale8 == locale) {
            HashMap map4 = new HashMap();
            if (i == 0) {
                map4.put("workspaceid", "PROD");
                map4.put("appid", "34CC82C012158");
                return createConfiguration(locale8, "https://mpaasgw.tngdigital.com.my/mgw.htm", i, map4, false, "1");
            }
            if (i == 1) {
                map4.put("workspaceid", "PRE");
                map4.put("appid", "34CC82C012158");
                return createConfiguration(locale8, "https://mpaasgw.tngdigital.com.my/mgw.htm", i, map4, false, "1");
            }
            if (i != 4) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
            map4.put("workspaceid", "malaysia");
            map4.put("appid", "34CC82C091732");
            try {
                return createConfiguration(locale8, new String(Base64Encode.decode("aHR0cDovLzExLjE2Mi4yMzYuMjQxL21ndy5odG0=")), i, map4, false, "1");
            } catch (Exception unused) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
        }
        Locale locale9 = Locale.XingHui;
        if (locale9 == locale) {
            HashMap map5 = new HashMap();
            if (i == 0) {
                map5.put("workspaceid", "prod");
                map5.put("appid", "34CC82C211420");
                return createConfiguration(locale9, "https://xhmpaasgw.mybank.cn/mgw.htm", i, map5, false, "1");
            }
            if (i == 1) {
                map5.put("workspaceid", "pre");
                map5.put("appid", "34CC82C211420");
                try {
                    return createConfiguration(locale9, new String(Base64Encode.decode("aHR0cDovLzExMC43Ni41OC40OS9tZ3cuaHRt")), i, map5, false, "1");
                } catch (Exception unused2) {
                    throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
                }
            }
            if (i != 4) {
                throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
            }
            map5.put("workspaceid", "dev");
            map5.put("appid", "34CC82C231735");
            return createConfiguration(locale9, "http://mpaasgw.58cloud.alipay.net/mgw.htm", i, map5, false, "1");
        }
        Locale locale10 = Locale.Ebuckler;
        if (locale10 == locale) {
            HashMap map6 = new HashMap();
            if (i == 0) {
                return createConfiguration(locale10, "https://mobileapi.ebuckler.com/mgw.htm", i, map6, false, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale11 = Locale.DefaultSeaIpay;
        if (locale11 == locale) {
            if (i == 0) {
                return createConfiguration(locale11, "https://irisk-sea.alipay.com/idevice/igw.htm", i, null, true, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale12 = Locale.VietnamIpay;
        if (locale12 == locale) {
            if (i == 0) {
                return createConfiguration(locale12, "https://irisk-vn-l.alipay.com/idevice/igw.htm", i, null, true, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale13 = Locale.IndonesiaIpay;
        if (locale13 == locale) {
            if (i == 0) {
                return createConfiguration(locale13, "https://irisk-id-l.alipay.com/idevice/igw.htm", i, null, true, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale14 = Locale.MalaysiaIpay;
        if (locale14 == locale) {
            if (i == 0) {
                return createConfiguration(locale14, "https://irisk-my-l.alipay.com/idevice/igw.htm", i, null, true, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale15 = Locale.SingaporeIpay;
        if (locale15 == locale) {
            if (i == 0) {
                return createConfiguration(locale15, "https://irisk-sg-l.alipay.com/idevice/igw.htm", i, null, true, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale16 = Locale.ThailandIpay;
        if (locale16 == locale) {
            if (i == 0) {
                return createConfiguration(locale16, "https://irisk-th-l.alipay.com/idevice/igw.htm", i, null, true, "1");
            }
            throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
        }
        Locale locale17 = Locale.PhilippinesIpay;
        if (locale17 != locale) {
            throw new IllegalArgumentException("input locale not supporting it, please invoke Configuration.createConfiguration()");
        }
        if (i == 0) {
            return createConfiguration(locale17, "https://irisk-ph-l.alipay.com/idevice/igw.htm", i, null, true, "1");
        }
        throw new IllegalArgumentException("input env mode not supporting it, please invoke Configuration.createConfiguration()");
    }

    public static Configuration createConfiguration(String str, int i, Map<String, String> map, boolean z, String str2) {
        return createConfiguration(Locale.Custom, str, i, map, z, str2);
    }

    private static Configuration createConfiguration(Locale locale, String str, int i, Map<String, String> map, boolean z, String str2) {
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        configuration.gateway = str;
        configuration.headers = map;
        configuration.needUmid = z;
        configuration.secret = str2;
        configuration.envMode = i;
        return configuration;
    }
}

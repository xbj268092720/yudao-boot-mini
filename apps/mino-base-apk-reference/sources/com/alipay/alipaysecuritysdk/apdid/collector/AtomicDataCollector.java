package com.alipay.alipaysecuritysdk.apdid.collector;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.alipay.alipaysecuritysdk.modules.x.b0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class AtomicDataCollector {
    private static final Map<Integer, c> COLLECTOR_MAPS;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b implements c {
        private static final /* synthetic */ b[] $VALUES;
        public static final b AIRPLANEMODE;
        public static final b APP_VERSION;
        public static final b BATTER_LEVEL;
        public static final b BATTER_STATUS;
        public static final b BOARD;
        public static final b DTXAPP;
        public static final b DTXINSTALLEDAPP;
        public static final b DTXUSEDAPP;
        public static final b ICCID;
        public static final b MODEL;
        public static final b OS_VERSION;
        public static final b PKG;
        public static final b RAMSIZE;
        public static final b ROMSIZE;
        public static final b SDCARDSIEZE;
        public static final b SDK;
        public static final b SYSTEM_BOOT_TIME_LENGTH;
        public static final b TAGS;
        public static final b USERID;
        public static final b VERSION_INCREMENTAL;
        public static final b WIFIBSSID;
        public static final b ZENMODE;
        private final String desc;
        private final int index;

        public enum a extends b {
            public a(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                return String.valueOf(com.alipay.alipaysecuritysdk.modules.x.c.l());
            }
        }

        /* renamed from: com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector$b$b, reason: collision with other inner class name */
        public enum C0004b extends b {
            public C0004b(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                if (context == null) {
                    z.a.e("SEC_SDK-tool", "context is null in " + name() + " get data");
                    return "";
                }
                try {
                    com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                    return com.alipay.alipaysecuritysdk.modules.x.c.b(context);
                } catch (Throwable unused) {
                    z.a.e("SEC_SDK-tool", "Get battery status failed.");
                    return "";
                }
            }
        }

        public enum c extends b {
            public c(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                try {
                    if (context != null) {
                        com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                        return com.alipay.alipaysecuritysdk.modules.x.c.b(context);
                    }
                    z.a.e("SEC_SDK-tool", "context is null in " + name() + " get data");
                    return "";
                } catch (Throwable unused) {
                    z.a.e("SEC_SDK-tool", "Get battery level failed.");
                    return "";
                }
            }
        }

        public enum d extends b {
            public d(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                String str = b0.b().d;
                return str == null ? "" : str;
            }
        }

        public enum e extends b {
            public e(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                if (context == null) {
                    z.a.e("SEC_SDK-tool", "context is null in " + name() + " get data");
                    return "";
                }
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                com.alipay.alipaysecuritysdk.modules.x.c cVar2 = com.alipay.alipaysecuritysdk.modules.x.c.a;
                return "";
            }
        }

        public enum f extends b {
            public f(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                return String.valueOf(com.alipay.alipaysecuritysdk.modules.x.c.i());
            }
        }

        public enum g extends b {
            public g(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                return String.valueOf(com.alipay.alipaysecuritysdk.modules.x.c.m());
            }
        }

        public enum h extends b {
            public h(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                return String.valueOf(com.alipay.alipaysecuritysdk.modules.x.c.j());
            }
        }

        public enum i extends b {
            public i(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                return com.alipay.alipaysecuritysdk.modules.x.c.a(context);
            }
        }

        public enum j extends b {
            public j(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) throws Settings.SettingNotFoundException {
                int i;
                com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                com.alipay.alipaysecuritysdk.modules.x.c cVar2 = com.alipay.alipaysecuritysdk.modules.x.c.a;
                try {
                    i = Settings.Global.getInt(context.getContentResolver(), "zen_mode");
                } catch (Exception unused) {
                    i = 0;
                }
                return String.valueOf(i);
            }
        }

        public enum k extends b {
            public k(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                if (context != null) {
                    return context.getPackageName();
                }
                z.a.e("SEC_SDK-tool", "context is null in " + name() + " get data");
                return "";
            }
        }

        public enum l extends b {
            public l(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return "";
            }
        }

        public enum m extends b {
            public m(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return "";
            }
        }

        public enum n extends b {
            public n(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return "";
            }
        }

        public enum o extends b {
            public o(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                if (context != null) {
                    return com.alipay.alipaysecuritysdk.modules.x.h.a(context);
                }
                z.a.e("SEC_SDK-tool", "context is null in " + name() + " get data");
                return "";
            }
        }

        public enum p extends b {
            public p(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return Build.VERSION.RELEASE;
            }
        }

        public enum q extends b {
            public q(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return Build.BRAND;
            }
        }

        public enum r extends b {
            public r(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return Build.VERSION.INCREMENTAL;
            }
        }

        public enum s extends b {
            public s(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return Build.MODEL;
            }
        }

        public enum t extends b {
            public t(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return Build.VERSION.SDK;
            }
        }

        public enum u extends b {
            public u(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                return Build.TAGS;
            }
        }

        public enum v extends b {
            public v(String str, int i, int i2, String str2) {
                super(str, i, i2, str2);
            }

            @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.b, com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
            public String getData(Context context) {
                if (context != null) {
                    com.alipay.alipaysecuritysdk.modules.x.c cVar = com.alipay.alipaysecuritysdk.modules.x.c.a;
                    return com.alipay.alipaysecuritysdk.modules.x.h.b("");
                }
                z.a.e("SEC_SDK-tool", "context is null in " + name() + " get data");
                return "";
            }
        }

        static {
            k kVar = new k("PKG", 0, 0, "AA1");
            PKG = kVar;
            o oVar = new o("APP_VERSION", 1, 1, "AA2");
            APP_VERSION = oVar;
            p pVar = new p("OS_VERSION", 2, 2, "AE12");
            OS_VERSION = pVar;
            q qVar = new q("BOARD", 3, 3, "AE5");
            BOARD = qVar;
            r rVar = new r("VERSION_INCREMENTAL", 4, 4, "AE8");
            VERSION_INCREMENTAL = rVar;
            s sVar = new s("MODEL", 5, 5, "AE10");
            MODEL = sVar;
            t tVar = new t("SDK", 6, 6, "AE13");
            SDK = tVar;
            u uVar = new u("TAGS", 7, 7, "AE14");
            TAGS = uVar;
            v vVar = new v("WIFIBSSID", 8, 8, "AL3");
            WIFIBSSID = vVar;
            a aVar = new a("SYSTEM_BOOT_TIME_LENGTH", 9, 9, "AD33");
            SYSTEM_BOOT_TIME_LENGTH = aVar;
            C0004b c0004b = new C0004b("BATTER_STATUS", 10, 10, "AD35");
            BATTER_STATUS = c0004b;
            c cVar = new c("BATTER_LEVEL", 11, 11, "AD35");
            BATTER_LEVEL = cVar;
            d dVar = new d("USERID", 12, 12, "AC5");
            USERID = dVar;
            e eVar = new e("ICCID", 13, 13, "AD9");
            ICCID = eVar;
            f fVar = new f("RAMSIZE", 14, 14, "AD14");
            RAMSIZE = fVar;
            g gVar = new g("ROMSIZE", 15, 15, "AD15");
            ROMSIZE = gVar;
            h hVar = new h("SDCARDSIEZE", 16, 16, "AD16");
            SDCARDSIEZE = hVar;
            i iVar = new i("AIRPLANEMODE", 17, 17, "AD39");
            AIRPLANEMODE = iVar;
            j jVar = new j("ZENMODE", 18, 18, "N/A");
            ZENMODE = jVar;
            l lVar = new l("DTXAPP", 19, 19, "N/A");
            DTXAPP = lVar;
            m mVar = new m("DTXINSTALLEDAPP", 20, 20, "N/A");
            DTXINSTALLEDAPP = mVar;
            n nVar = new n("DTXUSEDAPP", 21, 21, "N/A");
            DTXUSEDAPP = nVar;
            $VALUES = new b[]{kVar, oVar, pVar, qVar, rVar, sVar, tVar, uVar, vVar, aVar, c0004b, cVar, dVar, eVar, fVar, gVar, hVar, iVar, jVar, lVar, mVar, nVar};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @Override // com.alipay.alipaysecuritysdk.apdid.collector.AtomicDataCollector.c
        public abstract /* synthetic */ String getData(Context context);

        public String getDesc() {
            return this.desc;
        }

        public int getIndex() {
            return this.index;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "AtomicDataType{ name= " + name() + " index= " + getIndex() + " from= " + getDesc() + '}';
        }

        private b(String str, int i2, int i3, String str2) {
            this.index = i3;
            this.desc = str2;
        }
    }

    public interface c {
        String getData(Context context);
    }

    static {
        HashMap map = new HashMap();
        COLLECTOR_MAPS = map;
        map.put(0, b.PKG);
        map.put(1, b.APP_VERSION);
        map.put(2, b.OS_VERSION);
        map.put(3, b.BOARD);
        map.put(4, b.VERSION_INCREMENTAL);
        map.put(5, b.MODEL);
        map.put(6, b.SDK);
        map.put(7, b.TAGS);
        map.put(8, b.WIFIBSSID);
        map.put(9, b.SYSTEM_BOOT_TIME_LENGTH);
        map.put(10, b.BATTER_STATUS);
        map.put(11, b.BATTER_LEVEL);
        map.put(12, b.USERID);
        map.put(13, b.ICCID);
        map.put(14, b.RAMSIZE);
        map.put(15, b.ROMSIZE);
        map.put(16, b.SDCARDSIEZE);
        map.put(17, b.AIRPLANEMODE);
        map.put(18, b.ZENMODE);
        map.put(19, b.DTXAPP);
        map.put(20, b.DTXINSTALLEDAPP);
        map.put(21, b.DTXUSEDAPP);
    }

    public static String collectAtomicData(Context context, int i) {
        if (context == null) {
            return "";
        }
        try {
            c cVar = COLLECTOR_MAPS.get(Integer.valueOf(i));
            return cVar == null ? "" : cVar.getData(context);
        } catch (Throwable unused) {
            z.a.e("SEC_SDK-tool", "collectAtomicData error");
            return "";
        }
    }
}

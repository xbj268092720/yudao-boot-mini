package com.alipay.alipaysecuritysdk.modules.x;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ScpFrameworkConfig.java */
/* loaded from: classes.dex */
public class c1 {
    public static volatile c1 a;
    public a b = new a(this);

    /* compiled from: ScpFrameworkConfig.java */
    public class a {
        public Map<String, Map<String, Integer>> c;
        public boolean a = false;
        public double b = 0.0d;
        public AtomicBoolean d = new AtomicBoolean(false);

        public a(c1 c1Var) {
        }
    }

    public void a() {
        a aVar = this.b;
        synchronized (aVar) {
            String globalSwitch = GlobalConfig.getGlobalSwitch("scp_framework_options_switch");
            if (h.d(globalSwitch)) {
                z.a.e("SEC_SDK-scp", "failed, not found: options config");
            } else {
                if (aVar.d.get()) {
                    return;
                }
                try {
                    JSONObject object = JSON.parseObject(globalSwitch);
                    if (object == null) {
                        z.a.e("SEC_SDK-scp", "failed, parse options config error");
                    } else {
                        aVar.a = object.getIntValue("main") != 0;
                        aVar.b = object.getDoubleValue("track_rate");
                        JSONObject jSONObject = object.getJSONObject("sync");
                        if (jSONObject != null) {
                            aVar.c = new HashMap();
                            for (String str : jSONObject.keySet()) {
                                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                                if (jSONObject2 != null) {
                                    HashMap map = new HashMap();
                                    for (String str2 : jSONObject2.keySet()) {
                                        map.put(str2, Integer.valueOf(jSONObject2.getIntValue(str2)));
                                    }
                                    aVar.c.put(str, map);
                                }
                            }
                        }
                        aVar.d.set(true);
                        String str3 = "parse options config success, main: " + aVar.a + ", track rate: " + aVar.b + ", sync protocols: " + JSON.toJSONString(aVar.c);
                    }
                } catch (Exception e) {
                    z.a.e("SEC_SDK-scp", "failed, parse options config exception: ", e);
                }
            }
        }
    }
}

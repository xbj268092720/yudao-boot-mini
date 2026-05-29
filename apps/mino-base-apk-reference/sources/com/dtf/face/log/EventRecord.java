package com.dtf.face.log;

import androidx.core.app.NotificationCompat;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.RecordBase;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class EventRecord extends RecordBase {
    private SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");

    public EventRecord() {
        setMagic("D-VM");
        setLogTime(this.simpleDateFormat.format(new Date()));
        setClientId(ToygerConfig.getInstance().isAntDigital() ? "8FA6890301632_ANDROID-prod" : "C321516081430_Android_product");
        setClientVersion(ToygerConst.TOYGER_SDK_VERSION);
        setLogVersion("2");
        setActionId(NotificationCompat.CATEGORY_EVENT);
        setBizType(ToygerConfig.getInstance().isAntDigital() ? "FinTechFaceVerify" : "u");
        setLogType(DynamicModel.KEY_ABBR_DYNAMIC_CMD);
        setAppId("20200210");
    }
}

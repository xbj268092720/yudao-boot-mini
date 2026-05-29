package io.rong.imlib.stats.model;

import android.text.TextUtils;
import io.rong.rtslog.RtsLogConst;
import java.util.UUID;

/* loaded from: classes3.dex */
public class ConnectStatsOption {
    private int retryCount;
    private int rsn;
    private String uuid;

    public String getUuid() {
        return this.uuid;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public int getRsn() {
        return this.rsn;
    }

    public ConnectStatsOption() {
        checkUuidNull();
    }

    public void update(int rsn) {
        updateRsn(rsn);
        this.retryCount++;
    }

    public void reset() {
        this.retryCount = -1;
        genUuid();
    }

    public void updateRsn(int rsn) {
        checkUuidNull();
        this.rsn = rsn;
    }

    public String contextString() {
        checkUuidNull();
        return this.uuid + RtsLogConst.COMMA + this.retryCount + RtsLogConst.COMMA + this.rsn;
    }

    public void updateByStatsContextString(String context) {
        if (TextUtils.isEmpty(context)) {
            return;
        }
        String[] strArrSplit = context.split(RtsLogConst.COMMA);
        if (strArrSplit.length < ConnectStatsContext.getAllIndexLength()) {
            return;
        }
        this.uuid = strArrSplit[ConnectStatsContext.INDEX_UUID.getValue()];
        try {
            this.retryCount = Integer.parseInt(strArrSplit[ConnectStatsContext.INDEX_RETRY_COUNT.getValue()]);
            this.rsn = Integer.parseInt(strArrSplit[ConnectStatsContext.INDEX_REASON.getValue()]);
        } catch (NumberFormatException unused) {
        }
    }

    private void checkUuidNull() {
        if (this.uuid == null) {
            genUuid();
        }
    }

    private void genUuid() {
        this.uuid = UUID.randomUUID().toString().replace("-", "");
    }
}

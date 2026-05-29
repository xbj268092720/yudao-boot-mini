package com.alipay.alipaysecuritysdk.rds.v2.model;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.modules.x.h;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient;
import com.alipay.alipaysecuritysdk.rds.v2.model.action.ActionControlClickNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.action.ActionEditTextInputNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.action.ActionFocusChangeNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.action.ActionNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.action.ActionPageNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.action.ActionScreenTouchNodeModel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UaNodeModel extends BaseNodeModel {
    private static final String CTRL_TYPE = "0";
    private static final String GLOBAL_TYPE = "2";
    private static final String PAGE_TYPE = "1";
    public static final String[] mapKeys = {DynamicModel.KEY_ABBR_DYNAMIC_TRACE, "num", "action"};
    private ActionNodeModel actions;
    private BaseNodeModel currentAction;
    private Map<String, Object> map;
    private AtomicInteger num;
    private AtomicInteger seq;
    private long timestamp;

    public UaNodeModel(Context context) {
        this();
        this.actions = new ActionNodeModel(context);
        this.map.put(DynamicModel.KEY_ABBR_DYNAMIC_TRACE, String.valueOf(this.timestamp));
        this.map.put("num", String.valueOf(this.num));
        this.map.put("action", this.actions);
    }

    private String getUserBehaviorType(String str, String str2) {
        return h.d(str) ? "2" : h.d(str2) ? "1" : "0";
    }

    public synchronized void onControlClick(String str, String str2) {
        String userBehaviorType = getUserBehaviorType(str, str2);
        this.num.incrementAndGet();
        BaseNodeModel baseNodeModel = this.currentAction;
        if (baseNodeModel == null) {
            return;
        }
        if (baseNodeModel == null || !(baseNodeModel instanceof ActionControlClickNodeModel)) {
            ActionControlClickNodeModel actionControlClickNodeModel = new ActionControlClickNodeModel(str, str2, userBehaviorType, this.seq.incrementAndGet());
            actionControlClickNodeModel.addData();
            this.actions.addAction(actionControlClickNodeModel);
            this.currentAction = actionControlClickNodeModel;
        } else {
            this.actions.updateLastAction(1, "", false, 0.0d, 0.0d);
        }
    }

    public synchronized void onFocusChange(String str, String str2, boolean z) {
        String userBehaviorType = getUserBehaviorType(str, str2);
        this.num.incrementAndGet();
        BaseNodeModel baseNodeModel = this.currentAction;
        if (baseNodeModel == null) {
            return;
        }
        if (baseNodeModel instanceof ActionFocusChangeNodeModel) {
            this.actions.updateLastAction(1, "", z, 0.0d, 0.0d);
        } else {
            ActionFocusChangeNodeModel actionFocusChangeNodeModel = new ActionFocusChangeNodeModel(str, str2, userBehaviorType, this.seq.incrementAndGet());
            actionFocusChangeNodeModel.addData(z);
            this.actions.addAction(actionFocusChangeNodeModel);
            this.currentAction = actionFocusChangeNodeModel;
        }
    }

    public synchronized void onKeyDown(String str, String str2, String str3) {
        String userBehaviorType = getUserBehaviorType(str, str2);
        this.num.incrementAndGet();
        BaseNodeModel baseNodeModel = this.currentAction;
        if (baseNodeModel == null) {
            return;
        }
        if (baseNodeModel instanceof ActionEditTextInputNodeModel) {
            this.actions.updateLastAction(1, str3, false, 0.0d, 0.0d);
        } else {
            ActionEditTextInputNodeModel actionEditTextInputNodeModel = new ActionEditTextInputNodeModel(str, str2, userBehaviorType, this.seq.incrementAndGet());
            actionEditTextInputNodeModel.addData(str3);
            this.actions.addAction(actionEditTextInputNodeModel);
            this.currentAction = actionEditTextInputNodeModel;
        }
    }

    public void onPage(String str, String str2) {
        this.num.incrementAndGet();
        ActionPageNodeModel actionPageNodeModel = new ActionPageNodeModel(str, "1", this.seq.incrementAndGet());
        actionPageNodeModel.addData(str2);
        this.actions.addAction(actionPageNodeModel);
        this.currentAction = actionPageNodeModel;
    }

    public void onPageEnd() {
        Integer numValueOf = Integer.valueOf(this.num.get());
        if (this.currentAction != null) {
            this.map.put("num", String.valueOf(numValueOf));
            this.currentAction = null;
        }
    }

    public void onTouchScreen(String str, String str2, double d, double d2) {
        String userBehaviorType = getUserBehaviorType(str, str2);
        this.num.incrementAndGet();
        BaseNodeModel baseNodeModel = this.currentAction;
        if (baseNodeModel == null) {
            return;
        }
        if (baseNodeModel instanceof ActionScreenTouchNodeModel) {
            this.actions.updateLastAction(1, "", false, d, d2);
            return;
        }
        ActionScreenTouchNodeModel actionScreenTouchNodeModel = new ActionScreenTouchNodeModel(str, str2, userBehaviorType, this.seq.incrementAndGet());
        actionScreenTouchNodeModel.addData(d, d2);
        this.actions.addAction(actionScreenTouchNodeModel);
        this.currentAction = actionScreenTouchNodeModel;
    }

    @Override // com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel
    public JSONObject buildJsonNode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : mapKeys) {
            Object obj = this.map.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e) {
                    if (RDSClient.isDebug()) {
                        e.toString();
                    }
                }
            } else if (obj != null && (obj instanceof BaseNodeModel)) {
                try {
                    jSONObject.put(str, ((BaseNodeModel) obj).buildJsonNode());
                } catch (JSONException e2) {
                    if (RDSClient.isDebug()) {
                        z.a.e("SEC_SDK-rds", e2);
                    }
                }
            }
        }
        return jSONObject;
    }

    private UaNodeModel() {
        this.map = new HashMap();
        this.timestamp = System.currentTimeMillis();
        this.num = new AtomicInteger(0);
        this.seq = new AtomicInteger(0);
        this.currentAction = null;
    }
}

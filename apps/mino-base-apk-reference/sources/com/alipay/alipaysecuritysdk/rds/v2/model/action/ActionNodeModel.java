package com.alipay.alipaysecuritysdk.rds.v2.model.action;

import android.content.Context;
import com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class ActionNodeModel extends BaseNodeModel {
    private List<BaseNodeModel> actions;

    public ActionNodeModel(Context context) {
        this();
    }

    public void addAction(BaseNodeModel baseNodeModel) {
        this.actions.add(baseNodeModel);
    }

    public synchronized void updateLastAction(int i, String str, boolean z, double d, double d2) {
        BaseNodeModel baseNodeModel = this.actions.get(r0.size() - 1);
        if (baseNodeModel instanceof ActionControlClickNodeModel) {
            ((ActionControlClickNodeModel) baseNodeModel).update(i);
        } else if (baseNodeModel instanceof ActionEditTextInputNodeModel) {
            ((ActionEditTextInputNodeModel) baseNodeModel).update(i, str);
        } else if (baseNodeModel instanceof ActionFocusChangeNodeModel) {
            ((ActionFocusChangeNodeModel) baseNodeModel).update(i, z);
        } else if (baseNodeModel instanceof ActionScreenTouchNodeModel) {
            ((ActionScreenTouchNodeModel) baseNodeModel).update(i, d, d2);
        }
        this.actions.set(r8.size() - 1, baseNodeModel);
    }

    private ActionNodeModel() {
        this.actions = new ArrayList();
    }

    @Override // com.alipay.alipaysecuritysdk.rds.v2.model.BaseNodeModel
    public JSONArray buildJsonNode() {
        JSONArray jSONArray = new JSONArray();
        if (this.actions.size() > 15) {
            List<BaseNodeModel> list = this.actions;
            this.actions = list.subList(list.size() - 15, this.actions.size());
        }
        for (BaseNodeModel baseNodeModel : this.actions) {
            if (baseNodeModel != null) {
                jSONArray.put(baseNodeModel.buildJsonNode());
            }
        }
        return jSONArray;
    }
}

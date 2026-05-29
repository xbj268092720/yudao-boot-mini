package com.dtf.face.config;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class WishConfig {
    public static final String WISH_MODE_CODE = "codeMode";
    public static final String WISH_MODE_QA = "qaMode";
    public static final String WISH_MODE_READ = "readMode";
    public static final String WISH_MODE_REGISTER = "registerMode";

    @JSONField(name = "ControlConfig")
    public ControlConfig controlConfig;

    @JSONField(name = "WishContent")
    public List<WishContent> wishContent;

    public static class ControlConfig {

        @JSONField(name = "screenEvidence")
        public boolean screenEvidence;
    }

    public static class WishContent {

        @JSONField(name = "content")
        public List<WishItem> content;

        @JSONField(name = "recognizeType")
        public String recognizeType;

        @JSONField(name = "recognizeTypeName")
        public String recognizeTypeName;
    }

    public static class WishItem {

        @JSONField(name = "answerTitle")
        public String answerTitle;

        @JSONField(name = "answerType")
        public String answerType;

        @JSONField(name = "question")
        public String question;

        @JSONField(name = "time")
        public int time;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static WishConfig parse(String str, String str2) {
        int size;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            WishConfig wishConfig = new WishConfig();
            ControlConfig controlConfig = (ControlConfig) JSONObject.parseObject(str2, ControlConfig.class);
            if (controlConfig != null) {
                wishConfig.controlConfig = controlConfig;
            }
            JSONArray array = JSONObject.parseArray(str);
            if (array != null && (size = array.size()) > 0) {
                wishConfig.wishContent = new ArrayList();
                for (int i = 0; i < size; i++) {
                    wishConfig.wishContent.add(JSONObject.parseObject(array.getString(i), WishContent.class));
                }
            }
            List<WishContent> list = wishConfig.wishContent;
            if (list != null) {
                if (list.size() > 0) {
                    return wishConfig;
                }
            }
            return null;
        } catch (Throwable unused) {
            return new WishConfig();
        }
    }
}

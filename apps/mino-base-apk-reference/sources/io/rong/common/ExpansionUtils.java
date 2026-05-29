package io.rong.common;

import android.text.TextUtils;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.model.Conversation;
import io.rong.imlib.model.Message;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class ExpansionUtils {
    private static final int EXPANSION_SINGLE_MAX_COUNT = 20;
    private static final String TAG = "ExpansionUtils";

    private ExpansionUtils() {
    }

    public static IRongCoreEnum.CoreErrorCode filterSendMessage(Message message) {
        Map<String, String> expansion = message.getExpansion();
        if (message.isCanIncludeExpansion()) {
            if (!Conversation.ConversationType.PRIVATE.equals(message.getConversationType()) && !Conversation.ConversationType.GROUP.equals(message.getConversationType()) && !Conversation.ConversationType.ULTRA_GROUP.equals(message.getConversationType())) {
                RLog.e(TAG, "filterSendMessage : only private or group support expansion!");
                return IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND;
            }
            if (judgeKVExceedLimit(expansion) || judgeExpansionExceedLimitSingleMsg(expansion)) {
                RLog.e(TAG, "filterSendMessage : key exceeds 32 bytes or value exceeds 64 bytes !");
                return IRongCoreEnum.CoreErrorCode.RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED;
            }
            if (!judgeKVIllegality(expansion)) {
                return null;
            }
            RLog.e(TAG, "filterSendMessage : key contains illegal characters!");
            return IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_EXPANSION;
        }
        if (expansion == null || expansion.size() <= 0) {
            return null;
        }
        RLog.e(TAG, "filterSendMessage : isCanIncludeExpansion is false, but expansion is not null!");
        return IRongCoreEnum.CoreErrorCode.RC_MESSAGE_CANT_EXPAND;
    }

    public static boolean judgeKVExceedLimit(Map<String, String> expansionDic) {
        if (expansionDic == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : expansionDic.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if ((!TextUtils.isEmpty(key) && key.length() > 32) || (!TextUtils.isEmpty(value) && value.length() > 4096)) {
                RLog.e(TAG, "key exceeds 32 bytes or value exceeds 64 bytes !");
                return true;
            }
        }
        return false;
    }

    public static boolean judgeKVIllegality(Map<String, String> expansionDic) {
        if (expansionDic == null) {
            return false;
        }
        Iterator<Map.Entry<String, String>> it = expansionDic.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getKey().matches("^[A-Za-z0-9+_=-]+$")) {
                RLog.e(TAG, "key contains illegal characters!");
                return true;
            }
        }
        return false;
    }

    private static boolean judgeExpansionExceedLimitSingleMsg(Map<String, String> expansion) {
        return expansion != null && expansion.size() > 20;
    }
}

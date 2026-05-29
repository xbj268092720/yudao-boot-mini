package io.rong.imlib;

import com.alipay.alipaysecuritysdk.common.exception.ErrorCode;
import io.rong.common.rlog.RLog;
import org.jmrtd.cbeff.ISO781611;
import org.jmrtd.lds.icao.DG11File;
import org.jmrtd.lds.icao.DG12File;

/* loaded from: classes2.dex */
public class IRongCoreEnum {
    public static final int SUCCESS_CODE = 0;

    public enum ConversationLoadMessageType {
        ALWAYS,
        ASK,
        ONLY_SUCCESS
    }

    enum ProcessModeEnum {
        AUTO,
        SINGLE,
        MULTI
    }

    public enum TimestampOrder {
        RC_TIMESTAMP_DESC,
        RC_TIMESTAMP_ASC
    }

    public enum ConnectionErrorCode {
        CLIENT_NOT_INIT(CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue()),
        IPC_DISCONNECT(CoreErrorCode.IPC_DISCONNECT.getValue()),
        RC_CONN_ID_REJECT(CoreErrorCode.RC_CONN_ID_REJECT.getValue()),
        RC_CONN_TOKEN_INCORRECT(CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue()),
        RC_CONN_NOT_AUTHRORIZED(CoreErrorCode.RC_CONN_NOT_AUTHRORIZED.getValue()),
        RC_CONN_PACKAGE_NAME_INVALID(CoreErrorCode.RC_CONN_PACKAGE_NAME_INVALID.getValue()),
        RC_CONN_APP_BLOCKED_OR_DELETED(CoreErrorCode.RC_CONN_APP_BLOCKED_OR_DELETED.getValue()),
        RC_CONN_USER_BLOCKED(CoreErrorCode.RC_CONN_USER_BLOCKED.getValue()),
        RC_DISCONN_KICK(CoreErrorCode.RC_DISCONN_KICK.getValue()),
        RC_CONN_OTHER_DEVICE_LOGIN(CoreErrorCode.RC_CONN_OTHER_DEVICE_LOGIN.getValue()),
        RC_CONN_APP_LICENSE_EXPIRED(CoreErrorCode.RC_CONN_APP_LICENSE_EXPIRED.getValue()),
        RC_CLIENT_NOT_INIT(CoreErrorCode.BIZ_ERROR_CLIENT_NOT_INIT.getValue()),
        RC_INVALID_PARAMETER(CoreErrorCode.PARAMETER_ERROR.getValue()),
        RC_INVALID_PARAMETER_CONNECTION_OPTION_NULL(CoreErrorCode.RC_INVALID_PARAMETER_CONNECTION_OPTION_NULL.getValue()),
        RC_INVALID_PARAMETER_SDK_VERSION(CoreErrorCode.RC_INVALID_PARAMETER_SDK_VERSION.getValue()),
        RC_CONNECTION_EXIST(CoreErrorCode.RC_CONNECTION_EXIST.getValue()),
        RC_ENVIRONMENT_ERROR(CoreErrorCode.RC_ENVIRONMENT_ERROR.getValue()),
        RC_CONNECT_TIMEOUT(CoreErrorCode.RC_CONNECT_TIMEOUT.getValue()),
        RC_CONN_CLUSTER_ERROR(CoreErrorCode.RC_CONN_CLUSTER_ERROR.getValue()),
        RC_CONN_APP_AUTH_FAILED(CoreErrorCode.RC_CONN_APP_AUTH_FAILED.getValue()),
        RC_CONN_DISPOSABLE_TOKEN_USED(CoreErrorCode.RC_CONN_DISPOSABLE_TOKEN_USED.getValue()),
        RC_CONN_TOKEN_EXPIRE(CoreErrorCode.RC_CONN_TOKEN_EXPIRE.getValue()),
        RC_CONN_USER_ABANDON(CoreErrorCode.RC_CONN_USER_ABANDON.getValue()),
        RC_DATABASE_ENCRYPT_FAILED(CoreErrorCode.DATABASE_ENCRYPT_FAILED.getValue()),
        RC_DATABASE_DECRYPT_FAILED(CoreErrorCode.DATABASE_DECRYPT_FAILED.getValue()),
        UNKNOWN(-1);

        private int code;

        ConnectionErrorCode(int code) {
            this.code = code;
        }

        public static ConnectionErrorCode valueOf(int code) {
            for (ConnectionErrorCode connectionErrorCode : values()) {
                if (code == connectionErrorCode.getValue()) {
                    return connectionErrorCode;
                }
            }
            RLog.d("ConnectionErrorCode", "valueOf,ConnectionErrorCode:" + code);
            ConnectionErrorCode connectionErrorCode2 = UNKNOWN;
            connectionErrorCode2.code = code;
            return connectionErrorCode2;
        }

        public int getValue() {
            return this.code;
        }
    }

    public enum CoreErrorCode {
        SUCCESS(0, DataBuriedHelper.SUCCESS),
        REJECTED_BY_BLACKLIST(ErrorCode.E_INVALID_APP_CONTEXT, "rejected by blacklist"),
        NOT_IN_WHITELIST(ErrorCode.E_SCP_INIT_FAILED, ""),
        RC_SERVICE_REQUEST_UNAUTHORIZED(1004, ""),
        RC_CONVERSATION_NOT_SUPPORT_MESSAGE(20109, ""),
        DANGEROUS_CONTENT(20112, ""),
        CONTENT_REVIEW_REJECTED(20113, ""),
        MESSAGE_OVER_MODIFY_TIME_FAIL(20114, ""),
        MESSAGE_SIZE_EXCEEDED(20115, ""),
        MESSAGE_UNSUPPORTED_MODIFY(20116, ""),
        CLOUD_DATA_CENTER_INVALID(20512, "cloud data center invalid"),
        MSG_SEND_OVERFREQUENCY(20604, "message send over frequency."),
        RC_OPERATION_BLOCKED(20605, ""),
        RC_OPERATION_NOT_SUPPORT(20606, ""),
        RC_REQUEST_OVERFREQUENCY(20607, ""),
        NOT_IN_DISCUSSION(21406, ""),
        RC_MSG_BLOCKED_SENSITIVE_WORD(21501, "word is blocked"),
        RC_MSG_REPLACED_SENSITIVE_WORD(21502, "word is replaced"),
        RC_ORIGINAL_MESSAGE_NOT_EXIST(22201, "ultra group original message is not exist"),
        RC_ORIGINAL_MESSAGE_CANT_EXPAND(22202, "ultra group original message can not expand"),
        RC_MESSAGE_EXPAND_FORMAT_ERROR(22203, "The expand format of ultra group message is error"),
        RC_MESSAGE_EXPAND_NOT_AUTHORIZED(22204, "expand not authorized"),
        NOT_IN_GROUP(22406, ""),
        FORBIDDEN_IN_GROUP(22408, ""),
        NOT_IN_CHATROOM(23406, ""),
        GET_USER_INFO_ERROR(23407, ""),
        FORBIDDEN_IN_CHATROOM(23408, ""),
        KICKED_FROM_CHATROOM(23409, ""),
        RC_CHATROOM_NOT_EXIST(23410, "Chat room does not exist"),
        RC_CHATROOM_IS_FULL(23411, "Chat room is full"),
        RC_CHATROOM_ILLEGAL_ARGUMENT(23412, "illegal argument."),
        ROAMING_SERVICE_UNAVAILABLE_CHATROOM(23414, ""),
        EXCCED_MAX_KV_SIZE(23423, ""),
        TRY_OVERWRITE_INVALID_KEY(23424, ""),
        EXCCED_MAX_CALL_API_SIZE(23425, ""),
        KV_STORE_NOT_AVAILABLE(23426, ""),
        KEY_NOT_EXIST(23427, ""),
        KV_STORE_NOT_ALL_SUCCESS(23428, ""),
        KV_STORE_OUT_OF_LIMIT(23429, ""),
        RC_KV_CONCURRENT_SET_ERROR(23431, ""),
        RC_CHATROOM_EXTRA_SIZE_LIMIT_EXCEED(23437, "加入聊天室附加信息长度超限，默认最大长度为 128 个字符，服务可配置"),
        RC_USER_PROFILE_KEY_NOT_ALLOW_SDK_SET(24360, ""),
        RC_USER_PROFILE_KEY_NOT_EXIST(24361, ""),
        RC_USER_PROFILE_EXT_KEY_NOT_EXIST(24362, ""),
        RC_USER_PROFILE_EXT_KV_COUNT_EXCEED_LIMIT(DG11File.FULL_DATE_OF_BIRTH_TAG, ""),
        RC_USER_PROFILE_VALUE_LENGTH_EXCEED_LIMIT(24364, ""),
        RC_USER_PROFILE_QUERY_COUNT_EXCEED_LIMIT(24365, ""),
        RC_USER_PROFILE_USER_NOT_EXIST(ISO781611.BIOMETRIC_DATA_BLOCK_TAG, ""),
        RC_USER_PROFILE_VALUE_CAN_ONLY_BE_NUMBERS(24367, ""),
        RC_USER_PROFILE_VALUE_EXCEED_RANGE(24368, ""),
        RC_USER_PROFILE_SERVICE_UNAVAILABLE(24369, ""),
        RC_ULTRA_GROUP_DISABLED(24401, "ultra group is disabled!"),
        RC_ULTRA_GROUP_SERVICE_ABNORMAL(24402, "ultra group is abnormal!"),
        RC_ULTRA_GROUP_PARAMETER_ERROR(24403, "ultra group parameter error!"),
        RC_ULTRA_GROUP_UNKNOWN_ERROR(24404, "ultra group unknown error!"),
        RC_NOT_IN_ULTRA_GROUP(DG12File.PERSONALIZATION_SYSTEM_SERIAL_NUMBER_TAG, "not in ultra group"),
        FORBIDDEN_IN_ULTRA_GROUP(24408, "forbidden in ultra group"),
        RC_ULTRA_GROUP_NOT_EXIST(24410, "ultra group not exist"),
        RC_ULTRA_GROUP_MEMBERS_EXCEED_LIMIT(24411, "ultra group members exceed limit"),
        RC_ULTRA_GROUP_NUMBER_EXCEED_LIMIT(24412, "ultra group number exceed limit"),
        RC_ULTRA_GROUP_CHANNELS_EXCEED_LIMIT(24413, "ultra group channels exceed limit"),
        RC_ULTRA_GROUP_CHANNEL_ID_NOT_EXIST(24414, "ultra group channel id not exist"),
        RC_ULTRA_GROUP_CHANNEL_MESSAGE_EXCEED_LIMIT(24415, "ultra group message exceed limit"),
        RC_ULTRA_GROUP_USER_NOT_IN_PRIVATE_CHANNEL(24416, "current user not in this ultra group"),
        RC_RECALL_PARAMETER_INVALID(25101, ""),
        MESSAGE_STORAGE_SERVICE_UNAVAILABLE(25102, ""),
        RC_SERVER_UNKNOWN_ERROR(25104, "server unknown error"),
        RC_RECALL_MESSAGE_USER_INVALID(25107, ""),
        RC_ENTRUST_SERVER_ERROR(25402, ""),
        RC_ENTRUST_SERVER_PARAMETER_ERROR(25403, ""),
        RC_GROUP_ILLEGAL_ERROR(25404, ""),
        RC_GROUP_AUTHORITY_ERROR(25405, ""),
        RC_GROUP_PARAMETER_LENGTH_EXCEED_LIMIT(25406, ""),
        RC_GROUP_PARAMETER_FORMAT_ERROR(25407, ""),
        RC_GROUP_PARAMETER_VALUE_CAN_ONLY_BE_NUMBERS(25408, ""),
        RC_GROUP_ID_ALREADY_EXIST(25409, ""),
        RC_GROUP_ID_NOT_EXIST(25410, ""),
        RC_GROUP_MEMBERS_COUNT_EXCEED_LIMIT(25411, ""),
        RC_GROUP_MEMBERS_ALREADY_IN_GROUP(25412, ""),
        RC_GROUP_NOT_ALLOW_SDK_OPERATION(25413, ""),
        RC_GROUP_NOT_ALLOW_JOIN(25414, ""),
        RC_GROUP_EXT_KEY_NOT_EXIST(25415, ""),
        RC_GROUP_REQUEST_OVERFREQUENCY(25416, ""),
        RC_GROUP_OWNER_NOT_ALLOW_QUIT_OR_KICK(25417, ""),
        RC_GROUP_USER_NOT_IN_GROUP(25418, ""),
        RC_GROUP_MANAGER_OR_FOLLOW_COUNT_EXCEED_LIMIT(25419, ""),
        RC_GROUP_USER_IS_NOT_MANAGER_IN_GROUP(25420, ""),
        RC_GROUP_APPLICATION_NOT_EXIST(25421, ""),
        RC_GROUP_QUERY_GROUP_COUNT_EXCEED_LIMIT(25422, ""),
        RC_GROUP_NAME_INVALID(25423, ""),
        RC_GROUP_JOIN_GROUP_NEED_MANAGER_ACCEPT(25424, ""),
        RC_GROUP_OWNER_NOT_ALLOW_BE_MANAGER(25425, ""),
        RC_GROUP_NO_INVITE_PERMISSION(25426, ""),
        RC_GROUP_NEED_INVITEE_ACCEPT(25427, ""),
        RC_GROUP_APPLICATION_ALREADY_HANDLE(25428, ""),
        RC_GROUP_OLD_GROUP_NOT_ENTRUST(25429, ""),
        RC_GROUP_ID_INVALID(25430, ""),
        RC_PAGE_TOKEN_PARSING_FAILED(25432, ""),
        RC_FRIEND_ALREADY_FRIEND(25460, ""),
        RC_FRIEND_NEED_ACCEPT(25461, ""),
        RC_FRIEND_IN_OTHER_BLACK_LIST(25462, ""),
        RC_FRIEND_NOT_IN_OTHER_WHITE_LIST(25463, ""),
        RC_FRIEND_IN_MY_BLACK_LIST(25464, ""),
        RC_FRIEND_NOT_IN_MY_WHITE_LIST(25465, ""),
        RC_FRIEND_APPLICATION_NOT_EXIST(25466, ""),
        RC_FRIEND_MY_FRIEND_COUNT_EXCEED_LIMIT(25467, ""),
        RC_FRIEND_OTHER_FRIEND_COUNT_EXCEED_LIMIT(25468, ""),
        RC_FRIEND_NOT_FRIEND(25469, ""),
        RC_FRIEND_FIELDS_LENGTH_EXCEED_LIMIT(25470, ""),
        RC_FRIEND_OTHER_NOT_ALLOW_ADD_FRIEND(25471, ""),
        RC_FRIEND_NOT_EXIST(25472, ""),
        RC_FRIEND_NOT_ALLOW_ADD_SELF(25473, ""),
        RC_FRIEND_NOT_SUPPORT_ROBOT(25474, ""),
        RC_SERVICE_INFORMATION_AUDIT_FAILED(25480, ""),
        RC_PUSHSETTING_PARAMETER_INVALID(26001, ""),
        RC_SETTING_SYNC_FAILED(26002, ""),
        RC_SERVICE_INTERNAL_ERROR(26003, ""),
        RC_TAG_LIMIT_EXCEED(26004, ""),
        RC_READ_RECEIPT_V4_INVALID(26005, "readReceiptv4 invaild"),
        RC_SERVER_DRIVE_UNREAD_COUNT_INVALID(26006, "server drive unreadCount invalid"),
        RC_SERVER_PARAMETER_MESSAGEUIDS_CONFUSED(26007, "server parameter messageUids confused"),
        RC_SERVER_PARAMETER_TIMESTAMP_NOT_SUPPORT_SYNC(26008, "server parameter timestamp no support sync"),
        RC_SERVER_PARAMETER_MESSAGEUID_INVALID(26009, "server parameter messageUid invalid"),
        RC_SERVER_PARAMETER_INVALID(26010, "server parameter invalid"),
        RC_SUBSCRIBE_ONLINE_SERVICE_UNAVAILABLE(26020, ""),
        RC_BESUBSCRIBED_USERIDS_COUNT_EXCEED_LIMIT(26021, "比如A/B/C等很多用户都订阅了用户X，  如果再有a/b/c等继续订阅X， 用户X的被订阅量超过上限"),
        RC_SUBSCRIBED_USERIDS_EXCEED_LIMIT(26022, ""),
        RC_SIGHT_SERVICE_UNAVAILABLE(26101, ""),
        RC_FILE_SIZE_EXCEED_LIMIT(26106, ""),
        INVALID_PARAMETER_SIZE_NOT_FOUND(26107, ""),
        RC_TRANSLATION_CODE_SUCCESS(26200, DataBuriedHelper.SUCCESS),
        RC_TRANSLATION_CODE_AUTH_FAILED(26201, "translate failed,authentication failed"),
        RC_TRANSLATION_CODE_SERVER_AUTH_FAILED(26202, "translate failed,translation service authentication failed"),
        RC_TRANSLATION_CODE_TRANSLATE_FAILED(26203, "translation server returned an error"),
        RC_TRANSLATION_CODE_SERVICE_UNAVAILABLE(26204, "translation is unavailable"),
        RC_TRANSLATION_CODE_SERVER_INVALID_AUTH_TOKEN(26206, ""),
        RC_TRANSLATION_CODE_SERVER_INVALID_EXTRACT_RESULT(26208, "speech is empty"),
        RC_TRANSLATION_CODE_SERVER_INVALID_LANGUAGE(26209, "language setting error"),
        RC_TRANSLATION_CODE_SERVER_INVALID_ENCODING_TYPE(26210, "audio codec error"),
        RC_SERVICE_RRSV5_UNAVAILABLE(26314, ""),
        RC_SERVICE_RRSV5_READ_RECEIPT_NOT_SUPPORT(26315, ""),
        RC_SERVICE_RRSV5_PARAM_LENGTH_EXCEED(26316, ""),
        RC_SERVICE_RRSV5_CONVERSATION_NOT_SUPPORT(26317, ""),
        RC_SERVICE_RRSV5_QUERY_NOT_SUPPORT(26318, ""),
        RC_SERVICE_RRSV5_MESSAGE_SENDER_MISMATCH(26320, ""),
        RC_SERVICE_RRSV5_MESSAGE_RECEIPT_NEEDLESS(26321, ""),
        RC_SERVICE_RRSV5_MESSAGE_NOT_EXIST(26322, ""),
        RC_SERVICE_STT_UNAVAILABLE(28300, ""),
        RC_SERVICE_STT_CONVERTED_FAILED(28304, ""),
        RC_SERVICE_STT_INTERNAL_ERROR(28305, ""),
        RC_SERVICE_STT_PARAM_MISS(28306, ""),
        RC_SERVICE_STT_USAGE_EXCEED(28307, ""),
        TRANS_SERVICE_NOT_OPEN(28400, ""),
        TRANS_FAILED(28401, ""),
        TRANS_INTERNAL_ERROR(28402, ""),
        TRANS_PARAM_MISSING(28403, ""),
        TRANS_PARAM_ERROR(28404, ""),
        TRANS_QUOTA_LIMIT(28405, ""),
        TRANS_TEXT_LENGTH_EXCEEDS_LIMIT(28406, ""),
        TRANS_LANGUAGE_NOT_SUPPORT(28407, ""),
        STREAM_MESSAGE_NO_STREAM(29002, "stream message no stream"),
        STREAM_MESSAGE_DELTA_TIME_OVER(29003, "stream message delta time over"),
        STREAM_MESSAGE_DELTA_TIME_LIMIT(29004, "stream message time limit"),
        STREAM_MESSAGE_REVIEW_FAILED(29005, "stream message review failed"),
        STREAM_MESSAGE_DATA_TRUNCATED(29006, "stream message data truncated"),
        STREAM_MESSAGE_SERVER_INTERNAL_ERROR(29007, "stream message server internal error"),
        RC_APP_PUBLICSERVICE_DEFFOLLOWED(29102, ""),
        RC_APP_PUBLICSERVICE_FOLLOWED(29103, ""),
        RC_APP_PUBLICSERVICE_DEFUNFOLLOWED(29104, ""),
        RC_APP_PUBLICSERVICE_UNFOLLOWED(29105, ""),
        RC_APP_PUBLICSERVICE_UNFOLLOW(29106, ""),
        RC_PUBLICSERVICE_ERROR_TYPE(29201, ""),
        RC_PUBLICSERVICE_DEFFOLLOWED(29202, ""),
        RC_PUBLICSERVICE_FOLLOWED(29203, ""),
        RC_PUBLICSERVICE_DEFUNFOLLOWED(29204, ""),
        RC_PUBLICSERVICE_UNFOLLOWED(29205, ""),
        RC_PUBLICSERVICE_UNFOLLOW(29206, ""),
        RC_SERVICE_LLM_REQUEST_FAIL(29301, ""),
        RC_SERVICE_LLM_RESPONSE_ERROR(29302, ""),
        RC_SERVICE_LLM_RESPONSE_TIMEOUT(29303, ""),
        RC_SERVICE_ASSISTANT_NOT_FOUND(29310, ""),
        RC_SERVICE_LLM_CHAT_CLIENT_NOT_FOUND(29311, ""),
        RC_SERVICE_INVALID_PARAMETER_FORMAT(29320, ""),
        RC_SERVICE_INVALID_PARAMETER_CHANNELTYPE(29321, ""),
        RC_SERVICE_INVALID_PARAMETER_CHANNELID(29322, ""),
        RC_SERVICE_INVALID_PARAMETER_TARGETID(29323, ""),
        RC_SERVICE_INVALID_PARAMETER_MESSAGE_USERID(29324, ""),
        RC_SERVICE_INVALID_PARAMETER_MESSAGE_MESSAGEID(29325, ""),
        RC_SERVICE_INVALID_PARAMETER_MESSAGE_USERNAME(29326, ""),
        RC_SERVICE_INVALID_PARAMETER_MESSAGE_TYPE(29327, ""),
        RC_SERVICE_INVALID_PARAMETER_MESSAGE_CONTENT(29328, ""),
        RC_SERVICE_INVALID_PARAMETER_MESSAGE_TIMESTAMP(29329, ""),
        RC_SERVICE_INVALID_PARAMETER_AGENTID(29330, ""),
        RC_SERVICE_INVALID_PARAMETER_CUSTOMEINFO_KEY_EXCEED(29331, ""),
        RC_SERVICE_INVALID_PARAMETER_CUSTOMEINFO_LENGTH_EXCEED(29332, ""),
        RC_SERVICE_UNKOWN_ERROR(29399, ""),
        RC_NET_CHANNEL_INVALID(30001, "Socket does not exist"),
        RC_NET_UNAVAILABLE(30002, ""),
        RC_MSG_RESP_TIMEOUT(30003, ""),
        RC_HTTP_SEND_FAIL(30004, ""),
        RC_HTTP_REQ_TIMEOUT(30005, ""),
        RC_HTTP_RECV_FAIL(30006, ""),
        RC_NAVI_RESOURCE_ERROR(30007, ""),
        RC_NODE_NOT_FOUND(30008, ""),
        RC_DOMAIN_NOT_RESOLVE(30009, ""),
        RC_SOCKET_NOT_CREATED(30010, ""),
        RC_SOCKET_DISCONNECTED(30011, ""),
        RC_PING_SEND_FAIL(30012, ""),
        RC_PONG_RECV_FAIL(30013, ""),
        RC_MSG_SEND_FAIL(30014, ""),
        RC_CONN_OVERFREQUENCY(30015, ""),
        RC_MSG_SIZE_OUT_OF_LIMIT(30016, ""),
        MESSAGE_NOT_SUPPORT_SENDING(30017, "message type not support sending"),
        RC_NETWORK_IS_DOWN_OR_UNREACHABLE(30019, ""),
        RC_TCP_DISCONNECTED_NO_RMTP(30021, ""),
        RC_CONN_ACK_TIMEOUT(31000, ""),
        RC_CONN_PROTO_VERSION_ERROR(31001, ""),
        RC_CONN_ID_REJECT(31002, ""),
        RC_CONN_SERVER_UNAVAILABLE(31003, ""),
        RC_CONN_USER_OR_PASSWD_ERROR(31004, ""),
        RC_CONN_NOT_AUTHRORIZED(31005, ""),
        RC_CONN_REDIRECTED(31006, ""),
        RC_CONN_PACKAGE_NAME_INVALID(31007, ""),
        RC_CONN_APP_BLOCKED_OR_DELETED(31008, ""),
        RC_CONN_USER_BLOCKED(31009, ""),
        RC_DISCONN_KICK(31010, ""),
        RC_DISCONN_USER_BLOCKED(31011, ""),
        RC_CONN_ENCRYPT_AUTH_FAILURE(31012, "fail to authenticate during encrypt."),
        RC_CONN_TOKEN_EXPIRE(31020, ""),
        RC_CONN_OTHER_DEVICE_LOGIN(31023, ""),
        CONCURRENT_LIMIT_ERROR(31024, ""),
        RC_CONN_CLUSTER_ERROR(31025, ""),
        RC_CONN_APP_AUTH_FAILED(31026, ""),
        RC_CONN_DISPOSABLE_TOKEN_USED(31027, ""),
        RC_CONN_USER_ABANDON(31029, "user is logout!"),
        RC_CONN_APP_LICENSE_EXPIRED(31030, "app licence expired!"),
        RC_AGENT_INVALID_PARAMETER_CHANNELTYPE(31031, ""),
        RC_AGENT_INVALID_PARAMETER_CUSTOMINFO(31032, ""),
        RC_AGENT_SERVICE_UNAVAILABLE(31033, ""),
        RC_AGENT_INVALID_PARAMETER_MESSAGE_USERID(31034, ""),
        RC_AGENT_INVALID_PARAMETER_MESSAGE_MESSAGEID(31035, ""),
        RC_AGENT_INVALID_PARAMETER_MESSAGE_USERNAME(31036, ""),
        RC_AGENT_INVALID_PARAMETER_MESSAGE_TYPE(31037, ""),
        RC_AGENT_INVALID_PARAMETER_MESSAGE_CONTENT(31038, ""),
        RC_AGENT_INVALID_PARAMETER_MESSAGE_TIMESTAMP(31039, ""),
        RC_AGENT_INVALID_PARAMETER_AGENTID(31040, ""),
        RC_AGENT_INVALID_PARAMETER_RECOMMENDATIONPARAMS(31041, ""),
        RC_AGENT_INVALID_CONTEXT_MESSAGE_LIST(31042, ""),
        RC_AGENT_INVALID_CONTEXT_MESSAGE(31043, ""),
        RC_AGENT_CONTEXT_MESSAGE_LIST_EXCEED_MAX(31044, ""),
        RC_QUERY_ACK_NO_DATA(32001, ""),
        RC_MSG_DATA_INCOMPLETE(32002, ""),
        RC_UDP_DISCONNECTED(32011, ""),
        RC_CONNECTION_RESET_BY_PEER(32054, "connection reset by peer"),
        RC_CONN_REFUSED(32061, "connection is refused"),
        BIZ_SAVE_MESSAGE_ERROR(33000, "fail to save message to database."),
        BIZ_ERROR_CLIENT_NOT_INIT(33001, ""),
        BIZ_ERROR_DATABASE_ERROR(33002, ""),
        PARAMETER_ERROR(33003, "the parameter is error."),
        BIZ_ERROR_NO_CHANNEL(33004, ""),
        BIZ_ERROR_RECONNECT_SUCCESS(33005, ""),
        BIZ_ERROR_CONNECTING(33006, ""),
        MSG_ROAMING_SERVICE_UNAVAILABLE(33007, "Message roaming service unavailable"),
        PROTOCOL_MESSAGE_INSERTED_ERROR(33008, ""),
        RC_CHATROOM_RESET(33009, "Chat room reset."),
        DATABASE_ENCRYPT_FAILED(33010, ""),
        DATABASE_DECRYPT_FAILED(33011, ""),
        DATABASE_REMOVE_FAILED(33012, ""),
        RC_TAG_NOT_EXIST(33100, ""),
        RC_TAG_ALREADY_EXISTS(33101, ""),
        RC_TAG_INVALID_FOR_CONVERSATION(33102, ""),
        RC_MODIFIED_MESSAGE_IS_NOT_SENT(33401, ""),
        RC_MODIFIED_MESSAGE_TIMEOUT(33402, ""),
        RC_CONNECTION_EXIST(34001, ""),
        RC_SIGHT_MSG_DURATION_LIMIT_EXCEED(34002, ""),
        RC_GIF_MSG_SIZE_LIMIT_EXCEED(34003, ""),
        KV_STORE_NOT_SYNC(34004, ""),
        RC_ENVIRONMENT_ERROR(34005, ""),
        RC_CONNECT_TIMEOUT(34006, "Time out."),
        RC_PUBLIC_SERVICE_PROFILE_NOT_EXIST(34007, ""),
        RC_MESSAGE_CANT_EXPAND(34008, ""),
        RC_MESSAGE_EXPAND_FAIL(34009, ""),
        RC_MSG_EXPANSION_SIZE_LIMIT_EXCEED(34010, ""),
        RC_FILE_UPLOAD_FAILED(34011, ""),
        RC_CONVERSATION_TAG_INVALID_CONVERSATION_TYPE(34012, ""),
        RC_CONVERSATION_TAG_LIMIT_EXCEED(34013, ""),
        RC_GROUP_READ_RECEIPT_VERSION_NOT_SUPPORT(34014, "Group read receipt version not supported"),
        RC_VIDEO_COMPRESS_FAILED(34015, ""),
        RC_USER_SETTING_DISABLED(34016, ""),
        RC_MESSAGE_NULL_EXCEPTION(34017, ""),
        RC_MEDIA_EXCEPTION(34018, "media is not exists or media length is zero"),
        RC_MEDIA_FILE_FORMAT_NOT_SUPPORTED(34019, "the upload media file format not supported"),
        RC_FILE_EXPIRED(34020, "the file is expired or deleted!"),
        RC_MESSAGE_NOT_REGISTERED(34021, "the type of message isn't registered!"),
        RC_ULTRA_GROUP_NOT_SUPPORT(34022, "ultra group is not support!"),
        INVALID_PARAMETER_READ_RECEIPT_USERS_OPTION(34023, ""),
        RC_ULTRA_GROUP_CHANNEL_NOT_EXIST(34024, "ultra group channel is not exist!"),
        RC_MESSAGE_EXPAND_CONVERSATION_TYPE_NOT_MATCH(34025, "interface not support this conversation type!"),
        RC_NETWORK_THROWS_IOEXCEPTION(34026, ""),
        RC_NETWORK_THROWS_SOCKET_TIMEOUT_EXCEPTION(34027, ""),
        RC_NO_REDIRECT_ALLOWED(34028, ""),
        MESSAGE_READ_RECEIPT_NOT_SUPPORT(34029, ""),
        RC_MEDIA_DOWNLOAD_FORBIDDEN(34030, "encountered a 403 Forbidden error while downloading the file!"),
        RC_TRANSLATION_CODE_INVALID_AUTH_TOKEN(34100, "jwt token is null or empty"),
        RC_TRANSLATION_CODE_INVALID_TEXT(34101, "invalid text"),
        RC_TRANSLATION_CODE_INVALID_TARGET_LANGUAGE(34102, "the target language is null"),
        RC_TRANSLATION_CODE_INVALID_SOURCE_LANGUAGE(34103, "src language is null"),
        RC_TRANSLATION_CODE_INVALID_SERVER_URL(34104, "invalid server URL"),
        RC_TRANSLATION_CODE_INVALID_APP_KEY(34105, "invalid app key"),
        RC_TRANSLATION_CODE_INVALID_DATA(34106, ""),
        RC_INVALID_PARAMETER_CONNECTION_OPTION_NULL(34129, "connection option is null"),
        RC_INVALID_PARAMETER_SDK_VERSION(34131, "sdk version is not valid"),
        RC_INVALID_PARAMETER_LANGUAGE(34200, "language is not valid"),
        RC_INVALID_PARAMETER_CONVERSATION_TYPE_NOT_SUPPORT(34201, "conversation type is not valid"),
        RC_INVALID_PARAMETER_TIMESTAMP(34202, "time stamp is not valid"),
        RC_INVALID_PARAMETER_MESSAGE_UID(34203, "message uid is not valid"),
        RC_INVALID_PARAMETER_MESSAGE_ID(34204, "message id is not valid"),
        RC_INVALID_PARAMETER_MESSAGE_CONTENT(34205, "message content is not valid"),
        RC_INVALID_PARAMETER_MESSAGE_LIST(34206, "message list is not valid"),
        RC_INVALID_PARAMETER_MEDIA_TYPE(34207, "media type is not valid"),
        RC_INVALID_PARAMETER_REQUEST_URL(34208, "request url is not valid"),
        RC_INVALID_PARAMETER_CONVERSATION_TYPE(34209, "conversation type id is not valid"),
        RC_INVALID_PARAMETER_TARGET_ID(34210, "target id is not valid"),
        RC_INVALID_PARAMETER_CHANNEL_ID(34211, "channelId  is not valid"),
        RC_INVALID_PARAMETER_TAG_ID(34212, "tag id is not valid"),
        RC_INVALID_PARAMETER_TAG_NAME(34213, "tag name is not valid"),
        RC_INVALID_PARAMETER_USER_ID(34214, "user id is not valid"),
        RC_INVALID_PARAMETER_USERIDLIST(34215, "user id list invalid"),
        RC_INVALID_PARAMETER_OFFLINE_DURATION(34218, "offline duration is not valid"),
        RC_INVALID_PARAMETER_HISTORY_MESSAGE_OPTION_COUNT(34219, "message option is not valid"),
        RC_INVALID_PARAMETER_MESSAGE_EXPANSION(34220, "expansion  is not valid"),
        RC_INVALID_PARAMETER_ULTRA_GROUP_MESSAGE_EXPANSION_KEY_ARRAY(34221, "expansion key array is not valid"),
        RC_INVALID_PARAMETER_NOT_MEDIA_MESSAGE(34223, "message is not valid"),
        RC_INVALID_PARAMETER_TIME_STRING(34224, "time is not valid"),
        RC_INVALID_PARAMETER_CONVERSATION_IDENTIFIER(34225, "conversation identifier is not valid"),
        RC_INVALID_PARAMETER_NOTIFICATION_LEVEL(34228, "notification level is not valid"),
        RC_INVALID_PARAMETER_MESSAGE_ARRAY(34229, "message array is not valid"),
        RC_INVALID_PARAMETER_RECEIVED_STATUS(34230, "received status is not valid"),
        INVALID_PARAMETER_CHANNEL_TYPE(34231, "invalid ultra group channel type"),
        INVALID_PARAMETER_COUNT(34232, "invalid count"),
        INVALID_PARAMETER_SEND_TIME(34233, "invalid send time"),
        RC_INVALID_PARAMETER_LOCAL_PATH(34234, "local path does not exist"),
        RC_INVALID_PARAMETER_MEDIA_URL(34235, "media url is null"),
        RC_INVALID_PARAMETER_UNIQUE_ID(34236, "unique id is empty"),
        RC_INVALID_PARAMETER_MSG_TAG(34237, "message tag is empty"),
        INVALID_PARAMETER_PROXY(34238, "invalid proxy，host or port is invalid"),
        INVALID_PARAMETER_TEST_HOST(34239, "proxy test host is empty"),
        INVALID_CONNECT_TEST_HOST_FAILED(34240, "test proxy failed"),
        RC_INVALID_PARAMETER_ULTRA_GROUP_MESSAGE_OBJECT_NAME(34241, "ultra group recall Message objectName is not support !"),
        RC_INVALID_PARAMETER_CONVERSATIONS(34242, "conversations can't be null"),
        RC_INVALID_PARAMETER_MESSAGE(34243, "message can't be null"),
        RC_INVALID_PARAMETER_SENT_STATUS(34244, "sent status  can't be null"),
        RC_CONN_PROXY_UNAVAILABLE(34245, "proxy unavailable"),
        UPDATE_MESSAGE_RECEIPT_STATUS_ERROR(34246, "update message receipt status error"),
        CLEAR_MESSAGE_UNREAD_STATUS_ERROR(34247, "clear message unread status error"),
        SET_MESSAGE_READ_TIME_ERROR(34248, "set message read time error"),
        GET_PUSH_LANGUAGE_ERROR(34249, "get push language error"),
        GET_OFFLINE_MESSAGE_DURATION_ERROR(34250, "get offline message duration error"),
        FILE_SAVED_FAILED(34251, "file save failed"),
        FILE_NOT_EXIST(34252, "file not exist"),
        FILE_SIZE_ERROR(34253, "file size error"),
        DOWNLOAD_URL_INVALID(34254, "download url invalid"),
        SLICE_INDEX_ERROR(34255, "slice index error"),
        UPLOAD_ID_INVALID(34256, "upload id invalid"),
        INVALID_APP_KEY(34257, "app key invalid"),
        INVALID_PARAMETER_JOIN_MODE(34258, "join mode invalid"),
        INVALID_PARAMETER_RTCROOMID(34259, "rtc room id invalid"),
        INVALID_PARAMETER_KEY(34260, "chatroom property key invalid"),
        INVALID_PARAMETER_KEYS(34261, "chatroom property key list invalid"),
        INVALID_PARAMETER_VALUE(34262, "chatroom property value invalid"),
        INVALID_PARAMETER_ENTRIES(34263, "chatroom properties invalid"),
        INVALID_PARAMETER_NOTIFICATION_EXTRA(34264, "notification extra invalid"),
        INVALID_PARAMETER_CHATROOM_MEMBER_ORDER(34265, "chatroom member order invalid"),
        INVALID_PARAMETER_TIMESTAMP_ORDER(34266, "timestamp order invalid"),
        INVALID_PARAMETER_MESSAGE_DIRECTION(34267, "message direction invalid"),
        INVALID_PARAMETER_STATUS(34268, "status invalid"),
        INVALID_PARAMETER_TITLE(34269, "title invalid"),
        INVALID_PARAMETER_PORTRAIT(34270, "portrait invalid"),
        INVALID_PARAMETER_MESSAGE_OBJECT_NAME(34271, "message object name invalid"),
        INVALID_PARAMETER_BEFORE(34272, "before invalid"),
        INVALID_PARAMETER_AFTER(34273, "after invalid"),
        INVALID_PARAMETER_KEYWORD(34274, "keyword invalid"),
        INVALID_PARAMETER_MESSAGE_OBJECT_NAME_LIST(34275, "message object name list invalid"),
        INVALID_PARAMETER_OFFSET(34276, "offset invalid"),
        INVALID_PARAMETER_START_TIME(34277, "start time invalid"),
        INVALID_PARAMETER_END_TIME(34278, "end time invalid"),
        INVALID_PARAMETER_LIMIT(34279, "limit invalid"),
        INVALID_MESSAGE_DIRECTION(34280, "message direction error"),
        INVALID_MESSAGE_SENT_STATUS(34281, "message sent status error"),
        INVALID_PARAMETER_TARGETID_LIST(34282, "target id list invalid"),
        INVALID_PARAMETER_SPAN_MINUTES(34283, "span minutes invalid"),
        INVALID_PARAMETER_CONVERSATION_TYPE_LIST(34284, "conversation type list invalid"),
        MESSAGE_HANDLER_INVALID(34285, "message handler invalid"),
        INVALID_PARAMETER_CONVERSATION_IDENTIFIER_LIST(34287, "conversation identifier list invalid"),
        INVALID_PARAMETER_CLEAR_MESSAGE_OPTION_LIST(34288, "clear message option list invalid"),
        INVALID_PARAMETER_START_MESSAGE_UID(34289, "invalid parameter start message uid"),
        INVALID_PARAMETER_END_MESSAGE_UID(34290, "invalid parameter end message uid"),
        READ_RECEIPT_V4_NOT_SUPPORT(34291, "read receipt v4 not support"),
        READ_RECEIPT_V4_UPDATE_NOT_SUPPORT(34292, "read receipt v4 update not support"),
        RC_DIRECTIONAL_MESSAGE_INVALID_CONVERSATION_TYPE(34296, "directional message conversation type not support"),
        RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION(34300, ""),
        RC_DB_NOT_INIT(34301, ""),
        RC_DB_CORRUPT(34302, ""),
        RC_DB_SQL_ERROR(34303, ""),
        RC_DB_DATA_NOT_FOUND(34304, ""),
        RC_NET_DATA_ERROR(34305, ""),
        INVALID_PARAMETER_SUBSCRIBE_TYPE(34306, "订阅相关接口传入的订阅类型不支持"),
        INVALID_PARAMETER_SUBSCRIBE_EXPIRY(34307, "订阅相关接口传入的订阅时长非法"),
        INVALID_PARAMETER_SUBSCRIBE_PUBLISHER_USERIDS(34308, "订阅相关接口传入的订阅用户列表非法"),
        INVALID_PARAMETER_SUBSCRIBE_PAGESIZE(34309, "订阅相关接口传入的分页大小非法[1~200]"),
        INVALID_PARAMETER_USER_PROFILE(34312, ""),
        INVALID_PARAMETER_USER_PROFILE_VISIBILITY(34313, ""),
        INVALID_PARAMETER_EXTRA(34314, ""),
        RC_DB_UPGRADE_FAILED(34315, "database upgrade failed."),
        INVALID_PARAMETER_CHATROOM_RECEIVE_MESSAGE_CONFIG(34316, ""),
        RC_EXCCED_CHATROOM_RECEIVE_MESSAGE_CONFIG_SIZE(34317, ""),
        INVALID_PARAMETER_GROUP_INFO(34318, ""),
        INVALID_PARAMETER_GROUP_ID(34319, ""),
        INVALID_PARAMETER_GROUP_NAME(34320, ""),
        INVALID_PARAMETER_GROUP_IDS(34321, ""),
        INVALID_PARAMETER_GROUP_MEMBER_ROLE(34322, ""),
        INVALID_PARAMETER_GROUP_APPLICATION_STATUS(34323, ""),
        INVALID_PARAMETER_GROUP_APPLICATION_DIRECTION(34324, ""),
        INVALID_PARAMETER_NICK_NAME(34325, ""),
        INVALID_PARAMETER_REASON(34326, ""),
        INVALID_PARAMETER_REMARK(34327, ""),
        INVALID_PARAMETER_PAGING_QUERY_OPTION(34328, ""),
        NET_DATA_IS_SYNCHRONIZING(34329, ""),
        INVALID_PARAMETER_QUERY_FRIENDS_DIRECTION_TYPE(34330, ""),
        INVALID_PARAMETER_DIRECTION_TYPE(34331, ""),
        INVALID_PARAMETER_FRIEND_APPLICATION_TYPE(34332, ""),
        INVALID_PARAMETER_FRIEND_APPLICATION_STATUS(34333, ""),
        INVALID_PARAMETER_FRIEND_ADD_PERMISSION(34334, ""),
        INVALID_PARAMETER_FRIEND_INFO_EXT_FIELDS(34335, ""),
        RC_REAL_TIME_CONVERSATION_UNAVAILABLE(34336, ""),
        RC_USER_TRIGGERED_LOG_UPLOAD_DISABLED(34337, ""),
        RC_USER_TRIGGERED_LOG_UPLOAD_TIME_INTERVAL_EXCEED_LIMIT(34338, ""),
        RC_USER_TRIGGERED_LOG_UPLOAD_TIME_DUPLICATE(34339, ""),
        RC_USER_TRIGGERED_LOG_UPLOAD_FAILED(34340, ""),
        INVALID_PARAMETER_PUSH_SERVER(34341, ""),
        INVALID_PARAMETER_STATISTIC_SERVER(34342, ""),
        INVALID_PARAMETER_PUSH_TOKEN(34343, ""),
        RC_SERVER_DATA_ERROR(34344, ""),
        INVALID_PARAMETER_MESSAGE_TYPE(35024, ""),
        INVALID_PARAMETER_ORDER(35025, ""),
        INVALID_DISABLE_UPDATE_LAST_MESSAGE(35054, ""),
        ONLY_DEFAULT_CHANNEL_SUPPORTS_PINNING(35055, ""),
        SEND_READ_RECEIPT_CONF_ERROR(35056, ""),
        SPEECH_TO_TEXT_DISABLE(35057, ""),
        SPEECH_TO_TEXT_REQUEST_IN_PROCESS(35058, ""),
        SPEECH_TO_TEXT_MESSAGE_CONTENT_UNSUPPORTED(35059, ""),
        TRANSLATION_PARAMS_TYPE_INVALID(35060, ""),
        TRANSLATION_PARAMS_LIST_INVALID(35061, ""),
        INVALID_PARAMETER_TRANSLATE_STRATEGY(35062, ""),
        TRANSLATION_LANGUAGE_SAME(35063, ""),
        INVALID_PARAMETER_TRANSLATE_MODE(35064, ""),
        TRANSLATION_TEXT_INVALID(35065, ""),
        STREAM_MESSAGE_DISABLE(39001, "stream message disable"),
        STREAM_MESSAGE_REQUEST_COUNT_LIMIT_EXCEEDED(39002, "stream message request count limit exceeded"),
        STREAM_MESSAGE_EXPANSION_KEY_ERROR(39003, "stream message expansion key error"),
        STREAM_MESSAGE_REQUEST_RESET(39004, "stream message request reset"),
        STREAM_MESSAGE_REQUEST_FAIL(39005, "stream message request failed"),
        STREAM_MESSAGE_REQUEST_IN_PROCESS(39006, "stream message request in process"),
        STREAM_MESSAGE_SYNCED(39007, "stream message synced"),
        APP_NOT_CONNECT(-4, "APP hasn't call connect function."),
        OPERATION_MEDIA_NOT_FOUND(-3, "pause or cancel error,because tag not found"),
        IPC_DISCONNECT(-2, "IPC is not connected"),
        UNKNOWN(-1, "unknown");

        public int code;
        public String message;

        CoreErrorCode(int code, String message) {
            this.code = code;
            this.message = message;
        }

        public static CoreErrorCode valueOf(int code) {
            for (CoreErrorCode coreErrorCode : values()) {
                if (code == coreErrorCode.getValue()) {
                    return coreErrorCode;
                }
            }
            CoreErrorCode coreErrorCode2 = UNKNOWN;
            coreErrorCode2.code = code;
            coreErrorCode2.message = code + "";
            return coreErrorCode2;
        }

        public int getValue() {
            return this.code;
        }

        public int getCode() {
            return this.code;
        }

        public String getMessage() {
            return this.message;
        }
    }

    public enum DatabaseOpenStatus {
        DATABASE_OPEN_SUCCESS(0),
        DATABASE_OPEN_ERROR(33002);

        private int code;

        DatabaseOpenStatus(int code) {
            this.code = code;
        }

        public static DatabaseOpenStatus valueOf(int code) {
            for (DatabaseOpenStatus databaseOpenStatus : values()) {
                if (code == databaseOpenStatus.getValue()) {
                    return databaseOpenStatus;
                }
            }
            return DATABASE_OPEN_ERROR;
        }

        public int getValue() {
            return this.code;
        }
    }

    public enum MediaType {
        IMAGE(1),
        AUDIO(2),
        VIDEO(3),
        FILE(4);

        private int value;

        MediaType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static MediaType setValue(int code) {
            for (MediaType mediaType : values()) {
                if (code == mediaType.getValue()) {
                    return mediaType;
                }
            }
            return IMAGE;
        }
    }

    public enum BlacklistStatus {
        IN_BLACK_LIST(0),
        NOT_IN_BLACK_LIST(1);

        private int value;

        BlacklistStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static BlacklistStatus setValue(int code) {
            for (BlacklistStatus blacklistStatus : values()) {
                if (code == blacklistStatus.getValue()) {
                    return blacklistStatus;
                }
            }
            return NOT_IN_BLACK_LIST;
        }
    }

    public enum SearchType {
        EXACT(0),
        FUZZY(1);

        private int value;

        SearchType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int value) {
            this.value = value;
        }
    }

    public enum PushLanguage {
        EN_US(1, "en_us"),
        ZH_CN(2, "zh_cn"),
        AR_SA(3, "ar_sa");

        private String msg;
        private int value;

        PushLanguage(int value, String msg) {
            this.value = value;
            this.msg = msg;
        }

        public static PushLanguage valueOf(int code) {
            for (PushLanguage pushLanguage : values()) {
                if (code == pushLanguage.getValue()) {
                    return pushLanguage;
                }
            }
            RLog.d("PushLanguage", "valueOf,PushLanguage:" + code);
            PushLanguage pushLanguage2 = EN_US;
            pushLanguage2.value = code;
            pushLanguage2.msg = code + "";
            return pushLanguage2;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public String getMsg() {
            return this.msg;
        }
    }

    public enum ChatRoomDestroyType {
        UNKNOWN(-1, "unknown."),
        MANUAL(0, "Destroyed by user."),
        AUTO(3, "Automatically destroyed by system.");

        private final String message;
        private final int type;

        ChatRoomDestroyType(int type, String message) {
            this.type = type;
            this.message = message;
        }

        public static ChatRoomDestroyType valueOf(int type) {
            for (ChatRoomDestroyType chatRoomDestroyType : values()) {
                if (chatRoomDestroyType.type == type) {
                    return chatRoomDestroyType;
                }
            }
            return UNKNOWN;
        }

        public int getType() {
            return this.type;
        }

        public String getMessage() {
            return this.message;
        }
    }

    public enum UltraGroupTypingStatus {
        ULTRA_GROUP_TYPING_STATUS_TEXT(0, "typing_text");

        private final String message;
        private final int type;

        UltraGroupTypingStatus(int type, String message) {
            this.type = type;
            this.message = message;
        }

        public static UltraGroupTypingStatus valueOf(int type) {
            for (UltraGroupTypingStatus ultraGroupTypingStatus : values()) {
                if (ultraGroupTypingStatus.type == type) {
                    return ultraGroupTypingStatus;
                }
            }
            return ULTRA_GROUP_TYPING_STATUS_TEXT;
        }

        public int getType() {
            return this.type;
        }

        public String getMessage() {
            return this.message;
        }
    }

    public enum PushNotificationQuietHoursLevel {
        NONE(-100),
        PUSH_NOTIFICATION_QUIET_HOURS_LEVEL_MENTION_MESSAGE(1),
        PUSH_NOTIFICATION_QUIET_HOURS_LEVEL_DEFAULT(0),
        PUSH_NOTIFICATION_QUIET_HOURS_LEVEL_BLOCKED(5);

        private int value;

        PushNotificationQuietHoursLevel(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static PushNotificationQuietHoursLevel setValue(int code) {
            for (PushNotificationQuietHoursLevel pushNotificationQuietHoursLevel : values()) {
                if (code == pushNotificationQuietHoursLevel.getValue()) {
                    return pushNotificationQuietHoursLevel;
                }
            }
            return NONE;
        }
    }

    public enum PushNotificationLevel {
        NONE(-100),
        PUSH_NOTIFICATION_LEVEL_ALL_MESSAGE(-1),
        PUSH_NOTIFICATION_LEVEL_DEFAULT(0),
        PUSH_NOTIFICATION_LEVEL_MENTION(1),
        PUSH_NOTIFICATION_LEVEL_MENTION_USERS(2),
        PUSH_NOTIFICATION_LEVEL_MENTION_ALL(4),
        PUSH_NOTIFICATION_LEVEL_BLOCKED(5);

        private int value;

        PushNotificationLevel(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static PushNotificationLevel setValue(int code) {
            for (PushNotificationLevel pushNotificationLevel : values()) {
                if (code == pushNotificationLevel.getValue()) {
                    return pushNotificationLevel;
                }
            }
            return NONE;
        }
    }

    public enum UltraGroupChannelType {
        ULTRA_GROUP_CHANNEL_TYPE_PUBLIC(0),
        ULTRA_GROUP_CHANNEL_TYPE_PRIVATE(1);

        private final int value;

        UltraGroupChannelType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static UltraGroupChannelType valueOf(int value) {
            for (UltraGroupChannelType ultraGroupChannelType : values()) {
                if (ultraGroupChannelType.value == value) {
                    return ultraGroupChannelType;
                }
            }
            return null;
        }
    }

    public enum UltraGroupChannelChangeType {
        ULTRA_GROUP_CHANNEL_CHANGE_TYPE_PUBLIC_TO_PRIVATE(2),
        ULTRA_GROUP_CHANNEL_CHANGE_TYPE_PRIVATE_TO_PUBLIC(3),
        ULTRA_GROUP_CHANNEL_CHANGE_TYPE_PUBLIC_TO_PRIVATE_USER_NOT_IN(6);

        private final int value;

        UltraGroupChannelChangeType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static UltraGroupChannelChangeType valueOf(int value) {
            for (UltraGroupChannelChangeType ultraGroupChannelChangeType : values()) {
                if (ultraGroupChannelChangeType.value == value) {
                    return ultraGroupChannelChangeType;
                }
            }
            return ULTRA_GROUP_CHANNEL_CHANGE_TYPE_PUBLIC_TO_PRIVATE;
        }
    }

    public enum ConnectReason {
        APP_CONNECT(0),
        NETWORK_CHANGE_CONNECT(1),
        FOREGROUND_CONNECT(2),
        REDIRECT_CONNECT(3),
        PING_TIMEOUT_CONNECT(4),
        NAVI_TIMEOUT_CONNECT(5),
        IPC_DISCONNECT(6),
        RTC_FORCE_REFRESH_NAVI(7),
        RTC_FORCE_CONNECT(8),
        MSG_RESP_TIMEOUT_CONNECT(9),
        RTC_VOIP_PUSH(10),
        DEVICE_TOKEN(11);

        public final int value;

        ConnectReason(int value) {
            this.value = value;
        }

        public static ConnectReason setValue(int value) {
            for (ConnectReason connectReason : values()) {
                if (value == connectReason.value) {
                    return connectReason;
                }
            }
            return APP_CONNECT;
        }
    }

    public enum TranslateStrategy {
        DEFAULT(0),
        AUTO_ON(1),
        AUTO_OFF(2);

        private final int value;

        TranslateStrategy(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static TranslateStrategy fromValue(int value) {
            for (TranslateStrategy translateStrategy : values()) {
                if (translateStrategy.value == value) {
                    return translateStrategy;
                }
            }
            return DEFAULT;
        }
    }

    public enum TranslateMode {
        MECHANICAL(0),
        INTELLIGENT(1);

        private final int value;

        TranslateMode(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static TranslateMode fromValue(int value) {
            for (TranslateMode translateMode : values()) {
                if (translateMode.value == value) {
                    return translateMode;
                }
            }
            return MECHANICAL;
        }
    }

    enum UserSetting {
        TRANSLATE_LANGUAGE(4),
        TRANSLATE_AUTO(5);

        private final int value;

        UserSetting(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }
}

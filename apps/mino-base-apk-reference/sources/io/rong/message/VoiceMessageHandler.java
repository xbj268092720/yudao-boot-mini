package io.rong.message;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class VoiceMessageHandler extends MessageHandler<VoiceMessage> {
    private static final String TAG = "VoiceMessageHandler";
    private static final String VOICE_PATH = "/voice/";

    public VoiceMessageHandler(Context context) {
        super(context);
    }

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, VoiceMessage model) throws Throwable {
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String str = FileUtils.getFileKey(message) + ".amr";
        File file = new File(uriObtainMediaFileSavedUri.toString() + VOICE_PATH + str);
        if (!TextUtils.isEmpty(model.getBase64()) && !file.exists()) {
            try {
                file = saveFile(Base64.decode(model.getBase64(), 2), uriObtainMediaFileSavedUri.toString() + VOICE_PATH, str);
            } catch (IOException e) {
                RLog.e(TAG, "IOException ", e);
            } catch (IllegalArgumentException e2) {
                RLog.e(TAG, "afterDecodeMessage Not Base64 Content!");
                RLog.e(TAG, "IllegalArgumentException ", e2);
            }
        }
        model.setUri(Uri.fromFile(file));
        model.setBase64(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // io.rong.message.MessageHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void encodeMessage(Message message) throws Throwable {
        VoiceMessage voiceMessage;
        File fileSaveFile;
        if (message.getContent() instanceof ReferenceMessage) {
            MessageContent referenceContent = ((ReferenceMessage) message.getContent()).getReferenceContent();
            if (!(referenceContent instanceof VoiceMessage)) {
                return;
            } else {
                voiceMessage = (VoiceMessage) referenceContent;
            }
        } else if (!(message.getContent() instanceof VoiceMessage)) {
            return;
        } else {
            voiceMessage = (VoiceMessage) message.getContent();
        }
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        byte[] byteFromUri = FileUtils.getByteFromUri(voiceMessage.getUri());
        try {
            voiceMessage.setBase64(Base64.encodeToString(byteFromUri, 2));
            fileSaveFile = saveFile(byteFromUri, uriObtainMediaFileSavedUri.toString() + VOICE_PATH, FileUtils.getFileKey(message) + ".amr");
        } catch (IOException e) {
            RLog.e(TAG, "IOException ", e);
            fileSaveFile = null;
            if (fileSaveFile == null) {
                return;
            } else {
                return;
            }
        } catch (IllegalArgumentException e2) {
            RLog.e(TAG, "beforeEncodeMessage Not Base64 Content!");
            RLog.e(TAG, "IllegalArgumentException ", e2);
            fileSaveFile = null;
            if (fileSaveFile == null) {
            }
        }
        if (fileSaveFile == null || !fileSaveFile.exists()) {
            return;
        }
        voiceMessage.setUri(Uri.fromFile(fileSaveFile));
    }

    private static File saveFile(byte[] data, String path, String fileName) throws Throwable {
        File file = new File(path);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            if (!file.exists() && !file.mkdirs()) {
                RLog.e(TAG, "Created folders unSuccessfully");
            }
            File file2 = new File(path + fileName);
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
            try {
                bufferedOutputStream2.write(data);
                bufferedOutputStream2.flush();
                bufferedOutputStream2.close();
                return file2;
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

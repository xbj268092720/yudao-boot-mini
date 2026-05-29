package io.rong.message;

import android.content.Context;
import android.net.Uri;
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
public class HQVoiceMessageHandler extends MessageHandler<HQVoiceMessage> {
    private static final String TAG = "HQVoiceMessageHandler";
    private static final String VOICE_PATH = "/hq_voice/";

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, HQVoiceMessage content) {
    }

    public HQVoiceMessageHandler(Context context) {
        super(context);
    }

    @Override // io.rong.message.MessageHandler
    public void encodeMessage(Message message) throws Throwable {
        HQVoiceMessage hQVoiceMessage;
        File fileSaveFile;
        if (message.getContent() instanceof ReferenceMessage) {
            MessageContent referenceContent = ((ReferenceMessage) message.getContent()).getReferenceContent();
            if (!(referenceContent instanceof HQVoiceMessage)) {
                return;
            } else {
                hQVoiceMessage = (HQVoiceMessage) referenceContent;
            }
        } else if (!(message.getContent() instanceof HQVoiceMessage)) {
            return;
        } else {
            hQVoiceMessage = (HQVoiceMessage) message.getContent();
        }
        if (FileUtils.isFileExistsWithUri(getContext(), hQVoiceMessage.getLocalPath())) {
            Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
            byte[] bArrFile2byte = FileUtils.file2byte(getContext(), hQVoiceMessage.getLocalPath());
            if (bArrFile2byte.length == 0) {
                RLog.e(TAG, "voiceData is empty");
                return;
            }
            try {
                fileSaveFile = saveFile(bArrFile2byte, uriObtainMediaFileSavedUri.toString() + VOICE_PATH, FileUtils.getFileKey(message) + ".aac");
            } catch (IOException e) {
                RLog.e(TAG, "IOException ", e);
                fileSaveFile = null;
            }
            if (fileSaveFile == null || !fileSaveFile.exists()) {
                return;
            }
            hQVoiceMessage.setLocalPath(Uri.fromFile(fileSaveFile));
            hQVoiceMessage.setName(fileSaveFile.getName());
        }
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

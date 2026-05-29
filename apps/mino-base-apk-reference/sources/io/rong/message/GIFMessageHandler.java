package io.rong.message;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.message.utils.BitmapUtil;
import java.io.File;

/* loaded from: classes3.dex */
public class GIFMessageHandler extends MessageHandler<GIFMessage> {
    private static final String IMAGE_LOCAL_PATH = "/image/local/";
    private static final String TAG = "GIFMessageHandler";

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, GIFMessage content) {
    }

    public GIFMessageHandler(Context context) {
        super(context);
    }

    @Override // io.rong.message.MessageHandler
    public void encodeMessage(Message message) {
        GIFMessage gIFMessage;
        if (message.getContent() instanceof ReferenceMessage) {
            MessageContent referenceContent = ((ReferenceMessage) message.getContent()).getReferenceContent();
            if (!(referenceContent instanceof GIFMessage)) {
                return;
            } else {
                gIFMessage = (GIFMessage) referenceContent;
            }
        } else if (!(message.getContent() instanceof GIFMessage)) {
            return;
        } else {
            gIFMessage = (GIFMessage) message.getContent();
        }
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String str = FileUtils.getFileKey(message) + ".gif";
        if (gIFMessage == null || !FileUtils.isValidateLocalUri(gIFMessage.getLocalUri())) {
            return;
        }
        if (new File(uriObtainMediaFileSavedUri.toString() + IMAGE_LOCAL_PATH + str).exists() || FileUtils.copyFileToInternal(getContext(), gIFMessage.getLocalUri(), uriObtainMediaFileSavedUri.toString() + IMAGE_LOCAL_PATH, str)) {
            gIFMessage.setLocalUri(Uri.parse("file://" + uriObtainMediaFileSavedUri.toString() + IMAGE_LOCAL_PATH + str));
        }
        Bitmap factoryBitmap = BitmapUtil.getFactoryBitmap(getContext(), gIFMessage.getLocalUri());
        if (factoryBitmap != null) {
            int width = factoryBitmap.getWidth();
            int height = factoryBitmap.getHeight();
            gIFMessage.setWidth(width);
            gIFMessage.setHeight(height);
            FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(getContext(), gIFMessage.getLocalUri());
            if (fileInfoByUri != null) {
                gIFMessage.setGifDataSize(fileInfoByUri.getSize());
                gIFMessage.setName(fileInfoByUri.getName());
            } else {
                RLog.e(TAG, "Document is null");
            }
        }
    }
}

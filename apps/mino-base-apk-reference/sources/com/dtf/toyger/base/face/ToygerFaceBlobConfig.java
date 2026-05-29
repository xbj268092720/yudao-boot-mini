package com.dtf.toyger.base.face;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.dtf.face.config.Upload;
import com.dtf.toyger.base.algorithm.ToygerBlobConfig;
import faceverify.g0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ToygerFaceBlobConfig extends ToygerBlobConfig {

    @JSONField(name = "collection")
    public List<String> collection;

    @JSONField(name = "desiredWidth")
    public int desiredWidth;

    @JSONField(name = "uploadImageType")
    public String uploadImageType;

    @JSONField(name = "upload_compress_rate")
    public float upload_compress_rate;

    public ToygerFaceBlobConfig() {
        this.upload_compress_rate = 0.7f;
        this.desiredWidth = 480;
        ArrayList arrayList = new ArrayList();
        this.collection = arrayList;
        arrayList.add(g0.SUB_TYPE_PANO);
        this.uploadImageType = "jpeg";
    }

    public static ToygerFaceBlobConfig from(Object obj, String str) {
        if (obj == null || str == null) {
            return new ToygerFaceBlobConfig();
        }
        ToygerFaceBlobConfig toygerFaceBlobConfigFrom = obj instanceof String ? (ToygerFaceBlobConfig) JSON.parseObject((String) obj, ToygerFaceBlobConfig.class) : from((Upload) obj);
        if (toygerFaceBlobConfigFrom.desiredWidth <= 0) {
            toygerFaceBlobConfigFrom.desiredWidth = 1280;
        }
        if (toygerFaceBlobConfigFrom.collection == null) {
            toygerFaceBlobConfigFrom.collection = new ArrayList();
        }
        toygerFaceBlobConfigFrom.pubkey = str;
        if (toygerFaceBlobConfigFrom.uploadImageType == null) {
            toygerFaceBlobConfigFrom.uploadImageType = "jpeg";
        }
        return toygerFaceBlobConfigFrom;
    }

    @Override // com.dtf.toyger.base.algorithm.ToygerBlobConfig
    public float getCompressRate() {
        return this.upload_compress_rate;
    }

    @Override // com.dtf.toyger.base.algorithm.ToygerBlobConfig
    public Integer getDesiredWidth() {
        return Integer.valueOf(this.desiredWidth);
    }

    public int getMinWidth(int i) {
        int i2 = this.desiredWidth;
        return i2 > i ? i : i2;
    }

    public ToygerFaceBlobConfig(float f, int i, String str, String str2) {
        this.upload_compress_rate = f;
        this.desiredWidth = i;
        this.pubkey = str;
        this.uploadImageType = str2;
    }

    private static ToygerFaceBlobConfig from(Upload upload) {
        ToygerFaceBlobConfig toygerFaceBlobConfig = new ToygerFaceBlobConfig();
        toygerFaceBlobConfig.upload_compress_rate = upload.upload_compress_rate;
        toygerFaceBlobConfig.collection = upload.collection;
        toygerFaceBlobConfig.desiredWidth = upload.desiredWidth;
        toygerFaceBlobConfig.uploadImageType = upload.uploadImageType;
        return toygerFaceBlobConfig;
    }
}

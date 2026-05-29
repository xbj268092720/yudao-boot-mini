package com.dtf.face.config;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import java.util.List;

/* loaded from: classes.dex */
public class Upload {

    @JSONField(name = "accessKeyId")
    public String accessKeyId;

    @JSONField(name = "accessKeySecret")
    public String accessKeySecret;

    @JSONField(name = "bucket")
    public String bucket;

    @JSONField(name = "captureConfig")
    public JSONArray captureConfig;

    @JSONField(name = "chameleonFileNamePrefix")
    public String chameleonFileNamePrefix;

    @JSONField(name = "chameleonUploadCompressRate")
    public float chameleonUploadCompressRate;

    @JSONField(name = "collectFileNamePrefix")
    public String collectFileNamePrefix;

    @JSONField(name = "collection")
    public List<String> collection;

    @JSONField(name = "desiredWidth")
    public int desiredWidth;

    @JSONField(name = "endpoint")
    public String endpoint;

    @JSONField(name = "isMirror")
    public Boolean isMirror;

    @JSONField(name = "photinusType")
    public int photinusType;

    @JSONField(name = "photinusVideo")
    public boolean photinusVideo;

    @JSONField(name = "ratio")
    public float ratio;

    @JSONField(name = "securityToken")
    public String securityToken;

    @JSONField(name = "uploadImageType")
    public String uploadImageType;

    @JSONField(name = "upload_compress_rate")
    public float upload_compress_rate;

    @JSONField(name = "photinusPicture")
    public boolean photinusPicture = true;

    @JSONField(name = "enableSmoothTransition")
    public boolean enableSmoothTransition = true;

    @JSONField(name = "encryptionDegrade")
    public boolean encryptionDegrade = false;

    @JSONField(name = "chameleonFrameEnable")
    public boolean chameleonFrameEnable = false;
}

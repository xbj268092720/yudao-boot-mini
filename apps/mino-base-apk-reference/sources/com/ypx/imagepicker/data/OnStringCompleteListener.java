package com.ypx.imagepicker.data;

import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.PickerError;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class OnStringCompleteListener extends OnPickerCompleteListener<String> {
    @Override // com.ypx.imagepicker.data.OnPickerCompleteListener
    public abstract void onPickComplete(String str);

    @Override // com.ypx.imagepicker.data.OnPickerCompleteListener, com.ypx.imagepicker.data.OnImagePickCompleteListener2
    public void onPickFailed(PickerError pickerError) {
    }

    @Override // com.ypx.imagepicker.data.OnPickerCompleteListener
    public /* bridge */ /* synthetic */ String onTransit(ArrayList arrayList) {
        return onTransit2((ArrayList<ImageItem>) arrayList);
    }

    @Override // com.ypx.imagepicker.data.OnPickerCompleteListener
    /* renamed from: onTransit, reason: avoid collision after fix types in other method */
    public String onTransit2(ArrayList<ImageItem> arrayList) {
        if (arrayList.size() <= 0 || arrayList.get(0) == null) {
            return null;
        }
        return arrayList.get(0).path;
    }

    @Override // com.ypx.imagepicker.data.OnPickerCompleteListener, com.ypx.imagepicker.data.OnImagePickCompleteListener
    public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
        onPickComplete(onTransit2(arrayList));
    }
}

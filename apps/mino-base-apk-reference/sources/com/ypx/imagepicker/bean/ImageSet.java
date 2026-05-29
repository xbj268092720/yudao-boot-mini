package com.ypx.imagepicker.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class ImageSet implements Serializable {
    public static final String ID_ALL_MEDIA = "-1";
    public static final String ID_ALL_VIDEO = "-2";
    public int count;
    public ImageItem cover;
    public String coverPath;
    public String id;
    public ArrayList<ImageItem> imageItems;
    public boolean isSelected = false;
    public String name;

    public boolean equals(Object obj) {
        String str;
        ImageSet imageSet = (ImageSet) obj;
        if (this == obj) {
            return true;
        }
        String str2 = this.id;
        if (str2 != null && imageSet != null && (str = imageSet.id) != null) {
            return str2.equals(str);
        }
        return super.equals(obj);
    }

    public ImageSet copy() {
        ImageSet imageSet = new ImageSet();
        imageSet.name = this.name;
        imageSet.coverPath = this.coverPath;
        imageSet.cover = this.cover;
        imageSet.isSelected = this.isSelected;
        ArrayList<ImageItem> arrayList = new ArrayList<>();
        imageSet.imageItems = arrayList;
        ArrayList<ImageItem> arrayList2 = this.imageItems;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return imageSet;
    }

    public ImageSet copy(boolean z) {
        ImageSet imageSet = new ImageSet();
        imageSet.name = this.name;
        imageSet.coverPath = this.coverPath;
        imageSet.cover = this.cover;
        imageSet.isSelected = this.isSelected;
        imageSet.imageItems = new ArrayList<>();
        ArrayList<ImageItem> arrayList = this.imageItems;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<ImageItem> it = this.imageItems.iterator();
            while (it.hasNext()) {
                ImageItem next = it.next();
                if (!z || !next.isVideo()) {
                    imageSet.imageItems.add(next.copy());
                }
            }
        }
        return imageSet;
    }

    public static ImageSet allImageSet(String str) {
        ImageSet imageSet = new ImageSet();
        imageSet.id = ID_ALL_MEDIA;
        imageSet.name = str;
        return imageSet;
    }

    public boolean isAllMedia() {
        String str = this.id;
        return str == null || str.equals(ID_ALL_MEDIA);
    }

    public boolean isAllVideo() {
        String str = this.id;
        return str != null && str.equals(ID_ALL_VIDEO);
    }
}

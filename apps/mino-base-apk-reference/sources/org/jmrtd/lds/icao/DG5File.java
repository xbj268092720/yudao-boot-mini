package org.jmrtd.lds.icao;

import java.io.InputStream;
import java.util.List;
import org.jmrtd.lds.DisplayedImageDataGroup;
import org.jmrtd.lds.DisplayedImageInfo;

/* loaded from: classes3.dex */
public class DG5File extends DisplayedImageDataGroup {
    public static final long serialVersionUID = 923840683207218244L;

    public DG5File(List<DisplayedImageInfo> list) {
        super(101, list, DisplayedImageInfo.DISPLAYED_PORTRAIT_TAG);
    }

    public DG5File(InputStream inputStream) {
        super(101, inputStream);
    }
}

package wishverify;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.util.ArrayMap;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class u extends v {
    public boolean o;
    public List<MediaFormat> p;
    public Map<MediaFormat, Integer> q;
    public Map<Integer, Integer> r;

    public u(Context context, s sVar) {
        super(sVar);
        this.p = new ArrayList();
        this.q = new ArrayMap();
        this.r = new ArrayMap();
        this.o = false;
    }

    @Override // wishverify.v
    public synchronized int a(MediaFormat mediaFormat) {
        int iAddTrack;
        synchronized (this) {
            if (this.e) {
                throw new IllegalStateException("muxer already started");
            }
            iAddTrack = this.b.addTrack(mediaFormat);
        }
        return iAddTrack;
        this.p.add(mediaFormat);
        this.q.put(mediaFormat, Integer.valueOf(iAddTrack));
        return iAddTrack;
    }

    @Override // wishverify.v
    public synchronized void a(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        Integer num = this.r.get(Integer.valueOf(i));
        if (num != null) {
            i = num.intValue();
        }
        synchronized (this) {
            if (this.d > 0) {
                this.b.writeSampleData(i, byteBuffer, bufferInfo);
            }
        }
    }
}

package io.rong.common.mp4compose.filter;

import android.opengl.GLES20;
import android.util.Pair;
import io.rong.common.mp4compose.gl.GlFramebufferObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class GlFilterGroup extends GlFilter {
    private final Collection<GlFilter> filters;
    private final ArrayList<Pair<GlFilter, GlFramebufferObject>> list;
    private int prevTexName;

    public GlFilterGroup(final GlFilter... glFilters) {
        this(Arrays.asList(glFilters));
    }

    public GlFilterGroup(final Collection<GlFilter> glFilters) {
        this.list = new ArrayList<>();
        this.filters = glFilters;
    }

    @Override // io.rong.common.mp4compose.filter.GlFilter
    public void setup() {
        super.setup();
        Collection<GlFilter> collection = this.filters;
        if (collection != null) {
            int size = collection.size();
            int i = 0;
            for (GlFilter glFilter : this.filters) {
                glFilter.setup();
                i++;
                this.list.add(Pair.create(glFilter, i < size ? new GlFramebufferObject() : null));
            }
        }
    }

    @Override // io.rong.common.mp4compose.filter.GlFilter
    public void release() {
        Iterator<Pair<GlFilter, GlFramebufferObject>> it = this.list.iterator();
        while (it.hasNext()) {
            Pair<GlFilter, GlFramebufferObject> next = it.next();
            if (next.first != null) {
                ((GlFilter) next.first).release();
            }
            if (next.second != null) {
                ((GlFramebufferObject) next.second).release();
            }
        }
        this.list.clear();
        super.release();
    }

    @Override // io.rong.common.mp4compose.filter.GlFilter
    public void setFrameSize(final int width, final int height) {
        super.setFrameSize(width, height);
        Iterator<Pair<GlFilter, GlFramebufferObject>> it = this.list.iterator();
        while (it.hasNext()) {
            Pair<GlFilter, GlFramebufferObject> next = it.next();
            if (next.first != null) {
                ((GlFilter) next.first).setFrameSize(width, height);
            }
            if (next.second != null) {
                ((GlFramebufferObject) next.second).setup(width, height);
            }
        }
    }

    @Override // io.rong.common.mp4compose.filter.GlFilter
    public void draw(final int texName, final GlFramebufferObject fbo) {
        this.prevTexName = texName;
        Iterator<Pair<GlFilter, GlFramebufferObject>> it = this.list.iterator();
        while (it.hasNext()) {
            Pair<GlFilter, GlFramebufferObject> next = it.next();
            if (next.second != null) {
                if (next.first != null) {
                    ((GlFramebufferObject) next.second).enable();
                    GLES20.glClear(16384);
                    ((GlFilter) next.first).draw(this.prevTexName, (GlFramebufferObject) next.second);
                }
                this.prevTexName = ((GlFramebufferObject) next.second).getTexName();
            } else {
                if (fbo != null) {
                    fbo.enable();
                } else {
                    GLES20.glBindFramebuffer(36160, 0);
                }
                if (next.first != null) {
                    ((GlFilter) next.first).draw(this.prevTexName, fbo);
                }
            }
        }
    }
}

package com.renderheads.AVPro.Video;

import android.os.Handler;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.twobigears.audio360exo2.OpusRenderer;

/* loaded from: classes2.dex */
public class RenderersFactory_Opus implements RenderersFactory {
    private RenderersFactory m_RenderersFactory;
    private AudioSink m_Sink;

    public RenderersFactory_Opus(AudioSink audioSink, RenderersFactory renderersFactory) {
        this.m_Sink = audioSink;
        this.m_RenderersFactory = renderersFactory;
    }

    @Override // androidx.media3.exoplayer.RenderersFactory
    public Renderer[] createRenderers(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
        Renderer[] rendererArrCreateRenderers = this.m_RenderersFactory.createRenderers(handler, videoRendererEventListener, audioRendererEventListener, textOutput, metadataOutput);
        for (int i = 0; i < rendererArrCreateRenderers.length; i++) {
            if (rendererArrCreateRenderers[i].getTrackType() == 1) {
                rendererArrCreateRenderers[i] = new OpusRenderer(this.m_Sink);
            }
        }
        return rendererArrCreateRenderers;
    }
}

package com.renderheads.AVPro.Video;

import android.content.Context;
import android.os.Handler;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.SonicAudioProcessor;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.audio.AudioCapabilities;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.renderheads.AVPro.Video.ZeroingAudioProcessor;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class RenderersFactory_CustomDefault implements RenderersFactory {
    private boolean m_AudioPassthrough;
    private MediaCodecSelector_Custom m_CodecSelector;
    private Context m_Context;
    private AudioSink m_CustomAudioSink;
    private DefaultRenderersFactory m_DefaultRenderersFactory;
    private int m_ExtensionRenderersMode;
    private PanAudioProcessor m_PanAudioProcessor;
    private boolean m_PreferSoftware;
    private SonicAudioProcessor m_SonicAudioProcessor;
    private VideoRendererEventListener m_VideoRendererEventListener;
    private ZeroingAudioProcessor m_ZeroAudioProcessor;
    private int m_iUnityAudioSampleRate;

    public RenderersFactory_CustomDefault(Context context, int i, boolean z, boolean z2, int i2, int i3, AudioInfoListener audioInfoListener, VideoRendererEventListener videoRendererEventListener, boolean z3) {
        this.m_PreferSoftware = z;
        this.m_AudioPassthrough = z2;
        this.m_iUnityAudioSampleRate = i2;
        this.m_CodecSelector = new MediaCodecSelector_Custom(z);
        this.m_VideoRendererEventListener = videoRendererEventListener;
        this.m_Context = context;
        this.m_ExtensionRenderersMode = i;
        DefaultRenderersFactory extensionRendererMode = new DefaultRenderersFactory(context).setExtensionRendererMode(i);
        this.m_DefaultRenderersFactory = extensionRendererMode;
        if (extensionRendererMode != null) {
            if (z3) {
                extensionRendererMode.forceEnableMediaCodecAsynchronousQueueing();
            } else {
                extensionRendererMode.forceDisableMediaCodecAsynchronousQueueing();
            }
        }
        CreateAudioProcessingChain(context, z2, i2, i3, audioInfoListener);
    }

    private ZeroingAudioProcessor CreateZeroAudioProcessor(int i, int i2) {
        ZeroingAudioProcessor zeroingAudioProcessor = new ZeroingAudioProcessor(i, new ZeroingAudioProcessor.AudioBufferSink() { // from class: com.renderheads.AVPro.Video.RenderersFactory_CustomDefault.1
        });
        zeroingAudioProcessor.SetOutputSampleRate(i2);
        return zeroingAudioProcessor;
    }

    public void CreateAudioProcessingChain(Context context, boolean z, int i, int i2, AudioInfoListener audioInfoListener) {
        int i3;
        AudioProcessor[] audioProcessorArr = new AudioProcessor[z ? 4 : 3];
        PanAudioProcessor panAudioProcessor = new PanAudioProcessor(audioInfoListener);
        this.m_PanAudioProcessor = panAudioProcessor;
        audioProcessorArr[0] = panAudioProcessor;
        if (z) {
            ZeroingAudioProcessor zeroingAudioProcessorCreateZeroAudioProcessor = CreateZeroAudioProcessor(i2, i);
            this.m_ZeroAudioProcessor = zeroingAudioProcessorCreateZeroAudioProcessor;
            audioProcessorArr[1] = zeroingAudioProcessorCreateZeroAudioProcessor;
            i3 = 2;
        } else {
            i3 = 1;
        }
        audioProcessorArr[i3] = new SilenceSkippingAudioProcessor();
        SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor();
        this.m_SonicAudioProcessor = sonicAudioProcessor;
        audioProcessorArr[i3 + 1] = sonicAudioProcessor;
        this.m_CustomAudioSink = new DefaultAudioSink.Builder().setAudioCapabilities(AudioCapabilities.getCapabilities(context)).setAudioProcessors(audioProcessorArr).setEnableFloatOutput(false).build();
    }

    public int GetAudioBufferedSampleCount() {
        ZeroingAudioProcessor zeroingAudioProcessor = this.m_ZeroAudioProcessor;
        if (zeroingAudioProcessor != null) {
            return zeroingAudioProcessor.GetAudioBufferedSampleCount();
        }
        return 0;
    }

    public float[] GrabAudio(int i, int i2) {
        ZeroingAudioProcessor zeroingAudioProcessor = this.m_ZeroAudioProcessor;
        if (zeroingAudioProcessor != null) {
            return zeroingAudioProcessor.PullAudioFromBuffer(i, i2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    @Override // androidx.media3.exoplayer.RenderersFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Renderer[] createRenderers(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
        Renderer[] rendererArrCreateRenderers = this.m_DefaultRenderersFactory.createRenderers(handler, this.m_VideoRendererEventListener, audioRendererEventListener, textOutput, metadataOutput);
        if (!this.m_PreferSoftware && this.m_CustomAudioSink == null) {
            return rendererArrCreateRenderers;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(rendererArrCreateRenderers));
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            int trackType = ((Renderer) arrayList.get(i)).getTrackType();
            if (trackType != 1) {
                if (trackType != 2 || (!this.m_PreferSoftware)) {
                    AVPLog.Debug("Adding renderer of type: " + trackType, new Object[0]);
                    arrayList2.add((Renderer) arrayList.get(i));
                }
            } else if (this.m_CustomAudioSink == null) {
            }
        }
        if (this.m_CustomAudioSink != null) {
            arrayList2.add(new MediaCodecAudioRenderer(this.m_Context, (MediaCodecSelector) this.m_CodecSelector, true, handler, audioRendererEventListener, this.m_CustomAudioSink));
        }
        if (this.m_PreferSoftware) {
            arrayList2.add(new MediaCodecVideoRenderer(this.m_Context, this.m_CodecSelector, 5000L, false, handler, this.m_VideoRendererEventListener, 50));
        }
        if (this.m_ExtensionRenderersMode != 0) {
            int size = arrayList2.size();
            if (this.m_ExtensionRenderersMode == 2) {
                size--;
            }
            try {
                arrayList2.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(Boolean.TRUE, 5000, handler, this.m_VideoRendererEventListener, 50));
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        }
        return (Renderer[]) arrayList2.toArray(new Renderer[arrayList2.size()]);
    }

    public void setAudioPan(float f) {
        PanAudioProcessor panAudioProcessor = this.m_PanAudioProcessor;
        if (panAudioProcessor != null) {
            panAudioProcessor.setPan(f);
        }
    }
}

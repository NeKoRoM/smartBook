package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.mediacodec.DefaultMediaCodecAdapterFactory;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.metadata.MetadataRenderer;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.text.TextRenderer;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.spherical.CameraMotionRenderer;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public class DefaultRenderersFactory implements RenderersFactory {

    /* JADX INFO: renamed from: a */
    private final Context f40457a;

    /* JADX INFO: renamed from: e */
    private boolean f40461e;

    /* JADX INFO: renamed from: g */
    private boolean f40463g;

    /* JADX INFO: renamed from: h */
    private boolean f40464h;

    /* JADX INFO: renamed from: b */
    private final DefaultMediaCodecAdapterFactory f40458b = new DefaultMediaCodecAdapterFactory();

    /* JADX INFO: renamed from: c */
    private int f40459c = 0;

    /* JADX INFO: renamed from: d */
    private long f40460d = com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* JADX INFO: renamed from: f */
    private MediaCodecSelector f40462f = MediaCodecSelector.f42260a;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ExtensionRendererMode {
    }

    public DefaultRenderersFactory(Context context) {
        this.f40457a = context;
    }

    @Override // androidx.media3.exoplayer.RenderersFactory
    /* JADX INFO: renamed from: a */
    public Renderer[] mo33492a(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
        ArrayList arrayList = new ArrayList();
        m33499h(this.f40457a, this.f40459c, this.f40462f, this.f40461e, handler, videoRendererEventListener, this.f40460d, arrayList);
        AudioSink audioSinkM33494c = m33494c(this.f40457a, this.f40463g, this.f40464h);
        if (audioSinkM33494c != null) {
            m33493b(this.f40457a, this.f40459c, this.f40462f, this.f40461e, audioSinkM33494c, handler, audioRendererEventListener, arrayList);
        }
        m33498g(this.f40457a, textOutput, handler.getLooper(), this.f40459c, arrayList);
        m33496e(this.f40457a, metadataOutput, handler.getLooper(), this.f40459c, arrayList);
        m33495d(this.f40457a, this.f40459c, arrayList);
        m33497f(this.f40457a, handler, this.f40459c, arrayList);
        return (Renderer[]) arrayList.toArray(new Renderer[0]);
    }

    /* JADX INFO: renamed from: b */
    protected void m33493b(Context context, int i3, MediaCodecSelector mediaCodecSelector, boolean z2, AudioSink audioSink, Handler handler, AudioRendererEventListener audioRendererEventListener, ArrayList arrayList) {
        String str;
        int i4;
        int i5;
        int i6;
        arrayList.add(new MediaCodecAudioRenderer(context, m33500i(), mediaCodecSelector, z2, handler, audioRendererEventListener, audioSink));
        if (i3 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i3 == 2) {
            size--;
        }
        try {
            try {
                i4 = size + 1;
                try {
                    arrayList.add(size, (Renderer) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                    str = "DefaultRenderersFactory";
                    try {
                        Log.m32764f(str, "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i4;
                        i4 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating MIDI extension", e3);
            }
        } catch (ClassNotFoundException unused3) {
            str = "DefaultRenderersFactory";
        }
        try {
            try {
                i5 = i4 + 1;
                try {
                    arrayList.add(i4, (Renderer) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioSink.class).newInstance(handler, audioRendererEventListener, audioSink));
                    Log.m32764f(str, "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused4) {
                    i4 = i5;
                    i5 = i4;
                }
            } catch (ClassNotFoundException unused5) {
            }
            try {
                try {
                    i6 = i5 + 1;
                    try {
                        arrayList.add(i5, (Renderer) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioSink.class).newInstance(handler, audioRendererEventListener, audioSink));
                        Log.m32764f(str, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused6) {
                        i5 = i6;
                        i6 = i5;
                    }
                } catch (ClassNotFoundException unused7) {
                }
                try {
                    arrayList.add(i6, (Renderer) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioSink.class).newInstance(handler, audioRendererEventListener, audioSink));
                    Log.m32764f(str, "Loaded FfmpegAudioRenderer.");
                } catch (ClassNotFoundException unused8) {
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e4);
                }
            } catch (Exception e5) {
                throw new RuntimeException("Error instantiating FLAC extension", e5);
            }
        } catch (Exception e6) {
            throw new RuntimeException("Error instantiating Opus extension", e6);
        }
    }

    /* JADX INFO: renamed from: c */
    protected AudioSink m33494c(Context context, boolean z2, boolean z3) {
        return new DefaultAudioSink.Builder(context).m34731k(z2).m34730j(z3).m34729i();
    }

    /* JADX INFO: renamed from: d */
    protected void m33495d(Context context, int i3, ArrayList arrayList) {
        arrayList.add(new CameraMotionRenderer());
    }

    /* JADX INFO: renamed from: e */
    protected void m33496e(Context context, MetadataOutput metadataOutput, Looper looper, int i3, ArrayList arrayList) {
        arrayList.add(new MetadataRenderer(metadataOutput, looper));
    }

    /* JADX INFO: renamed from: f */
    protected void m33497f(Context context, Handler handler, int i3, ArrayList arrayList) {
    }

    /* JADX INFO: renamed from: g */
    protected void m33498g(Context context, TextOutput textOutput, Looper looper, int i3, ArrayList arrayList) {
        arrayList.add(new TextRenderer(textOutput, looper));
    }

    /* JADX INFO: renamed from: h */
    protected void m33499h(Context context, int i3, MediaCodecSelector mediaCodecSelector, boolean z2, Handler handler, VideoRendererEventListener videoRendererEventListener, long j3, ArrayList arrayList) {
        String str;
        int i4;
        arrayList.add(new MediaCodecVideoRenderer(context, m33500i(), mediaCodecSelector, j3, z2, handler, videoRendererEventListener, 50));
        if (i3 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i3 == 2) {
            size--;
        }
        try {
            try {
                i4 = size + 1;
                try {
                    arrayList.add(size, (Renderer) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(Long.valueOf(j3), handler, videoRendererEventListener, 50));
                    str = "DefaultRenderersFactory";
                    try {
                        Log.m32764f(str, "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i4;
                        i4 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating VP9 extension", e3);
            }
        } catch (ClassNotFoundException unused3) {
            str = "DefaultRenderersFactory";
        }
        try {
            arrayList.add(i4, (Renderer) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(Long.valueOf(j3), handler, videoRendererEventListener, 50));
            Log.m32764f(str, "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused4) {
        } catch (Exception e4) {
            throw new RuntimeException("Error instantiating AV1 extension", e4);
        }
    }

    /* JADX INFO: renamed from: i */
    protected MediaCodecAdapter.Factory m33500i() {
        return this.f40458b;
    }
}

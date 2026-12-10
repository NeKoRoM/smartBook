package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.ResourceBusyException;
import android.os.Build;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.KeysExpiredException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z9 */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C22880z9 {
    /* JADX INFO: renamed from: a */
    private static c52.EnumC21389a m143526a(Throwable th) {
        c52.EnumC21389a enumC21389a;
        if (th instanceof ExoPlaybackException) {
            c52.EnumC21389a enumC21389aM143527b = m143527b(th);
            if (enumC21389aM143527b != null) {
                return enumC21389aM143527b;
            }
            Throwable cause = th.getCause();
            c52.EnumC21389a enumC21389aM143526a = cause != null ? m143526a(cause) : null;
            if (enumC21389aM143526a != null) {
                return enumC21389aM143526a;
            }
            enumC21389a = c52.EnumC21389a.f150781D;
        } else if (th instanceof ExoTimeoutException) {
            enumC21389a = c52.EnumC21389a.f150792i;
        } else if (th instanceof IllegalSeekPositionException) {
            enumC21389a = c52.EnumC21389a.f150793j;
        } else if (th instanceof MediaCodecUtil.DecoderQueryException) {
            enumC21389a = c52.EnumC21389a.f150794k;
        } else if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
            enumC21389a = c52.EnumC21389a.f150795l;
        } else if (th instanceof MediaCodecVideoDecoderException) {
            c52.EnumC21389a enumC21389aM143527b2 = m143527b(th);
            if (enumC21389aM143527b2 != null) {
                return enumC21389aM143527b2;
            }
            enumC21389a = c52.EnumC21389a.f150796m;
        } else if (th instanceof BehindLiveWindowException) {
            enumC21389a = c52.EnumC21389a.f150797n;
        } else if (th instanceof MediaCodec.CryptoException) {
            enumC21389a = c52.EnumC21389a.f150798o;
        } else if (th instanceof DrmSession.DrmSessionException) {
            Throwable cause2 = ((DrmSession.DrmSessionException) th).getCause();
            if (cause2 == null) {
                enumC21389a = c52.EnumC21389a.f150800q;
            } else if ((Build.VERSION.SDK_INT < 23 || !AbstractC2665q3.m34502a(cause2)) && !(cause2 instanceof ResourceBusyException)) {
                enumC21389a = ((cause2 instanceof MediaCodec.CryptoException) || (cause2 instanceof KeysExpiredException)) ? c52.EnumC21389a.f150798o : c52.EnumC21389a.f150800q;
            } else {
                enumC21389a = c52.EnumC21389a.f150799p;
            }
        } else if (th instanceof HttpDataSource.CleartextNotPermittedException) {
            enumC21389a = c52.EnumC21389a.f150801r;
        } else if (th instanceof HttpDataSource.InvalidResponseCodeException) {
            int i3 = ((HttpDataSource.InvalidResponseCodeException) th).f80130f;
            if (i3 == 401) {
                enumC21389a = c52.EnumC21389a.f150802s;
            } else if (i3 != 403) {
                enumC21389a = i3 != 404 ? c52.EnumC21389a.f150805v : c52.EnumC21389a.f150804u;
            } else {
                enumC21389a = c52.EnumC21389a.f150803t;
            }
        } else if (th instanceof HttpDataSource.HttpDataSourceException) {
            enumC21389a = ((HttpDataSource.HttpDataSourceException) th).getCause() instanceof SSLHandshakeException ? c52.EnumC21389a.f150806w : c52.EnumC21389a.f150807x;
        } else if (th instanceof ParserException) {
            enumC21389a = c52.EnumC21389a.f150808y;
        } else if (th instanceof Loader.UnexpectedLoaderException) {
            enumC21389a = c52.EnumC21389a.f150809z;
        } else if ((th instanceof AudioSink.ConfigurationException) || (th instanceof AudioSink.InitializationException) || (th instanceof DefaultAudioSink.InvalidAudioTrackTimestampException)) {
            enumC21389a = c52.EnumC21389a.f150778A;
        } else if (th instanceof SubtitleDecoderException) {
            enumC21389a = c52.EnumC21389a.f150779B;
        } else {
            enumC21389a = ((th instanceof Cache.CacheException) || (th instanceof CacheDataSink.CacheDataSinkException)) ? c52.EnumC21389a.f150780C : c52.EnumC21389a.f150781D;
        }
        return enumC21389a;
    }

    /* JADX INFO: renamed from: b */
    private static c52.EnumC21389a m143527b(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null) {
            return null;
        }
        boolean z2 = cause instanceof MediaCodec.CodecException;
        if (!z2 && !(cause instanceof IllegalStateException) && !(cause instanceof IllegalArgumentException)) {
            return null;
        }
        StackTraceElement[] stackTrace = cause.getStackTrace();
        Intrinsics.m151741g(stackTrace);
        if ((stackTrace.length == 0) || !stackTrace[0].isNativeMethod() || !Intrinsics.m151739e(stackTrace[0].getClassName(), "android.media.MediaCodec")) {
            return null;
        }
        String methodName = stackTrace[0].getMethodName();
        if (methodName == null) {
            methodName = "";
        }
        if (Intrinsics.m151739e(methodName, "native_dequeueOutputBuffer")) {
            return c52.EnumC21389a.f150785b;
        }
        if (Intrinsics.m151739e(methodName, "native_dequeueInputBuffer")) {
            return c52.EnumC21389a.f150786c;
        }
        if (Intrinsics.m151739e(methodName, "native_stop")) {
            return c52.EnumC21389a.f150787d;
        }
        if (Intrinsics.m151739e(methodName, "native_setSurface")) {
            return c52.EnumC21389a.f150788e;
        }
        if (Intrinsics.m151739e(methodName, "releaseOutputBuffer")) {
            return c52.EnumC21389a.f150789f;
        }
        if (Intrinsics.m151739e(methodName, "native_queueSecureInputBuffer")) {
            return c52.EnumC21389a.f150790g;
        }
        if (z2) {
            return c52.EnumC21389a.f150791h;
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static c52 m143528c(@NotNull Throwable throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        return new c52(m143526a(throwable), throwable);
    }
}

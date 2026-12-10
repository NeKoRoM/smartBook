package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.ResourceBusyException;
import android.os.Build;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.KeysExpiredException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y9 */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C22820y9 {
    /* JADX INFO: renamed from: a */
    private static c52.EnumC21389a m143108a(Throwable th) {
        c52.EnumC21389a enumC21389a;
        if (th instanceof ExoPlaybackException) {
            c52.EnumC21389a enumC21389aM143109b = m143109b(th);
            if (enumC21389aM143109b != null) {
                return enumC21389aM143109b;
            }
            Throwable cause = th.getCause();
            c52.EnumC21389a enumC21389aM143108a = cause != null ? m143108a(cause) : null;
            if (enumC21389aM143108a != null) {
                return enumC21389aM143108a;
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
            c52.EnumC21389a enumC21389aM143109b2 = m143109b(th);
            if (enumC21389aM143109b2 != null) {
                return enumC21389aM143109b2;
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
            int i3 = ((HttpDataSource.InvalidResponseCodeException) th).f40145f;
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
    private static c52.EnumC21389a m143109b(Throwable th) {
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
    public static c52 m143110c(@NotNull Throwable throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        return new c52(m143108a(throwable), throwable);
    }
}

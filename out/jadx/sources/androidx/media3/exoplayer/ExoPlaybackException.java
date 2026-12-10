package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* JADX INFO: renamed from: r */
    public static final Bundleable.Creator f40465r = new Bundleable.Creator() { // from class: androidx.media3.exoplayer.k
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return ExoPlaybackException.m33501f(bundle);
        }
    };

    /* JADX INFO: renamed from: s */
    private static final String f40466s = Util.m33029t0(1001);

    /* JADX INFO: renamed from: t */
    private static final String f40467t = Util.m33029t0(1002);

    /* JADX INFO: renamed from: u */
    private static final String f40468u = Util.m33029t0(1003);

    /* JADX INFO: renamed from: v */
    private static final String f40469v = Util.m33029t0(1004);

    /* JADX INFO: renamed from: w */
    private static final String f40470w = Util.m33029t0(1005);

    /* JADX INFO: renamed from: x */
    private static final String f40471x = Util.m33029t0(1006);

    /* JADX INFO: renamed from: k */
    public final int f40472k;

    /* JADX INFO: renamed from: l */
    public final String f40473l;

    /* JADX INFO: renamed from: m */
    public final int f40474m;

    /* JADX INFO: renamed from: n */
    public final Format f40475n;

    /* JADX INFO: renamed from: o */
    public final int f40476o;

    /* JADX INFO: renamed from: p */
    public final MediaSource.MediaPeriodId f40477p;

    /* JADX INFO: renamed from: q */
    final boolean f40478q;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @UnstableApi
    public @interface Type {
    }

    private ExoPlaybackException(int i3, Throwable th, int i4) {
        this(i3, th, null, i4, null, -1, null, 4, false);
    }

    private ExoPlaybackException(int i3, Throwable th, String str, int i4, String str2, int i5, Format format, int i6, boolean z2) {
        this(m33506n(i3, str, str2, i5, format, i6), th, i4, i3, str2, i5, format, i6, null, SystemClock.elapsedRealtime(), z2);
    }

    private ExoPlaybackException(Bundle bundle) {
        super(bundle);
        this.f40472k = bundle.getInt(f40466s, 2);
        this.f40473l = bundle.getString(f40467t);
        this.f40474m = bundle.getInt(f40468u, -1);
        Bundle bundle2 = bundle.getBundle(f40469v);
        this.f40475n = bundle2 == null ? null : (Format) Format.f38924s0.fromBundle(bundle2);
        this.f40476o = bundle.getInt(f40470w, 4);
        this.f40478q = bundle.getBoolean(f40471x, false);
        this.f40477p = null;
    }

    private ExoPlaybackException(String str, Throwable th, int i3, int i4, String str2, int i5, Format format, int i6, MediaSource.MediaPeriodId mediaPeriodId, long j3, boolean z2) {
        super(str, th, i3, j3);
        Assertions.m32640a(!z2 || i4 == 1);
        Assertions.m32640a(th != null || i4 == 3);
        this.f40472k = i4;
        this.f40473l = str2;
        this.f40474m = i5;
        this.f40475n = format;
        this.f40476o = i6;
        this.f40477p = mediaPeriodId;
        this.f40478q = z2;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ExoPlaybackException m33501f(Bundle bundle) {
        return new ExoPlaybackException(bundle);
    }

    /* JADX INFO: renamed from: i */
    public static ExoPlaybackException m33502i(Throwable th, String str, int i3, Format format, int i4, boolean z2, int i5) {
        return new ExoPlaybackException(1, th, null, i5, str, i3, format, format == null ? 4 : i4, z2);
    }

    /* JADX INFO: renamed from: j */
    public static ExoPlaybackException m33503j(IOException iOException, int i3) {
        return new ExoPlaybackException(0, iOException, i3);
    }

    /* JADX INFO: renamed from: k */
    public static ExoPlaybackException m33504k(RuntimeException runtimeException) {
        return m33505m(runtimeException, 1000);
    }

    /* JADX INFO: renamed from: m */
    public static ExoPlaybackException m33505m(RuntimeException runtimeException, int i3) {
        return new ExoPlaybackException(2, runtimeException, i3);
    }

    /* JADX INFO: renamed from: n */
    private static String m33506n(int i3, String str, String str2, int i4, Format format, int i5) {
        String str3;
        if (i3 == 0) {
            str3 = "Source error";
        } else if (i3 != 1) {
            str3 = i3 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i4 + ", format=" + format + ", format_supported=" + Util.m32969X(i5);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX INFO: renamed from: g */
    ExoPlaybackException m33507g(MediaSource.MediaPeriodId mediaPeriodId) {
        return new ExoPlaybackException((String) Util.m32999i(getMessage()), getCause(), this.f39293b, this.f40472k, this.f40473l, this.f40474m, this.f40475n, this.f40476o, mediaPeriodId, this.f39294c, this.f40478q);
    }

    @Override // androidx.media3.common.PlaybackException, androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(f40466s, this.f40472k);
        bundle.putString(f40467t, this.f40473l);
        bundle.putInt(f40468u, this.f40474m);
        Format format = this.f40475n;
        if (format != null) {
            bundle.putBundle(f40469v, format.toBundle());
        }
        bundle.putInt(f40470w, this.f40476o);
        bundle.putBoolean(f40471x, this.f40478q);
        return bundle;
    }
}

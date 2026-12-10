package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class ExoPlaybackException extends PlaybackException {

    /* JADX INFO: renamed from: r */
    public static final Bundleable.Creator f73395r = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.d
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return ExoPlaybackException.m67264f(bundle);
        }
    };

    /* JADX INFO: renamed from: s */
    private static final String f73396s = Util.m74051q0(1001);

    /* JADX INFO: renamed from: t */
    private static final String f73397t = Util.m74051q0(1002);

    /* JADX INFO: renamed from: u */
    private static final String f73398u = Util.m74051q0(1003);

    /* JADX INFO: renamed from: v */
    private static final String f73399v = Util.m74051q0(1004);

    /* JADX INFO: renamed from: w */
    private static final String f73400w = Util.m74051q0(1005);

    /* JADX INFO: renamed from: x */
    private static final String f73401x = Util.m74051q0(1006);

    /* JADX INFO: renamed from: k */
    public final int f73402k;

    /* JADX INFO: renamed from: l */
    public final String f73403l;

    /* JADX INFO: renamed from: m */
    public final int f73404m;

    /* JADX INFO: renamed from: n */
    public final Format f73405n;

    /* JADX INFO: renamed from: o */
    public final int f73406o;

    /* JADX INFO: renamed from: p */
    public final MediaPeriodId f73407p;

    /* JADX INFO: renamed from: q */
    final boolean f73408q;

    /* JADX INFO: loaded from: classes.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private ExoPlaybackException(int i3, Throwable th, int i4) {
        this(i3, th, null, i4, null, -1, null, 4, false);
    }

    private ExoPlaybackException(int i3, Throwable th, String str, int i4, String str2, int i5, Format format, int i6, boolean z2) {
        this(m67269n(i3, str, str2, i5, format, i6), th, i4, i3, str2, i5, format, i6, null, SystemClock.elapsedRealtime(), z2);
    }

    private ExoPlaybackException(Bundle bundle) {
        super(bundle);
        this.f73402k = bundle.getInt(f73396s, 2);
        this.f73403l = bundle.getString(f73397t);
        this.f73404m = bundle.getInt(f73398u, -1);
        Bundle bundle2 = bundle.getBundle(f73399v);
        this.f73405n = bundle2 == null ? null : (Format) Format.f73575r0.fromBundle(bundle2);
        this.f73406o = bundle.getInt(f73400w, 4);
        this.f73408q = bundle.getBoolean(f73401x, false);
        this.f73407p = null;
    }

    private ExoPlaybackException(String str, Throwable th, int i3, int i4, String str2, int i5, Format format, int i6, MediaPeriodId mediaPeriodId, long j3, boolean z2) {
        super(str, th, i3, j3);
        Assertions.m73582a(!z2 || i4 == 1);
        Assertions.m73582a(th != null || i4 == 3);
        this.f73402k = i4;
        this.f73403l = str2;
        this.f73404m = i5;
        this.f73405n = format;
        this.f73406o = i6;
        this.f73407p = mediaPeriodId;
        this.f73408q = z2;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ ExoPlaybackException m67264f(Bundle bundle) {
        return new ExoPlaybackException(bundle);
    }

    /* JADX INFO: renamed from: i */
    public static ExoPlaybackException m67265i(Throwable th, String str, int i3, Format format, int i4, boolean z2, int i5) {
        return new ExoPlaybackException(1, th, null, i5, str, i3, format, format == null ? 4 : i4, z2);
    }

    /* JADX INFO: renamed from: j */
    public static ExoPlaybackException m67266j(IOException iOException, int i3) {
        return new ExoPlaybackException(0, iOException, i3);
    }

    /* JADX INFO: renamed from: k */
    public static ExoPlaybackException m67267k(RuntimeException runtimeException) {
        return m67268m(runtimeException, 1000);
    }

    /* JADX INFO: renamed from: m */
    public static ExoPlaybackException m67268m(RuntimeException runtimeException, int i3) {
        return new ExoPlaybackException(2, runtimeException, i3);
    }

    /* JADX INFO: renamed from: n */
    private static String m67269n(int i3, String str, String str2, int i4, Format format, int i5) {
        String str3;
        if (i3 == 0) {
            str3 = "Source error";
        } else if (i3 != 1) {
            str3 = i3 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i4 + ", format=" + format + ", format_supported=" + Util.m73993S(i5);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX INFO: renamed from: g */
    ExoPlaybackException m67270g(MediaPeriodId mediaPeriodId) {
        return new ExoPlaybackException((String) Util.m74036j(getMessage()), getCause(), this.f73989b, this.f73402k, this.f73403l, this.f73404m, this.f73405n, this.f73406o, mediaPeriodId, this.f73990c, this.f73408q);
    }

    @Override // com.google.android.exoplayer2.PlaybackException, com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(f73396s, this.f73402k);
        bundle.putString(f73397t, this.f73403l);
        bundle.putInt(f73398u, this.f73404m);
        Format format = this.f73405n;
        if (format != null) {
            bundle.putBundle(f73399v, format.toBundle());
        }
        bundle.putInt(f73400w, this.f73406o);
        bundle.putBoolean(f73401x, this.f73408q);
        return bundle;
    }
}

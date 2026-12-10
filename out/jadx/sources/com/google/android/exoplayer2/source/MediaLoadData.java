package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class MediaLoadData {

    /* JADX INFO: renamed from: a */
    public final int f77043a;

    /* JADX INFO: renamed from: b */
    public final int f77044b;

    /* JADX INFO: renamed from: c */
    public final Format f77045c;

    /* JADX INFO: renamed from: d */
    public final int f77046d;

    /* JADX INFO: renamed from: e */
    public final Object f77047e;

    /* JADX INFO: renamed from: f */
    public final long f77048f;

    /* JADX INFO: renamed from: g */
    public final long f77049g;

    public MediaLoadData(int i3) {
        this(i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
    }

    public MediaLoadData(int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
        this.f77043a = i3;
        this.f77044b = i4;
        this.f77045c = format;
        this.f77046d = i5;
        this.f77047e = obj;
        this.f77048f = j3;
        this.f77049g = j4;
    }
}

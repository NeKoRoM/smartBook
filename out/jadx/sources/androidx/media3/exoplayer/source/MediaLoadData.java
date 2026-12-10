package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class MediaLoadData {

    /* JADX INFO: renamed from: a */
    public final int f42641a;

    /* JADX INFO: renamed from: b */
    public final int f42642b;

    /* JADX INFO: renamed from: c */
    public final Format f42643c;

    /* JADX INFO: renamed from: d */
    public final int f42644d;

    /* JADX INFO: renamed from: e */
    public final Object f42645e;

    /* JADX INFO: renamed from: f */
    public final long f42646f;

    /* JADX INFO: renamed from: g */
    public final long f42647g;

    public MediaLoadData(int i3) {
        this(i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
    }

    public MediaLoadData(int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
        this.f42641a = i3;
        this.f42642b = i4;
        this.f42643c = format;
        this.f42644d = i5;
        this.f42645e = obj;
        this.f42646f = j3;
        this.f42647g = j4;
    }
}

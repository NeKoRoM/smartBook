package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class Download {

    /* JADX INFO: renamed from: a */
    public final DownloadRequest f76707a;

    /* JADX INFO: renamed from: b */
    public final int f76708b;

    /* JADX INFO: renamed from: c */
    public final long f76709c;

    /* JADX INFO: renamed from: d */
    public final long f76710d;

    /* JADX INFO: renamed from: e */
    public final long f76711e;

    /* JADX INFO: renamed from: f */
    public final int f76712f;

    /* JADX INFO: renamed from: g */
    public final int f76713g;

    /* JADX INFO: renamed from: h */
    final DownloadProgress f76714h;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FailureReason {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    public Download(DownloadRequest downloadRequest, int i3, long j3, long j4, long j5, int i4, int i5) {
        this(downloadRequest, i3, j3, j4, j5, i4, i5, new DownloadProgress());
    }

    public Download(DownloadRequest downloadRequest, int i3, long j3, long j4, long j5, int i4, int i5, DownloadProgress downloadProgress) {
        Assertions.m73586e(downloadProgress);
        boolean z2 = false;
        Assertions.m73582a((i5 == 0) == (i3 != 4));
        if (i4 != 0) {
            if (i3 != 2 && i3 != 0) {
                z2 = true;
            }
            Assertions.m73582a(z2);
        }
        this.f76707a = downloadRequest;
        this.f76708b = i3;
        this.f76709c = j3;
        this.f76710d = j4;
        this.f76711e = j5;
        this.f76712f = i4;
        this.f76713g = i5;
        this.f76714h = downloadProgress;
    }

    /* JADX INFO: renamed from: a */
    public long m70467a() {
        return this.f76714h.f76763a;
    }

    /* JADX INFO: renamed from: b */
    public float m70468b() {
        return this.f76714h.f76764b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m70469c() {
        int i3 = this.f76708b;
        return i3 == 3 || i3 == 4;
    }
}

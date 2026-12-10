package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Download {

    /* JADX INFO: renamed from: a */
    public final DownloadRequest f42317a;

    /* JADX INFO: renamed from: b */
    public final int f42318b;

    /* JADX INFO: renamed from: c */
    public final long f42319c;

    /* JADX INFO: renamed from: d */
    public final long f42320d;

    /* JADX INFO: renamed from: e */
    public final long f42321e;

    /* JADX INFO: renamed from: f */
    public final int f42322f;

    /* JADX INFO: renamed from: g */
    public final int f42323g;

    /* JADX INFO: renamed from: h */
    final DownloadProgress f42324h;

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
        Assertions.m32644e(downloadProgress);
        boolean z2 = false;
        Assertions.m32640a((i5 == 0) == (i3 != 4));
        if (i4 != 0) {
            if (i3 != 2 && i3 != 0) {
                z2 = true;
            }
            Assertions.m32640a(z2);
        }
        this.f42317a = downloadRequest;
        this.f42318b = i3;
        this.f42319c = j3;
        this.f42320d = j4;
        this.f42321e = j5;
        this.f42322f = i4;
        this.f42323g = i5;
        this.f42324h = downloadProgress;
    }

    /* JADX INFO: renamed from: a */
    public long m35667a() {
        return this.f42324h.f42373a;
    }

    /* JADX INFO: renamed from: b */
    public float m35668b() {
        return this.f42324h.f42374b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m35669c() {
        int i3 = this.f42318b;
        return i3 == 3 || i3 == 4;
    }
}

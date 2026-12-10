package kotlinx.atomicfu;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "initial", "Lkotlinx/atomicfu/TraceBase;", "trace", "Lkotlinx/atomicfu/AtomicRef;", "h", "(Ljava/lang/Object;Lkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicRef;", "g", "(Ljava/lang/Object;)Lkotlinx/atomicfu/AtomicRef;", "", "Lkotlinx/atomicfu/AtomicInt;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicInt;", "c", "(I)Lkotlinx/atomicfu/AtomicInt;", "", "Lkotlinx/atomicfu/AtomicLong;", "f", "(JLkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicLong;", "e", "(J)Lkotlinx/atomicfu/AtomicLong;", "", "Lkotlinx/atomicfu/AtomicBoolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlinx/atomicfu/TraceBase;)Lkotlinx/atomicfu/AtomicBoolean;", "a", "(Z)Lkotlinx/atomicfu/AtomicBoolean;", "atomicfu"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class AtomicFU {
    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean m158217a(boolean z2) {
        return m158218b(z2, TraceBase.None.f180656a);
    }

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean m158218b(boolean z2, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        return new AtomicBoolean(z2, trace);
    }

    /* JADX INFO: renamed from: c */
    public static final AtomicInt m158219c(int i3) {
        return m158220d(i3, TraceBase.None.f180656a);
    }

    /* JADX INFO: renamed from: d */
    public static final AtomicInt m158220d(int i3, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        return new AtomicInt(i3, trace);
    }

    /* JADX INFO: renamed from: e */
    public static final AtomicLong m158221e(long j3) {
        return m158222f(j3, TraceBase.None.f180656a);
    }

    /* JADX INFO: renamed from: f */
    public static final AtomicLong m158222f(long j3, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        return new AtomicLong(j3, trace);
    }

    /* JADX INFO: renamed from: g */
    public static final AtomicRef m158223g(Object obj) {
        return m158224h(obj, TraceBase.None.f180656a);
    }

    /* JADX INFO: renamed from: h */
    public static final AtomicRef m158224h(Object obj, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        return new AtomicRef(obj, trace);
    }
}

package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/utils/io/core/Output;", "", "value", "", "g", "(Lio/ktor/utils/io/core/Output;S)V", "h", "", "c", "(Lio/ktor/utils/io/core/Output;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "e", "(Lio/ktor/utils/io/core/Output;J)V", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Output;F)V", "", "a", "(Lio/ktor/utils/io/core/Output;D)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OutputPrimitivesKt {
    /* JADX INFO: renamed from: a */
    public static final void m148947a(Output output, double d3) throws InsufficientSpaceException {
        Intrinsics.m151744j(output, "<this>");
        int tailPosition = output.getTailPosition();
        if (output.getTailEndExclusive() - tailPosition <= 8) {
            m148952f(output, Double.doubleToRawLongBits(d3));
        } else {
            output.m148939x(tailPosition + 8);
            output.getTailMemory().putDouble(tailPosition, d3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m148948b(Output output, float f3) throws InsufficientSpaceException {
        Intrinsics.m151744j(output, "<this>");
        int tailPosition = output.getTailPosition();
        if (output.getTailEndExclusive() - tailPosition <= 4) {
            m148950d(output, Float.floatToRawIntBits(f3));
        } else {
            output.m148939x(tailPosition + 4);
            output.getTailMemory().putFloat(tailPosition, f3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m148949c(Output output, int i3) throws InsufficientSpaceException {
        Intrinsics.m151744j(output, "<this>");
        int tailPosition = output.getTailPosition();
        if (output.getTailEndExclusive() - tailPosition <= 4) {
            m148950d(output, i3);
        } else {
            output.m148939x(tailPosition + 4);
            output.getTailMemory().putInt(tailPosition, i3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static final void m148950d(Output output, int i3) throws InsufficientSpaceException {
        BufferPrimitivesKt.m148800j(output.m148938w(4), i3);
        output.m148927b();
    }

    /* JADX INFO: renamed from: e */
    public static final void m148951e(Output output, long j3) throws InsufficientSpaceException {
        Intrinsics.m151744j(output, "<this>");
        int tailPosition = output.getTailPosition();
        if (output.getTailEndExclusive() - tailPosition <= 8) {
            m148952f(output, j3);
        } else {
            output.m148939x(tailPosition + 8);
            output.getTailMemory().putLong(tailPosition, j3);
        }
    }

    /* JADX INFO: renamed from: f */
    private static final void m148952f(Output output, long j3) throws InsufficientSpaceException {
        BufferPrimitivesKt.m148801k(output.m148938w(8), j3);
        output.m148927b();
    }

    /* JADX INFO: renamed from: g */
    public static final void m148953g(Output output, short s2) throws InsufficientSpaceException {
        Intrinsics.m151744j(output, "<this>");
        int tailPosition = output.getTailPosition();
        if (output.getTailEndExclusive() - tailPosition <= 2) {
            m148954h(output, s2);
        } else {
            output.m148939x(tailPosition + 2);
            output.getTailMemory().putShort(tailPosition, s2);
        }
    }

    /* JADX INFO: renamed from: h */
    private static final void m148954h(Output output, short s2) throws InsufficientSpaceException {
        BufferPrimitivesKt.m148802l(output.m148938w(2), s2);
        output.m148927b();
    }
}

package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u0018"}, m150671d2 = {"Landroidx/collection/FloatFloatPair;", "", "", "first", "second", "a", "(FF)J", "", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "", "e", "(J)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)I", "other", "", "c", "(JLjava/lang/Object;)Z", "J", "getPackedValue$annotations", "()V", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class FloatFloatPair {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    /* JADX INFO: renamed from: a */
    public static long m2211a(float f3, float f4) {
        return m2212b((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
    }

    /* JADX INFO: renamed from: b */
    public static long m2212b(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2213c(long j3, Object obj) {
        return (obj instanceof FloatFloatPair) && j3 == ((FloatFloatPair) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: d */
    public static int m2214d(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: e */
    public static String m2215e(long j3) {
        return '(' + Float.intBitsToFloat((int) (j3 >> 32)) + ", " + Float.intBitsToFloat((int) (j3 & 4294967295L)) + ')';
    }

    public boolean equals(Object obj) {
        return m2213c(this.packedValue, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m2214d(this.packedValue);
    }

    public String toString() {
        return m2215e(this.packedValue);
    }
}

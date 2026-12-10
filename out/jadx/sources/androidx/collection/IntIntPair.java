package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u001a"}, m150671d2 = {"Landroidx/collection/IntIntPair;", "", "", "first", "second", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)J", "", "packedValue", "c", "(J)J", "", "h", "(J)Ljava/lang/String;", "g", "(J)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "e", "f", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class IntIntPair {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    private /* synthetic */ IntIntPair(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ IntIntPair m2253a(long j3) {
        return new IntIntPair(j3);
    }

    /* JADX INFO: renamed from: b */
    public static long m2254b(int i3, int i4) {
        return m2255c((((long) i4) & 4294967295L) | (((long) i3) << 32));
    }

    /* JADX INFO: renamed from: c */
    public static long m2255c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2256d(long j3, Object obj) {
        return (obj instanceof IntIntPair) && j3 == ((IntIntPair) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: e */
    public static final int m2257e(long j3) {
        return (int) (j3 >> 32);
    }

    /* JADX INFO: renamed from: f */
    public static final int m2258f(long j3) {
        return (int) (j3 & 4294967295L);
    }

    /* JADX INFO: renamed from: g */
    public static int m2259g(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: h */
    public static String m2260h(long j3) {
        return '(' + m2257e(j3) + ", " + m2258f(j3) + ')';
    }

    public boolean equals(Object obj) {
        return m2256d(this.packedValue, obj);
    }

    public int hashCode() {
        return m2259g(this.packedValue);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m2260h(this.packedValue);
    }
}

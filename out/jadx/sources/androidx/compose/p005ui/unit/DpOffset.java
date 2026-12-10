package androidx.compose.p005ui.unit;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087@\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\u00020\u00148FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\u00020\u00148FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0019\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/ui/unit/DpOffset;", "", "", "packedValue", "c", "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "Landroidx/compose/ui/unit/Dp;", "f", "(J)F", "getX-D9Ej5fM$annotations", "x", "g", "getY-D9Ej5fM$annotations", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class DpOffset {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f30635c = m23568c(0);

    /* JADX INFO: renamed from: d */
    private static final long f30636d = m23568c(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/unit/DpOffset$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/DpOffset;", "Zero", "J", "a", "()J", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m23576a() {
            return DpOffset.f30635c;
        }
    }

    private /* synthetic */ DpOffset(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ DpOffset m23567b(long j3) {
        return new DpOffset(j3);
    }

    /* JADX INFO: renamed from: c */
    public static long m23568c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m23569d(long j3, Object obj) {
        return (obj instanceof DpOffset) && j3 == ((DpOffset) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m23570e(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: f */
    public static final float m23571f(long j3) {
        return C1840Dp.m23553h(Float.intBitsToFloat((int) (j3 >> 32)));
    }

    /* JADX INFO: renamed from: g */
    public static final float m23572g(long j3) {
        return C1840Dp.m23553h(Float.intBitsToFloat((int) (j3 & 4294967295L)));
    }

    /* JADX INFO: renamed from: h */
    public static int m23573h(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: i */
    public static String m23574i(long j3) {
        if (j3 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) C1840Dp.m23557l(m23571f(j3))) + ", " + ((Object) C1840Dp.m23557l(m23572g(j3))) + ')';
    }

    public boolean equals(Object obj) {
        return m23569d(this.packedValue, obj);
    }

    public int hashCode() {
        return m23573h(this.packedValue);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m23574i(this.packedValue);
    }
}

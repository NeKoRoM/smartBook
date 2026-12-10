package androidx.compose.p005ui.geometry;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\b\u0087@\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010 \u001a\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0015\u001a\u0004\b\u001e\u0010\u0018\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/geometry/Size;", "", "", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)J", "", CampaignEx.JSON_KEY_AD_K, "(J)Z", "", "l", "(J)Ljava/lang/String;", "", "j", "(J)I", "other", "e", "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "", "i", "(J)F", "getWidth$annotations", "width", "g", "getHeight$annotations", "height", "h", "getMinDimension$annotations", "minDimension", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class Size {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f26389c = m17532d(0);

    /* JADX INFO: renamed from: d */
    private static final long f26390d = m17532d(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/geometry/Size$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Size;", "Zero", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "getZero-NH-jbRc$annotations", "Unspecified", "a", "getUnspecified-NH-jbRc$annotations", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m17542a() {
            return Size.f26390d;
        }

        /* JADX INFO: renamed from: b */
        public final long m17543b() {
            return Size.f26389c;
        }
    }

    private /* synthetic */ Size(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ Size m17531c(long j3) {
        return new Size(j3);
    }

    /* JADX INFO: renamed from: d */
    public static long m17532d(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17533e(long j3, Object obj) {
        return (obj instanceof Size) && j3 == ((Size) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m17534f(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: g */
    public static final float m17535g(long j3) {
        if (j3 == 9205357640488583168L) {
            InlineClassHelperKt.m17437a("Size is unspecified");
        }
        return Float.intBitsToFloat((int) (j3 & 4294967295L));
    }

    /* JADX INFO: renamed from: h */
    public static final float m17536h(long j3) {
        if (j3 == 9205357640488583168L) {
            InlineClassHelperKt.m17437a("Size is unspecified");
        }
        return Math.min(Float.intBitsToFloat((int) ((j3 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j3 & 2147483647L)));
    }

    /* JADX INFO: renamed from: i */
    public static final float m17537i(long j3) {
        if (j3 == 9205357640488583168L) {
            InlineClassHelperKt.m17437a("Size is unspecified");
        }
        return Float.intBitsToFloat((int) (j3 >> 32));
    }

    /* JADX INFO: renamed from: j */
    public static int m17538j(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m17539k(long j3) {
        if (j3 == 9205357640488583168L) {
            InlineClassHelperKt.m17437a("Size is unspecified");
        }
        long j4 = j3 & (~((((-9223372034707292160L) & j3) >>> 31) * ((long) (-1))));
        return ((j4 & 4294967295L) & (j4 >>> 32)) == 0;
    }

    /* JADX INFO: renamed from: l */
    public static String m17540l(long j3) {
        if (j3 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + GeometryUtilsKt.m17436a(m17537i(j3), 1) + ", " + GeometryUtilsKt.m17436a(m17535g(j3), 1) + ')';
    }

    public boolean equals(Object obj) {
        return m17533e(this.packedValue, obj);
    }

    public int hashCode() {
        return m17538j(this.packedValue);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m17540l(this.packedValue);
    }
}

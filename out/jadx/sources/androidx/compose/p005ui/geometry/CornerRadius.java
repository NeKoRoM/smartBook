package androidx.compose.p005ui.geometry;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u001cB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0019\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/ui/geometry/CornerRadius;", "", "", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "", "h", "(J)Ljava/lang/String;", "", "g", "(J)I", "other", "", "c", "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "", "e", "(J)F", "getX$annotations", "x", "f", "getY$annotations", "y", "Companion", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class CornerRadius {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f26361c = CornerRadiusKt.m17435b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/geometry/CornerRadius$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/CornerRadius;", "Zero", "J", "a", "()J", "getZero-kKHJgLs$annotations", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m17433a() {
            return CornerRadius.f26361c;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m17425b(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m17426c(long j3, Object obj) {
        return (obj instanceof CornerRadius) && j3 == ((CornerRadius) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m17427d(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: e */
    public static final float m17428e(long j3) {
        return Float.intBitsToFloat((int) (j3 >> 32));
    }

    /* JADX INFO: renamed from: f */
    public static final float m17429f(long j3) {
        return Float.intBitsToFloat((int) (j3 & 4294967295L));
    }

    /* JADX INFO: renamed from: g */
    public static int m17430g(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: h */
    public static String m17431h(long j3) {
        if (m17428e(j3) == m17429f(j3)) {
            return "CornerRadius.circular(" + GeometryUtilsKt.m17436a(m17428e(j3), 1) + ')';
        }
        return "CornerRadius.elliptical(" + GeometryUtilsKt.m17436a(m17428e(j3), 1) + ", " + GeometryUtilsKt.m17436a(m17429f(j3), 1) + ')';
    }

    public boolean equals(Object obj) {
        return m17426c(this.packedValue, obj);
    }

    public int hashCode() {
        return m17430g(this.packedValue);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m17431h(this.packedValue);
    }
}

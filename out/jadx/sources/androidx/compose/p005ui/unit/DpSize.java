package androidx.compose.p005ui.unit;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087@\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\u00020\u00068FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u00020\u00068FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m150671d2 = {"Landroidx/compose/ui/unit/DpSize;", "", "", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)J", "Landroidx/compose/ui/unit/Dp;", "width", "height", "e", "(JFF)J", "", "l", "(J)Ljava/lang/String;", "", CampaignEx.JSON_KEY_AD_K, "(J)I", "other", "", "g", "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "j", "(J)F", "getWidth-D9Ej5fM$annotations", "i", "getHeight-D9Ej5fM$annotations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class DpSize {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f30644c = m23580d(0);

    /* JADX INFO: renamed from: d */
    private static final long f30645d = m23580d(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/unit/DpSize$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/DpSize;", "Zero", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "Unspecified", "a", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m23590a() {
            return DpSize.f30645d;
        }

        /* JADX INFO: renamed from: b */
        public final long m23591b() {
            return DpSize.f30644c;
        }
    }

    private /* synthetic */ DpSize(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ DpSize m23579c(long j3) {
        return new DpSize(j3);
    }

    /* JADX INFO: renamed from: d */
    public static long m23580d(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: e */
    public static final long m23581e(long j3, float f3, float f4) {
        return m23580d((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m23582f(long j3, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = m23586j(j3);
        }
        if ((i3 & 2) != 0) {
            f4 = m23585i(j3);
        }
        return m23581e(j3, f3, f4);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m23583g(long j3, Object obj) {
        return (obj instanceof DpSize) && j3 == ((DpSize) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m23584h(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: i */
    public static final float m23585i(long j3) {
        return C1840Dp.m23553h(Float.intBitsToFloat((int) (j3 & 4294967295L)));
    }

    /* JADX INFO: renamed from: j */
    public static final float m23586j(long j3) {
        return C1840Dp.m23553h(Float.intBitsToFloat((int) (j3 >> 32)));
    }

    /* JADX INFO: renamed from: k */
    public static int m23587k(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: l */
    public static String m23588l(long j3) {
        if (j3 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) C1840Dp.m23557l(m23586j(j3))) + " x " + ((Object) C1840Dp.m23557l(m23585i(j3)));
    }

    public boolean equals(Object obj) {
        return m23583g(this.packedValue, obj);
    }

    public int hashCode() {
        return m23587k(this.packedValue);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m23588l(this.packedValue);
    }
}

package androidx.compose.p005ui.unit;

import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087@\u0018\u0000  2\u00020\u0001:\u0001!B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\u00020\u0000H\u0087\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/unit/IntOffset;", "", "", "packedValue", "c", "(J)J", "", "x", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JII)J", "other", CampaignEx.JSON_KEY_AD_K, "(JJ)J", "l", C13832nb.f102296q, "", "m", "(J)Ljava/lang/String;", "j", "(J)I", "", "f", "(JLjava/lang/Object;)Z", "a", "J", "getPackedValue$annotations", "()V", "h", "getX$annotations", "i", "getY$annotations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class IntOffset {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f30648c = m23596c(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/unit/IntOffset$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/IntOffset;", "Zero", "J", "a", "()J", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m23609a() {
            return IntOffset.f30648c;
        }
    }

    private /* synthetic */ IntOffset(long j3) {
        this.packedValue = j3;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ IntOffset m23595b(long j3) {
        return new IntOffset(j3);
    }

    /* JADX INFO: renamed from: c */
    public static long m23596c(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public static final long m23597d(long j3, int i3, int i4) {
        return m23596c((((long) i3) << 32) | (((long) i4) & 4294967295L));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ long m23598e(long j3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = (int) (j3 >> 32);
        }
        if ((i5 & 2) != 0) {
            i4 = (int) (4294967295L & j3);
        }
        return m23597d(j3, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m23599f(long j3, Object obj) {
        return (obj instanceof IntOffset) && j3 == ((IntOffset) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m23600g(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: h */
    public static final int m23601h(long j3) {
        return (int) (j3 >> 32);
    }

    /* JADX INFO: renamed from: i */
    public static final int m23602i(long j3) {
        return (int) (j3 & 4294967295L);
    }

    /* JADX INFO: renamed from: j */
    public static int m23603j(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: k */
    public static final long m23604k(long j3, long j4) {
        int i3 = ((int) (j3 >> 32)) - ((int) (j4 >> 32));
        return m23596c((((long) (((int) (j3 & 4294967295L)) - ((int) (j4 & 4294967295L)))) & 4294967295L) | (((long) i3) << 32));
    }

    /* JADX INFO: renamed from: l */
    public static final long m23605l(long j3, long j4) {
        int i3 = ((int) (j3 >> 32)) + ((int) (j4 >> 32));
        return m23596c((((long) (((int) (j3 & 4294967295L)) + ((int) (j4 & 4294967295L)))) & 4294967295L) | (((long) i3) << 32));
    }

    /* JADX INFO: renamed from: m */
    public static String m23606m(long j3) {
        return '(' + m23601h(j3) + ", " + m23602i(j3) + ')';
    }

    /* JADX INFO: renamed from: n */
    public static final long m23607n(long j3) {
        int i3 = -((int) (j3 >> 32));
        return m23596c((((long) (-((int) (j3 & 4294967295L)))) & 4294967295L) | (((long) i3) << 32));
    }

    public boolean equals(Object obj) {
        return m23599f(this.packedValue, obj);
    }

    public int hashCode() {
        return m23603j(this.packedValue);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m23606m(this.packedValue);
    }
}

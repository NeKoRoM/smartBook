package androidx.compose.p005ui.unit;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/unit/TextUnitType;", "", "", "type", "e", "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", "f", "(JLjava/lang/Object;)Z", "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class TextUnitType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f30668c = m23675e(0);

    /* JADX INFO: renamed from: d */
    private static final long f30669d = m23675e(4294967296L);

    /* JADX INFO: renamed from: e */
    private static final long f30670e = m23675e(8589934592L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long type;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/unit/TextUnitType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/TextUnitType;", "Unspecified", "J", "c", "()J", "Sp", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Em", "a", "ui-unit_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m23681a() {
            return TextUnitType.f30670e;
        }

        /* JADX INFO: renamed from: b */
        public final long m23682b() {
            return TextUnitType.f30669d;
        }

        /* JADX INFO: renamed from: c */
        public final long m23683c() {
            return TextUnitType.f30668c;
        }
    }

    private /* synthetic */ TextUnitType(long j3) {
        this.type = j3;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ TextUnitType m23674d(long j3) {
        return new TextUnitType(j3);
    }

    /* JADX INFO: renamed from: e */
    public static long m23675e(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m23676f(long j3, Object obj) {
        return (obj instanceof TextUnitType) && j3 == ((TextUnitType) obj).getType();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m23677g(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: h */
    public static int m23678h(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: i */
    public static String m23679i(long j3) {
        if (m23677g(j3, f30668c)) {
            return "Unspecified";
        }
        if (m23677g(j3, f30669d)) {
            return "Sp";
        }
        return m23677g(j3, f30670e) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m23676f(this.type, obj);
    }

    public int hashCode() {
        return m23678h(this.type);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getType() {
        return this.type;
    }

    public String toString() {
        return m23679i(this.type);
    }
}

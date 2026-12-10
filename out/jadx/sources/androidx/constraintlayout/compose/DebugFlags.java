package androidx.constraintlayout.compose;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, m150671d2 = {"Landroidx/constraintlayout/compose/DebugFlags;", "", "", "flags", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", "h", "(I)Ljava/lang/String;", "g", "other", "", "c", "(ILjava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Z", "showBounds", "f", "showPaths", "e", "showKeyPositions", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class DebugFlags {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f31169c = m24048b(0);

    /* JADX INFO: renamed from: d */
    private static final int f31170d = m24048b(-1);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int flags;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/constraintlayout/compose/DebugFlags$Companion;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/DebugFlags;", "None", "I", "a", "()I", "", "BOUNDS_FLAG", "KEY_POSITIONS_FLAG", "PATHS_FLAG", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m24056a() {
            return DebugFlags.f31169c;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m24048b(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m24049c(int i3, Object obj) {
        return (obj instanceof DebugFlags) && i3 == ((DebugFlags) obj).getFlags();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m24050d(int i3) {
        return (i3 & 1) > 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m24051e(int i3) {
        return (i3 & 4) > 0;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m24052f(int i3) {
        return (i3 & 2) > 0;
    }

    /* JADX INFO: renamed from: g */
    public static int m24053g(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public static String m24054h(int i3) {
        return "DebugFlags(showBounds = " + m24050d(i3) + ", showPaths = " + m24052f(i3) + ", showKeyPositions = " + m24051e(i3) + ')';
    }

    public boolean equals(Object obj) {
        return m24049c(this.flags, obj);
    }

    public int hashCode() {
        return m24053g(this.flags);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ int getFlags() {
        return this.flags;
    }

    public String toString() {
        return m24054h(this.flags);
    }
}

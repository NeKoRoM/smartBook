package androidx.compose.foundation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "", "", "zOrder", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "", "h", "(I)Ljava/lang/String;", "g", "other", "", "e", "(ILjava/lang/Object;)Z", "a", "I", "getZOrder", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class AndroidExternalSurfaceZOrder {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final int f5460c = m3824d(0);

    /* JADX INFO: renamed from: d */
    private static final int f5461d = m3824d(1);

    /* JADX INFO: renamed from: e */
    private static final int f5462e = m3824d(2);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int zOrder;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/foundation/AndroidExternalSurfaceZOrder$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "Behind", "I", "a", "()I", "MediaOverlay", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "OnTop", "c", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m3830a() {
            return AndroidExternalSurfaceZOrder.f5460c;
        }

        /* JADX INFO: renamed from: b */
        public final int m3831b() {
            return AndroidExternalSurfaceZOrder.f5461d;
        }

        /* JADX INFO: renamed from: c */
        public final int m3832c() {
            return AndroidExternalSurfaceZOrder.f5462e;
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m3824d(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3825e(int i3, Object obj) {
        return (obj instanceof AndroidExternalSurfaceZOrder) && i3 == ((AndroidExternalSurfaceZOrder) obj).getZOrder();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m3826f(int i3, int i4) {
        return i3 == i4;
    }

    /* JADX INFO: renamed from: g */
    public static int m3827g(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: h */
    public static String m3828h(int i3) {
        return "AndroidExternalSurfaceZOrder(zOrder=" + i3 + ')';
    }

    public boolean equals(Object obj) {
        return m3825e(this.zOrder, obj);
    }

    public int hashCode() {
        return m3827g(this.zOrder);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ int getZOrder() {
        return this.zOrder;
    }

    public String toString() {
        return m3828h(this.zOrder);
    }
}

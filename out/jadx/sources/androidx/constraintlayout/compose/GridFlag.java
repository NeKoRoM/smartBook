package androidx.constraintlayout.compose;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087@\u0018\u0000 \u00052\u00020\u0001:\u0001\u0015B\u001d\b\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u0016"}, m150671d2 = {"Landroidx/constraintlayout/compose/GridFlag;", "", "", "isPlaceLayoutsOnSpansFirst", "isSubGridByColRow", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZ)I", "", "value", "a", "(I)I", "", "g", "(I)Ljava/lang/String;", "e", "other", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILjava/lang/Object;)Z", "I", "f", "(I)Z", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class GridFlag {

    /* JADX INFO: renamed from: c */
    private static final int f31212c = m24078c(false, false, 3, null);

    /* JADX INFO: renamed from: d */
    private static final int f31213d = m24078c(true, false, 2, null);

    /* JADX INFO: renamed from: e */
    private static final int f31214e = m24078c(false, true, 1, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: a */
    private static int m24076a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private static int m24077b(boolean z2, boolean z3) {
        return m24076a((z2 ? 0 : 2) | (z3 ? 1 : 0));
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m24078c(boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        return m24077b(z2, z3);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m24079d(int i3, Object obj) {
        return (obj instanceof GridFlag) && i3 == ((GridFlag) obj).getValue();
    }

    /* JADX INFO: renamed from: e */
    public static int m24080e(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m24081f(int i3) {
        return (i3 & 2) == 0;
    }

    /* JADX INFO: renamed from: g */
    public static String m24082g(int i3) {
        return "GridFlag(isPlaceLayoutsOnSpansFirst = " + m24081f(i3) + ')';
    }

    public boolean equals(Object obj) {
        return m24079d(this.value, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m24080e(this.value);
    }

    public String toString() {
        return m24082g(this.value);
    }
}

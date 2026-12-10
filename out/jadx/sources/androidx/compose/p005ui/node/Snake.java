package androidx.compose.p005ui.node;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u0011\u0010\"\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0010R\u0014\u0010&\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010!R\u0014\u0010(\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010!\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006)"}, m150671d2 = {"Landroidx/compose/ui/node/Snake;", "", "", "data", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I)[I", "Landroidx/compose/ui/node/IntStack;", "diagonals", "", "a", "([ILandroidx/compose/ui/node/IntStack;)V", "", "m", "([I)Ljava/lang/String;", "", CampaignEx.JSON_KEY_AD_K, "([I)I", "other", "", "c", "([ILjava/lang/Object;)Z", "[I", "getData", "()[I", "i", "startX", "j", "startY", "e", "endX", "f", "endY", "h", "([I)Z", "reverse", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "diagonalSize", "g", "hasAdditionOrRemoval", "l", "isAddition", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
final class Snake {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int[] data;

    /* JADX INFO: renamed from: a */
    public static final void m20728a(int[] iArr, IntStack intStack) {
        if (!m20734g(iArr)) {
            intStack.m20080g(m20736i(iArr), m20737j(iArr), m20732e(iArr) - m20736i(iArr));
            return;
        }
        if (m20735h(iArr)) {
            intStack.m20080g(m20736i(iArr), m20737j(iArr), m20731d(iArr));
        } else if (m20739l(iArr)) {
            intStack.m20080g(m20736i(iArr), m20737j(iArr) + 1, m20731d(iArr));
        } else {
            intStack.m20080g(m20736i(iArr) + 1, m20737j(iArr), m20731d(iArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public static int[] m20729b(int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20730c(int[] iArr, Object obj) {
        return (obj instanceof Snake) && Intrinsics.m151739e(iArr, ((Snake) obj).getData());
    }

    /* JADX INFO: renamed from: d */
    public static final int m20731d(int[] iArr) {
        return Math.min(m20732e(iArr) - m20736i(iArr), m20733f(iArr) - m20737j(iArr));
    }

    /* JADX INFO: renamed from: e */
    public static final int m20732e(int[] iArr) {
        return iArr[2];
    }

    /* JADX INFO: renamed from: f */
    public static final int m20733f(int[] iArr) {
        return iArr[3];
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m20734g(int[] iArr) {
        return m20733f(iArr) - m20737j(iArr) != m20732e(iArr) - m20736i(iArr);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m20735h(int[] iArr) {
        return iArr[4] != 0;
    }

    /* JADX INFO: renamed from: i */
    public static final int m20736i(int[] iArr) {
        return iArr[0];
    }

    /* JADX INFO: renamed from: j */
    public static final int m20737j(int[] iArr) {
        return iArr[1];
    }

    /* JADX INFO: renamed from: k */
    public static int m20738k(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: l */
    private static final boolean m20739l(int[] iArr) {
        return m20733f(iArr) - m20737j(iArr) > m20732e(iArr) - m20736i(iArr);
    }

    /* JADX INFO: renamed from: m */
    public static String m20740m(int[] iArr) {
        return "Snake(" + m20736i(iArr) + ',' + m20737j(iArr) + ',' + m20732e(iArr) + ',' + m20733f(iArr) + ',' + m20735h(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m20730c(this.data, obj);
    }

    public int hashCode() {
        return m20738k(this.data);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final /* synthetic */ int[] getData() {
        return this.data;
    }

    public String toString() {
        return m20740m(this.data);
    }
}

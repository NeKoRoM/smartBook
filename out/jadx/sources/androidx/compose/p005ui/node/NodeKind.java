package androidx.compose.p005ui.node;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/node/NodeKind;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "mask", "a", "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/String;", "c", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", "getMask", "()I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class NodeKind<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int mask;

    /* JADX INFO: renamed from: a */
    public static int m20631a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20632b(int i3, Object obj) {
        return (obj instanceof NodeKind) && i3 == ((NodeKind) obj).getMask();
    }

    /* JADX INFO: renamed from: c */
    public static int m20633c(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static String m20634d(int i3) {
        return "NodeKind(mask=" + i3 + ')';
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ int getMask() {
        return this.mask;
    }

    public boolean equals(Object obj) {
        return m20632b(this.mask, obj);
    }

    public int hashCode() {
        return m20633c(this.mask);
    }

    public String toString() {
        return m20634d(this.mask);
    }
}

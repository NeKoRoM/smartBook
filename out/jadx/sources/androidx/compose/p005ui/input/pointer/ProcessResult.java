package androidx.compose.p005ui.input.pointer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/ProcessResult;", "", "", "value", "a", "(I)I", "", "f", "(I)Ljava/lang/String;", "e", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Z", "dispatchedToAPointerInputModifier", "c", "anyMovementConsumed", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class ProcessResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: a */
    public static int m19487a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19488b(int i3, Object obj) {
        return (obj instanceof ProcessResult) && i3 == ((ProcessResult) obj).getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m19489c(int i3) {
        return (i3 & 2) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19490d(int i3) {
        return (i3 & 1) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m19491e(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: f */
    public static String m19492f(int i3) {
        return "ProcessResult(value=" + i3 + ')';
    }

    public boolean equals(Object obj) {
        return m19488b(this.value, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m19491e(this.value);
    }

    public String toString() {
        return m19492f(this.value);
    }
}

package androidx.compose.foundation.contextmenu;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u001a1\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\f\u001a'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a'\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m150671d2 = {"", C14170v8.h.f104147L, "popupLength", "windowLength", "", "closeAffinity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IIIZ)I", "h", "(IIIZ)Z", "g", "e", "(IIZ)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "a", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ContextMenuPopupPositionProvider_androidKt {
    /* JADX INFO: renamed from: a */
    private static final int m4327a(int i3, int i4, boolean z2) {
        return m4332f(i3, i4, !z2);
    }

    /* JADX INFO: renamed from: b */
    public static final int m4328b(int i3, int i4, int i5, boolean z2) {
        if (i4 >= i5) {
            return m4332f(i4, i5, z2);
        }
        if (m4333g(i3, i4, i5, z2)) {
            return m4331e(i3, i4, z2);
        }
        return m4334h(i3, i4, i5, z2) ? m4330d(i3, i4, z2) : m4327a(i4, i5, z2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m4329c(int i3, int i4, int i5, boolean z2, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z2 = true;
        }
        return m4328b(i3, i4, i5, z2);
    }

    /* JADX INFO: renamed from: d */
    private static final int m4330d(int i3, int i4, boolean z2) {
        return m4331e(i3, i4, !z2);
    }

    /* JADX INFO: renamed from: e */
    private static final int m4331e(int i3, int i4, boolean z2) {
        return z2 ? i3 : i3 - i4;
    }

    /* JADX INFO: renamed from: f */
    private static final int m4332f(int i3, int i4, boolean z2) {
        if (z2) {
            return 0;
        }
        return i4 - i3;
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m4333g(int i3, int i4, int i5, boolean z2) {
        return m4334h(i3, i4, i5, !z2);
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m4334h(int i3, int i4, int i5, boolean z2) {
        if (z2) {
            if (i4 > i3) {
                return false;
            }
        } else if (i5 - i4 <= i3) {
            return false;
        }
        return true;
    }
}

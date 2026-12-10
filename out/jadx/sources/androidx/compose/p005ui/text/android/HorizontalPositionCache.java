package androidx.compose.p005ui.text.android;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/text/android/HorizontalPositionCache;", "", "Landroidx/compose/ui/text/android/TextLayout;", TtmlNode.TAG_LAYOUT, "<init>", "(Landroidx/compose/ui/text/android/TextLayout;)V", "", "offset", "", "upstream", "cache", "primary", "", "a", "(IZZZ)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)F", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Landroidx/compose/ui/text/android/TextLayout;", "getLayout", "()Landroidx/compose/ui/text/android/TextLayout;", "I", "cachedKey", "F", "cachedValue", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class HorizontalPositionCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextLayout layout;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int cachedKey = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float cachedValue;

    public HorizontalPositionCache(TextLayout textLayout) {
        this.layout = textLayout;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX INFO: renamed from: a */
    private final float m22489a(int offset, boolean upstream, boolean cache, boolean primary) {
        boolean z2;
        int i3 = 1;
        if (upstream) {
            int iM22496a = LayoutCompat_androidKt.m22496a(this.layout.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String(), offset, upstream);
            int iM22597v = this.layout.m22597v(iM22496a);
            int iM22591p = this.layout.m22591p(iM22496a);
            if (offset == iM22597v || offset == iM22591p) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        int i4 = offset * 4;
        if (!primary) {
            i3 = z2 ? 2 : 3;
        } else if (z2) {
            i3 = 0;
        }
        int i5 = i4 + i3;
        if (this.cachedKey == i5) {
            return this.cachedValue;
        }
        float fM22568A = primary ? this.layout.m22568A(offset, upstream) : this.layout.m22570D(offset, upstream);
        if (cache) {
            this.cachedKey = i5;
            this.cachedValue = fM22568A;
        }
        return fM22568A;
    }

    /* JADX INFO: renamed from: b */
    public final float m22490b(int offset) {
        return m22489a(offset, false, false, true);
    }

    /* JADX INFO: renamed from: c */
    public final float m22491c(int offset) {
        return m22489a(offset, true, true, true);
    }

    /* JADX INFO: renamed from: d */
    public final float m22492d(int offset) {
        return m22489a(offset, false, false, false);
    }

    /* JADX INFO: renamed from: e */
    public final float m22493e(int offset) {
        return m22489a(offset, true, true, false);
    }
}

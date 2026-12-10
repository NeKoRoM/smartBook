package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\b\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/material3/FabPlacement;", "", "", TtmlNode.LEFT, "width", "height", "<init>", "(III)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "getWidth", "c", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FabPlacement {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int left;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int height;

    public FabPlacement(int i3, int i4, int i5) {
        this.left = i3;
        this.width = i4;
        this.height = i5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLeft() {
        return this.left;
    }
}

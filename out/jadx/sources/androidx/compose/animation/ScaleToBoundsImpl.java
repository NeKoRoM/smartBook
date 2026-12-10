package androidx.compose.animation;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@ExperimentalSharedTransitionApi
@Immutable
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, m150671d2 = {"Landroidx/compose/animation/ScaleToBoundsImpl;", "Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "Landroidx/compose/ui/layout/ContentScale;", "a", "Landroidx/compose/ui/layout/ContentScale;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/layout/ContentScale;", "contentScale", "Landroidx/compose/ui/Alignment;", "Landroidx/compose/ui/Alignment;", "()Landroidx/compose/ui/Alignment;", "alignment", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ScaleToBoundsImpl implements SharedTransitionScope.ResizeMode {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ContentScale contentScale;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Alignment alignment;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Alignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ContentScale getContentScale() {
        return this.contentScale;
    }
}

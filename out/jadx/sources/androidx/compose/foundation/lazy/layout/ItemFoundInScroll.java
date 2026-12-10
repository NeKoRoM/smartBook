package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/ItemFoundInScroll;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "itemOffset", "Landroidx/compose/animation/core/AnimationState;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "previousAnimation", "<init>", "(ILandroidx/compose/animation/core/AnimationState;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()I", "c", "Landroidx/compose/animation/core/AnimationState;", "()Landroidx/compose/animation/core/AnimationState;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ItemFoundInScroll extends CancellationException {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int itemOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnimationState previousAnimation;

    public ItemFoundInScroll(int i3, AnimationState animationState) {
        this.itemOffset = i3;
        this.previousAnimation = animationState;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getItemOffset() {
        return this.itemOffset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AnimationState getPreviousAnimation() {
        return this.previousAnimation;
    }
}

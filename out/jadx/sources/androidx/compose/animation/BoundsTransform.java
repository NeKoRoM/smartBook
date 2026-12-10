package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.p005ui.geometry.Rect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@ExperimentalSharedTransitionApi
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/BoundsTransform;", "", "Landroidx/compose/ui/geometry/Rect;", "initialBounds", "targetBounds", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "a", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/animation/core/FiniteAnimationSpec;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface BoundsTransform {
    /* JADX INFO: renamed from: a */
    FiniteAnimationSpec mo2808a(Rect initialBounds, Rect targetBounds);
}

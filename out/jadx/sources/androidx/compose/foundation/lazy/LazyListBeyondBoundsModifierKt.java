package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "state", "", "beyondBoundsItemCount", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListBeyondBoundsModifierKt {
    /* JADX INFO: renamed from: a */
    public static final LazyLayoutBeyondBoundsState m5742a(LazyListState lazyListState, int i3, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1877443446, i4, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:26)");
        }
        boolean z2 = ((((i4 & 14) ^ 6) > 4 && composer.mo14935p(lazyListState)) || (i4 & 6) == 4) | ((((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14940u(i3)) || (i4 & 48) == 32);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new LazyListBeyondBoundsState(lazyListState, i3);
            composer.mo14902E(objMo14909L);
        }
        LazyListBeyondBoundsState lazyListBeyondBoundsState = (LazyListBeyondBoundsState) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyListBeyondBoundsState;
    }
}

package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\u001aC\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "beyondBoundsInfo", "", "reverseLayout", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "enabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "", "c", "()Ljava/lang/Void;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyLayoutBeyondBoundsModifierLocalKt {
    /* JADX INFO: renamed from: b */
    public static final Modifier m6159b(Modifier modifier, LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z2, LayoutDirection layoutDirection, Orientation orientation, boolean z3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1331498025, i3, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutBeyondBoundsModifier (LazyLayoutBeyondBoundsModifierLocal.kt:51)");
        }
        if (z3) {
            composer.mo14936q(-1890632411);
            boolean z4 = ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(lazyLayoutBeyondBoundsState)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(lazyLayoutBeyondBoundsInfo)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.mo14938s(z2)) || (i3 & 3072) == 2048) | ((((57344 & i3) ^ 24576) > 16384 && composer.mo14935p(layoutDirection)) || (i3 & 24576) == 16384) | ((((458752 & i3) ^ 196608) > 131072 && composer.mo14935p(orientation)) || (i3 & 196608) == 131072);
            Object objMo14909L = composer.mo14909L();
            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z2, layoutDirection, orientation);
                composer.mo14902E(objMo14909L);
            }
            modifier = modifier.mo2732j0((LazyLayoutBeyondBoundsModifierLocal) objMo14909L);
            composer.mo14933n();
        } else {
            composer.mo14936q(-1890658823);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Void m6160c() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}

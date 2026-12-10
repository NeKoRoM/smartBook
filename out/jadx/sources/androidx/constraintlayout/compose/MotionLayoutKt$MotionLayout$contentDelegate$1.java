package androidx.constraintlayout.compose;

import androidx.compose.p005ui.node.Ref;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionLayoutScope;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/constraintlayout/compose/MotionLayoutScope;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
public final class MotionLayoutKt$MotionLayout$contentDelegate$1 extends Lambda implements Function3<MotionLayoutScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f31407g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ InvalidationStrategy f31408h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Ref f31409i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function3 f31410j;

    /* JADX INFO: renamed from: b */
    public final void m24203b(MotionLayoutScope motionLayoutScope, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(284503157, i3, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:152)");
        }
        this.f31407g.setValue(Unit.f175455a);
        if (this.f31408h.getOnObservedStateChange() == null && this.f31409i.getValue() == CompositionSource.Unknown) {
            this.f31409i.m20724b(CompositionSource.Content);
        }
        this.f31410j.invoke(motionLayoutScope, composer, Integer.valueOf(i3 & 14));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m24203b((MotionLayoutScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}

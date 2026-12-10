package androidx.constraintlayout.compose;

import androidx.compose.p005ui.node.Ref;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.constraintlayout.compose.ConstraintLayoutKt$ConstraintLayout$$inlined$MotionLayout-T3LJ6Qw$1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionLayoutScope;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/constraintlayout/compose/MotionLayoutScope;Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C1865x96520c53 extends Lambda implements Function3<MotionLayoutScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f31081g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ InvalidationStrategy f31082h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Ref f31083i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function2 f31084j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ int f31085k;

    /* JADX INFO: renamed from: b */
    public final void m24006b(MotionLayoutScope motionLayoutScope, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(284503157, i3, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:152)");
        }
        this.f31081g.setValue(Unit.f175455a);
        if (this.f31082h.getOnObservedStateChange() == null && this.f31083i.getValue() == CompositionSource.Unknown) {
            this.f31083i.m20724b(CompositionSource.Content);
        }
        composer.mo14936q(-2076156842);
        this.f31084j.invoke(composer, Integer.valueOf((this.f31085k >> 15) & 14));
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m24006b((MotionLayoutScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}

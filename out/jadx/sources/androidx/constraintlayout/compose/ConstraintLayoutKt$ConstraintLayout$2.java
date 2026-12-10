package androidx.constraintlayout.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
public final class ConstraintLayoutKt$ConstraintLayout$2 extends Lambda implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f31087g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ConstraintLayoutScope f31088h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function3 f31089i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f31090j;

    /* JADX INFO: renamed from: b */
    public final void m24008b(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1200550679, i3, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:454)");
        }
        this.f31087g.setValue(Unit.f175455a);
        int helpersHashCode = this.f31088h.getHelpersHashCode();
        this.f31088h.mo23983e();
        this.f31089i.invoke(this.f31088h, composer, 0);
        if (this.f31088h.getHelpersHashCode() != helpersHashCode) {
            EffectsKt.m15222g(this.f31090j, composer, 6);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m24008b((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}

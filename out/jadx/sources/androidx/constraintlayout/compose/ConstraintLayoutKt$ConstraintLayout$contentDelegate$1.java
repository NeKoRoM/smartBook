package androidx.constraintlayout.compose;

import androidx.compose.p005ui.node.Ref;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class ConstraintLayoutKt$ConstraintLayout$contentDelegate$1 extends Lambda implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f31109g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Ref f31110h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ConstraintLayoutScope f31111i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function3 f31112j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Channel f31113k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ MutableState f31114l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MutableState f31115m;

    /* JADX INFO: renamed from: b */
    public final void m24013b(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-74958949, i3, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
        }
        this.f31109g.setValue(Unit.f175455a);
        if (this.f31110h.getValue() == CompositionSource.Unknown) {
            this.f31110h.m20724b(CompositionSource.Content);
        }
        this.f31111i.mo23983e();
        this.f31112j.invoke(this.f31111i, composer, 0);
        boolean zMo14911N = composer.mo14911N(this.f31111i) | composer.mo14911N(this.f31113k);
        final ConstraintLayoutScope constraintLayoutScope = this.f31111i;
        final MutableState mutableState = this.f31114l;
        final MutableState mutableState2 = this.f31115m;
        final Channel channel = this.f31113k;
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$ConstraintLayout$contentDelegate$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168289invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168289invoke() {
                    RawConstraintSet rawConstraintSet = new RawConstraintSet(constraintLayoutScope.getContainerObject().clone());
                    if (mutableState.getValue() != null && mutableState2.getValue() != null) {
                        channel.mo147629A(rawConstraintSet);
                    } else {
                        mutableState.setValue(rawConstraintSet);
                        mutableState2.setValue(mutableState.getValue());
                    }
                }
            };
            composer.mo14902E(objMo14909L);
        }
        EffectsKt.m15222g((Function0) objMo14909L, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m24013b((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}

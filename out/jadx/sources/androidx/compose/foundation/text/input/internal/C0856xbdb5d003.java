package androidx.compose.foundation.text.input.internal;

import androidx.compose.p005ui.platform.PlatformTextInputModifierNodeKt;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", m151441f = "LegacyAdaptingPlatformTextInputModifierNode.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_E_AC3}, m151443m = "invokeSuspend")
final class C0856xbdb5d003 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f10751l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LegacyAdaptingPlatformTextInputModifierNode f10752m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f10753n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0856xbdb5d003(LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f10752m = legacyAdaptingPlatformTextInputModifierNode;
        this.f10753n = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0856xbdb5d003(this.f10752m, this.f10753n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C0856xbdb5d003) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f10751l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode = this.f10752m;
            Function2 function2 = this.f10753n;
            this.f10751l = 1;
            if (PlatformTextInputModifierNodeKt.m21354c(legacyAdaptingPlatformTextInputModifierNode, function2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }
}

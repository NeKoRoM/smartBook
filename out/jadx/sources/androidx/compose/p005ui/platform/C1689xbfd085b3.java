package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", m151441f = "WindowRecomposer.android.kt", m151442l = {235}, m151443m = "invokeSuspend")
final class C1689xbfd085b3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f29346l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Recomposer f29347m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ View f29348n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1689xbfd085b3(Recomposer recomposer, View view, Continuation continuation) {
        super(2, continuation);
        this.f29347m = recomposer;
        this.f29348n = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C1689xbfd085b3(this.f29347m, this.f29348n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C1689xbfd085b3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f29346l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Recomposer recomposer = this.f29347m;
                this.f29346l = 1;
                if (recomposer.m15502v0(this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (WindowRecomposer_androidKt.m21461f(this.f29348n) == this.f29347m) {
                WindowRecomposer_androidKt.m21464i(this.f29348n, null);
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            if (WindowRecomposer_androidKt.m21461f(this.f29348n) == this.f29347m) {
                WindowRecomposer_androidKt.m21464i(this.f29348n, null);
            }
            throw th;
        }
    }
}

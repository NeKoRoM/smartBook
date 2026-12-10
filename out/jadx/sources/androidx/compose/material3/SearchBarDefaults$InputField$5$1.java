package androidx.compose.material3;

import androidx.compose.p005ui.focus.AbstractC1453a;
import androidx.compose.p005ui.focus.FocusManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SearchBarDefaults$InputField$5$1", m151441f = "SearchBar.android.kt", m151442l = {571}, m151443m = "invokeSuspend")
final class SearchBarDefaults$InputField$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f19816l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f19817m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FocusManager f19818n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchBarDefaults$InputField$5$1(boolean z2, FocusManager focusManager, Continuation continuation) {
        super(2, continuation);
        this.f19817m = z2;
        this.f19818n = focusManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SearchBarDefaults$InputField$5$1(this.f19817m, this.f19818n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SearchBarDefaults$InputField$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f19816l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (this.f19817m) {
                this.f19816l = 1;
                if (DelayKt.m158438b(100L, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        AbstractC1453a.m17423a(this.f19818n, false, 1, null);
        return Unit.f175455a;
    }
}

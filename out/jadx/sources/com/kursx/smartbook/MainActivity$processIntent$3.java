package com.kursx.smartbook;

import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.MainActivity$processIntent$3", m151441f = "MainActivity.kt", m151442l = {220}, m151443m = "invokeSuspend")
final class MainActivity$processIntent$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105483l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f105484m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MainActivity f105485n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$processIntent$3(String str, MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.f105484m = str;
        this.f105485n = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainActivity$processIntent$3(this.f105484m, this.f105485n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MainActivity$processIntent$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105483l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (Intrinsics.m151739e(this.f105484m, this.f105485n.m99957N0().mo101051a("play_store"))) {
                UpdatesManager updatesManagerM99961R0 = this.f105485n.m99961R0();
                this.f105483l = 1;
                obj = updatesManagerM99961R0.m108565i(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                Router.DefaultImpls.m108933b(this.f105485n.m99958O0(), this.f105484m, null, 2, null);
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (((Boolean) obj).booleanValue()) {
            this.f105485n.m99961R0().m108567l();
        } else {
            Router.DefaultImpls.m108933b(this.f105485n.m99958O0(), this.f105484m, null, 2, null);
        }
        return Unit.f175455a;
    }
}

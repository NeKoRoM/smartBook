package com.kursx.smartbook.home;

import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.HomeFragment$showMessageDialog$1", m151441f = "HomeFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
final class HomeFragment$showMessageDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109700l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeFragment f109701m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f109702n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeFragment$showMessageDialog$1(HomeFragment homeFragment, int i3, Continuation continuation) {
        super(2, continuation);
        this.f109701m = homeFragment;
        this.f109702n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeFragment$showMessageDialog$1(this.f109701m, this.f109702n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeFragment$showMessageDialog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109700l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        this.f109701m.m103028p0().m104931C(SBKey.PROMOTIONAL_DIALOG.f112645c, ExtensionsKt.m108731c(new Date()));
        int i3 = this.f109702n;
        if (i3 == 3) {
            this.f109701m.m103020w0();
        } else if (i3 == 4) {
            this.f109701m.m103000G0();
        } else if (i3 == 5) {
            this.f109701m.m102997D0();
        }
        return Unit.f175455a;
    }
}

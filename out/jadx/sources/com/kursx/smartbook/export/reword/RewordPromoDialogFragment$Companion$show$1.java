package com.kursx.smartbook.export.reword;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.reword.RewordPromoDialogFragment$Companion$show$1", m151441f = "RewordPromoDialogFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
final class RewordPromoDialogFragment$Companion$show$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109403l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FragmentActivity f109404m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Preferences f109405n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f109406o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RewordPromoDialogFragment$Companion$show$1(FragmentActivity fragmentActivity, Preferences preferences, String str, Continuation continuation) {
        super(2, continuation);
        this.f109404m = fragmentActivity;
        this.f109405n = preferences;
        this.f109406o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RewordPromoDialogFragment$Companion$show$1(this.f109404m, this.f109405n, this.f109406o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RewordPromoDialogFragment$Companion$show$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109403l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        RewordPromoDialogFragment rewordPromoDialogFragment = new RewordPromoDialogFragment();
        String str = this.f109406o;
        Bundle bundle = new Bundle();
        bundle.putString("PACKAGE_ID", str);
        rewordPromoDialogFragment.setArguments(bundle);
        rewordPromoDialogFragment.show(this.f109404m.getSupportFragmentManager(), (String) null);
        this.f109405n.m104932D(SBKey.REWORD_DIALOG.f112662c, true);
        return Unit.f175455a;
    }
}

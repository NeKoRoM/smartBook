package com.kursx.smartbook;

import android.content.Intent;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.MainActivity$processIntent$1", m151441f = "MainActivity.kt", m151442l = {207}, m151443m = "invokeSuspend")
final class MainActivity$processIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f105475l;

    /* JADX INFO: renamed from: m */
    int f105476m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MainActivity f105477n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Intent f105478o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$processIntent$1(MainActivity mainActivity, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f105477n = mainActivity;
        this.f105478o = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainActivity$processIntent$1(this.f105477n, this.f105478o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MainActivity$processIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MaterialDialog materialDialog;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105476m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MaterialDialog materialDialogM108703j = ActivityExtensionsKt.m108703j(this.f105477n);
            DeepLinkHandler deepLinkHandlerM99945B0 = this.f105477n.m99945B0();
            MainActivity mainActivity = this.f105477n;
            Intent intent = this.f105478o;
            this.f105475l = materialDialogM108703j;
            this.f105476m = 1;
            if (deepLinkHandlerM99945B0.m99915c(mainActivity, intent, this) == objF) {
                return objF;
            }
            materialDialog = materialDialogM108703j;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            materialDialog = (MaterialDialog) this.f105475l;
            ResultKt.m150695b(obj);
        }
        materialDialog.dismiss();
        return Unit.f175455a;
    }
}

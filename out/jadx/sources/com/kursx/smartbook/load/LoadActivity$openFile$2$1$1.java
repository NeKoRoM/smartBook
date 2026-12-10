package com.kursx.smartbook.load;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.LoadActivity$openFile$2$1$1", m151441f = "LoadActivity.kt", m151442l = {281}, m151443m = "invokeSuspend")
final class LoadActivity$openFile$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111068l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoadActivity f111069m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Uri f111070n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoadActivity$openFile$2$1$1(LoadActivity loadActivity, Uri uri, Continuation continuation) {
        super(2, continuation);
        this.f111069m = loadActivity;
        this.f111070n = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoadActivity$openFile$2$1$1(this.f111069m, this.f111070n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LoadActivity$openFile$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111068l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LoadActivity loadActivity = this.f111069m;
            Uri uri = this.f111070n;
            this.f111068l = 1;
            if (loadActivity.m103973e1(uri, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}

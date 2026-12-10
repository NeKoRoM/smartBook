package com.kursx.smartbook.offline;

import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
final class OfflineLoaderDialog$initButton$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f111625l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OfflineLoaderDialog f111626m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineLoaderDialog$initButton$1(OfflineLoaderDialog offlineLoaderDialog, Continuation continuation) {
        super(2, continuation);
        this.f111626m = offlineLoaderDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OfflineLoaderDialog$initButton$1(this.f111626m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((OfflineLoaderDialog$initButton$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f111625l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Boxing.m151433a(Intrinsics.m151739e(this.f111626m.m104298Q0().mo106074b(this.f111626m.m104282y0(), StringExtensionsKt.m108765d("Apt")), Boxing.m151433a(true)));
    }
}

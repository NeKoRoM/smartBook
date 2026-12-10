package com.kursx.smartbook.dictionary;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$4$1", m151441f = "ExportDialog.kt", m151442l = {256}, m151443m = "invokeSuspend")
final class ExportDialog$onViewCreated$4$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108583l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ExportDialog f108584m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportDialog$onViewCreated$4$1(ExportDialog exportDialog, Continuation continuation) {
        super(2, continuation);
        this.f108584m = exportDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExportDialog$onViewCreated$4$1(this.f108584m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((ExportDialog$onViewCreated$4$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108583l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SDSynchronization sDSynchronizationM102201r0 = this.f108584m.m102201r0();
            Context contextRequireContext = this.f108584m.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            this.f108583l = 1;
            if (sDSynchronizationM102201r0.m102267d(contextRequireContext, this) == objF) {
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

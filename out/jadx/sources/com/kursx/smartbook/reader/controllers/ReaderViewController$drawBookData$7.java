package com.kursx.smartbook.reader.controllers;

import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$7", m151441f = "ReaderViewController.kt", m151442l = {473}, m151443m = "invokeSuspend")
final class ReaderViewController$drawBookData$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113136l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReaderViewController f113137m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderViewController$drawBookData$7(ReaderViewController readerViewController, Continuation continuation) {
        super(2, continuation);
        this.f113137m = readerViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderViewController$drawBookData$7(this.f113137m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderViewController$drawBookData$7) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113136l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f113136l = 1;
            if (DelayKt.m158438b(1000L, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        if (!this.f113137m.getChapterModel().m101404f() && !this.f113137m.getPrefs().m104949j(new KeyValue(SBKey.READER_HINT.f112652c, Boxing.m151433a(false)))) {
            this.f113137m.getViewModel().m108184l(ReaderVMEvent.ShowTutors.f113873a);
        }
        return Unit.f175455a;
    }
}

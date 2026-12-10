package com.kursx.smartbook.reader;

import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.translation.BottomTranslationLayout;
import com.kursx.smartbook.translation.ShortTranslationController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$showDemoTranslationPanel$1", m151441f = "ReaderActivity.kt", m151442l = {668}, m151443m = "invokeSuspend")
final class ReaderActivity$showDemoTranslationPanel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112962l;

    /* JADX INFO: renamed from: m */
    Object f112963m;

    /* JADX INFO: renamed from: n */
    int f112964n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderActivity f112965o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderActivity$showDemoTranslationPanel$1(ReaderActivity readerActivity, Continuation continuation) {
        super(2, continuation);
        this.f112965o = readerActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m105132i() {
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderActivity$showDemoTranslationPanel$1(this.f112965o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderActivity$showDemoTranslationPanel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BottomTranslationLayout translationLayout;
        ShortTranslationController shortTranslationController;
        ShortTranslationController shortTranslationController2;
        ReaderActivity readerActivity;
        ReaderViewController viewController;
        BottomTranslationLayout translationLayout2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112964n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String string = this.f112965o.getString(com.kursx.smartbook.shared.R.string.f117629S7);
            Intrinsics.m151743i(string, "getString(...)");
            ReaderViewController viewController2 = this.f112965o.getViewController();
            if (viewController2 != null && (translationLayout = viewController2.getTranslationLayout()) != null && (shortTranslationController = translationLayout.getShortTranslationController()) != null) {
                ReaderActivity readerActivity2 = this.f112965o;
                Function0 function0 = new Function0() { // from class: com.kursx.smartbook.reader.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReaderActivity$showDemoTranslationPanel$1.m105132i();
                    }
                };
                this.f112962l = readerActivity2;
                this.f112963m = shortTranslationController;
                this.f112964n = 1;
                if (shortTranslationController.m110077x(string, null, function0, this) == objF) {
                    return objF;
                }
                shortTranslationController2 = shortTranslationController;
                readerActivity = readerActivity2;
            }
            viewController = this.f112965o.getViewController();
            if (viewController != null && (translationLayout2 = viewController.getTranslationLayout()) != null) {
                translationLayout2.mo110025O();
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        shortTranslationController2 = (ShortTranslationController) this.f112963m;
        readerActivity = (ReaderActivity) this.f112962l;
        ResultKt.m150695b(obj);
        shortTranslationController2.m110078z(readerActivity.getString(com.kursx.smartbook.shared.R.string.f117858r7));
        viewController = this.f112965o.getViewController();
        if (viewController != null) {
            translationLayout2.mo110025O();
        }
        return Unit.f175455a;
    }
}

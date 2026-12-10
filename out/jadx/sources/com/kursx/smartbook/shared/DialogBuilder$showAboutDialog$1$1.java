package com.kursx.smartbook.shared;

import android.widget.TextView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.DialogBuilder$showAboutDialog$1$1", m151441f = "DialogBuilder.kt", m151442l = {61}, m151443m = "invokeSuspend")
final class DialogBuilder$showAboutDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f117291l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PurchasesChecker f117292m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextView f117293n;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.DialogBuilder$showAboutDialog$1$1$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.shared.DialogBuilder$showAboutDialog$1$1$1", m151441f = "DialogBuilder.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C156041 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f117294l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ TextView f117295m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C156041(TextView textView, Continuation continuation) {
            super(1, continuation);
            this.f117295m = textView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C156041(this.f117295m, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C156041) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f117294l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
            TextView textView = this.f117295m;
            Intrinsics.m151741g(textView);
            ViewExtensionsKt.m108797r(textView);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DialogBuilder$showAboutDialog$1$1(PurchasesChecker purchasesChecker, TextView textView, Continuation continuation) {
        super(2, continuation);
        this.f117292m = purchasesChecker;
        this.f117293n = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DialogBuilder$showAboutDialog$1$1(this.f117292m, this.f117293n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DialogBuilder$showAboutDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f117291l;
        if (i3 == 0) {
            kotlin.ResultKt.m150695b(obj);
            PurchasesChecker purchasesChecker = this.f117292m;
            C156041 c156041 = new C156041(this.f117293n, null);
            this.f117291l = 1;
            if (purchasesChecker.mo108406e(c156041, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}

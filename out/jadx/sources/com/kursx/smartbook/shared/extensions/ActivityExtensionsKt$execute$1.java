package com.kursx.smartbook.shared.extensions;

import android.content.Context;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.shared.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.ActivityExtensionsKt$execute$1", m151441f = "ActivityExtensions.kt", m151442l = {80}, m151443m = "invokeSuspend")
final class ActivityExtensionsKt$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f118116l;

    /* JADX INFO: renamed from: m */
    int f118117m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Context f118118n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f118119o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f118120p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f118121q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivityExtensionsKt$execute$1(Context context, boolean z2, Function1 function1, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f118118n = context;
        this.f118119o = z2;
        this.f118120p = function1;
        this.f118121q = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ActivityExtensionsKt$execute$1(this.f118118n, this.f118119o, this.f118120p, this.f118121q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ActivityExtensionsKt$execute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        MaterialDialog materialDialog;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118117m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String string = this.f118118n.getString(R.string.f117847q5);
            Intrinsics.m151743i(string, "getString(...)");
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (this.f118119o) {
                objectRef2.f175969b = ActivityExtensionsKt.m108703j(this.f118118n);
            }
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            ActivityExtensionsKt$execute$1$result$1 activityExtensionsKt$execute$1$result$1 = new ActivityExtensionsKt$execute$1$result$1(this.f118121q, objectRef2, string, null);
            this.f118116l = objectRef2;
            this.f118117m = 1;
            obj = BuildersKt.m158288g(coroutineDispatcherM158454b, activityExtensionsKt$execute$1$result$1, this);
            if (obj == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.f118116l;
            ResultKt.m150695b(obj);
        }
        Object value = ((Result) obj).getValue();
        if (this.f118119o && (materialDialog = (MaterialDialog) objectRef.f175969b) != null) {
            materialDialog.cancel();
        }
        Function1 function1 = this.f118120p;
        if (function1 != null) {
            function1.invoke(Result.m150684a(value));
        }
        return Unit.f175455a;
    }
}

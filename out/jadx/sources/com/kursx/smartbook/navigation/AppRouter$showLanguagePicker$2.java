package com.kursx.smartbook.navigation;

import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.kursx.smartbook.settings.language.LanguagePickerViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.navigation.AppRouter$showLanguagePicker$2", m151441f = "AppRouter.kt", m151442l = {301}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AppRouter$showLanguagePicker$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111280l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AppRouter f111281m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f111282n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.ObjectRef f111283o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRouter$showLanguagePicker$2(AppRouter appRouter, Function1 function1, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f111281m = appRouter;
        this.f111282n = function1;
        this.f111283o = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppRouter$showLanguagePicker$2(this.f111281m, this.f111282n, this.f111283o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppRouter$showLanguagePicker$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111280l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final FragmentActivity fragmentActivity = this.f111281m.activity;
            final Function0 function0 = null;
            Flow flowM159089U = FlowKt.m159089U(((LanguagePickerViewModel) new ViewModelLazy(Reflection.m151767b(LanguagePickerViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.navigation.AppRouter$showLanguagePicker$2$invokeSuspend$$inlined$viewModels$default$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final ViewModelStore invoke() {
                    return fragmentActivity.getViewModelStore();
                }
            }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.navigation.AppRouter$showLanguagePicker$2$invokeSuspend$$inlined$viewModels$default$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final ViewModelProvider.Factory invoke() {
                    return fragmentActivity.getDefaultViewModelProviderFactory();
                }
            }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.navigation.AppRouter$showLanguagePicker$2$invokeSuspend$$inlined$viewModels$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final CreationExtras invoke() {
                    CreationExtras creationExtras;
                    Function0 function1 = function0;
                    return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? fragmentActivity.getDefaultViewModelCreationExtras() : creationExtras;
                }
            }).getValue()).getLanguage());
            final Function1 function1 = this.f111282n;
            final Ref.ObjectRef objectRef = this.f111283o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.navigation.AppRouter$showLanguagePicker$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String str, Continuation continuation) {
                    if (str != null) {
                        if (str.length() > 0) {
                            function1.invoke(str);
                        }
                        Job job = (Job) objectRef.f175969b;
                        if (job != null) {
                            Job.DefaultImpls.m158513a(job, null, 1, null);
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f111280l = 1;
            if (flowM159089U.collect(flowCollector, this) == objF) {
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

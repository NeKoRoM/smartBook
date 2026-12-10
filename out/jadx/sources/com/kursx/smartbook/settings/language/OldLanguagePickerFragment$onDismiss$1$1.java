package com.kursx.smartbook.settings.language;

import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.language.OldLanguagePickerFragment$onDismiss$1$1", m151441f = "OldLanguagePickerFragment.kt", m151442l = {143}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class OldLanguagePickerFragment$onDismiss$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116204l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OldLanguagePickerFragment f116205m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldLanguagePickerFragment$onDismiss$1$1(OldLanguagePickerFragment oldLanguagePickerFragment, Continuation continuation) {
        super(2, continuation);
        this.f116205m = oldLanguagePickerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OldLanguagePickerFragment$onDismiss$1$1(this.f116205m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OldLanguagePickerFragment$onDismiss$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116204l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final OldLanguagePickerFragment oldLanguagePickerFragment = this.f116205m;
            final Function0 function0 = null;
            Channel language = ((LanguagePickerViewModel) FragmentViewModelLazyKt.m31182c(oldLanguagePickerFragment, Reflection.m151767b(LanguagePickerViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.settings.language.OldLanguagePickerFragment$onDismiss$1$1$invokeSuspend$$inlined$activityViewModels$default$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final ViewModelStore invoke() {
                    ViewModelStore viewModelStore = oldLanguagePickerFragment.requireActivity().getViewModelStore();
                    Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                    return viewModelStore;
                }
            }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.settings.language.OldLanguagePickerFragment$onDismiss$1$1$invokeSuspend$$inlined$activityViewModels$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final CreationExtras invoke() {
                    CreationExtras creationExtras;
                    Function0 function1 = function0;
                    if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                        return creationExtras;
                    }
                    CreationExtras defaultViewModelCreationExtras = oldLanguagePickerFragment.requireActivity().getDefaultViewModelCreationExtras();
                    Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                    return defaultViewModelCreationExtras;
                }
            }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.settings.language.OldLanguagePickerFragment$onDismiss$1$1$invokeSuspend$$inlined$activityViewModels$default$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final ViewModelProvider.Factory invoke() {
                    ViewModelProvider.Factory defaultViewModelProviderFactory = oldLanguagePickerFragment.requireActivity().getDefaultViewModelProviderFactory();
                    Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            }).getValue()).getLanguage();
            this.f116204l = 1;
            if (language.mo147631H("", this) == objF) {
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

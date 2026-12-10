package com.kursx.smartbook.navigation;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LiveData;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.navigation.BottomSheetManagerImpl$showBottomSheetFragment$7$1", m151441f = "AppRouter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class BottomSheetManagerImpl$showBottomSheetFragment$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111300l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DialogFragment f111301m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Bundle f111302n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FragmentActivity f111303o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomSheetManagerImpl$showBottomSheetFragment$7$1(DialogFragment dialogFragment, Bundle bundle, FragmentActivity fragmentActivity, Continuation continuation) {
        super(2, continuation);
        this.f111301m = dialogFragment;
        this.f111302n = bundle;
        this.f111303o = fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m104120i(DialogFragment dialogFragment, LifecycleOwner lifecycleOwner) {
        Dialog dialog = dialogFragment.getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
            ((BottomSheetDialog) dialog).getBehavior().m75251f(3);
        }
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BottomSheetManagerImpl$showBottomSheetFragment$7$1(this.f111301m, this.f111302n, this.f111303o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BottomSheetManagerImpl$showBottomSheetFragment$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f111300l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        DialogFragment dialogFragment = this.f111301m;
        dialogFragment.setArguments(BundleExtensionsKt.m108712a(dialogFragment.getArguments(), this.f111302n));
        this.f111301m.setStyle(0, R.style.f114270b);
        this.f111301m.show(this.f111303o.getSupportFragmentManager(), (String) null);
        LiveData<LifecycleOwner> viewLifecycleOwnerLiveData = this.f111301m.getViewLifecycleOwnerLiveData();
        final DialogFragment dialogFragment2 = this.f111301m;
        viewLifecycleOwnerLiveData.m31380i(dialogFragment2, new BottomSheetManagerImpl$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.kursx.smartbook.navigation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BottomSheetManagerImpl$showBottomSheetFragment$7$1.m104120i(dialogFragment2, (LifecycleOwner) obj2);
            }
        }));
        return Unit.f175455a;
    }
}

package com.kursx.smartbook.home;

import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.HomeFragment$launchReviewFlow$1", m151441f = "HomeFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
final class HomeFragment$launchReviewFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109683l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeFragment f109684m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeFragment$launchReviewFlow$1(HomeFragment homeFragment, Continuation continuation) {
        super(2, continuation);
        this.f109684m = homeFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m103036k(final HomeFragment homeFragment, ReviewManager reviewManager, Task task) {
        FragmentActivity activity;
        if (!task.isSuccessful() || (activity = homeFragment.getActivity()) == null) {
            return;
        }
        reviewManager.mo79025b(activity, (ReviewInfo) task.getResult()).addOnCompleteListener(new OnCompleteListener() { // from class: com.kursx.smartbook.home.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                HomeFragment$launchReviewFlow$1.m103037o(homeFragment, task2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m103037o(HomeFragment homeFragment, Task task) {
        homeFragment.m103029q0().m103058c();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeFragment$launchReviewFlow$1(this.f109684m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeFragment$launchReviewFlow$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109683l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        final ReviewManager reviewManagerM79026a = ReviewManagerFactory.m79026a(this.f109684m.requireContext());
        Intrinsics.m151743i(reviewManagerM79026a, "create(...)");
        Task taskMo79024a = reviewManagerM79026a.mo79024a();
        final HomeFragment homeFragment = this.f109684m;
        taskMo79024a.addOnCompleteListener(new OnCompleteListener() { // from class: com.kursx.smartbook.home.k
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                HomeFragment$launchReviewFlow$1.m103036k(homeFragment, reviewManagerM79026a, task);
            }
        });
        this.f109684m.m103028p0().m104931C(SBKey.PROMOTIONAL_DIALOG.f112645c, ExtensionsKt.m108731c(new Date()));
        return Unit.f175455a;
    }
}

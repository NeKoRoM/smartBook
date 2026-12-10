package com.arkivanov.decompose.extensions.compose.pages;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.pager.PagerState;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "C", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.pages.PagesKt$Pages$4", m151441f = "Pages.kt", m151442l = {76, 77, 78}, m151443m = "invokeSuspend")
final class PagesKt$Pages$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61191l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PagerState f61192m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f61193n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PagesScrollAnimation f61194o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagesKt$Pages$4(PagerState pagerState, int i3, PagesScrollAnimation pagesScrollAnimation, Continuation continuation) {
        super(2, continuation);
        this.f61192m = pagerState;
        this.f61193n = i3;
        this.f61194o = pagesScrollAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PagesKt$Pages$4(this.f61192m, this.f61193n, this.f61194o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PagesKt$Pages$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61191l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            int iM6772u = this.f61192m.m6772u();
            int i4 = this.f61193n;
            if (iM6772u != i4) {
                PagesScrollAnimation pagesScrollAnimation = this.f61194o;
                if (pagesScrollAnimation instanceof PagesScrollAnimation.Disabled) {
                    PagerState pagerState = this.f61192m;
                    this.f61191l = 1;
                    if (PagerState.m6728Z(pagerState, i4, 0.0f, this, 2, null) == objF) {
                        return objF;
                    }
                } else if (pagesScrollAnimation instanceof PagesScrollAnimation.Default) {
                    PagerState pagerState2 = this.f61192m;
                    this.f61191l = 2;
                    if (PagerState.m6741m(pagerState2, i4, 0.0f, null, this, 6, null) == objF) {
                        return objF;
                    }
                } else if (pagesScrollAnimation instanceof PagesScrollAnimation.Custom) {
                    PagerState pagerState3 = this.f61192m;
                    AnimationSpec spec = ((PagesScrollAnimation.Custom) pagesScrollAnimation).getSpec();
                    this.f61191l = 3;
                    if (PagerState.m6741m(pagerState3, i4, 0.0f, spec, this, 2, null) == objF) {
                        return objF;
                    }
                }
            }
        } else {
            if (i3 != 1 && i3 != 2 && i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}

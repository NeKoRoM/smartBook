package com.kursx.smartbook.dictionary;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$4$onScrolled$1", m151441f = "DictionaryFragment.kt", m151442l = {200}, m151443m = "invokeSuspend")
final class DictionaryFragment$onViewCreated$4$onScrolled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108500l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DictionaryFragment f108501m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f108502n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionaryFragment$onViewCreated$4$onScrolled$1(DictionaryFragment dictionaryFragment, int i3, Continuation continuation) {
        super(2, continuation);
        this.f108501m = dictionaryFragment;
        this.f108502n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DictionaryFragment$onViewCreated$4$onScrolled$1(this.f108501m, this.f108502n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DictionaryFragment$onViewCreated$4$onScrolled$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108500l;
        BottomSheetBehavior bottomSheetBehavior = null;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BottomSheetBehavior bottomSheetBehavior2 = this.f108501m.bottomSheetBehavior;
            if (bottomSheetBehavior2 == null) {
                Intrinsics.m151734B("bottomSheetBehavior");
                bottomSheetBehavior2 = null;
            }
            if (bottomSheetBehavior2.getState() != 4 || this.f108502n <= 0) {
                BottomSheetBehavior bottomSheetBehavior3 = this.f108501m.bottomSheetBehavior;
                if (bottomSheetBehavior3 == null) {
                    Intrinsics.m151734B("bottomSheetBehavior");
                    bottomSheetBehavior3 = null;
                }
                if (bottomSheetBehavior3.getState() == 5 && this.f108502n < 0) {
                    Duration.Companion companion = Duration.INSTANCE;
                    long jM158179s = DurationKt.m158179s(5, DurationUnit.SECONDS);
                    this.f108500l = 1;
                    if (DelayKt.m158439c(jM158179s, this) == objF) {
                        return objF;
                    }
                }
            } else {
                BottomSheetBehavior bottomSheetBehavior4 = this.f108501m.bottomSheetBehavior;
                if (bottomSheetBehavior4 == null) {
                    Intrinsics.m151734B("bottomSheetBehavior");
                } else {
                    bottomSheetBehavior = bottomSheetBehavior4;
                }
                bottomSheetBehavior.m75251f(5);
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        BottomSheetBehavior bottomSheetBehavior5 = this.f108501m.bottomSheetBehavior;
        if (bottomSheetBehavior5 == null) {
            Intrinsics.m151734B("bottomSheetBehavior");
        } else {
            bottomSheetBehavior = bottomSheetBehavior5;
        }
        bottomSheetBehavior.m75251f(4);
        return Unit.f175455a;
    }
}

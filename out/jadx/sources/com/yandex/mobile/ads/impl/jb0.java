package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.monetization.ads.base.model.BiddingSettings;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class jb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f154120a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jb0$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.bidding.HeaderBiddingDataLoader", m151441f = "HeaderBiddingDataLoader.kt", m151442l = {18}, m151443m = "loadHeaderBiddingData")
    static final class C21854a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f154121b;

        /* JADX INFO: renamed from: d */
        int f154123d;

        C21854a(Continuation<? super C21854a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f154121b = obj;
            this.f154123d |= Integer.MIN_VALUE;
            return jb0.this.m137722a(null, null, this);
        }
    }

    public jb0(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f154120a = adConfiguration;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m137722a(@NotNull Context context, @NotNull BiddingSettings biddingSettings, @NotNull Continuation<? super String> continuation) {
        C21854a c21854a;
        if (continuation instanceof C21854a) {
            c21854a = (C21854a) continuation;
            int i3 = c21854a.f154123d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21854a.f154123d = i3 - Integer.MIN_VALUE;
            } else {
                c21854a = new C21854a(continuation);
            }
        } else {
            c21854a = new C21854a(continuation);
        }
        Object objM141817a = c21854a.f154121b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21854a.f154123d;
        if (i4 == 0) {
            ResultKt.m150695b(objM141817a);
            C21645g3 c21645g3 = this.f154120a;
            C22629vh c22629vh = new C22629vh();
            C22819y8 c22819y8 = new C22819y8(biddingSettings);
            mt0 mt0Var = new mt0(c21645g3, null);
            v10 v10Var = new v10(c21645g3, biddingSettings, c22629vh, c22819y8, mt0Var, new q71(mt0Var));
            c21854a.f154123d = 1;
            objM141817a = v10Var.m141817a(context, c21854a);
            if (objM141817a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM141817a);
        }
        return (String) objM141817a;
    }
}

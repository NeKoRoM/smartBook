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

/* JADX INFO: loaded from: classes6.dex */
public final class fe1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f152366a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fe1$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationDataLoader", m151441f = "PrefetchedMediationDataLoader.kt", m151442l = {19}, m151443m = "loadPrefetchedMediationData")
    static final class C21599a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f152367b;

        /* JADX INFO: renamed from: d */
        int f152369d;

        C21599a(Continuation<? super C21599a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f152367b = obj;
            this.f152369d |= Integer.MIN_VALUE;
            return fe1.this.m136145a(null, null, this);
        }
    }

    public fe1(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f152366a = adConfiguration;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m136145a(@NotNull Context context, @NotNull BiddingSettings biddingSettings, @NotNull Continuation<? super String> continuation) {
        C21599a c21599a;
        if (continuation instanceof C21599a) {
            c21599a = (C21599a) continuation;
            int i3 = c21599a.f152369d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21599a.f152369d = i3 - Integer.MIN_VALUE;
            } else {
                c21599a = new C21599a(continuation);
            }
        } else {
            c21599a = new C21599a(continuation);
        }
        Object objM142276a = c21599a.f152367b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21599a.f152369d;
        if (i4 == 0) {
            ResultKt.m150695b(objM142276a);
            C21645g3 c21645g3 = this.f152366a;
            C22879z8 c22879z8 = new C22879z8(biddingSettings);
            mt0 mt0Var = new mt0(c21645g3, null);
            me1 me1Var = new me1(mt0Var);
            gm0.f152852a.getClass();
            w10 w10Var = new w10(c21645g3, biddingSettings, c22879z8, mt0Var, me1Var, gm0.m136760a());
            c21599a.f152369d = 1;
            objM142276a = w10Var.m142276a(context, c21599a);
            if (objM142276a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM142276a);
        }
        return (String) objM142276a;
    }
}

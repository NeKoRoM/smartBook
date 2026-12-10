package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.monetization.ads.base.model.BiddingSettings;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class w10 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f160379a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22879z8 f160380b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final me1 f160381c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Json f160382d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w10$a */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.EncodedPrefetchedMediationDataLoader", m151441f = "EncodedPrefetchedMediationDataLoader.kt", m151442l = {33}, m151443m = "loadEncodedPrefetchedMediationData")
    static final class C22668a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        w10 f160383b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f160384c;

        /* JADX INFO: renamed from: e */
        int f160386e;

        C22668a(Continuation<? super C22668a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f160384c = obj;
            this.f160386e |= Integer.MIN_VALUE;
            return w10.this.m142276a(null, this);
        }
    }

    public w10(@NotNull C21645g3 adConfiguration, @NotNull BiddingSettings biddingSettings, @NotNull C22879z8 adUnitIdMediationPrefetchSettingsProvider, @NotNull mt0 mediatedAdapterReporter, @NotNull me1 prefetchedMediationNetworksDataLoader, @NotNull Json jsonEncoder) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(biddingSettings, "biddingSettings");
        Intrinsics.m151744j(adUnitIdMediationPrefetchSettingsProvider, "adUnitIdMediationPrefetchSettingsProvider");
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(prefetchedMediationNetworksDataLoader, "prefetchedMediationNetworksDataLoader");
        Intrinsics.m151744j(jsonEncoder, "jsonEncoder");
        this.f160379a = adConfiguration;
        this.f160380b = adUnitIdMediationPrefetchSettingsProvider;
        this.f160381c = prefetchedMediationNetworksDataLoader;
        this.f160382d = jsonEncoder;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m142276a(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        C22668a c22668a;
        w10 w10Var;
        if (continuation instanceof C22668a) {
            c22668a = (C22668a) continuation;
            int i3 = c22668a.f160386e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c22668a.f160386e = i3 - Integer.MIN_VALUE;
            } else {
                c22668a = new C22668a(continuation);
            }
        } else {
            c22668a = new C22668a(continuation);
        }
        C22668a c22668a2 = c22668a;
        Object objM138855a = c22668a2.f160384c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c22668a2.f160386e;
        if (i4 == 0) {
            ResultKt.m150695b(objM138855a);
            hv0 hv0VarM143522a = this.f160380b.m143522a(this.f160379a.m136556c());
            if (hv0VarM143522a == null) {
                return null;
            }
            List<MediationPrefetchNetwork> listM137097b = hv0VarM143522a.m137097b();
            long jM137096a = hv0VarM143522a.m137096a();
            ms1 ms1VarM136574r = this.f160379a.m136574r();
            me1 me1Var = this.f160381c;
            c22668a2.f160383b = this;
            c22668a2.f160386e = 1;
            objM138855a = me1Var.m138855a(context, ms1VarM136574r, listM137097b, jM137096a, c22668a2);
            if (objM138855a == objF) {
                return objF;
            }
            w10Var = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w10Var = c22668a2.f160383b;
            ResultKt.m150695b(objM138855a);
        }
        Json json = w10Var.f160382d;
        json.getSerializersModule();
        return json.mo159884c(ee1.Companion.serializer(), (ee1) objM138855a);
    }
}

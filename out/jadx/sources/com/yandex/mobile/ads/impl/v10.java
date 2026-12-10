package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.monetization.ads.base.model.AdUnitIdBiddingSettings;
import com.monetization.ads.base.model.BiddingSettings;
import com.monetization.ads.base.model.MediationNetwork;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class v10 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f159673a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22629vh f159674b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22819y8 f159675c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final q71 f159676d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v10$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.bidding.EncodedHeaderBiddingDataLoader", m151441f = "EncodedHeaderBiddingDataLoader.kt", m151442l = {C24020c9.f164483J, 44}, m151443m = "loadEncodedBiddingData")
    static final class C22600a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        v10 f159677b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f159678c;

        /* JADX INFO: renamed from: e */
        int f159680e;

        C22600a(Continuation<? super C22600a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f159678c = obj;
            this.f159680e |= Integer.MIN_VALUE;
            return v10.this.m141817a(null, this);
        }
    }

    public v10(@NotNull C21645g3 adConfiguration, @NotNull BiddingSettings biddingSettings, @NotNull C22629vh base64Encoder, @NotNull C22819y8 adUnitIdHeaderBiddingSettingsProvider, @NotNull mt0 mediatedAdapterReporter, @NotNull q71 networksHeaderBiddingDataLoader) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(biddingSettings, "biddingSettings");
        Intrinsics.m151744j(base64Encoder, "base64Encoder");
        Intrinsics.m151744j(adUnitIdHeaderBiddingSettingsProvider, "adUnitIdHeaderBiddingSettingsProvider");
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(networksHeaderBiddingDataLoader, "networksHeaderBiddingDataLoader");
        this.f159673a = adConfiguration;
        this.f159674b = base64Encoder;
        this.f159675c = adUnitIdHeaderBiddingSettingsProvider;
        this.f159676d = networksHeaderBiddingDataLoader;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    private final String m141816a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("networks", jSONArray);
                C22629vh c22629vh = this.f159674b;
                String string = jSONObject.toString();
                Intrinsics.m151743i(string, "toString(...)");
                c22629vh.getClass();
                return C22629vh.m142001a(string);
            } catch (JSONException unused) {
                dl0.m135498c(new Object[0]);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m141817a(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        C22600a c22600a;
        v10 v10Var;
        v10 v10Var2;
        if (continuation instanceof C22600a) {
            c22600a = (C22600a) continuation;
            int i3 = c22600a.f159680e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c22600a.f159680e = i3 - Integer.MIN_VALUE;
            } else {
                c22600a = new C22600a(continuation);
            }
        } else {
            c22600a = new C22600a(continuation);
        }
        Object objM139987a = c22600a.f159678c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c22600a.f159680e;
        if (i4 != 0) {
            if (i4 == 1) {
                v10Var2 = c22600a.f159677b;
                ResultKt.m150695b(objM139987a);
                return v10Var2.m141816a((JSONArray) objM139987a);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v10Var = c22600a.f159677b;
            ResultKt.m150695b(objM139987a);
            return v10Var.m141816a((JSONArray) objM139987a);
        }
        ResultKt.m150695b(objM139987a);
        AdUnitIdBiddingSettings adUnitIdBiddingSettingsM143104a = this.f159675c.m143104a(this.f159673a.m136556c());
        if (adUnitIdBiddingSettingsM143104a == null) {
            return null;
        }
        List<MediationNetwork> listM116044f = adUnitIdBiddingSettingsM143104a.m116044f();
        if (this.f159673a.m136554b() != EnumC21747hq.f153291d) {
            q71 q71Var = this.f159676d;
            c22600a.f159677b = this;
            c22600a.f159680e = 2;
            objM139987a = q71Var.m139987a(context, (ms1) null, listM116044f, c22600a);
            if (objM139987a == objF) {
                return objF;
            }
            v10Var = this;
            return v10Var.m141816a((JSONArray) objM139987a);
        }
        ms1 ms1VarM136574r = this.f159673a.m136574r();
        if (ms1VarM136574r == null) {
            dl0.m135497b(new Object[0]);
            return null;
        }
        q71 q71Var2 = this.f159676d;
        c22600a.f159677b = this;
        c22600a.f159680e = 1;
        objM139987a = q71Var2.m139987a(context, ms1VarM136574r, listM116044f, c22600a);
        if (objM139987a == objF) {
            return objF;
        }
        v10Var2 = this;
        return v10Var2.m141816a((JSONArray) objM139987a);
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.C17678a;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class it0<T extends C17678a> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mt0 f153919a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final iv0 f153920b;

    public /* synthetic */ it0(mt0 mt0Var) {
        this(mt0Var, new iv0());
    }

    public it0(@NotNull mt0 mediatedAdapterReporter, @NotNull iv0 mediationSupportedChecker) {
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediationSupportedChecker, "mediationSupportedChecker");
        this.f153919a = mediatedAdapterReporter;
        this.f153920b = mediationSupportedChecker;
    }

    /* JADX INFO: renamed from: a */
    private final void m137592a(Context context, MediationNetwork mediationNetwork, String str) {
        this.f153919a.m138974a(context, mediationNetwork, MapsKt.m151210o(TuplesKt.m150704a("reason", "could_not_create_adapter"), TuplesKt.m150704a("description", str)), (String) null);
    }

    /* JADX INFO: renamed from: a */
    private final void m137593a(Context context, MediationNetwork mediationNetwork, String str, Throwable th) {
        Map<String, ? extends Object> mapR = MapsKt.m151213r(TuplesKt.m150704a("reason", str));
        String message = th.getMessage();
        if (message == null) {
            message = "Unknown error message";
        }
        dl0.m135498c(new Object[0]);
        mapR.put("description", th.getClass().getName() + " " + message);
        this.f153919a.m138974a(context, mediationNetwork, mapR, (String) null);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final T m137594a(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @NotNull Class<T> clazz) {
        String str;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(clazz, "clazz");
        T t2 = null;
        try {
            String adapter = mediationNetwork.getAdapter();
            this.f153920b.getClass();
            if (!iv0.m137597a(context, adapter)) {
                return null;
            }
            Object objM143252a = yh1.C22841a.m143252a(adapter, new Object[0]);
            T tCast = clazz.cast(objM143252a);
            if (tCast == null) {
                try {
                    if (objM143252a == null) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
                        str = String.format("Instantiation failed for %s", Arrays.copyOf(new Object[]{adapter}, 1));
                        Intrinsics.m151743i(str, "format(...)");
                    } else {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.f175975a;
                        str = String.format("Cast from %s to %s is failed", Arrays.copyOf(new Object[]{objM143252a.getClass().getName(), clazz.getName()}, 2));
                        Intrinsics.m151743i(str, "format(...)");
                    }
                    m137592a(context, mediationNetwork, str);
                } catch (ClassCastException e3) {
                    e = e3;
                    t2 = tCast;
                } catch (Throwable th) {
                    th = th;
                    t2 = tCast;
                    m137593a(context, mediationNetwork, "could_not_create_adapter", th);
                    return t2;
                }
            }
            return tCast;
        } catch (ClassCastException e4) {
            e = e4;
        } catch (Throwable th2) {
            th = th2;
        }
        m137593a(context, mediationNetwork, "does_not_conform_to_protocol", e);
        return t2;
    }
}

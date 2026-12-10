package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.mediationsdk.IronSourceSegment;
import com.monetization.ads.base.model.MediationNetwork;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public class rt0 implements l40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f157978a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rq1 f157979b;

    public /* synthetic */ rt0(C21645g3 c21645g3) {
        this(c21645g3, new rq1());
    }

    public rt0(@NotNull C21645g3 adConfiguration, @NotNull rq1 sensitiveModeChecker) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        this.f157978a = adConfiguration;
        this.f157979b = sensitiveModeChecker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected final C21645g3 m140494a() {
        return this.f157978a;
    }

    @Override // com.yandex.mobile.ads.impl.l40
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo138379a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C22422s6 c22422s6M136541a = this.f157978a.m136541a();
        if (c22422s6M136541a != null) {
            Map<String, String> mapM140630h = c22422s6M136541a.m140630h();
            if (mapM140630h != null) {
                linkedHashMap.putAll(mapM140630h);
            }
            String strM140624b = c22422s6M136541a.m140624b();
            if (strM140624b != null) {
                linkedHashMap.put(IronSourceSegment.AGE, strM140624b);
            }
            List<String> listM140626d = c22422s6M136541a.m140626d();
            if (listM140626d != null) {
                linkedHashMap.put("context_tags", listM140626d);
            }
            String strM140627e = c22422s6M136541a.m140627e();
            if (strM140627e != null) {
                linkedHashMap.put("gender", strM140627e);
            }
            int i3 = wp1.f160607l;
            Boolean boolM142498f = wp1.C22708a.m142505a().m142498f();
            if (boolM142498f != null) {
                linkedHashMap.put("age_restricted_user", boolM142498f);
            }
            un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
            Boolean boolM141527c0 = un1VarM142488a != null ? un1VarM142488a.m141527c0() : null;
            if (boolM141527c0 != null) {
                linkedHashMap.put("user_consent", boolM141527c0);
            }
        }
        C22881za c22881zaM142688a = this.f157978a.m136560e().m142688a();
        this.f157979b.getClass();
        boolean zM140443b = rq1.m140443b(context);
        if (c22881zaM142688a != null) {
            boolean zM143531b = c22881zaM142688a.m143531b();
            String strM143530a = c22881zaM142688a.m143530a();
            if (!zM140443b && !zM143531b && strM143530a != null) {
                linkedHashMap.put("google_aid", strM143530a);
            }
        }
        return linkedHashMap;
    }

    @Override // com.yandex.mobile.ads.impl.l40
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo138380a(@NotNull MediationNetwork mediationNetwork) {
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        return mediationNetwork.m116055i();
    }
}

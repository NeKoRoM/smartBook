package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.math.MathKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Nf */
/* JADX INFO: loaded from: classes7.dex */
public final class C23661Nf {

    /* JADX INFO: renamed from: a */
    public final Context f163609a;

    /* JADX INFO: renamed from: b */
    public final SafePackageManager f163610b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23680Oa f163611c;

    /* JADX INFO: renamed from: d */
    public final C24341oc f163612d;

    /* JADX INFO: renamed from: e */
    public final long f163613e;

    /* JADX INFO: renamed from: f */
    public final String f163614f;

    /* JADX INFO: renamed from: g */
    public final String f163615g;

    public /* synthetic */ C23661Nf(Context context) {
        this(context, new SafePackageManager(), AbstractC24226k1.m145354a());
    }

    public C23661Nf(Context context, SafePackageManager safePackageManager, InterfaceC23680Oa interfaceC23680Oa) {
        this.f163609a = context;
        this.f163610b = safePackageManager;
        this.f163611c = interfaceC23680Oa;
        C24341oc c24341oc = new C24341oc(0);
        c24341oc.m145617a(EnumC23420Df.f163118d, 1);
        c24341oc.m145617a(EnumC23420Df.f163117c, 2);
        this.f163612d = c24341oc;
        this.f163613e = TimeUnit.DAYS.toSeconds(1L);
        this.f163614f = "com.android.vending";
        this.f163615g = "com.huawei.appmarket";
    }

    /* JADX INFO: renamed from: a */
    public static final int m144408a(C23661Nf c23661Nf, C23445Ef c23445Ef, C23445Ef c23445Ef2) {
        int iB = MathKt.m151829b(c23445Ef.f163175c - c23445Ef2.f163175c);
        return iB == 0 ? ((Number) c23661Nf.f163612d.m145616a(c23445Ef.f163176d)).intValue() - ((Number) c23661Nf.f163612d.m145616a(c23445Ef2.f163176d)).intValue() : iB;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX INFO: renamed from: a */
    public final C23445Ef m144409a(List list) {
        C23445Ef c23445Ef;
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return (C23445Ef) list.get(0);
        }
        SafePackageManager safePackageManager = this.f163610b;
        Context context = this.f163609a;
        PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 0);
        if (packageInfo != null) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(packageInfo.firstInstallTime);
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            C23445Ef c23445Ef2 = (C23445Ef) it.next();
            Pair pairM150704a = TuplesKt.m150704a(c23445Ef2, Long.valueOf(Math.abs(c23445Ef2.f163175c - seconds)));
            while (it.hasNext()) {
                C23445Ef c23445Ef3 = (C23445Ef) it.next();
                Pair pairM150704a2 = TuplesKt.m150704a(c23445Ef3, Long.valueOf(Math.abs(c23445Ef3.f163175c - seconds)));
                if (ComparisonsKt.m151394d((Comparable) pairM150704a.m150682f(), (Comparable) pairM150704a2.m150682f()) > 0) {
                    pairM150704a = pairM150704a2;
                }
            }
            c23445Ef = (C23445Ef) pairM150704a.getFirst();
            if (((Number) pairM150704a.getSecond()).longValue() >= this.f163613e) {
                c23445Ef = null;
            }
        } else {
            c23445Ef = null;
        }
        if (c23445Ef == null) {
            Comparator comparator = new Comparator() { // from class: io.appmetrica.analytics.impl.mo
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C23661Nf.m144408a(this.f165362b, (C23445Ef) obj, (C23445Ef) obj2);
                }
            };
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            C23445Ef c23445Ef4 = (C23445Ef) it2.next();
            while (it2.hasNext()) {
                C23445Ef c23445Ef5 = (C23445Ef) it2.next();
                if (comparator.compare(c23445Ef4, c23445Ef5) < 0) {
                    c23445Ef4 = c23445Ef5;
                }
            }
            c23445Ef = c23445Ef4;
        }
        InterfaceC23680Oa interfaceC23680Oa = this.f163611c;
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C23445Ef c23445Ef6 = (C23445Ef) it3.next();
            arrayList.add(new JSONObject().put("referrer", c23445Ef6.f163173a).put("install_timestamp_seconds", c23445Ef6.f163175c).put("click_timestamp_seconds", c23445Ef6.f163174b).put("source", c23445Ef6.f163176d.f163120a));
        }
        interfaceC23680Oa.reportEvent("several_filled_referrers", jSONObject.put("candidates", AbstractC24168hn.m145266a((Collection) arrayList) ? null : new JSONArray((Collection) arrayList)).put("chosen", new JSONObject().put("referrer", c23445Ef.f163173a).put("install_timestamp_seconds", c23445Ef.f163175c).put("click_timestamp_seconds", c23445Ef.f163174b).put("source", c23445Ef.f163176d.f163120a)).putOpt("install_time", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : null).toString());
        return c23445Ef;
    }
}

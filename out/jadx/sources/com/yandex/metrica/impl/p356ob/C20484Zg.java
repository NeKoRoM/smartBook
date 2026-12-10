package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zg */
/* JADX INFO: loaded from: classes8.dex */
public final class C20484Zg {

    /* JADX INFO: renamed from: a */
    private final C19991Fm<C19985Fg.a, Integer> f146943a;

    /* JADX INFO: renamed from: b */
    private final long f146944b;

    /* JADX INFO: renamed from: c */
    private final String f146945c;

    /* JADX INFO: renamed from: d */
    private final String f146946d;

    /* JADX INFO: renamed from: e */
    private final Context f146947e;

    /* JADX INFO: renamed from: f */
    private final C20416Wn f146948f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20393W0 f146949g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zg$a */
    public static final class a<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return ComparisonsKt.m151394d((Comparable) ((Pair) t2).m150682f(), (Comparable) ((Pair) t3).m150682f());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zg$b */
    /* JADX INFO: loaded from: classes4.dex */
    static final class b<T> implements Comparator<C19985Fg> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(C19985Fg c19985Fg, C19985Fg c19985Fg2) {
            int iB = MathKt.m151829b(c19985Fg.f145176c - c19985Fg2.f145176c);
            if (iB != 0) {
                return iB;
            }
            int iIntValue = ((Number) C20484Zg.this.f146943a.m130319a(c19985Fg.f145177d)).intValue();
            Object objM130319a = C20484Zg.this.f146943a.m130319a(c19985Fg2.f145177d);
            Intrinsics.m151743i(objM130319a, "sourcePriorities[second.source]");
            return iIntValue - ((Number) objM130319a).intValue();
        }
    }

    public C20484Zg(@NotNull Context context, @NotNull C20416Wn c20416Wn, @NotNull InterfaceC20393W0 interfaceC20393W0) {
        this.f146947e = context;
        this.f146948f = c20416Wn;
        this.f146949g = interfaceC20393W0;
        C19991Fm<C19985Fg.a, Integer> c19991Fm = new C19991Fm<>(0);
        c19991Fm.m130321a(C19985Fg.a.HMS, 1);
        c19991Fm.m130321a(C19985Fg.a.GP, 2);
        this.f146943a = c19991Fm;
        this.f146944b = TimeUnit.DAYS.toSeconds(1L);
        this.f146945c = "com.android.vending";
        this.f146946d = "com.huawei.appmarket";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20484Zg(Context context, C20416Wn c20416Wn, InterfaceC20393W0 interfaceC20393W0, int i3) {
        InterfaceC20393W0 interfaceC20393W0M130885a = null;
        C20416Wn c20416Wn2 = (i3 & 2) != 0 ? new C20416Wn() : null;
        if ((i3 & 4) != 0) {
            interfaceC20393W0M130885a = C20211Oh.m130885a();
            Intrinsics.m151743i(interfaceC20393W0M130885a, "YandexMetricaSelfReportFacade.getReporter()");
        }
        this(context, c20416Wn2, interfaceC20393W0M130885a);
    }

    /* JADX INFO: renamed from: a */
    private final JSONObject m131724a(List<C19985Fg> list, C19985Fg c19985Fg, PackageInfo packageInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m131725c((C19985Fg) it.next()));
        }
        JSONObject jSONObjectPutOpt = jSONObject.put("candidates", C21166ym.m133489b((List<?>) arrayList)).put("chosen", m131725c(c19985Fg)).putOpt("install_time", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : null);
        Intrinsics.m151743i(jSONObjectPutOpt, "JSONObject()\n           …geInfo?.firstInstallTime)");
        return jSONObjectPutOpt;
    }

    /* JADX INFO: renamed from: c */
    private final JSONObject m131725c(C19985Fg c19985Fg) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("referrer", c19985Fg.f145174a).put("install_timestamp_seconds", c19985Fg.f145176c).put("click_timestamp_seconds", c19985Fg.f145175b).put("source", c19985Fg.f145177d.f145182a);
        Intrinsics.m151743i(jSONObjectPut, "JSONObject()\n           …eferrerInfo.source.value)");
        return jSONObjectPut;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C19985Fg m131726a(@NotNull List<C19985Fg> list) {
        C19985Fg c19985Fg = null;
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        C20416Wn c20416Wn = this.f146948f;
        Context context = this.f146947e;
        PackageInfo packageInfoM131579b = c20416Wn.m131579b(context, context.getPackageName(), 0);
        if (packageInfoM131579b != null) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(packageInfoM131579b.firstInstallTime);
            a aVar = new a();
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            C19985Fg c19985Fg2 = (C19985Fg) it.next();
            Pair pairM150704a = TuplesKt.m150704a(c19985Fg2, Long.valueOf(Math.abs(c19985Fg2.f145176c - seconds)));
            while (it.hasNext()) {
                C19985Fg c19985Fg3 = (C19985Fg) it.next();
                Pair pairM150704a2 = TuplesKt.m150704a(c19985Fg3, Long.valueOf(Math.abs(c19985Fg3.f145176c - seconds)));
                if (aVar.compare(pairM150704a, pairM150704a2) > 0) {
                    pairM150704a = pairM150704a2;
                }
            }
            C19985Fg c19985Fg4 = (C19985Fg) pairM150704a.getFirst();
            if (((Number) pairM150704a.getSecond()).longValue() < this.f146944b) {
                c19985Fg = c19985Fg4;
            }
        }
        if (c19985Fg == null) {
            b bVar = new b();
            Iterator<T> it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            C19985Fg c19985Fg5 = (C19985Fg) it2.next();
            while (it2.hasNext()) {
                C19985Fg c19985Fg6 = (C19985Fg) it2.next();
                if (bVar.compare(c19985Fg5, c19985Fg6) < 0) {
                    c19985Fg5 = c19985Fg6;
                }
            }
            c19985Fg = c19985Fg5;
        }
        this.f146949g.reportEvent("several_filled_referrers", m131724a(list, c19985Fg, packageInfoM131579b).toString());
        return c19985Fg;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m131727a(@Nullable C19985Fg c19985Fg) {
        String strM131615a;
        if (c19985Fg == null) {
            return false;
        }
        C20416Wn c20416Wn = this.f146948f;
        Context context = this.f146947e;
        String packageName = context.getPackageName();
        c20416Wn.getClass();
        try {
            PackageManager packageManager = context.getPackageManager();
            strM131615a = C20345U2.m131417a(30) ? C20441Xn.m131615a(packageManager, packageName) : packageManager.getInstallerPackageName(packageName);
        } catch (Throwable unused) {
            strM131615a = null;
        }
        int iOrdinal = c19985Fg.f145177d.ordinal();
        if (iOrdinal == 1) {
            return Intrinsics.m151739e(this.f146945c, strM131615a);
        }
        if (iOrdinal != 2) {
            return false;
        }
        return Intrinsics.m151739e(this.f146946d, strM131615a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m131728b(@Nullable C19985Fg c19985Fg) {
        String str = c19985Fg != null ? c19985Fg.f145174a : null;
        return !(str == null || str.length() == 0);
    }
}

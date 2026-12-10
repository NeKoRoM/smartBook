package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ou */
/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class C22210ou {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uu0 f156469a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cv0 f156470b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21814iu f156471c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final zu0 f156472d;

    public C22210ou(@NotNull uu0 networksValidator, @NotNull cv0 networksMapper, @NotNull C21814iu alertsMapper, @NotNull zu0 mediationNetworksStatusMapper) {
        Intrinsics.m151744j(networksValidator, "networksValidator");
        Intrinsics.m151744j(networksMapper, "networksMapper");
        Intrinsics.m151744j(alertsMapper, "alertsMapper");
        Intrinsics.m151744j(mediationNetworksStatusMapper, "mediationNetworksStatusMapper");
        this.f156469a = networksValidator;
        this.f156470b = networksMapper;
        this.f156471c = alertsMapper;
        this.f156472d = mediationNetworksStatusMapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.ArrayList] */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22146nu m139541a(@NotNull C22908zu localData, @Nullable C21503dv c21503dv) {
        List<C21433cv> listN;
        List<C22521tt> listN2;
        ?? N;
        C21751hu.a aVar;
        Object next;
        boolean z2;
        C21502du.a bVar;
        Intrinsics.m151744j(localData, "localData");
        if (c21503dv == null || (listN = c21503dv.m135581f()) == null) {
            listN = CollectionsKt.m151042n();
        }
        C21885ju c21885juM143623a = localData.m143623a();
        C21956kv c21956kvM143628f = localData.m143628f();
        C22462st c22462st = new C22462st(c21503dv != null ? c21503dv.m135582g() : null, c21503dv != null ? c21503dv.m135580e() : null, c21503dv != null ? c21503dv.m135579d() : null);
        List<tu0> listM143627e = localData.m143627e();
        ArrayList arrayListM135084a = this.f156470b.m135084a(listN);
        if (!arrayListM135084a.isEmpty()) {
            listM143627e = arrayListM135084a;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM143627e, 10));
        for (tu0 network : listM143627e) {
            Iterator it = listN.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((C21433cv) next).m135083e(), network.m141184c()));
            C21433cv c21433cv = (C21433cv) next;
            this.f156469a.getClass();
            Intrinsics.m151744j(network, "network");
            List<tu0.C22525c> listM141183b = network.m141183b();
            if (!(listM141183b instanceof Collection) || !listM141183b.isEmpty()) {
                Iterator it2 = listM141183b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    if (!((tu0.C22525c) it2.next()).m141189c()) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            this.f156472d.getClass();
            Intrinsics.m151744j(network, "network");
            List<tu0.C22525c> listM141183b2 = network.m141183b();
            if ((listM141183b2 instanceof Collection) && listM141183b2.isEmpty()) {
                bVar = C21502du.a.C28394a.f151665a;
                break;
            }
            Iterator it3 = listM141183b2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    bVar = C21502du.a.C28394a.f151665a;
                    break;
                }
                if (!((tu0.C22525c) it3.next()).m141189c()) {
                    List<tu0.C22525c> listM141183b3 = network.m141183b();
                    if (!(listM141183b3 instanceof Collection) || !listM141183b3.isEmpty()) {
                        Iterator it4 = listM141183b3.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                bVar = C21502du.a.c.f151667a;
                                break;
                            }
                            if (((tu0.C22525c) it4.next()).m141189c()) {
                                vu0 vu0Var = vu0.INVALID_MEDIATION_ADAPTER_VERSION;
                                bVar = new C21502du.a.b();
                                break;
                            }
                        }
                    } else {
                        bVar = C21502du.a.c.f151667a;
                        break;
                    }
                }
            }
            C21502du.a aVar2 = bVar;
            String strM141184c = network.m141184c();
            String strM135082d = c21433cv != null ? c21433cv.m135082d() : null;
            tu0.C22525c c22525c = (tu0.C22525c) CollectionsKt.m151152w0(network.m141183b());
            String strM141188b = c22525c != null ? c22525c.m141188b() : null;
            String strM135081c = c21433cv != null ? c21433cv.m135081c() : null;
            String strM141185d = network.m141185d();
            List<tu0.C22525c> listM141183b4 = network.m141183b();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM141183b4, 10));
            Iterator it5 = listM141183b4.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((tu0.C22525c) it5.next()).m141187a());
            }
            arrayList.add(new C21502du(strM141184c, strM135082d, z2, strM141188b, strM135081c, strM141185d, aVar2, arrayList2));
        }
        C21627fu c21627fu = new C21627fu(arrayList);
        C22091mu c22091muM143624b = localData.m143624b();
        C22522tu c22522tuM143625c = localData.m143625c();
        if (c21503dv == null || (listN2 = c21503dv.m135577b()) == null) {
            listN2 = CollectionsKt.m151042n();
        }
        C21814iu c21814iu = this.f156471c;
        List<C21694gu> listM135578c = c21503dv != null ? c21503dv.m135578c() : null;
        c21814iu.getClass();
        if (listM135578c != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listM135578c) {
                C21694gu c21694gu = (C21694gu) obj;
                if (c21694gu.m136820b() != null || c21694gu.m136819a() != null) {
                    arrayList3.add(obj);
                }
            }
            N = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                C21694gu c21694gu2 = (C21694gu) it6.next();
                String strM136820b = c21694gu2.m136820b();
                String strM136819a = c21694gu2.m136819a();
                C21751hu.a[] aVarArrValues = C21751hu.a.values();
                int length = aVarArrValues.length;
                Iterator it7 = it6;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i3];
                    int i4 = length;
                    C21751hu.a[] aVarArr = aVarArrValues;
                    if (Intrinsics.m151739e(c21694gu2.m136821c(), aVar.m137091a())) {
                        break;
                    }
                    i3++;
                    aVarArrValues = aVarArr;
                    length = i4;
                }
                if (aVar == null) {
                    aVar = C21751hu.a.f153322c;
                }
                N.add(new C21751hu(strM136820b, strM136819a, aVar));
                it6 = it7;
            }
        } else {
            N = CollectionsKt.m151042n();
        }
        return new C22146nu(c21885juM143623a, c21956kvM143628f, c22462st, c21627fu, c22091muM143624b, c22522tuM143625c, listN2, N);
    }
}

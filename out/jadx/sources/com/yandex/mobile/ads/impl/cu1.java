package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class cu1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static ArrayList m135075a(@Nullable List list, @Nullable fn0 fn0Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m135076a(fn0Var));
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.addAll(m135076a(((C22061me) it.next()).m138844a()));
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static List m135076a(fn0 fn0Var) {
        List<InterfaceC22723x> listM136246a;
        if (fn0Var == null || (listM136246a = fn0Var.m136246a()) == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM136246a) {
            if (obj instanceof au1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<du1> listM134099c = ((au1) it.next()).m134099c();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listM134099c, 10));
            Iterator<T> it2 = listM134099c.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((du1) it2.next()).m135574c().m136464a());
            }
            CollectionsKt.m151060E(arrayList2, arrayList3);
        }
        return arrayList2;
    }
}

package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class ds1 implements t71 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final List<lr1> f151651c = CollectionsKt.m151045q(lr1.f155221b, lr1.f155222c);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Map<lr1, t71> f151652a;

    /* JADX INFO: renamed from: b */
    private boolean f151653b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ds1$a */
    /* JADX INFO: loaded from: classes10.dex */
    static final class C21500a extends Lambda implements Function1<lr1, List<? extends z71>> {

        /* JADX INFO: renamed from: b */
        public static final C21500a f151654b = new C21500a();

        C21500a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            lr1 it = (lr1) obj;
            Intrinsics.m151744j(it, "it");
            return CollectionsKt.m151042n();
        }
    }

    public ds1(@NotNull lz1 innerAdNoticeReportController, @NotNull lz1 blockNoticeReportController) {
        Intrinsics.m151744j(innerAdNoticeReportController, "innerAdNoticeReportController");
        Intrinsics.m151744j(blockNoticeReportController, "blockNoticeReportController");
        this.f151652a = MapsKt.m151210o(TuplesKt.m150704a(lr1.f155221b, innerAdNoticeReportController), TuplesKt.m150704a(lr1.f155222c, blockNoticeReportController));
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135555a(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Iterator<T> it = this.f151652a.values().iterator();
        while (it.hasNext()) {
            ((t71) it.next()).mo135555a(adResponse);
        }
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135556a(@NotNull lr1 showNoticeType) {
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        t71 t71Var = this.f151652a.get(showNoticeType);
        if (t71Var != null) {
            t71Var.mo135556a(showNoticeType);
        }
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135557a(@NotNull lr1 showNoticeType, @NotNull c22 validationResult) {
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        Intrinsics.m151744j(validationResult, "validationResult");
        t71 t71Var = this.f151652a.get(showNoticeType);
        if (t71Var != null) {
            t71Var.mo135557a(showNoticeType, validationResult);
        }
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135558a(@NotNull lr1 showNoticeType, @NotNull List<? extends lr1> notTrackedShowNoticeTypes) {
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        Intrinsics.m151744j(notTrackedShowNoticeTypes, "notTrackedShowNoticeTypes");
        if (!this.f151653b) {
            this.f151653b = true;
            List<? extends lr1> listU0 = CollectionsKt.m151107U0(notTrackedShowNoticeTypes, showNoticeType);
            for (lr1 lr1Var : CollectionsKt.m151102P0(f151651c, CollectionsKt.m151147t1(listU0))) {
                mo135556a(lr1Var);
                mo135558a(lr1Var, listU0);
            }
        }
        if (!(notTrackedShowNoticeTypes instanceof Collection) || !notTrackedShowNoticeTypes.isEmpty()) {
            Iterator<T> it = notTrackedShowNoticeTypes.iterator();
            while (it.hasNext()) {
                if (((lr1) it.next()) == showNoticeType) {
                    return;
                }
            }
        }
        t71 t71Var = this.f151652a.get(showNoticeType);
        if (t71Var != null) {
            t71Var.mo135558a(showNoticeType, notTrackedShowNoticeTypes);
        }
    }

    @Override // com.yandex.mobile.ads.impl.t71
    /* JADX INFO: renamed from: a */
    public final void mo135559a(@NotNull List<z71> forcedFailures) {
        Intrinsics.m151744j(forcedFailures, "forcedFailures");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : forcedFailures) {
            lr1 lr1VarM137884c = ((z71) obj).m143520a().m137884c();
            Object arrayList = linkedHashMap.get(lr1VarM137884c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lr1VarM137884c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : MapsKt.m151191b(linkedHashMap, C21500a.f151654b).entrySet()) {
            lr1 lr1Var = (lr1) entry.getKey();
            List<z71> list = (List) entry.getValue();
            t71 t71Var = this.f151652a.get(lr1Var);
            if (t71Var != null) {
                t71Var.mo135559a(list);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.t71
    public final void invalidate() {
        Iterator<T> it = this.f151652a.values().iterator();
        while (it.hasNext()) {
            ((t71) it.next()).invalidate();
        }
    }
}

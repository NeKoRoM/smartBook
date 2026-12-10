package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class t40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ao0 f158620a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final s40 f158621b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t40$a */
    public static final class C22482a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private static t40 f158622a;

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final synchronized t40 m140972a(@NotNull Context context) {
            t40 t40Var;
            Intrinsics.m151744j(context, "context");
            t40Var = f158622a;
            if (t40Var == null) {
                t40Var = new t40(context, 0);
                f158622a = t40Var;
            }
            return t40Var;
        }
    }

    private t40(Context context) {
        this(co0.m134981a(context, "FalseClickDataStorage"));
    }

    public /* synthetic */ t40(Context context, int i3) {
        this(context);
    }

    public /* synthetic */ t40(ao0 ao0Var) {
        this(ao0Var, new s40(0));
    }

    @VisibleForTesting
    public t40(@NotNull ao0 localStorage, @NotNull s40 falseClickDataFormatter) {
        Intrinsics.m151744j(localStorage, "localStorage");
        Intrinsics.m151744j(falseClickDataFormatter, "falseClickDataFormatter");
        this.f158620a = localStorage;
        this.f158621b = falseClickDataFormatter;
    }

    /* JADX INFO: renamed from: a */
    public final void m140968a() {
        this.f158620a.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m140969a(long j3) {
        this.f158620a.mo134049a(String.valueOf(j3));
    }

    /* JADX INFO: renamed from: a */
    public final void m140970a(@NotNull r40 falseClickData) {
        Intrinsics.m151744j(falseClickData, "falseClickData");
        this.f158620a.mo134051a(String.valueOf(falseClickData.m140238f()), this.f158621b.m140616a(falseClickData));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<r40> m140971b() {
        Set<String> setKeySet = this.f158620a.mo134045a().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            String strMo134058d = this.f158620a.mo134058d((String) it.next());
            if (strMo134058d != null) {
                arrayList.add(strMo134058d);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            r40 r40VarM140615a = this.f158621b.m140615a((String) it2.next());
            if (r40VarM140615a != null) {
                arrayList2.add(r40VarM140615a);
            }
        }
        return CollectionsKt.m151137o1(arrayList2);
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class ep1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f152042a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final iw0 f152043b;

    public ep1(@NotNull Context context, @NotNull iw0 integrationChecker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(integrationChecker, "integrationChecker");
        this.f152042a = context;
        this.f152043b = integrationChecker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21956kv m135886a() {
        iw0 iw0Var = this.f152043b;
        Context context = this.f152042a;
        iw0Var.getClass();
        iw0.InterfaceC21817a interfaceC21817aM137602a = iw0.m137602a(context);
        if (Intrinsics.m151739e(interfaceC21817aM137602a, iw0.InterfaceC21817a.a.f153941a)) {
            return new C21956kv(true, CollectionsKt.m151042n());
        }
        if (!(interfaceC21817aM137602a instanceof iw0.InterfaceC21817a.b)) {
            throw new NoWhenBranchMatchedException();
        }
        List<nk0> listM137603a = ((iw0.InterfaceC21817a.b) interfaceC21817aM137602a).m137603a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM137603a, 10));
        Iterator<T> it = listM137603a.iterator();
        while (it.hasNext()) {
            arrayList.add(((nk0) it.next()).getMessage());
        }
        return new C21956kv(false, arrayList);
    }
}

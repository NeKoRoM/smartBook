package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class xu1 {

    /* JADX INFO: renamed from: a */
    private final AbstractC21487dm f161058a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC22783b f161059b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xu1$a */
    /* JADX INFO: loaded from: classes8.dex */
    static abstract class AbstractC22782a extends AbstractC21962l<String> {

        /* JADX INFO: renamed from: d */
        final CharSequence f161060d;

        /* JADX INFO: renamed from: e */
        final AbstractC21487dm f161061e;

        /* JADX INFO: renamed from: g */
        int f161063g = 0;

        /* JADX INFO: renamed from: f */
        final boolean f161062f = false;

        /* JADX INFO: renamed from: h */
        int f161064h = Integer.MAX_VALUE;

        protected AbstractC22782a(xu1 xu1Var, CharSequence charSequence) {
            this.f161061e = xu1Var.f161058a;
            this.f161060d = charSequence;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xu1$b */
    /* JADX INFO: loaded from: classes7.dex */
    interface InterfaceC22783b {
    }

    private xu1(wu1 wu1Var, AbstractC21487dm abstractC21487dm) {
        this.f161059b = wu1Var;
        this.f161058a = abstractC21487dm;
    }

    /* JADX INFO: renamed from: a */
    public static xu1 m142835a(char c3) {
        return new xu1(new wu1(new AbstractC21487dm.b(c3)), AbstractC21487dm.d.f151607c);
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m142836a(CharSequence charSequence) {
        charSequence.getClass();
        wu1 wu1Var = (wu1) this.f161059b;
        wu1Var.getClass();
        vu1 vu1Var = new vu1(wu1Var, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (vu1Var.hasNext()) {
            arrayList.add(vu1Var.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}

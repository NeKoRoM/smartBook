package com.mbridge.msdk.foundation.same.p255b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.b.a */
/* JADX INFO: loaded from: classes9.dex */
public final class C16397a {

    /* JADX INFO: renamed from: a */
    private List<C16397a> f123122a;

    /* JADX INFO: renamed from: b */
    private String f123123b;

    /* JADX INFO: renamed from: c */
    private C16397a f123124c;

    /* JADX INFO: renamed from: d */
    private EnumC16399c f123125d;

    /* JADX INFO: renamed from: a */
    private void m112490a(C16397a c16397a) {
        if (this.f123122a == null) {
            this.f123122a = new ArrayList();
        }
        c16397a.f123124c = this;
        this.f123122a.add(c16397a);
    }

    /* JADX INFO: renamed from: a */
    public final List<C16397a> m112491a() {
        return this.f123122a;
    }

    /* JADX INFO: renamed from: a */
    public final void m112492a(EnumC16399c enumC16399c) {
        this.f123125d = enumC16399c;
    }

    /* JADX INFO: renamed from: a */
    public final void m112493a(EnumC16399c enumC16399c, String str) {
        C16397a c16397a = new C16397a();
        c16397a.f123125d = enumC16399c;
        c16397a.f123123b = str;
        m112490a(c16397a);
    }

    /* JADX INFO: renamed from: a */
    public final void m112494a(String str) {
        this.f123123b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m112495a(List<C16397a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<C16397a> it = list.iterator();
        while (it.hasNext()) {
            m112490a(it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m112496b() {
        return this.f123123b;
    }

    /* JADX INFO: renamed from: c */
    public final C16397a m112497c() {
        return this.f123124c;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC16399c m112498d() {
        return this.f123125d;
    }
}

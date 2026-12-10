package com.json.adqualitysdk.sdk.p209i;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ck */
/* JADX INFO: loaded from: classes14.dex */
public final class C13061ck {

    /* JADX INFO: renamed from: ﾇ */
    private a f97584;

    /* JADX INFO: renamed from: ﾒ */
    private C13093dp f97585;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ck$a */
    /* JADX INFO: loaded from: classes11.dex */
    static abstract class a {

        /* JADX INFO: renamed from: ﾒ */
        private Class f97586;

        a(Class cls) {
            this.f97586 = cls;
        }

        /* JADX INFO: renamed from: ﾇ */
        abstract boolean mo92115(InterfaceC13204hs interfaceC13204hs);

        /* JADX INFO: renamed from: ﾒ */
        final Class m92116() {
            return this.f97586;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ck$b */
    /* JADX INFO: loaded from: classes.dex */
    static class b extends a {
        b(Class cls) {
            super(cls);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.C13061ck.a
        /* JADX INFO: renamed from: ﾇ */
        public final boolean mo92115(InterfaceC13204hs interfaceC13204hs) {
            return m92116().isAssignableFrom(interfaceC13204hs.mo92759().getType());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ck$c */
    /* JADX INFO: loaded from: classes4.dex */
    static class c extends a {
        c(Class cls) {
            super(cls);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.C13061ck.a
        /* JADX INFO: renamed from: ﾇ */
        final boolean mo92115(InterfaceC13204hs interfaceC13204hs) {
            return m92116().isInstance(interfaceC13204hs.mo92760());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ck$d */
    /* JADX INFO: loaded from: classes7.dex */
    static class d extends a {
        d(Class cls) {
            super(cls);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.C13061ck.a
        /* JADX INFO: renamed from: ﾇ */
        public final boolean mo92115(InterfaceC13204hs interfaceC13204hs) {
            return m92116().equals(interfaceC13204hs.mo92759().getType());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ck$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static class e {

        /* JADX INFO: renamed from: ﾇ */
        private C13061ck f97587 = new C13061ck();

        /* JADX INFO: renamed from: ﻛ */
        public final e m92117(Class cls) {
            this.f97587.f97584 = new d(cls);
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        public final e m92118(Class cls) {
            this.f97587.f97584 = new c(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        public final e m92119(Class cls) {
            this.f97587.f97584 = new b(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final e m92120(C13093dp c13093dp) {
            this.f97587.f97585 = c13093dp;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final C13061ck m92121() {
            return this.f97587;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92114(InterfaceC13204hs interfaceC13204hs, C13094dq c13094dq, C13059ci c13059ci, List<Object> list) {
        a aVar = this.f97584;
        if (aVar != null && !aVar.mo92115(interfaceC13204hs)) {
            return false;
        }
        if (this.f97585 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, interfaceC13204hs);
        return this.f97585.m92502(c13094dq, c13059ci, arrayList).m92537();
    }
}

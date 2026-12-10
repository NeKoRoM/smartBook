package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.p6 */
/* JADX INFO: loaded from: classes7.dex */
public final class C17975p6 extends AbstractC17887l {

    /* JADX INFO: renamed from: h */
    public final C18074v6 f128811h;

    /* JADX INFO: renamed from: i */
    public final String f128812i;

    /* JADX INFO: renamed from: com.my.target.p6$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a implements AbstractC17887l.a {
        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return C18090w6.m118160b();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return C18058u6.m118030a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return false;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C18042t6.m117967a();
        }
    }

    /* JADX INFO: renamed from: com.my.target.p6$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b implements AbstractC17887l.a {
        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return C18090w6.m118160b();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return C17861j7.m117076a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return false;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C17844i7.m116995a();
        }
    }

    public C17975p6(AbstractC17887l.a aVar, C17853j c17853j, C18024s5.a aVar2, C18074v6 c18074v6, String str) {
        super(aVar, c17853j, aVar2);
        this.f128811h = c18074v6;
        this.f128812i = str;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m117601a(AbstractC17887l.a aVar, C17853j c17853j, C18024s5.a aVar2) {
        return new C17975p6(aVar, c17853j, aVar2, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m117602a(AbstractC17887l.a aVar, C18074v6 c18074v6, C17853j c17853j, C18024s5.a aVar2) {
        return new C17975p6(aVar, c17853j, aVar2, c18074v6, null);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m117603a(AbstractC17887l.a aVar, String str, C17853j c17853j, C18024s5.a aVar2) {
        return new C17975p6(aVar, c17853j, aVar2, null, str);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public void mo117197a(C18024s5 c18024s5, Context context, AbstractC17887l.b bVar) {
        C17921n c17921nM117356b = C17921n.m117356b();
        if (this.f128812i != null) {
            C18074v6 c18074v6 = (C18074v6) m117191a((C18074v6) this.f128424a.mo116607d().mo116413a(this.f128812i, C18018s.m117795b(""), this.f128811h, this.f128425b, this.f128426c, c18024s5, null, c17921nM117356b, context), c17921nM117356b, context);
            bVar.mo116471a(c18074v6, c18074v6 == null ? c17921nM117356b.m117357a() : null);
            return;
        }
        C18074v6 c18074v7 = this.f128811h;
        if (c18074v7 == null) {
            super.mo117197a(c18024s5, context, bVar);
        } else {
            C18074v6 c18074v8 = (C18074v6) m117191a(c18074v7, c17921nM117356b, context);
            bVar.mo116471a(c18074v8, c18074v8 == null ? c17921nM117356b.m117357a() : null);
        }
    }
}

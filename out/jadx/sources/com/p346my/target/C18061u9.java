package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.u9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18061u9 extends AbstractC17887l {

    /* JADX INFO: renamed from: h */
    public final C18125y9 f129281h;

    /* JADX INFO: renamed from: com.my.target.u9$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a implements AbstractC17887l.a {
        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return AbstractC18035t.m117941a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return C18109x9.m118252a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return false;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C18093w9.m118184a();
        }
    }

    public C18061u9(C17853j c17853j, C18024s5.a aVar, C18125y9 c18125y9) {
        super(new a(), c17853j, aVar);
        this.f129281h = c18125y9;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118043a(C17853j c17853j, C18024s5.a aVar) {
        return new C18061u9(c17853j, aVar, null);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118044a(C18125y9 c18125y9, C17853j c17853j, C18024s5.a aVar) {
        return new C18061u9(c17853j, aVar, c18125y9);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public void mo117197a(C18024s5 c18024s5, Context context, AbstractC17887l.b bVar) {
        C17921n c17921nM117356b = C17921n.m117356b();
        C18125y9 c18125y9 = this.f129281h;
        if (c18125y9 == null) {
            super.mo117197a(c18024s5, context, bVar);
        } else {
            C18125y9 c18125y10 = (C18125y9) m117191a(c18125y9, c17921nM117356b, context);
            bVar.mo116471a(c18125y10, c18125y10 != null ? null : c17921nM117356b.m117357a());
        }
    }
}

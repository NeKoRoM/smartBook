package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.v3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18071v3 extends AbstractC17887l {

    /* JADX INFO: renamed from: h */
    public final C17807g4 f129320h;

    /* JADX INFO: renamed from: com.my.target.v3$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a implements AbstractC17887l.a {
        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return AbstractC18035t.m117941a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return C17790f4.m116755a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return true;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C17773e4.m116713a();
        }
    }

    public C18071v3(C17853j c17853j, C18024s5.a aVar, C17807g4 c17807g4) {
        super(new a(), c17853j, aVar);
        this.f129320h = c17807g4;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118064a(C17807g4 c17807g4, C17853j c17853j, C18024s5.a aVar) {
        return new C18071v3(c17853j, aVar, c17807g4);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118065a(C17853j c17853j, C18024s5.a aVar) {
        return new C18071v3(c17853j, aVar, null);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public void mo117197a(C18024s5 c18024s5, Context context, AbstractC17887l.b bVar) {
        if (this.f129320h == null) {
            super.mo117197a(c18024s5, context, bVar);
            return;
        }
        C17921n c17921nM117356b = C17921n.m117356b();
        C17807g4 c17807g4 = (C17807g4) m117191a(this.f129320h, c17921nM117356b, context);
        bVar.mo116471a(c17807g4, c17807g4 != null ? null : c17921nM117356b.m117357a());
    }
}

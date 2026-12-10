package com.p346my.target;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.z2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C18134z2 extends AbstractC17887l {

    /* JADX INFO: renamed from: h */
    public final List f129656h;

    /* JADX INFO: renamed from: i */
    public final C18124y8 f129657i;

    /* JADX INFO: renamed from: j */
    public Runnable f129658j;

    /* JADX INFO: renamed from: com.my.target.z2$a */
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
            return C17719b3.m116487a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return true;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C17697a3.m116408a();
        }
    }

    public C18134z2(C17853j c17853j, C18024s5.a aVar, int i3) {
        this(null, c17853j, aVar, i3);
    }

    public C18134z2(List list, C17853j c17853j, C18024s5.a aVar, int i3) {
        super(new a(), c17853j, aVar);
        this.f129656h = list;
        this.f129657i = C18124y8.m118361a(i3 * 1000);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118388a(C17853j c17853j, C18024s5.a aVar, int i3) {
        return new C18134z2(c17853j, aVar, i3);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118389a(C18018s c18018s, C17853j c17853j, C18024s5.a aVar, int i3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c18018s);
        return new C18134z2(arrayList, c17853j, aVar, i3);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m118390a(List list, C17853j c17853j, C18024s5.a aVar, int i3) {
        return new C18134z2(list, c17853j, aVar, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m118391c(C18024s5 c18024s5, Context context) {
        this.f129657i.m118365b(this.f129658j);
        m117198a((AbstractC17985q) null, C17904m.f128504o, c18024s5, context);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public AbstractC17887l mo117190a(final C18024s5 c18024s5, final Context context) {
        if (this.f129658j == null) {
            this.f129658j = new Runnable() { // from class: com.my.target.qf
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128999b.m118391c(c18024s5, context);
                }
            };
        }
        this.f129657i.m118363a(this.f129658j);
        return super.mo117190a(c18024s5, context);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public void mo117197a(C18024s5 c18024s5, Context context, AbstractC17887l.b bVar) {
        if (this.f129656h == null) {
            super.mo117197a(c18024s5, context, bVar);
            return;
        }
        C17921n c17921nM117356b = C17921n.m117356b();
        C17736c3 c17736c3 = (C17736c3) m117191a((C17736c3) m117192a(this.f129656h, (AbstractC17985q) null, this.f128424a.mo116607d(), C18117y1.m118286a(), c18024s5, c17921nM117356b, context), c17921nM117356b, context);
        bVar.mo116471a(c17736c3, c17736c3 != null ? null : c17921nM117356b.m117357a());
    }
}

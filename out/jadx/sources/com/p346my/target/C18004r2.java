package com.p346my.target;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.r2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C18004r2 extends AbstractC17887l {

    /* JADX INFO: renamed from: h */
    public final List f129018h;

    /* JADX INFO: renamed from: i */
    public final C18124y8 f129019i;

    /* JADX INFO: renamed from: j */
    public Runnable f129020j;

    /* JADX INFO: renamed from: com.my.target.r2$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a implements AbstractC17887l.a {
        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return AbstractC18035t.m117941a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return C18038t2.m117951a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return true;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C18021s2.m117869a();
        }
    }

    public C18004r2(C17853j c17853j, C18024s5.a aVar, int i3) {
        this(null, c17853j, aVar, i3);
    }

    public C18004r2(List list, C17853j c17853j, C18024s5.a aVar, int i3) {
        super(new a(), c17853j, aVar);
        this.f129018h = list;
        this.f129019i = C18124y8.m118361a(i3 * 1000);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m117720a(C17853j c17853j, C18024s5.a aVar, int i3) {
        return new C18004r2(c17853j, aVar, i3);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m117721a(C18018s c18018s, C17853j c17853j, C18024s5.a aVar, int i3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c18018s);
        return new C18004r2(arrayList, c17853j, aVar, i3);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m117722a(List list, C17853j c17853j, C18024s5.a aVar, int i3) {
        return new C18004r2(list, c17853j, aVar, i3);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public AbstractC17887l mo117190a(final C18024s5 c18024s5, final Context context) {
        if (this.f129020j == null) {
            this.f129020j = new Runnable() { // from class: com.my.target.ke
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128418b.m117723c(c18024s5, context);
                }
            };
        }
        this.f129019i.m118363a(this.f129020j);
        return super.mo117190a(c18024s5, context);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public void mo117197a(C18024s5 c18024s5, Context context, AbstractC17887l.b bVar) {
        if (this.f129018h == null) {
            super.mo117197a(c18024s5, context, bVar);
            return;
        }
        C17921n c17921nM117356b = C17921n.m117356b();
        C18054u2 c18054u2 = (C18054u2) m117191a((C18054u2) m117192a(this.f129018h, (AbstractC17985q) null, this.f128424a.mo116607d(), C18117y1.m118286a(), c18024s5, c17921nM117356b, context), c17921nM117356b, context);
        bVar.mo116471a(c18054u2, c18054u2 != null ? null : c17921nM117356b.m117357a());
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m117723c(C18024s5 c18024s5, Context context) {
        this.f129019i.m118365b(this.f129020j);
        m117198a((AbstractC17985q) null, C17904m.f128504o, c18024s5, context);
    }
}

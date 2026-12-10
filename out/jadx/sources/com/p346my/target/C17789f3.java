package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.f3 */
/* JADX INFO: loaded from: classes4.dex */
public class C17789f3 extends AbstractC17887l {

    /* JADX INFO: renamed from: com.my.target.f3$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a implements AbstractC17887l.a {

        /* JADX INFO: renamed from: a */
        public final int f128095a;

        public a(int i3) {
            this.f128095a = i3;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return C17840i3.m116975a(this.f128095a);
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return null;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return false;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C17806g3.m116828a(this.f128095a);
        }
    }

    /* JADX INFO: renamed from: com.my.target.f3$b */
    public interface b extends AbstractC17887l.b {
    }

    public C17789f3(C17853j c17853j, int i3, C18024s5.a aVar) {
        super(new a(i3), c17853j, aVar);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m116754a(C17853j c17853j, C18024s5.a aVar, int i3) {
        return new C17789f3(c17853j, i3, aVar);
    }
}

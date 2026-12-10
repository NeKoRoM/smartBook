package com.json;

/* JADX INFO: renamed from: com.ironsource.co */
/* JADX INFO: loaded from: classes13.dex */
public class C13368co {

    /* JADX INFO: renamed from: a */
    private boolean f99594a;

    /* JADX INFO: renamed from: b */
    private boolean f99595b;

    /* JADX INFO: renamed from: c */
    private boolean f99596c;

    /* JADX INFO: renamed from: d */
    private EnumC13523go f99597d;

    /* JADX INFO: renamed from: e */
    private int f99598e;

    /* JADX INFO: renamed from: f */
    private int f99599f;

    /* JADX INFO: renamed from: com.ironsource.co$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private boolean f99600a = true;

        /* JADX INFO: renamed from: b */
        private boolean f99601b = false;

        /* JADX INFO: renamed from: c */
        private boolean f99602c = false;

        /* JADX INFO: renamed from: d */
        private EnumC13523go f99603d = null;

        /* JADX INFO: renamed from: e */
        private int f99604e = 0;

        /* JADX INFO: renamed from: f */
        private int f99605f = 0;

        /* JADX INFO: renamed from: a */
        public b m94064a(boolean z2) {
            this.f99600a = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m94065a(boolean z2, int i3) {
            this.f99602c = z2;
            this.f99605f = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m94066a(boolean z2, EnumC13523go enumC13523go, int i3) {
            this.f99601b = z2;
            if (enumC13523go == null) {
                enumC13523go = EnumC13523go.PER_DAY;
            }
            this.f99603d = enumC13523go;
            this.f99604e = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C13368co m94067a() {
            return new C13368co(this.f99600a, this.f99601b, this.f99602c, this.f99603d, this.f99604e, this.f99605f);
        }
    }

    private C13368co(boolean z2, boolean z3, boolean z4, EnumC13523go enumC13523go, int i3, int i4) {
        this.f99594a = z2;
        this.f99595b = z3;
        this.f99596c = z4;
        this.f99597d = enumC13523go;
        this.f99598e = i3;
        this.f99599f = i4;
    }

    /* JADX INFO: renamed from: a */
    public EnumC13523go m94058a() {
        return this.f99597d;
    }

    /* JADX INFO: renamed from: b */
    public int m94059b() {
        return this.f99598e;
    }

    /* JADX INFO: renamed from: c */
    public int m94060c() {
        return this.f99599f;
    }

    /* JADX INFO: renamed from: d */
    public boolean m94061d() {
        return this.f99595b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m94062e() {
        return this.f99594a;
    }

    /* JADX INFO: renamed from: f */
    public boolean m94063f() {
        return this.f99596c;
    }
}

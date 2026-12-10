package com.applovin.impl;

import android.media.AudioAttributes;
import android.os.Bundle;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.l1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C4568l1 implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: g */
    public static final C4568l1 f55942g = new b().m49361a();

    /* JADX INFO: renamed from: h */
    public static final InterfaceC4781o2.a f55943h = new InterfaceC4781o2.a() { // from class: com.applovin.impl.cz
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4568l1.m49356a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f55944a;

    /* JADX INFO: renamed from: b */
    public final int f55945b;

    /* JADX INFO: renamed from: c */
    public final int f55946c;

    /* JADX INFO: renamed from: d */
    public final int f55947d;

    /* JADX INFO: renamed from: f */
    private AudioAttributes f55948f;

    /* JADX INFO: renamed from: com.applovin.impl.l1$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f55949a = 0;

        /* JADX INFO: renamed from: b */
        private int f55950b = 0;

        /* JADX INFO: renamed from: c */
        private int f55951c = 1;

        /* JADX INFO: renamed from: d */
        private int f55952d = 1;

        /* JADX INFO: renamed from: a */
        public b m49360a(int i3) {
            this.f55952d = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4568l1 m49361a() {
            return new C4568l1(this.f55949a, this.f55950b, this.f55951c, this.f55952d);
        }

        /* JADX INFO: renamed from: b */
        public b m49362b(int i3) {
            this.f55949a = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m49363c(int i3) {
            this.f55950b = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m49364d(int i3) {
            this.f55951c = i3;
            return this;
        }
    }

    private C4568l1(int i3, int i4, int i5, int i6) {
        this.f55944a = i3;
        this.f55945b = i4;
        this.f55946c = i5;
        this.f55947d = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4568l1 m49356a(Bundle bundle) {
        b bVar = new b();
        if (bundle.containsKey(m49357a(0))) {
            bVar.m49362b(bundle.getInt(m49357a(0)));
        }
        if (bundle.containsKey(m49357a(1))) {
            bVar.m49363c(bundle.getInt(m49357a(1)));
        }
        if (bundle.containsKey(m49357a(2))) {
            bVar.m49364d(bundle.getInt(m49357a(2)));
        }
        if (bundle.containsKey(m49357a(3))) {
            bVar.m49360a(bundle.getInt(m49357a(3)));
        }
        return bVar.m49361a();
    }

    /* JADX INFO: renamed from: a */
    private static String m49357a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public AudioAttributes m49359a() {
        if (this.f55948f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f55944a).setFlags(this.f55945b).setUsage(this.f55946c);
            if (AbstractC5288xp.f60487a >= 29) {
                usage.setAllowedCapturePolicy(this.f55947d);
            }
            this.f55948f = usage.build();
        }
        return this.f55948f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4568l1.class != obj.getClass()) {
            return false;
        }
        C4568l1 c4568l1 = (C4568l1) obj;
        return this.f55944a == c4568l1.f55944a && this.f55945b == c4568l1.f55945b && this.f55946c == c4568l1.f55946c && this.f55947d == c4568l1.f55947d;
    }

    public int hashCode() {
        return ((((((this.f55944a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f55945b) * 31) + this.f55946c) * 31) + this.f55947d;
    }
}

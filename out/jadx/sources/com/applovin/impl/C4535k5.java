package com.applovin.impl;

import android.net.Uri;
import com.json.C13293am;
import com.json.C14170v8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.k5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4535k5 {

    /* JADX INFO: renamed from: a */
    public final Uri f55699a;

    /* JADX INFO: renamed from: b */
    public final long f55700b;

    /* JADX INFO: renamed from: c */
    public final int f55701c;

    /* JADX INFO: renamed from: d */
    public final byte[] f55702d;

    /* JADX INFO: renamed from: e */
    public final Map f55703e;

    /* JADX INFO: renamed from: f */
    public final long f55704f;

    /* JADX INFO: renamed from: g */
    public final long f55705g;

    /* JADX INFO: renamed from: h */
    public final long f55706h;

    /* JADX INFO: renamed from: i */
    public final String f55707i;

    /* JADX INFO: renamed from: j */
    public final int f55708j;

    /* JADX INFO: renamed from: k */
    public final Object f55709k;

    /* JADX INFO: renamed from: com.applovin.impl.k5$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private Uri f55710a;

        /* JADX INFO: renamed from: b */
        private long f55711b;

        /* JADX INFO: renamed from: c */
        private int f55712c;

        /* JADX INFO: renamed from: d */
        private byte[] f55713d;

        /* JADX INFO: renamed from: e */
        private Map f55714e;

        /* JADX INFO: renamed from: f */
        private long f55715f;

        /* JADX INFO: renamed from: g */
        private long f55716g;

        /* JADX INFO: renamed from: h */
        private String f55717h;

        /* JADX INFO: renamed from: i */
        private int f55718i;

        /* JADX INFO: renamed from: j */
        private Object f55719j;

        public b() {
            this.f55712c = 1;
            this.f55714e = Collections.emptyMap();
            this.f55716g = -1L;
        }

        private b(C4535k5 c4535k5) {
            this.f55710a = c4535k5.f55699a;
            this.f55711b = c4535k5.f55700b;
            this.f55712c = c4535k5.f55701c;
            this.f55713d = c4535k5.f55702d;
            this.f55714e = c4535k5.f55703e;
            this.f55715f = c4535k5.f55705g;
            this.f55716g = c4535k5.f55706h;
            this.f55717h = c4535k5.f55707i;
            this.f55718i = c4535k5.f55708j;
            this.f55719j = c4535k5.f55709k;
        }

        /* JADX INFO: renamed from: a */
        public b m49225a(int i3) {
            this.f55718i = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m49226a(long j3) {
            this.f55715f = j3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m49227a(Uri uri) {
            this.f55710a = uri;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m49228a(String str) {
            this.f55717h = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m49229a(Map map) {
            this.f55714e = map;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m49230a(byte[] bArr) {
            this.f55713d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4535k5 m49231a() {
            AbstractC4198b1.m46364a(this.f55710a, "The uri must be set.");
            return new C4535k5(this.f55710a, this.f55711b, this.f55712c, this.f55713d, this.f55714e, this.f55715f, this.f55716g, this.f55717h, this.f55718i, this.f55719j);
        }

        /* JADX INFO: renamed from: b */
        public b m49232b(int i3) {
            this.f55712c = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m49233b(String str) {
            this.f55710a = Uri.parse(str);
            return this;
        }
    }

    private C4535k5(Uri uri, long j3, int i3, byte[] bArr, Map map, long j4, long j5, String str, int i4, Object obj) {
        byte[] bArr2 = bArr;
        long j6 = j3 + j4;
        AbstractC4198b1.m46366a(j6 >= 0);
        AbstractC4198b1.m46366a(j4 >= 0);
        AbstractC4198b1.m46366a(j5 > 0 || j5 == -1);
        this.f55699a = uri;
        this.f55700b = j3;
        this.f55701c = i3;
        this.f55702d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f55703e = Collections.unmodifiableMap(new HashMap(map));
        this.f55705g = j4;
        this.f55704f = j6;
        this.f55706h = j5;
        this.f55707i = str;
        this.f55708j = i4;
        this.f55709k = obj;
    }

    /* JADX INFO: renamed from: a */
    public static String m49221a(int i3) {
        if (i3 == 1) {
            return C13293am.f99294a;
        }
        if (i3 == 2) {
            return C13293am.f99295b;
        }
        if (i3 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public b m49222a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public final String m49223b() {
        return m49221a(this.f55701c);
    }

    /* JADX INFO: renamed from: b */
    public boolean m49224b(int i3) {
        return (this.f55708j & i3) == i3;
    }

    public String toString() {
        return "DataSpec[" + m49223b() + " " + this.f55699a + ", " + this.f55705g + ", " + this.f55706h + ", " + this.f55707i + ", " + this.f55708j + C14170v8.i.f104248e;
    }
}

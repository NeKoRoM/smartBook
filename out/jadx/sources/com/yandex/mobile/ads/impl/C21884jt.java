package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.json.C13293am;
import com.json.C14170v8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jt */
/* JADX INFO: loaded from: classes12.dex */
public final class C21884jt {

    /* JADX INFO: renamed from: a */
    public final Uri f154280a;

    /* JADX INFO: renamed from: b */
    public final long f154281b;

    /* JADX INFO: renamed from: c */
    public final int f154282c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final byte[] f154283d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f154284e;

    /* JADX INFO: renamed from: f */
    public final long f154285f;

    /* JADX INFO: renamed from: g */
    public final long f154286g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final String f154287h;

    /* JADX INFO: renamed from: i */
    public final int f154288i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final Object f154289j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jt$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private Uri f154290a;

        /* JADX INFO: renamed from: b */
        private long f154291b;

        /* JADX INFO: renamed from: c */
        private int f154292c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private byte[] f154293d;

        /* JADX INFO: renamed from: e */
        private Map<String, String> f154294e;

        /* JADX INFO: renamed from: f */
        private long f154295f;

        /* JADX INFO: renamed from: g */
        private long f154296g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f154297h;

        /* JADX INFO: renamed from: i */
        private int f154298i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private Object f154299j;

        public a() {
            this.f154292c = 1;
            this.f154294e = Collections.emptyMap();
            this.f154296g = -1L;
        }

        private a(C21884jt c21884jt) {
            this.f154290a = c21884jt.f154280a;
            this.f154291b = c21884jt.f154281b;
            this.f154292c = c21884jt.f154282c;
            this.f154293d = c21884jt.f154283d;
            this.f154294e = c21884jt.f154284e;
            this.f154295f = c21884jt.f154285f;
            this.f154296g = c21884jt.f154286g;
            this.f154297h = c21884jt.f154287h;
            this.f154298i = c21884jt.f154288i;
            this.f154299j = c21884jt.f154289j;
        }

        /* JADX INFO: renamed from: a */
        public final a m137835a(int i3) {
            this.f154298i = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m137836a(long j3) {
            this.f154296g = j3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m137837a(Uri uri) {
            this.f154290a = uri;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m137838a(@Nullable String str) {
            this.f154297h = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m137839a(Map<String, String> map) {
            this.f154294e = map;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m137840a(@Nullable byte[] bArr) {
            this.f154293d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21884jt m137841a() {
            if (this.f154290a != null) {
                return new C21884jt(this.f154290a, this.f154291b, this.f154292c, this.f154293d, this.f154294e, this.f154295f, this.f154296g, this.f154297h, this.f154298i, this.f154299j);
            }
            throw new IllegalStateException("The uri must be set.");
        }

        /* JADX INFO: renamed from: b */
        public final a m137842b() {
            this.f154292c = 2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m137843b(long j3) {
            this.f154295f = j3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m137844b(String str) {
            this.f154290a = Uri.parse(str);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m137845c(long j3) {
            this.f154291b = j3;
            return this;
        }
    }

    static {
        b30.m134178a("goog.exo.datasource");
    }

    private C21884jt(Uri uri, long j3, int i3, @Nullable byte[] bArr, Map<String, String> map, long j4, long j5, @Nullable String str, int i4, @Nullable Object obj) {
        byte[] bArr2 = bArr;
        C21988le.m138531a(j3 + j4 >= 0);
        C21988le.m138531a(j4 >= 0);
        C21988le.m138531a(j5 > 0 || j5 == -1);
        this.f154280a = uri;
        this.f154281b = j3;
        this.f154282c = i3;
        this.f154283d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f154284e = Collections.unmodifiableMap(new HashMap(map));
        this.f154285f = j4;
        this.f154286g = j5;
        this.f154287h = str;
        this.f154288i = i4;
        this.f154289j = obj;
    }

    /* JADX INFO: renamed from: a */
    public static String m137832a(int i3) {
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
    public final a m137833a() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public final C21884jt m137834a(long j3) {
        return this.f154286g == j3 ? this : new C21884jt(this.f154280a, this.f154281b, this.f154282c, this.f154283d, this.f154284e, this.f154285f, j3, this.f154287h, this.f154288i, this.f154289j);
    }

    public final String toString() {
        return "DataSpec[" + m137832a(this.f154282c) + " " + this.f154280a + ", " + this.f154285f + ", " + this.f154286g + ", " + this.f154287h + ", " + this.f154288i + C14170v8.i.f104248e;
    }
}

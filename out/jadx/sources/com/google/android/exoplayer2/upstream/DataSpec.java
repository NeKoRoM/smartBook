package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.json.C13293am;
import com.json.C14170v8;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class DataSpec {

    /* JADX INFO: renamed from: a */
    public final Uri f80035a;

    /* JADX INFO: renamed from: b */
    public final long f80036b;

    /* JADX INFO: renamed from: c */
    public final int f80037c;

    /* JADX INFO: renamed from: d */
    public final byte[] f80038d;

    /* JADX INFO: renamed from: e */
    public final Map f80039e;

    /* JADX INFO: renamed from: f */
    public final long f80040f;

    /* JADX INFO: renamed from: g */
    public final long f80041g;

    /* JADX INFO: renamed from: h */
    public final long f80042h;

    /* JADX INFO: renamed from: i */
    public final String f80043i;

    /* JADX INFO: renamed from: j */
    public final int f80044j;

    /* JADX INFO: renamed from: k */
    public final Object f80045k;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private Uri f80046a;

        /* JADX INFO: renamed from: b */
        private long f80047b;

        /* JADX INFO: renamed from: c */
        private int f80048c;

        /* JADX INFO: renamed from: d */
        private byte[] f80049d;

        /* JADX INFO: renamed from: e */
        private Map f80050e;

        /* JADX INFO: renamed from: f */
        private long f80051f;

        /* JADX INFO: renamed from: g */
        private long f80052g;

        /* JADX INFO: renamed from: h */
        private String f80053h;

        /* JADX INFO: renamed from: i */
        private int f80054i;

        /* JADX INFO: renamed from: j */
        private Object f80055j;

        public Builder() {
            this.f80048c = 1;
            this.f80050e = Collections.emptyMap();
            this.f80052g = -1L;
        }

        private Builder(DataSpec dataSpec) {
            this.f80046a = dataSpec.f80035a;
            this.f80047b = dataSpec.f80036b;
            this.f80048c = dataSpec.f80037c;
            this.f80049d = dataSpec.f80038d;
            this.f80050e = dataSpec.f80039e;
            this.f80051f = dataSpec.f80041g;
            this.f80052g = dataSpec.f80042h;
            this.f80053h = dataSpec.f80043i;
            this.f80054i = dataSpec.f80044j;
            this.f80055j = dataSpec.f80045k;
        }

        /* JADX INFO: renamed from: a */
        public DataSpec m73294a() {
            Assertions.m73591j(this.f80046a, "The uri must be set.");
            return new DataSpec(this.f80046a, this.f80047b, this.f80048c, this.f80049d, this.f80050e, this.f80051f, this.f80052g, this.f80053h, this.f80054i, this.f80055j);
        }

        /* JADX INFO: renamed from: b */
        public Builder m73295b(int i3) {
            this.f80054i = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m73296c(byte[] bArr) {
            this.f80049d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m73297d(int i3) {
            this.f80048c = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m73298e(Map map) {
            this.f80050e = map;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m73299f(String str) {
            this.f80053h = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m73300g(long j3) {
            this.f80052g = j3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m73301h(long j3) {
            this.f80051f = j3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m73302i(Uri uri) {
            this.f80046a = uri;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m73303j(String str) {
            this.f80046a = Uri.parse(str);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m73304k(long j3) {
            this.f80047b = j3;
            return this;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpMethod {
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.datasource");
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    private DataSpec(Uri uri, long j3, int i3, byte[] bArr, Map map, long j4, long j5, String str, int i4, Object obj) {
        byte[] bArr2 = bArr;
        long j6 = j3 + j4;
        Assertions.m73582a(j6 >= 0);
        Assertions.m73582a(j4 >= 0);
        Assertions.m73582a(j5 > 0 || j5 == -1);
        this.f80035a = uri;
        this.f80036b = j3;
        this.f80037c = i3;
        this.f80038d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f80039e = Collections.unmodifiableMap(new HashMap(map));
        this.f80041g = j4;
        this.f80040f = j6;
        this.f80042h = j5;
        this.f80043i = str;
        this.f80044j = i4;
        this.f80045k = obj;
    }

    public DataSpec(Uri uri, long j3, long j4) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j3, j4, null, 0, null);
    }

    /* JADX INFO: renamed from: c */
    public static String m73288c(int i3) {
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
    public Builder m73289a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public final String m73290b() {
        return m73288c(this.f80037c);
    }

    /* JADX INFO: renamed from: d */
    public boolean m73291d(int i3) {
        return (this.f80044j & i3) == i3;
    }

    /* JADX INFO: renamed from: e */
    public DataSpec m73292e(long j3) {
        long j4 = this.f80042h;
        return m73293f(j3, j4 != -1 ? j4 - j3 : -1L);
    }

    /* JADX INFO: renamed from: f */
    public DataSpec m73293f(long j3, long j4) {
        return (j3 == 0 && this.f80042h == j4) ? this : new DataSpec(this.f80035a, this.f80036b, this.f80037c, this.f80038d, this.f80039e, this.f80041g + j3, j4, this.f80043i, this.f80044j, this.f80045k);
    }

    public String toString() {
        return "DataSpec[" + m73290b() + " " + this.f80035a + ", " + this.f80041g + ", " + this.f80042h + ", " + this.f80043i + ", " + this.f80044j + C14170v8.i.f104248e;
    }
}

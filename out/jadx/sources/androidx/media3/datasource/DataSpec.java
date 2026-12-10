package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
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

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class DataSpec {

    /* JADX INFO: renamed from: a */
    public final Uri f40074a;

    /* JADX INFO: renamed from: b */
    public final long f40075b;

    /* JADX INFO: renamed from: c */
    public final int f40076c;

    /* JADX INFO: renamed from: d */
    public final byte[] f40077d;

    /* JADX INFO: renamed from: e */
    public final Map f40078e;

    /* JADX INFO: renamed from: f */
    public final long f40079f;

    /* JADX INFO: renamed from: g */
    public final long f40080g;

    /* JADX INFO: renamed from: h */
    public final long f40081h;

    /* JADX INFO: renamed from: i */
    public final String f40082i;

    /* JADX INFO: renamed from: j */
    public final int f40083j;

    /* JADX INFO: renamed from: k */
    public final Object f40084k;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private Uri f40085a;

        /* JADX INFO: renamed from: b */
        private long f40086b;

        /* JADX INFO: renamed from: c */
        private int f40087c;

        /* JADX INFO: renamed from: d */
        private byte[] f40088d;

        /* JADX INFO: renamed from: e */
        private Map f40089e;

        /* JADX INFO: renamed from: f */
        private long f40090f;

        /* JADX INFO: renamed from: g */
        private long f40091g;

        /* JADX INFO: renamed from: h */
        private String f40092h;

        /* JADX INFO: renamed from: i */
        private int f40093i;

        /* JADX INFO: renamed from: j */
        private Object f40094j;

        public Builder() {
            this.f40087c = 1;
            this.f40089e = Collections.emptyMap();
            this.f40091g = -1L;
        }

        private Builder(DataSpec dataSpec) {
            this.f40085a = dataSpec.f40074a;
            this.f40086b = dataSpec.f40075b;
            this.f40087c = dataSpec.f40076c;
            this.f40088d = dataSpec.f40077d;
            this.f40089e = dataSpec.f40078e;
            this.f40090f = dataSpec.f40080g;
            this.f40091g = dataSpec.f40081h;
            this.f40092h = dataSpec.f40082i;
            this.f40093i = dataSpec.f40083j;
            this.f40094j = dataSpec.f40084k;
        }

        /* JADX INFO: renamed from: a */
        public DataSpec m33130a() {
            Assertions.m32649j(this.f40085a, "The uri must be set.");
            return new DataSpec(this.f40085a, this.f40086b, this.f40087c, this.f40088d, this.f40089e, this.f40090f, this.f40091g, this.f40092h, this.f40093i, this.f40094j);
        }

        /* JADX INFO: renamed from: b */
        public Builder m33131b(int i3) {
            this.f40093i = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m33132c(byte[] bArr) {
            this.f40088d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m33133d(int i3) {
            this.f40087c = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m33134e(Map map) {
            this.f40089e = map;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m33135f(String str) {
            this.f40092h = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m33136g(long j3) {
            this.f40091g = j3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m33137h(long j3) {
            this.f40090f = j3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m33138i(Uri uri) {
            this.f40085a = uri;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m33139j(String str) {
            this.f40085a = Uri.parse(str);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m33140k(long j3) {
            this.f40086b = j3;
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
        MediaLibraryInfo.m32026a("media3.datasource");
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    private DataSpec(Uri uri, long j3, int i3, byte[] bArr, Map map, long j4, long j5, String str, int i4, Object obj) {
        byte[] bArr2 = bArr;
        long j6 = j3 + j4;
        Assertions.m32640a(j6 >= 0);
        Assertions.m32640a(j4 >= 0);
        Assertions.m32640a(j5 > 0 || j5 == -1);
        this.f40074a = uri;
        this.f40075b = j3;
        this.f40076c = i3;
        this.f40077d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f40078e = Collections.unmodifiableMap(new HashMap(map));
        this.f40080g = j4;
        this.f40079f = j6;
        this.f40081h = j5;
        this.f40082i = str;
        this.f40083j = i4;
        this.f40084k = obj;
    }

    public DataSpec(Uri uri, long j3, long j4) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j3, j4, null, 0, null);
    }

    /* JADX INFO: renamed from: c */
    public static String m33123c(int i3) {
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
    public Builder m33124a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public final String m33125b() {
        return m33123c(this.f40076c);
    }

    /* JADX INFO: renamed from: d */
    public boolean m33126d(int i3) {
        return (this.f40083j & i3) == i3;
    }

    /* JADX INFO: renamed from: e */
    public DataSpec m33127e(long j3) {
        long j4 = this.f40081h;
        return m33128f(j3, j4 != -1 ? j4 - j3 : -1L);
    }

    /* JADX INFO: renamed from: f */
    public DataSpec m33128f(long j3, long j4) {
        return (j3 == 0 && this.f40081h == j4) ? this : new DataSpec(this.f40074a, this.f40075b, this.f40076c, this.f40077d, this.f40078e, this.f40080g + j3, j4, this.f40082i, this.f40083j, this.f40084k);
    }

    /* JADX INFO: renamed from: g */
    public DataSpec m33129g(Map map) {
        HashMap map2 = new HashMap(this.f40078e);
        map2.putAll(map);
        return new DataSpec(this.f40074a, this.f40075b, this.f40076c, this.f40077d, map2, this.f40080g, this.f40081h, this.f40082i, this.f40083j, this.f40084k);
    }

    public String toString() {
        return "DataSpec[" + m33125b() + " " + this.f40074a + ", " + this.f40080g + ", " + this.f40081h + ", " + this.f40082i + ", " + this.f40083j + C14170v8.i.f104248e;
    }
}

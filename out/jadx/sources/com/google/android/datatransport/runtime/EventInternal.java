package com.google.android.datatransport.runtime;

import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@AutoValue
public abstract class EventInternal {

    /* JADX INFO: loaded from: classes12.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public final Builder m66798a(String str, int i3) {
            mo66755e().put(str, String.valueOf(i3));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final Builder m66799b(String str, long j3) {
            mo66755e().put(str, String.valueOf(j3));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final Builder m66800c(String str, String str2) {
            mo66755e().put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public abstract EventInternal mo66754d();

        /* JADX INFO: renamed from: e */
        protected abstract Map mo66755e();

        /* JADX INFO: renamed from: f */
        protected abstract Builder mo66756f(Map map);

        /* JADX INFO: renamed from: g */
        public abstract Builder mo66757g(Integer num);

        /* JADX INFO: renamed from: h */
        public abstract Builder mo66758h(EncodedPayload encodedPayload);

        /* JADX INFO: renamed from: i */
        public abstract Builder mo66759i(long j3);

        /* JADX INFO: renamed from: j */
        public abstract Builder mo66760j(byte[] bArr);

        /* JADX INFO: renamed from: k */
        public abstract Builder mo66761k(byte[] bArr);

        /* JADX INFO: renamed from: l */
        public abstract Builder mo66762l(Integer num);

        /* JADX INFO: renamed from: m */
        public abstract Builder mo66763m(String str);

        /* JADX INFO: renamed from: n */
        public abstract Builder mo66764n(String str);

        /* JADX INFO: renamed from: o */
        public abstract Builder mo66765o(long j3);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66792a() {
        return new AutoValue_EventInternal.Builder().mo66756f(new HashMap());
    }

    /* JADX INFO: renamed from: b */
    public final String m66793b(String str) {
        String str2 = (String) mo66744c().get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Map mo66744c();

    /* JADX INFO: renamed from: d */
    public abstract Integer mo66745d();

    /* JADX INFO: renamed from: e */
    public abstract EncodedPayload mo66746e();

    /* JADX INFO: renamed from: f */
    public abstract long mo66747f();

    /* JADX INFO: renamed from: g */
    public abstract byte[] mo66748g();

    /* JADX INFO: renamed from: h */
    public abstract byte[] mo66749h();

    /* JADX INFO: renamed from: i */
    public final int m66794i(String str) {
        String str2 = (String) mo66744c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: j */
    public final long m66795j(String str) {
        String str2 = (String) mo66744c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* JADX INFO: renamed from: k */
    public final Map m66796k() {
        return Collections.unmodifiableMap(mo66744c());
    }

    /* JADX INFO: renamed from: l */
    public abstract Integer mo66750l();

    /* JADX INFO: renamed from: m */
    public abstract String mo66751m();

    /* JADX INFO: renamed from: n */
    public abstract String mo66752n();

    /* JADX INFO: renamed from: o */
    public abstract long mo66753o();

    /* JADX INFO: renamed from: p */
    public Builder m66797p() {
        return new AutoValue_EventInternal.Builder().mo66764n(mo66752n()).mo66757g(mo66745d()).mo66762l(mo66750l()).mo66763m(mo66751m()).mo66760j(mo66748g()).mo66761k(mo66749h()).mo66758h(mo66746e()).mo66759i(mo66747f()).mo66765o(mo66753o()).mo66756f(new HashMap(mo66744c()));
    }
}

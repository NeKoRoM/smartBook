package com.google.android.datatransport.runtime;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_EventInternal extends EventInternal {

    /* JADX INFO: renamed from: a */
    private final String f72978a;

    /* JADX INFO: renamed from: b */
    private final Integer f72979b;

    /* JADX INFO: renamed from: c */
    private final EncodedPayload f72980c;

    /* JADX INFO: renamed from: d */
    private final long f72981d;

    /* JADX INFO: renamed from: e */
    private final long f72982e;

    /* JADX INFO: renamed from: f */
    private final Map f72983f;

    /* JADX INFO: renamed from: g */
    private final Integer f72984g;

    /* JADX INFO: renamed from: h */
    private final String f72985h;

    /* JADX INFO: renamed from: i */
    private final byte[] f72986i;

    /* JADX INFO: renamed from: j */
    private final byte[] f72987j;

    /* JADX INFO: loaded from: classes4.dex */
    static final class Builder extends EventInternal.Builder {

        /* JADX INFO: renamed from: a */
        private String f72988a;

        /* JADX INFO: renamed from: b */
        private Integer f72989b;

        /* JADX INFO: renamed from: c */
        private EncodedPayload f72990c;

        /* JADX INFO: renamed from: d */
        private Long f72991d;

        /* JADX INFO: renamed from: e */
        private Long f72992e;

        /* JADX INFO: renamed from: f */
        private Map f72993f;

        /* JADX INFO: renamed from: g */
        private Integer f72994g;

        /* JADX INFO: renamed from: h */
        private String f72995h;

        /* JADX INFO: renamed from: i */
        private byte[] f72996i;

        /* JADX INFO: renamed from: j */
        private byte[] f72997j;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: d */
        public EventInternal mo66754d() {
            String str = "";
            if (this.f72988a == null) {
                str = " transportName";
            }
            if (this.f72990c == null) {
                str = str + " encodedPayload";
            }
            if (this.f72991d == null) {
                str = str + " eventMillis";
            }
            if (this.f72992e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f72993f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new AutoValue_EventInternal(this.f72988a, this.f72989b, this.f72990c, this.f72991d.longValue(), this.f72992e.longValue(), this.f72993f, this.f72994g, this.f72995h, this.f72996i, this.f72997j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: e */
        protected Map mo66755e() {
            Map map = this.f72993f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: f */
        protected EventInternal.Builder mo66756f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f72993f = map;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: g */
        public EventInternal.Builder mo66757g(Integer num) {
            this.f72989b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: h */
        public EventInternal.Builder mo66758h(EncodedPayload encodedPayload) {
            if (encodedPayload == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f72990c = encodedPayload;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: i */
        public EventInternal.Builder mo66759i(long j3) {
            this.f72991d = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: j */
        public EventInternal.Builder mo66760j(byte[] bArr) {
            this.f72996i = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: k */
        public EventInternal.Builder mo66761k(byte[] bArr) {
            this.f72997j = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: l */
        public EventInternal.Builder mo66762l(Integer num) {
            this.f72994g = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: m */
        public EventInternal.Builder mo66763m(String str) {
            this.f72995h = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: n */
        public EventInternal.Builder mo66764n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f72988a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        /* JADX INFO: renamed from: o */
        public EventInternal.Builder mo66765o(long j3) {
            this.f72992e = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_EventInternal(String str, Integer num, EncodedPayload encodedPayload, long j3, long j4, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f72978a = str;
        this.f72979b = num;
        this.f72980c = encodedPayload;
        this.f72981d = j3;
        this.f72982e = j4;
        this.f72983f = map;
        this.f72984g = num2;
        this.f72985h = str2;
        this.f72986i = bArr;
        this.f72987j = bArr2;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: c */
    protected Map mo66744c() {
        return this.f72983f;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: d */
    public Integer mo66745d() {
        return this.f72979b;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: e */
    public EncodedPayload mo66746e() {
        return this.f72980c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventInternal)) {
            return false;
        }
        EventInternal eventInternal = (EventInternal) obj;
        if (this.f72978a.equals(eventInternal.mo66752n()) && ((num = this.f72979b) != null ? num.equals(eventInternal.mo66745d()) : eventInternal.mo66745d() == null) && this.f72980c.equals(eventInternal.mo66746e()) && this.f72981d == eventInternal.mo66747f() && this.f72982e == eventInternal.mo66753o() && this.f72983f.equals(eventInternal.mo66744c()) && ((num2 = this.f72984g) != null ? num2.equals(eventInternal.mo66750l()) : eventInternal.mo66750l() == null) && ((str = this.f72985h) != null ? str.equals(eventInternal.mo66751m()) : eventInternal.mo66751m() == null)) {
            boolean z2 = eventInternal instanceof AutoValue_EventInternal;
            if (Arrays.equals(this.f72986i, z2 ? ((AutoValue_EventInternal) eventInternal).f72986i : eventInternal.mo66748g())) {
                if (Arrays.equals(this.f72987j, z2 ? ((AutoValue_EventInternal) eventInternal).f72987j : eventInternal.mo66749h())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: f */
    public long mo66747f() {
        return this.f72981d;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: g */
    public byte[] mo66748g() {
        return this.f72986i;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: h */
    public byte[] mo66749h() {
        return this.f72987j;
    }

    public int hashCode() {
        int iHashCode = (this.f72978a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f72979b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f72980c.hashCode()) * 1000003;
        long j3 = this.f72981d;
        int i3 = (iHashCode2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        long j4 = this.f72982e;
        int iHashCode3 = (((i3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ this.f72983f.hashCode()) * 1000003;
        Integer num2 = this.f72984g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f72985h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f72986i)) * 1000003) ^ Arrays.hashCode(this.f72987j);
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: l */
    public Integer mo66750l() {
        return this.f72984g;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: m */
    public String mo66751m() {
        return this.f72985h;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: n */
    public String mo66752n() {
        return this.f72978a;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    /* JADX INFO: renamed from: o */
    public long mo66753o() {
        return this.f72982e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f72978a + ", code=" + this.f72979b + ", encodedPayload=" + this.f72980c + ", eventMillis=" + this.f72981d + ", uptimeMillis=" + this.f72982e + ", autoMetadata=" + this.f72983f + ", productId=" + this.f72984g + ", pseudonymousId=" + this.f72985h + ", experimentIdsClear=" + Arrays.toString(this.f72986i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f72987j) + "}";
    }
}

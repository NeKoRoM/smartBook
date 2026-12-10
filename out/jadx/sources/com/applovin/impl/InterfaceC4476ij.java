package com.applovin.impl;

import com.json.C14170v8;

/* JADX INFO: renamed from: com.applovin.impl.ij */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC4476ij {

    /* JADX INFO: renamed from: com.applovin.impl.ij$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C4549kj f55259a;

        /* JADX INFO: renamed from: b */
        public final C4549kj f55260b;

        public a(C4549kj c4549kj) {
            this(c4549kj, c4549kj);
        }

        public a(C4549kj c4549kj, C4549kj c4549kj2) {
            this.f55259a = (C4549kj) AbstractC4198b1.m46363a(c4549kj);
            this.f55260b = (C4549kj) AbstractC4198b1.m46363a(c4549kj2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f55259a.equals(aVar.f55259a) && this.f55260b.equals(aVar.f55260b);
        }

        public int hashCode() {
            return (this.f55259a.hashCode() * 31) + this.f55260b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(C14170v8.i.f104246d);
            sb.append(this.f55259a);
            if (this.f55259a.equals(this.f55260b)) {
                str = "";
            } else {
                str = ", " + this.f55260b;
            }
            sb.append(str);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ij$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static class b implements InterfaceC4476ij {

        /* JADX INFO: renamed from: a */
        private final long f55261a;

        /* JADX INFO: renamed from: b */
        private final a f55262b;

        public b(long j3) {
            this(j3, 0L);
        }

        public b(long j3, long j4) {
            this.f55261a = j3;
            this.f55262b = new a(j4 == 0 ? C4549kj.f55885c : new C4549kj(0L, j4));
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public a mo47397b(long j3) {
            return this.f55262b;
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: b */
        public boolean mo47398b() {
            return false;
        }

        @Override // com.applovin.impl.InterfaceC4476ij
        /* JADX INFO: renamed from: d */
        public long mo47400d() {
            return this.f55261a;
        }
    }

    /* JADX INFO: renamed from: b */
    a mo47397b(long j3);

    /* JADX INFO: renamed from: b */
    boolean mo47398b();

    /* JADX INFO: renamed from: d */
    long mo47400d();
}

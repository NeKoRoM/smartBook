package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.qo */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC4883qo {

    /* JADX INFO: renamed from: com.applovin.impl.qo$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f57592a;

        /* JADX INFO: renamed from: b */
        public final byte[] f57593b;

        /* JADX INFO: renamed from: c */
        public final int f57594c;

        /* JADX INFO: renamed from: d */
        public final int f57595d;

        public a(int i3, byte[] bArr, int i4, int i5) {
            this.f57592a = i3;
            this.f57593b = bArr;
            this.f57594c = i4;
            this.f57595d = i5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f57592a == aVar.f57592a && this.f57594c == aVar.f57594c && this.f57595d == aVar.f57595d && Arrays.equals(this.f57593b, aVar.f57593b);
        }

        public int hashCode() {
            return (((((this.f57592a * 31) + Arrays.hashCode(this.f57593b)) * 31) + this.f57594c) * 31) + this.f57595d;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo46614a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2);

    /* JADX INFO: renamed from: a */
    int mo46615a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2, int i4);

    /* JADX INFO: renamed from: a */
    void mo46617a(long j3, int i3, int i4, int i5, a aVar);

    /* JADX INFO: renamed from: a */
    void mo46618a(C4177ah c4177ah, int i3);

    /* JADX INFO: renamed from: a */
    void mo46619a(C4177ah c4177ah, int i3, int i4);

    /* JADX INFO: renamed from: a */
    void mo46621a(C4318e9 c4318e9);
}

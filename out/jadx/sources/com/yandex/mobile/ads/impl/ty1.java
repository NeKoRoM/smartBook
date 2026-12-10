package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public interface ty1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ty1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C22530a {

        /* JADX INFO: renamed from: a */
        public final int f159026a;

        /* JADX INFO: renamed from: b */
        public final byte[] f159027b;

        /* JADX INFO: renamed from: c */
        public final int f159028c;

        /* JADX INFO: renamed from: d */
        public final int f159029d;

        public C22530a(int i3, int i4, int i5, byte[] bArr) {
            this.f159026a = i3;
            this.f159027b = bArr;
            this.f159028c = i4;
            this.f159029d = i5;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C22530a.class != obj.getClass()) {
                return false;
            }
            C22530a c22530a = (C22530a) obj;
            return this.f159026a == c22530a.f159026a && this.f159028c == c22530a.f159028c && this.f159029d == c22530a.f159029d && Arrays.equals(this.f159027b, c22530a.f159027b);
        }

        public final int hashCode() {
            return ((((Arrays.hashCode(this.f159027b) + (this.f159026a * 31)) * 31) + this.f159028c) * 31) + this.f159029d;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo136063a(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) throws IOException;

    /* JADX INFO: renamed from: a */
    void mo136064a(int i3, ca1 ca1Var);

    /* JADX INFO: renamed from: a */
    void mo136065a(long j3, int i3, int i4, int i5, @Nullable C22530a c22530a);

    /* JADX INFO: renamed from: a */
    void mo136066a(k80 k80Var);

    /* JADX INFO: renamed from: b */
    int mo136067b(InterfaceC21369bt interfaceC21369bt, int i3, boolean z2) throws IOException;

    /* JADX INFO: renamed from: b */
    void mo136068b(int i3, ca1 ca1Var);
}

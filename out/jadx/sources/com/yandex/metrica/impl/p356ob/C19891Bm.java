package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Random;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bm */
/* JADX INFO: loaded from: classes2.dex */
public class C19891Bm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Random f144903a;

    public C19891Bm() {
        this(new Random());
    }

    public C19891Bm(@NonNull Random random) {
        this.f144903a = random;
    }

    /* JADX INFO: renamed from: a */
    public long m130113a(long j3, long j4) {
        if (j3 >= j4) {
            throw new IllegalArgumentException("min should be less than max");
        }
        long jNextLong = this.f144903a.nextLong();
        if (jNextLong == Long.MIN_VALUE) {
            jNextLong = 0;
        } else if (jNextLong < 0) {
            jNextLong = -jNextLong;
        }
        return j3 + (jNextLong % (j4 - j3));
    }
}

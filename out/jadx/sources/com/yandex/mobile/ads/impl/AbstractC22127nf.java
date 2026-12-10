package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nf */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC22127nf {

    /* JADX INFO: renamed from: a */
    public final int f155893a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nf$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class a extends AbstractC22127nf {

        /* JADX INFO: renamed from: b */
        public final long f155894b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f155895c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f155896d;

        public a(int i3, long j3) {
            super(i3);
            this.f155894b = j3;
            this.f155895c = new ArrayList();
            this.f155896d = new ArrayList();
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final a m139119b(int i3) {
            int size = this.f155896d.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = (a) this.f155896d.get(i4);
                if (aVar.f155893a == i3) {
                    return aVar;
                }
            }
            return null;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final b m139120c(int i3) {
            int size = this.f155895c.size();
            for (int i4 = 0; i4 < size; i4++) {
                b bVar = (b) this.f155895c.get(i4);
                if (bVar.f155893a == i3) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22127nf
        public final String toString() {
            return AbstractC22127nf.m139118a(this.f155893a) + " leaves: " + Arrays.toString(this.f155895c.toArray()) + " containers: " + Arrays.toString(this.f155896d.toArray());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nf$b */
    /* JADX INFO: loaded from: classes13.dex */
    static final class b extends AbstractC22127nf {

        /* JADX INFO: renamed from: b */
        public final ca1 f155897b;

        public b(int i3, ca1 ca1Var) {
            super(i3);
            this.f155897b = ca1Var;
        }
    }

    public AbstractC22127nf(int i3) {
        this.f155893a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static String m139118a(int i3) {
        return "" + ((char) ((i3 >> 24) & 255)) + ((char) ((i3 >> 16) & 255)) + ((char) ((i3 >> 8) & 255)) + ((char) (i3 & 255));
    }

    public String toString() {
        return m139118a(this.f155893a);
    }
}

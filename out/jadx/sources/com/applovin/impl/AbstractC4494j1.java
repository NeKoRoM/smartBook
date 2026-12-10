package com.applovin.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.j1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC4494j1 {

    /* JADX INFO: renamed from: a */
    public final int f55341a;

    /* JADX INFO: renamed from: com.applovin.impl.j1$a */
    /* JADX INFO: loaded from: classes7.dex */
    static final class a extends AbstractC4494j1 {

        /* JADX INFO: renamed from: b */
        public final long f55342b;

        /* JADX INFO: renamed from: c */
        public final List f55343c;

        /* JADX INFO: renamed from: d */
        public final List f55344d;

        public a(int i3, long j3) {
            super(i3);
            this.f55342b = j3;
            this.f55343c = new ArrayList();
            this.f55344d = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public void m48893a(a aVar) {
            this.f55344d.add(aVar);
        }

        /* JADX INFO: renamed from: a */
        public void m48894a(b bVar) {
            this.f55343c.add(bVar);
        }

        /* JADX INFO: renamed from: d */
        public a m48895d(int i3) {
            int size = this.f55344d.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = (a) this.f55344d.get(i4);
                if (aVar.f55341a == i3) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public b m48896e(int i3) {
            int size = this.f55343c.size();
            for (int i4 = 0; i4 < size; i4++) {
                b bVar = (b) this.f55343c.get(i4);
                if (bVar.f55341a == i3) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.applovin.impl.AbstractC4494j1
        public String toString() {
            return AbstractC4494j1.m48890a(this.f55341a) + " leaves: " + Arrays.toString(this.f55343c.toArray()) + " containers: " + Arrays.toString(this.f55344d.toArray());
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j1$b */
    /* JADX INFO: loaded from: classes10.dex */
    static final class b extends AbstractC4494j1 {

        /* JADX INFO: renamed from: b */
        public final C4177ah f55345b;

        public b(int i3, C4177ah c4177ah) {
            super(i3);
            this.f55345b = c4177ah;
        }
    }

    public AbstractC4494j1(int i3) {
        this.f55341a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static String m48890a(int i3) {
        return "" + ((char) ((i3 >> 24) & 255)) + ((char) ((i3 >> 16) & 255)) + ((char) ((i3 >> 8) & 255)) + ((char) (i3 & 255));
    }

    /* JADX INFO: renamed from: b */
    public static int m48891b(int i3) {
        return i3 & 16777215;
    }

    /* JADX INFO: renamed from: c */
    public static int m48892c(int i3) {
        return (i3 >> 24) & 255;
    }

    public String toString() {
        return m48890a(this.f55341a);
    }
}

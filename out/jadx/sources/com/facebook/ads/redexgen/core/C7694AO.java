package com.facebook.ads.redexgen.core;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7694AO {
    public static String[] A06 = {"pSGbucuoMvma1b5VVDAxEZMYXBJBkJd7", "jnfD7zJLfl7YfEaLudX29nBu0s4EE7wy", "kblP6w5tAUndOGYtYbLdLGUEXv4b54", "VT18E82QCK2DEIowipbGw7Y7OUzTjYnd", "AYuYTw0tW8ONeycLuKpYQRyZiiLmzDTW", "M9C1QOaf2rsBVjgJKmiK14Vpxz77Nv8B", "sFFKCjvZ8i7qkazJexEMRuLcVG", "s9HSZGEi8dFN8vFbKvf1UaL44HFpBCz2"};
    public C7695AP A01;
    public C7695AP A02;
    public boolean A03;
    public final ArrayList<C7695AP> A05 = new ArrayList<>();
    public final C7690AK A04 = new C7690AK();
    public AbstractC7692AM A00 = AbstractC7692AM.A01;

    private C7695AP A00(C7695AP c7695ap, AbstractC7692AM abstractC7692AM) {
        if (abstractC7692AM.A0E() || this.A00.A0E()) {
            return c7695ap;
        }
        AbstractC7692AM abstractC7692AM2 = this.A00;
        C7952Et c7952Et = c7695ap.A01;
        if (A06[0].charAt(13) == 'D') {
            throw new RuntimeException();
        }
        A06[0] = "n7aIj5hp7lyBwHeNy22XvNfOlXYQiwaL";
        Object uid = abstractC7692AM2.A0A(c7952Et.A02, this.A04, true).A03;
        int newPeriodIndex = abstractC7692AM.A04(uid);
        if (newPeriodIndex == -1) {
            return c7695ap;
        }
        int newWindowIndex = abstractC7692AM.A09(newPeriodIndex, this.A04).A00;
        return new C7695AP(newWindowIndex, c7695ap.A01.A00(newPeriodIndex));
    }

    private void A02() {
        if (!this.A05.isEmpty()) {
            this.A01 = this.A05.get(0);
        }
    }

    public final C7695AP A03() {
        return this.A01;
    }

    public final C7695AP A04() {
        if (this.A05.isEmpty()) {
            return null;
        }
        return this.A05.get(this.A05.size() - 1);
    }

    public final C7695AP A05() {
        if (this.A05.isEmpty() || this.A00.A0E() || this.A03) {
            return null;
        }
        return this.A05.get(0);
    }

    public final C7695AP A06() {
        return this.A02;
    }

    public final C7952Et A07(int i3) {
        C7952Et c7952Et = null;
        if (this.A00 != null) {
            int iA00 = this.A00.A00();
            for (int periodIndex = 0; periodIndex < this.A05.size(); periodIndex++) {
                C7695AP mediaPeriod = this.A05.get(periodIndex);
                C7952Et match = mediaPeriod.A01;
                int i4 = match.A02;
                if (i4 < iA00 && this.A00.A09(i4, this.A04).A00 == i3) {
                    if (c7952Et != null) {
                        return null;
                    }
                    c7952Et = mediaPeriod.A01;
                }
            }
        }
        return c7952Et;
    }

    public final void A08() {
        this.A03 = false;
        A02();
    }

    public final void A09() {
        this.A03 = true;
    }

    public final void A0A(int i3) {
        A02();
    }

    public final void A0B(int i3, C7952Et c7952Et) {
        this.A05.add(new C7695AP(i3, c7952Et));
        if (this.A05.size() == 1 && !this.A00.A0E()) {
            A02();
        }
    }

    public final void A0C(int i3, C7952Et c7952Et) {
        C7695AP mediaPeriod;
        C7695AP c7695ap = new C7695AP(i3, c7952Et);
        this.A05.remove(c7695ap);
        C7695AP mediaPeriod2 = this.A02;
        if (c7695ap.equals(mediaPeriod2)) {
            if (this.A05.isEmpty()) {
                mediaPeriod = null;
            } else {
                C7695AP mediaPeriod3 = this.A05.get(0);
                mediaPeriod = mediaPeriod3;
            }
            this.A02 = mediaPeriod;
        }
    }

    public final void A0D(int i3, C7952Et c7952Et) {
        this.A02 = new C7695AP(i3, c7952Et);
    }

    public final void A0E(AbstractC7692AM abstractC7692AM) {
        for (int i3 = 0; i3 < i; i3++) {
            this.A05.set(i3, A00(this.A05.get(i3), abstractC7692AM));
        }
        if (this.A02 != null) {
            this.A02 = A00(this.A02, abstractC7692AM);
        }
        this.A00 = abstractC7692AM;
        A02();
    }

    public final boolean A0F() {
        return this.A03;
    }
}

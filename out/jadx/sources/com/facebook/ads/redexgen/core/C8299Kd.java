package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8299Kd {
    public static String[] A01 = {"0TBfSTrFZZIPTbjcv3YvZ5KQe5wh6M4Z", "Y", "skEIHJjGP8F0E9LHs3c03M6jOmkdnZrb", "lNiM6G1VkMzjPhI0VWbHd", "xoZoqEy9j11lJxTnOEXOmkmQN9dBXrj3", "0lNV7cA9G3CxYQK", "ZSiJ5Be21P36sCEypxWEkyax05PjjigP", "3dFveWP5h629GmfNhsyVO5v38YfKmNKK"};
    public static final ThreadLocal<C8299Kd> A02 = new ThreadLocal<>();
    public final C8282KM A00 = new C8282KM();

    public static C8282KM A00() {
        return A02().A00;
    }

    public static C8282KM A01(C8298Kc c8298Kc) {
        C8282KM currentStackTraces = new C8282KM(A00());
        currentStackTraces.add(c8298Kc);
        return currentStackTraces;
    }

    public static C8299Kd A02() {
        C8299Kd c8299Kd = A02.get();
        if (c8299Kd == null) {
            C8299Kd c8299Kd2 = new C8299Kd();
            A02.set(c8299Kd2);
            return c8299Kd2;
        }
        return c8299Kd;
    }

    public static void A03(AbstractRunnableC8294KY abstractRunnableC8294KY) {
        C8282KM c8282kmA05 = abstractRunnableC8294KY.A05();
        if (c8282kmA05 != null) {
            C8282KM createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(c8282kmA05);
        }
    }

    public static void A04(AbstractRunnableC8294KY abstractRunnableC8294KY) {
        C8282KM c8282kmA05 = abstractRunnableC8294KY.A05();
        if (c8282kmA05 != null) {
            C8282KM c8282km = A02().A00;
            String[] strArr = A01;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[0] = "6tfOksRsBjIBNQljvPHCCYkD1Hr87lb7";
            c8282km.removeAll(c8282kmA05);
        }
    }
}

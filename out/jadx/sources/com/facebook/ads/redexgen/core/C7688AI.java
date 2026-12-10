package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7688AI {
    public final long A00;
    public final long A01;
    public static String[] A02 = {"wjrRPXWyt7FJOtCfXXeKbwMwqBspTzQg", "eY06ibbuLK1J5UWPto3xCw2uyWnrSlTN", "5vbywGgLU2fUNXMaCGRflqdPRLJOnOI5", "n82TP93wz0kvvP6hrorLqVOpldCSHKat", "2zS5yAgm8usBx", "tcU6jmyapCTPAiujYKdEShZXG5LbCi0K", "JC5LCDKkuX4e7glPZC0VksCLDl8t9zvH", "hqvqHn8ksuGmD"};
    public static final C7688AI A05 = new C7688AI(0, 0);
    public static final C7688AI A03 = new C7688AI(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final C7688AI A07 = new C7688AI(Long.MAX_VALUE, 0);
    public static final C7688AI A06 = new C7688AI(0, Long.MAX_VALUE);
    public static final C7688AI A04 = A05;

    public C7688AI(long j3, long j4) {
        AbstractC8120Hf.A03(j3 >= 0);
        AbstractC8120Hf.A03(j4 >= 0);
        this.A01 = j3;
        this.A00 = j4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[ORIG_RETURN, RETURN] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            Class<?> cls = getClass();
            Class<?> cls2 = obj.getClass();
            String[] strArr = A02;
            if (strArr[6].charAt(29) != strArr[0].charAt(29)) {
                throw new RuntimeException();
            }
            A02[1] = "OxhK2LHKCoc2mqKSCaROUBw0x2bF5l7L";
            if (cls == cls2) {
                C7688AI c7688ai = (C7688AI) obj;
                if (A02[3].charAt(23) != 'p') {
                    A02[3] = "d6Mhnf64aMieM2vxsbZH8LbpuFdSo2DL";
                    if (this.A01 == c7688ai.A01) {
                        if (this.A00 == c7688ai.A00) {
                            return true;
                        }
                    }
                } else {
                    A02[3] = "SWJJMQHIt7MTKCAkJwEpA52p5HuOpWsK";
                    if (this.A01 == c7688ai.A01) {
                        if (this.A00 == c7688ai.A00) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}

package androidx.appcompat.app;

/* JADX INFO: loaded from: classes9.dex */
class TwilightCalculator {

    /* JADX INFO: renamed from: d */
    private static TwilightCalculator f2416d;

    /* JADX INFO: renamed from: a */
    public long f2417a;

    /* JADX INFO: renamed from: b */
    public long f2418b;

    /* JADX INFO: renamed from: c */
    public int f2419c;

    TwilightCalculator() {
    }

    /* JADX INFO: renamed from: b */
    static TwilightCalculator m814b() {
        if (f2416d == null) {
            f2416d = new TwilightCalculator();
        }
        return f2416d;
    }

    /* JADX INFO: renamed from: a */
    public void m815a(long j3, double d3, double d4) {
        float f3 = (j3 - 946728000000L) / 8.64E7f;
        float f4 = (0.01720197f * f3) + 6.24006f;
        double d5 = f4;
        double dSin = (Math.sin(d5) * 0.03341960161924362d) + d5 + (Math.sin(2.0f * f4) * 3.4906598739326E-4d) + (Math.sin(f4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d6 = (-d4) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f3 - 9.0E-4f)) - d6) + 9.0E-4f)) + d6 + (Math.sin(d5) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d7 = 0.01745329238474369d * d3;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d7) * Math.sin(dAsin))) / (Math.cos(d7) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f2419c = 1;
            this.f2417a = -1L;
            this.f2418b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f2419c = 0;
                this.f2417a = -1L;
                this.f2418b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f2417a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f2418b = jRound;
            if (jRound >= j3 || this.f2417a <= j3) {
                this.f2419c = 1;
            } else {
                this.f2419c = 0;
            }
        }
    }
}

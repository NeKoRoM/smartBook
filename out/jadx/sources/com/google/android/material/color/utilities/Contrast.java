package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class Contrast {
    /* JADX INFO: renamed from: a */
    public static double m75951a(double d3, double d4) {
        if (d3 >= 0.0d && d3 <= 100.0d) {
            double dM75950p = ColorUtils.m75950p(d3);
            double d5 = ((dM75950p + 5.0d) / d4) - 5.0d;
            if (d5 >= 0.0d && d5 <= 100.0d) {
                double dM75956f = m75956f(dM75950p, d5);
                double dAbs = Math.abs(dM75956f - d4);
                if (dM75956f < d4 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dM75946l = ColorUtils.m75946l(d5) - 0.4d;
                if (dM75946l >= 0.0d && dM75946l <= 100.0d) {
                    return dM75946l;
                }
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: b */
    public static double m75952b(double d3, double d4) {
        return Math.max(0.0d, m75951a(d3, d4));
    }

    /* JADX INFO: renamed from: c */
    public static double m75953c(double d3, double d4) {
        if (d3 >= 0.0d && d3 <= 100.0d) {
            double dM75950p = ColorUtils.m75950p(d3);
            double d5 = ((dM75950p + 5.0d) * d4) - 5.0d;
            if (d5 >= 0.0d && d5 <= 100.0d) {
                double dM75956f = m75956f(d5, dM75950p);
                double dAbs = Math.abs(dM75956f - d4);
                if (dM75956f < d4 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dM75946l = ColorUtils.m75946l(d5) + 0.4d;
                if (dM75946l >= 0.0d && dM75946l <= 100.0d) {
                    return dM75946l;
                }
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: d */
    public static double m75954d(double d3, double d4) {
        double dM75953c = m75953c(d3, d4);
        if (dM75953c < 0.0d) {
            return 100.0d;
        }
        return dM75953c;
    }

    /* JADX INFO: renamed from: e */
    public static double m75955e(double d3, double d4) {
        return m75956f(ColorUtils.m75950p(d3), ColorUtils.m75950p(d4));
    }

    /* JADX INFO: renamed from: f */
    public static double m75956f(double d3, double d4) {
        double dMax = Math.max(d3, d4);
        if (dMax != d4) {
            d3 = d4;
        }
        return (dMax + 5.0d) / (d3 + 5.0d);
    }
}

package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public final class DynamicColor {

    /* JADX INFO: renamed from: a */
    public final String f82996a;

    /* JADX INFO: renamed from: b */
    public final Function f82997b;

    /* JADX INFO: renamed from: c */
    public final Function f82998c;

    /* JADX INFO: renamed from: d */
    public final boolean f82999d;

    /* JADX INFO: renamed from: e */
    public final Function f83000e;

    /* JADX INFO: renamed from: f */
    public final Function f83001f;

    /* JADX INFO: renamed from: g */
    public final ContrastCurve f83002g;

    /* JADX INFO: renamed from: h */
    public final Function f83003h;

    /* JADX INFO: renamed from: i */
    public final Function f83004i;

    /* JADX INFO: renamed from: j */
    private final HashMap f83005j;

    public DynamicColor(String str, Function function, Function function2, boolean z2, Function function3, Function function4, ContrastCurve contrastCurve, Function function5) {
        this.f83005j = new HashMap();
        this.f82996a = str;
        this.f82997b = function;
        this.f82998c = function2;
        this.f82999d = z2;
        this.f83000e = function3;
        this.f83001f = function4;
        this.f83002g = contrastCurve;
        this.f83003h = function5;
        this.f83004i = null;
    }

    public DynamicColor(String str, Function function, Function function2, boolean z2, Function function3, Function function4, ContrastCurve contrastCurve, Function function5, Function function6) {
        this.f83005j = new HashMap();
        this.f82996a = str;
        this.f82997b = function;
        this.f82998c = function2;
        this.f82999d = z2;
        this.f83000e = function3;
        this.f83001f = function4;
        this.f83002g = contrastCurve;
        this.f83003h = function5;
        this.f83004i = function6;
    }

    /* JADX INFO: renamed from: a */
    public static double m75960a(double d3) {
        if (!m75964h(d3) || m75963g(d3)) {
            return d3;
        }
        return 49.0d;
    }

    /* JADX INFO: renamed from: b */
    public static double m75961b(double d3, double d4) {
        double dM75954d = Contrast.m75954d(d3, d4);
        double dM75952b = Contrast.m75952b(d3, d4);
        double dM75955e = Contrast.m75955e(dM75954d, d3);
        double dM75955e2 = Contrast.m75955e(dM75952b, d3);
        if (m75964h(d3)) {
            return (dM75955e >= d4 || dM75955e >= dM75955e2 || ((Math.abs(dM75955e - dM75955e2) > 0.1d ? 1 : (Math.abs(dM75955e - dM75955e2) == 0.1d ? 0 : -1)) < 0 && (dM75955e > d4 ? 1 : (dM75955e == d4 ? 0 : -1)) < 0 && (dM75955e2 > d4 ? 1 : (dM75955e2 == d4 ? 0 : -1)) < 0)) ? dM75954d : dM75952b;
        }
        return (dM75955e2 >= d4 || dM75955e2 >= dM75955e) ? dM75952b : dM75954d;
    }

    /* JADX INFO: renamed from: c */
    public static DynamicColor m75962c(String str, Function function, Function function2) {
        return new DynamicColor(str, function, function2, false, null, null, null, null);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m75963g(double d3) {
        return Math.round(d3) <= 49;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m75964h(double d3) {
        return Math.round(d3) < 60;
    }

    /* JADX INFO: renamed from: d */
    public int m75965d(DynamicScheme dynamicScheme) {
        int iM75975h = m75966e(dynamicScheme).m75975h();
        Function function = this.f83004i;
        if (function == null) {
            return iM75975h;
        }
        return (MathUtils.m76251b(0, 255, (int) Math.round(((Double) function.apply(dynamicScheme)).doubleValue() * 255.0d)) << 24) | (iM75975h & 16777215);
    }

    /* JADX INFO: renamed from: e */
    public Hct m75966e(DynamicScheme dynamicScheme) {
        Hct hct = (Hct) this.f83005j.get(dynamicScheme);
        if (hct != null) {
            return hct;
        }
        Hct hctM76273e = ((TonalPalette) this.f82997b.apply(dynamicScheme)).m76273e(m75967f(dynamicScheme));
        if (this.f83005j.size() > 4) {
            this.f83005j.clear();
        }
        this.f83005j.put(dynamicScheme, hctM76273e);
        return hctM76273e;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01a6  */
    /* JADX INFO: renamed from: f */
    public double m75967f(DynamicScheme dynamicScheme) {
        double d3;
        double dMin;
        boolean z2 = dynamicScheme.f83010e < 0.0d;
        Function function = this.f83003h;
        if (function == null) {
            double dDoubleValue = ((Double) this.f82998c.apply(dynamicScheme)).doubleValue();
            Function function2 = this.f83000e;
            if (function2 == null) {
                return dDoubleValue;
            }
            double dM75967f = ((DynamicColor) function2.apply(dynamicScheme)).m75967f(dynamicScheme);
            double dM75957a = this.f83002g.m75957a(dynamicScheme.f83010e);
            if (Contrast.m75955e(dM75967f, dDoubleValue) < dM75957a) {
                dDoubleValue = m75961b(dM75967f, dM75957a);
            }
            if (z2) {
                dDoubleValue = m75961b(dM75967f, dM75957a);
            }
            if (!this.f82999d || 50.0d > dDoubleValue) {
                d3 = dDoubleValue;
            } else {
                d3 = 60.0d;
                if (dDoubleValue >= 60.0d) {
                    d3 = dDoubleValue;
                } else if (Contrast.m75955e(49.0d, dM75967f) >= dM75957a) {
                    d3 = 49.0d;
                }
            }
            if (this.f83001f == null) {
                return d3;
            }
            double dM75967f2 = ((DynamicColor) this.f83000e.apply(dynamicScheme)).m75967f(dynamicScheme);
            double dM75967f3 = ((DynamicColor) this.f83001f.apply(dynamicScheme)).m75967f(dynamicScheme);
            double dMax = Math.max(dM75967f2, dM75967f3);
            double dMin2 = Math.min(dM75967f2, dM75967f3);
            if (Contrast.m75955e(dMax, d3) >= dM75957a && Contrast.m75955e(dMin2, d3) >= dM75957a) {
                return d3;
            }
            double dM75953c = Contrast.m75953c(dMax, dM75957a);
            double dM75951a = Contrast.m75951a(dMin2, dM75957a);
            ArrayList arrayList = new ArrayList();
            if (dM75953c != -1.0d) {
                arrayList.add(Double.valueOf(dM75953c));
            }
            if (dM75951a != -1.0d) {
                arrayList.add(Double.valueOf(dM75951a));
            }
            if (m75964h(dM75967f2) || m75964h(dM75967f3)) {
                if (dM75953c == -1.0d) {
                    return 100.0d;
                }
                return dM75953c;
            }
            if (arrayList.size() == 1) {
                return ((Double) arrayList.get(0)).doubleValue();
            }
            if (dM75951a == -1.0d) {
                return 0.0d;
            }
            return dM75951a;
        }
        ToneDeltaPair toneDeltaPair = (ToneDeltaPair) function.apply(dynamicScheme);
        DynamicColor dynamicColorM76277c = toneDeltaPair.m76277c();
        DynamicColor dynamicColorM76278d = toneDeltaPair.m76278d();
        double dM76275a = toneDeltaPair.m76275a();
        TonePolarity tonePolarityM76276b = toneDeltaPair.m76276b();
        boolean zM76279e = toneDeltaPair.m76279e();
        double dM75967f4 = ((DynamicColor) this.f83000e.apply(dynamicScheme)).m75967f(dynamicScheme);
        boolean z3 = tonePolarityM76276b == TonePolarity.NEARER || (tonePolarityM76276b == TonePolarity.LIGHTER && !dynamicScheme.f83009d) || (tonePolarityM76276b == TonePolarity.DARKER && dynamicScheme.f83009d);
        DynamicColor dynamicColor = z3 ? dynamicColorM76277c : dynamicColorM76278d;
        DynamicColor dynamicColor2 = z3 ? dynamicColorM76278d : dynamicColorM76277c;
        boolean zEquals = this.f82996a.equals(dynamicColor.f82996a);
        double d4 = dynamicScheme.f83009d ? 1.0d : -1.0d;
        double dM75957a2 = dynamicColor.f83002g.m75957a(dynamicScheme.f83010e);
        double dM75957a3 = dynamicColor2.f83002g.m75957a(dynamicScheme.f83010e);
        double dDoubleValue2 = ((Double) dynamicColor.f82998c.apply(dynamicScheme)).doubleValue();
        if (Contrast.m75955e(dM75967f4, dDoubleValue2) < dM75957a2) {
            dDoubleValue2 = m75961b(dM75967f4, dM75957a2);
        }
        double dDoubleValue3 = ((Double) dynamicColor2.f82998c.apply(dynamicScheme)).doubleValue();
        if (Contrast.m75955e(dM75967f4, dDoubleValue3) < dM75957a3) {
            dDoubleValue3 = m75961b(dM75967f4, dM75957a3);
        }
        if (z2) {
            dDoubleValue2 = m75961b(dM75967f4, dM75957a2);
            dDoubleValue3 = m75961b(dM75967f4, dM75957a3);
        }
        if ((dDoubleValue3 - dDoubleValue2) * d4 < dM76275a) {
            double d5 = dM76275a * d4;
            dDoubleValue3 = MathUtils.m76250a(0.0d, 100.0d, dDoubleValue2 + d5);
            if ((dDoubleValue3 - dDoubleValue2) * d4 < dM76275a) {
                dDoubleValue2 = MathUtils.m76250a(0.0d, 100.0d, dDoubleValue3 - d5);
            }
        }
        if (50.0d > dDoubleValue2 || dDoubleValue2 >= 60.0d) {
            if (50.0d > dDoubleValue3 || dDoubleValue3 >= 60.0d) {
                dMin = dDoubleValue3;
            } else if (!zM76279e) {
                dMin = d4 > 0.0d ? 60.0d : 49.0d;
            } else if (d4 > 0.0d) {
                dMin = Math.max(dDoubleValue3, (dM76275a * d4) + 60.0d);
                dDoubleValue2 = 60.0d;
            } else {
                dMin = Math.min(dDoubleValue3, (dM76275a * d4) + 49.0d);
                dDoubleValue2 = 49.0d;
            }
        } else if (d4 > 0.0d) {
            dDoubleValue2 = 60.0d;
            dMin = Math.max(dDoubleValue3, (dM76275a * d4) + 60.0d);
        } else {
            dMin = Math.min(dDoubleValue3, (dM76275a * d4) + 49.0d);
            dDoubleValue2 = 49.0d;
        }
        return zEquals ? dDoubleValue2 : dMin;
    }
}

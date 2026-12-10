package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import com.json.C14170v8;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public final class MaterialDynamicColors {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A1 */
    public static /* synthetic */ Double m75996A1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public static /* synthetic */ Double m75997A2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 80.0d : 40.0d);
    }

    /* JADX INFO: renamed from: A3 */
    static double m75998A3(Hct hct, DynamicScheme dynamicScheme) {
        Hct hctM75974f = hct.m75974f(m76083V3(dynamicScheme));
        return (!DynamicColor.m75964h(hct.m75973e()) || DynamicColor.m75963g(hctM75974f.m75973e())) ? DynamicColor.m75960a(hctM75974f.m75973e()) : DynamicColor.m75960a(hct.m75973e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B1 */
    public /* synthetic */ ToneDeltaPair m76001B1(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76232f1(), m76231e1(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B2 */
    public /* synthetic */ ToneDeltaPair m76002B2(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76210E3(), m76209D3(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D1 */
    public static /* synthetic */ Double m76009D1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 20.0d : 95.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D2 */
    public static /* synthetic */ Double m76010D2(DynamicScheme dynamicScheme) {
        double d3 = dynamicScheme.f83009d ? 30.0d : 90.0d;
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 85.0d);
        }
        if (m76147l1(dynamicScheme)) {
            return Double.valueOf(m75998A3(dynamicScheme.f83012g.m76273e(m76126g1(dynamicScheme.f83012g.m76274f(), dynamicScheme.f83012g.m76272d(), d3, !dynamicScheme.f83009d)), dynamicScheme));
        }
        return Double.valueOf(d3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E1 */
    public /* synthetic */ DynamicColor m76013E1(DynamicScheme dynamicScheme) {
        return m76236k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E2 */
    public /* synthetic */ ToneDeltaPair m76014E2(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76210E3(), m76209D3(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1 */
    public static /* synthetic */ Double m76021G1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 40.0d : 80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G2 */
    public static /* synthetic */ Double m76022G2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 6.0d : 98.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H1 */
    public /* synthetic */ DynamicColor m76025H1(DynamicScheme dynamicScheme) {
        return m76236k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I2 */
    public static /* synthetic */ Double m76030I2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 24.0d : 98.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J1 */
    public static /* synthetic */ Double m76033J1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 20.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K2 */
    public static /* synthetic */ Double m76038K2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 12.0d : 94.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public static /* synthetic */ Double m76041L1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M1 */
    public /* synthetic */ DynamicColor m76045M1(DynamicScheme dynamicScheme) {
        return m76227a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M2 */
    public static /* synthetic */ Double m76046M2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 17.0d : 92.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O1 */
    public static /* synthetic */ Double m76053O1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O2 */
    public static /* synthetic */ Double m76054O2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 22.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public /* synthetic */ DynamicColor m76057P1(DynamicScheme dynamicScheme) {
        return m76231e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q2 */
    public static /* synthetic */ Double m76062Q2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 96.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R1 */
    public static /* synthetic */ Double m76065R1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S1 */
    public /* synthetic */ DynamicColor m76069S1(DynamicScheme dynamicScheme) {
        return m76232f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S2 */
    public static /* synthetic */ Double m76070S2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 4.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U1 */
    public static /* synthetic */ Double m76077U1(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 90.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U2 */
    public static /* synthetic */ Double m76078U2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 6.0d : 87.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V1 */
    public /* synthetic */ DynamicColor m76081V1(DynamicScheme dynamicScheme) {
        return m76207B3();
    }

    /* JADX INFO: renamed from: V3 */
    private static ViewingConditions m76083V3(DynamicScheme dynamicScheme) {
        return ViewingConditions.m76280a(dynamicScheme.f83009d ? 30.0d : 80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W2 */
    public static /* synthetic */ Double m76087W2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public /* synthetic */ Double m76090X1(DynamicScheme dynamicScheme) {
        if (m76147l1(dynamicScheme)) {
            return Double.valueOf(DynamicColor.m75961b(((Double) m76208C3().f82998c.apply(dynamicScheme)).doubleValue(), 4.5d));
        }
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 0.0d : 100.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y1 */
    public /* synthetic */ DynamicColor m76094Y1(DynamicScheme dynamicScheme) {
        return m76208C3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y2 */
    public static /* synthetic */ Double m76095Y2(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 25.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z2 */
    public /* synthetic */ ToneDeltaPair m76099Z2(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76221P3(), m76220O3(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a2 */
    public static /* synthetic */ Double m76102a2(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 100.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b2 */
    public /* synthetic */ DynamicColor m76106b2(DynamicScheme dynamicScheme) {
        return m76209D3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b3 */
    public static /* synthetic */ Double m76107b3(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 60.0d : 49.0d);
        }
        if (m76147l1(dynamicScheme)) {
            return Double.valueOf(DislikeAnalyzer.m75958a(dynamicScheme.f83013h.m76273e(m75998A3(dynamicScheme.f83013h.m76273e(dynamicScheme.f83007b.m75973e()), dynamicScheme))).m75973e());
        }
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c3 */
    public /* synthetic */ ToneDeltaPair m76111c3(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76221P3(), m76220O3(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d2 */
    public /* synthetic */ Double m76114d2(DynamicScheme dynamicScheme) {
        if (m76147l1(dynamicScheme)) {
            return Double.valueOf(DynamicColor.m75961b(((Double) m76210E3().f82998c.apply(dynamicScheme)).doubleValue(), 4.5d));
        }
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e2 */
    public /* synthetic */ DynamicColor m76118e2(DynamicScheme dynamicScheme) {
        return m76210E3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e3 */
    public static /* synthetic */ Double m76119e3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 90.0d);
    }

    /* JADX INFO: renamed from: g1 */
    static double m76126g1(double d3, double d4, double d5, boolean z2) {
        Hct hctM75968a = Hct.m75968a(d3, d4, d5);
        if (hctM75968a.m75971c() >= d4) {
            return d5;
        }
        Hct hct = hctM75968a;
        double dM75971c = hctM75968a.m75971c();
        double d6 = d5;
        while (hct.m75971c() < d4) {
            double d7 = d6 + (z2 ? -1.0d : 1.0d);
            Hct hctM75968a2 = Hct.m75968a(d3, d4, d7);
            if (dM75971c > hctM75968a2.m75971c() || Math.abs(hctM75968a2.m75971c() - d4) < 0.4d) {
                return d7;
            }
            if (Math.abs(hctM75968a2.m75971c() - d4) < Math.abs(hct.m75971c() - d4)) {
                hct = hctM75968a2;
            }
            dM75971c = Math.max(dM75971c, hctM75968a2.m75971c());
            d6 = d7;
        }
        return d6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g2 */
    public static /* synthetic */ Double m76127g2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g3 */
    public static /* synthetic */ Double m76128g3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i2 */
    public static /* synthetic */ Double m76135i2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 80.0d : 30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i3 */
    public static /* synthetic */ Double m76136i3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k2 */
    public static /* synthetic */ Double m76143k2(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 90.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k3 */
    public static /* synthetic */ Double m76144k3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 80.0d);
    }

    /* JADX INFO: renamed from: l1 */
    private static boolean m76147l1(DynamicScheme dynamicScheme) {
        Variant variant = dynamicScheme.f83008c;
        return variant == Variant.FIDELITY || variant == Variant.CONTENT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l2 */
    public /* synthetic */ DynamicColor m76148l2(DynamicScheme dynamicScheme) {
        return m76220O3();
    }

    /* JADX INFO: renamed from: m1 */
    private static boolean m76152m1(DynamicScheme dynamicScheme) {
        return dynamicScheme.f83008c == Variant.MONOCHROME;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m3 */
    public static /* synthetic */ Double m76154m3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n2 */
    public /* synthetic */ Double m76158n2(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 0.0d : 100.0d);
        }
        if (m76147l1(dynamicScheme)) {
            return Double.valueOf(DynamicColor.m75961b(((Double) m76221P3().f82998c.apply(dynamicScheme)).doubleValue(), 4.5d));
        }
        return Double.valueOf(dynamicScheme.f83009d ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public static /* synthetic */ Double m76161o1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 6.0d : 98.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o2 */
    public /* synthetic */ DynamicColor m76162o2(DynamicScheme dynamicScheme) {
        return m76221P3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static /* synthetic */ Double m76169q1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q2 */
    public static /* synthetic */ Double m76170q2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 60.0d : 50.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static /* synthetic */ Double m76177s1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 100.0d : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s2 */
    public static /* synthetic */ Double m76178s2(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t1 */
    public static /* synthetic */ Double m76181t1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 0.2d : 0.12d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u2 */
    public static /* synthetic */ Double m76186u2(DynamicScheme dynamicScheme) {
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 100.0d : 0.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v1 */
    public static /* synthetic */ Double m76189v1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 80.0d : 30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v2 */
    public /* synthetic */ ToneDeltaPair m76190v2(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76208C3(), m76207B3(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public static /* synthetic */ Double m76197x1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.f83009d ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2 */
    public static /* synthetic */ Double m76198x2(DynamicScheme dynamicScheme) {
        if (m76147l1(dynamicScheme)) {
            return Double.valueOf(m75998A3(dynamicScheme.f83007b, dynamicScheme));
        }
        if (m76152m1(dynamicScheme)) {
            return Double.valueOf(dynamicScheme.f83009d ? 85.0d : 25.0d);
        }
        return Double.valueOf(dynamicScheme.f83009d ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public /* synthetic */ ToneDeltaPair m76201y1(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76232f1(), m76231e1(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y2 */
    public /* synthetic */ ToneDeltaPair m76202y2(DynamicScheme dynamicScheme) {
        return new ToneDeltaPair(m76208C3(), m76207B3(), 15.0d, TonePolarity.NEARER, false);
    }

    /* JADX INFO: renamed from: B3 */
    public DynamicColor m76207B3() {
        return new DynamicColor("primary", new Function() { // from class: com.google.android.material.color.utilities.a3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83011f;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76186u2((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.google.android.material.color.utilities.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83111a.m76190v2((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: C3 */
    public DynamicColor m76208C3() {
        return new DynamicColor("primary_container", new Function() { // from class: com.google.android.material.color.utilities.w
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83011f;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76198x2((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.y
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83126a.m76202y2((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: D3 */
    public DynamicColor m76209D3() {
        return new DynamicColor(C14170v8.h.f104161Y, new Function() { // from class: com.google.android.material.color.utilities.o1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83012g;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.p1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m75997A2((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.google.android.material.color.utilities.q1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83120a.m76002B2((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: E3 */
    public DynamicColor m76210E3() {
        return new DynamicColor("secondary_container", new Function() { // from class: com.google.android.material.color.utilities.p
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83012g;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76010D2((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83122a.m76014E2((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: F3 */
    public DynamicColor m76211F3() {
        return new DynamicColor("surface", new Function() { // from class: com.google.android.material.color.utilities.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76022G2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: G3 */
    public DynamicColor m76212G3() {
        return new DynamicColor("surface_bright", new Function() { // from class: com.google.android.material.color.utilities.j0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.k0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76030I2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: H3 */
    public DynamicColor m76213H3() {
        return new DynamicColor("surface_container", new Function() { // from class: com.google.android.material.color.utilities.l2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.m2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76038K2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: I3 */
    public DynamicColor m76214I3() {
        return new DynamicColor("surface_container_high", new Function() { // from class: com.google.android.material.color.utilities.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.d0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76046M2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: J3 */
    public DynamicColor m76215J3() {
        return new DynamicColor("surface_container_highest", new Function() { // from class: com.google.android.material.color.utilities.f1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.g1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76054O2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: K3 */
    public DynamicColor m76216K3() {
        return new DynamicColor("surface_container_low", new Function() { // from class: com.google.android.material.color.utilities.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76062Q2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: L3 */
    public DynamicColor m76217L3() {
        return new DynamicColor("surface_container_lowest", new Function() { // from class: com.google.android.material.color.utilities.r1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.s1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76070S2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: M3 */
    public DynamicColor m76218M3() {
        return new DynamicColor("surface_dim", new Function() { // from class: com.google.android.material.color.utilities.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76078U2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: N3 */
    public DynamicColor m76219N3() {
        return new DynamicColor("surface_variant", new Function() { // from class: com.google.android.material.color.utilities.b1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83015j;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.c1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76087W2((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: O3 */
    public DynamicColor m76220O3() {
        return new DynamicColor("tertiary", new Function() { // from class: com.google.android.material.color.utilities.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83013h;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76095Y2((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.google.android.material.color.utilities.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83114a.m76099Z2((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: P3 */
    public DynamicColor m76221P3() {
        return new DynamicColor("tertiary_container", new Function() { // from class: com.google.android.material.color.utilities.h1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83013h;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.i1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76107b3((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.k1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83117a.m76111c3((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: Q3 */
    public DynamicColor m76222Q3() {
        return DynamicColor.m75962c("text_hint_inverse", new Function() { // from class: com.google.android.material.color.utilities.d1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.e1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76119e3((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: R3 */
    public DynamicColor m76223R3() {
        return DynamicColor.m75962c("text_primary_inverse", new Function() { // from class: com.google.android.material.color.utilities.j2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.k2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76128g3((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: S3 */
    public DynamicColor m76224S3() {
        return DynamicColor.m75962c("text_primary_inverse_disable_only", new Function() { // from class: com.google.android.material.color.utilities.v0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.w0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76136i3((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: T3 */
    public DynamicColor m76225T3() {
        return DynamicColor.m75962c("text_secondary_and_tertiary_inverse", new Function() { // from class: com.google.android.material.color.utilities.v2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83015j;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.w2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76144k3((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: U3 */
    public DynamicColor m76226U3() {
        return DynamicColor.m75962c("text_secondary_and_tertiary_inverse_disabled", new Function() { // from class: com.google.android.material.color.utilities.c0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.n0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76154m3((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a1 */
    public DynamicColor m76227a1() {
        return new DynamicColor(C23480G2.f163257g, new Function() { // from class: com.google.android.material.color.utilities.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76161o1((DynamicScheme) obj);
            }
        }, true, null, null, null, null);
    }

    /* JADX INFO: renamed from: b1 */
    public DynamicColor m76228b1() {
        return DynamicColor.m75962c("control_activated", new Function() { // from class: com.google.android.material.color.utilities.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83011f;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76169q1((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c1 */
    public DynamicColor m76229c1() {
        return new DynamicColor("control_highlight", new Function() { // from class: com.google.android.material.color.utilities.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76177s1((DynamicScheme) obj);
            }
        }, false, null, null, null, null, new Function() { // from class: com.google.android.material.color.utilities.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76181t1((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d1 */
    public DynamicColor m76230d1() {
        return DynamicColor.m75962c("control_normal", new Function() { // from class: com.google.android.material.color.utilities.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83015j;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76189v1((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e1 */
    public DynamicColor m76231e1() {
        return new DynamicColor("error", new Function() { // from class: com.google.android.material.color.utilities.g2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83016k;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.h2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76197x1((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.google.android.material.color.utilities.i2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83116a.m76201y1((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: f1 */
    public DynamicColor m76232f1() {
        return new DynamicColor("error_container", new Function() { // from class: com.google.android.material.color.utilities.x2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83016k;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.y2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m75996A1((DynamicScheme) obj);
            }
        }, true, new C10515b3(this), null, new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.z2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83129a.m76001B1((DynamicScheme) obj);
            }
        });
    }

    /* JADX INFO: renamed from: h1 */
    public DynamicColor m76233h1(DynamicScheme dynamicScheme) {
        return dynamicScheme.f83009d ? m76212G3() : m76218M3();
    }

    /* JADX INFO: renamed from: i1 */
    public DynamicColor m76234i1() {
        return new DynamicColor("inverse_on_surface", new Function() { // from class: com.google.android.material.color.utilities.w1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.x1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76009D1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.y1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83127a.m76013E1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: j1 */
    public DynamicColor m76235j1() {
        return new DynamicColor("inverse_primary", new Function() { // from class: com.google.android.material.color.utilities.p0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83011f;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.q0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76021G1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.r0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83121a.m76025H1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    /* JADX INFO: renamed from: k1 */
    public DynamicColor m76236k1() {
        return new DynamicColor("inverse_surface", new Function() { // from class: com.google.android.material.color.utilities.p2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.r2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76033J1((DynamicScheme) obj);
            }
        }, false, null, null, null, null);
    }

    /* JADX INFO: renamed from: n3 */
    public DynamicColor m76237n3() {
        return new DynamicColor("on_background", new Function() { // from class: com.google.android.material.color.utilities.e0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.f0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76041L1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.g0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83115a.m76045M1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d), null);
    }

    /* JADX INFO: renamed from: o3 */
    public DynamicColor m76238o3() {
        return new DynamicColor("on_error", new Function() { // from class: com.google.android.material.color.utilities.s0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83016k;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.t0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76053O1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.u0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83123a.m76057P1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: p3 */
    public DynamicColor m76239p3() {
        return new DynamicColor("on_error_container", new Function() { // from class: com.google.android.material.color.utilities.s2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83016k;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.t2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76065R1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.u2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83125a.m76069S1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: q3 */
    public DynamicColor m76240q3() {
        return new DynamicColor("on_primary", new Function() { // from class: com.google.android.material.color.utilities.l0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83011f;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.m0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76077U1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.o0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83119a.m76081V1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: r3 */
    public DynamicColor m76241r3() {
        return new DynamicColor("on_primary_container", new Function() { // from class: com.google.android.material.color.utilities.x0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83011f;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.z0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83128a.m76090X1((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.a1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83106a.m76094Y1((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: s3 */
    public DynamicColor m76242s3() {
        return new DynamicColor("on_secondary", new Function() { // from class: com.google.android.material.color.utilities.l1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83012g;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.m1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76102a2((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.n1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83118a.m76106b2((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: t3 */
    public DynamicColor m76243t3() {
        return new DynamicColor("on_secondary_container", new Function() { // from class: com.google.android.material.color.utilities.c2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83012g;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.d2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83112a.m76114d2((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.e2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83113a.m76118e2((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: u3 */
    public DynamicColor m76244u3() {
        return new DynamicColor("on_surface", new Function() { // from class: com.google.android.material.color.utilities.f2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83014i;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.q2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76127g2((DynamicScheme) obj);
            }
        }, false, new C10515b3(this), null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: v3 */
    public DynamicColor m76245v3() {
        return new DynamicColor("on_surface_variant", new Function() { // from class: com.google.android.material.color.utilities.n2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83015j;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.o2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76135i2((DynamicScheme) obj);
            }
        }, false, new C10515b3(this), null, new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    /* JADX INFO: renamed from: w3 */
    public DynamicColor m76246w3() {
        return new DynamicColor("on_tertiary", new Function() { // from class: com.google.android.material.color.utilities.y0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83013h;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.j1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76143k2((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.u1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83124a.m76148l2((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: x3 */
    public DynamicColor m76247x3() {
        return new DynamicColor("on_tertiary_container", new Function() { // from class: com.google.android.material.color.utilities.z1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83013h;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.a2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83107a.m76158n2((DynamicScheme) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.b2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f83108a.m76162o2((DynamicScheme) obj);
            }
        }, null, new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    /* JADX INFO: renamed from: y3 */
    public DynamicColor m76248y3() {
        return new DynamicColor("outline", new Function() { // from class: com.google.android.material.color.utilities.t1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83015j;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.v1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76170q2((DynamicScheme) obj);
            }
        }, false, new C10515b3(this), null, new ContrastCurve(1.5d, 3.0d, 4.5d, 7.0d), null);
    }

    /* JADX INFO: renamed from: z3 */
    public DynamicColor m76249z3() {
        return new DynamicColor("outline_variant", new Function() { // from class: com.google.android.material.color.utilities.h0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DynamicScheme) obj).f83015j;
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.i0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.m76178s2((DynamicScheme) obj);
            }
        }, false, new C10515b3(this), null, new ContrastCurve(1.0d, 1.0d, 3.0d, 7.0d), null);
    }
}

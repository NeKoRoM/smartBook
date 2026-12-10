package com.p346my.target;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.my.target.e9 */
/* JADX INFO: loaded from: classes14.dex */
public class C17778e9 {

    /* JADX INFO: renamed from: c */
    public static int f128049c;

    /* JADX INFO: renamed from: a */
    public final SparseIntArray f128073a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    public final float f128074b;

    /* JADX INFO: renamed from: d */
    public static final int f128050d = m116724a();

    /* JADX INFO: renamed from: e */
    public static final int f128051e = m116724a();

    /* JADX INFO: renamed from: f */
    public static final int f128052f = m116724a();

    /* JADX INFO: renamed from: g */
    public static final int f128053g = m116724a();

    /* JADX INFO: renamed from: h */
    public static final int f128054h = m116724a();

    /* JADX INFO: renamed from: i */
    public static final int f128055i = m116724a();

    /* JADX INFO: renamed from: j */
    public static final int f128056j = m116724a();

    /* JADX INFO: renamed from: k */
    public static final int f128057k = m116724a();

    /* JADX INFO: renamed from: l */
    public static final int f128058l = m116724a();

    /* JADX INFO: renamed from: m */
    public static final int f128059m = m116724a();

    /* JADX INFO: renamed from: n */
    public static final int f128060n = m116724a();

    /* JADX INFO: renamed from: o */
    public static final int f128061o = m116724a();

    /* JADX INFO: renamed from: p */
    public static final int f128062p = m116724a();

    /* JADX INFO: renamed from: q */
    public static final int f128063q = m116724a();

    /* JADX INFO: renamed from: r */
    public static final int f128064r = m116724a();

    /* JADX INFO: renamed from: s */
    public static final int f128065s = m116724a();

    /* JADX INFO: renamed from: t */
    public static final int f128066t = m116724a();

    /* JADX INFO: renamed from: u */
    public static final int f128067u = m116724a();

    /* JADX INFO: renamed from: v */
    public static final int f128068v = m116724a();

    /* JADX INFO: renamed from: w */
    public static final int f128069w = m116724a();

    /* JADX INFO: renamed from: x */
    public static final int f128070x = m116724a();

    /* JADX INFO: renamed from: y */
    public static final int f128071y = m116724a();

    /* JADX INFO: renamed from: z */
    public static final int f128072z = m116724a();

    /* JADX INFO: renamed from: A */
    public static final int f128024A = m116724a();

    /* JADX INFO: renamed from: B */
    public static final int f128025B = m116724a();

    /* JADX INFO: renamed from: C */
    public static final int f128026C = m116724a();

    /* JADX INFO: renamed from: D */
    public static final int f128027D = m116724a();

    /* JADX INFO: renamed from: E */
    public static final int f128028E = m116724a();

    /* JADX INFO: renamed from: F */
    public static final int f128029F = m116724a();

    /* JADX INFO: renamed from: G */
    public static final int f128030G = m116724a();

    /* JADX INFO: renamed from: H */
    public static final int f128031H = m116724a();

    /* JADX INFO: renamed from: I */
    public static final int f128032I = m116724a();

    /* JADX INFO: renamed from: J */
    public static final int f128033J = m116724a();

    /* JADX INFO: renamed from: K */
    public static final int f128034K = m116724a();

    /* JADX INFO: renamed from: L */
    public static final int f128035L = m116724a();

    /* JADX INFO: renamed from: M */
    public static final int f128036M = m116724a();

    /* JADX INFO: renamed from: N */
    public static final int f128037N = m116724a();

    /* JADX INFO: renamed from: O */
    public static final int f128038O = m116724a();

    /* JADX INFO: renamed from: P */
    public static final int f128039P = m116724a();

    /* JADX INFO: renamed from: Q */
    public static final int f128040Q = m116724a();

    /* JADX INFO: renamed from: R */
    public static final int f128041R = m116724a();

    /* JADX INFO: renamed from: S */
    public static final int f128042S = m116724a();

    /* JADX INFO: renamed from: T */
    public static final int f128043T = m116724a();

    /* JADX INFO: renamed from: U */
    public static final int f128044U = m116724a();

    /* JADX INFO: renamed from: V */
    public static final int f128045V = m116724a();

    /* JADX INFO: renamed from: W */
    public static final int f128046W = m116724a();

    /* JADX INFO: renamed from: X */
    public static final int f128047X = m116724a();

    /* JADX INFO: renamed from: Y */
    public static final int f128048Y = m116724a();

    public C17778e9(Context context) {
        int i3;
        float f3;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        DisplayMetrics displayMetricsM117159a = C17881ka.m117159a(context);
        int i4 = displayMetricsM117159a.heightPixels;
        if (i4 <= 0 || (i3 = displayMetricsM117159a.widthPixels) <= 0) {
            this.f128074b = 1.0f;
            m116728a(c17881kaM117180e);
            return;
        }
        float f4 = displayMetricsM117159a.density;
        float fMin = Math.min(i3 / f4, i4 / f4);
        if (fMin < 720.0f) {
            if (fMin >= 600.0f) {
                f3 = 1.2f;
            } else {
                this.f128074b = 1.0f;
            }
            m116728a(c17881kaM117180e);
        }
        f3 = 2.0f;
        this.f128074b = f3;
        m116728a(c17881kaM117180e);
    }

    /* JADX INFO: renamed from: a */
    public static int m116724a() {
        int i3 = f128049c;
        f128049c = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static C17778e9 m116725a(Context context) {
        return new C17778e9(context);
    }

    /* JADX INFO: renamed from: a */
    public int m116726a(int i3) {
        return this.f128073a.get(i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m116727a(int i3, int i4) {
        this.f128073a.put(i3, (int) (i4 * this.f128074b));
    }

    /* JADX INFO: renamed from: a */
    public final void m116728a(C17881ka c17881ka) {
        m116727a(f128050d, c17881ka.m117183b(200));
        m116727a(f128051e, c17881ka.m117183b(1));
        m116727a(f128052f, c17881ka.m117183b(4));
        m116727a(f128053g, 1);
        m116727a(f128054h, 18);
        m116727a(f128055i, c17881ka.m117183b(16));
        m116727a(f128056j, c17881ka.m117183b(8));
        m116727a(f128057k, c17881ka.m117183b(6));
        m116727a(f128058l, c17881ka.m117183b(2));
        m116727a(f128059m, c17881ka.m117183b(48));
        m116727a(f128060n, c17881ka.m117183b(6));
        m116727a(f128061o, c17881ka.m117183b(6));
        m116727a(f128062p, c17881ka.m117183b(14));
        m116727a(f128063q, c17881ka.m117183b(20));
        m116727a(f128064r, c17881ka.m117183b(27));
        m116727a(f128065s, 22);
        m116727a(f128066t, 2);
        m116727a(f128067u, 16);
        m116727a(f128068v, 3);
        m116727a(f128069w, 16);
        m116727a(f128070x, c17881ka.m117183b(6));
        m116727a(f128071y, c17881ka.m117183b(2));
        m116727a(f128072z, 1);
        m116727a(f128024A, c17881ka.m117183b(3));
        m116727a(f128026C, 16);
        m116727a(f128047X, 14);
        m116727a(f128025B, 1);
        m116727a(f128027D, 2);
        m116727a(f128028E, 2);
        m116727a(f128029F, c17881ka.m117183b(32));
        m116727a(f128030G, c17881ka.m117183b(16));
        m116727a(f128032I, c17881ka.m117183b(2));
        m116727a(f128033J, 16);
        m116727a(f128035L, 16);
        m116727a(f128036M, 2);
        m116727a(f128037N, 14);
        m116727a(f128034K, 22);
        m116727a(f128040Q, 16);
        m116727a(f128041R, 16);
        m116727a(f128038O, c17881ka.m117183b(4));
        m116727a(f128039P, c17881ka.m117183b(8));
        m116727a(f128042S, c17881ka.m117183b(100));
        m116727a(f128043T, c17881ka.m117183b(32));
        m116727a(f128044U, c17881ka.m117183b(136));
        m116727a(f128045V, c17881ka.m117183b(156));
        m116727a(f128031H, c17881ka.m117183b(24));
        m116727a(f128046W, c17881ka.m117183b(10));
        m116727a(f128048Y, c17881ka.m117183b(40));
    }
}

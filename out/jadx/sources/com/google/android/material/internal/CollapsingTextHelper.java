package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.CancelableFontCallback;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TypefaceUtils;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public final class CollapsingTextHelper {

    /* JADX INFO: renamed from: u0 */
    private static final boolean f83569u0 = false;

    /* JADX INFO: renamed from: v0 */
    private static final Paint f83570v0 = null;

    /* JADX INFO: renamed from: A */
    private Typeface f83571A;

    /* JADX INFO: renamed from: B */
    private Typeface f83572B;

    /* JADX INFO: renamed from: C */
    private Typeface f83573C;

    /* JADX INFO: renamed from: D */
    private CancelableFontCallback f83574D;

    /* JADX INFO: renamed from: E */
    private CancelableFontCallback f83575E;

    /* JADX INFO: renamed from: G */
    private CharSequence f83577G;

    /* JADX INFO: renamed from: H */
    private CharSequence f83578H;

    /* JADX INFO: renamed from: I */
    private boolean f83579I;

    /* JADX INFO: renamed from: K */
    private boolean f83581K;

    /* JADX INFO: renamed from: L */
    private Bitmap f83582L;

    /* JADX INFO: renamed from: M */
    private Paint f83583M;

    /* JADX INFO: renamed from: N */
    private float f83584N;

    /* JADX INFO: renamed from: O */
    private float f83585O;

    /* JADX INFO: renamed from: P */
    private float f83586P;

    /* JADX INFO: renamed from: Q */
    private float f83587Q;

    /* JADX INFO: renamed from: R */
    private float f83588R;

    /* JADX INFO: renamed from: S */
    private int f83589S;

    /* JADX INFO: renamed from: T */
    private int[] f83590T;

    /* JADX INFO: renamed from: U */
    private boolean f83591U;

    /* JADX INFO: renamed from: V */
    private final TextPaint f83592V;

    /* JADX INFO: renamed from: W */
    private final TextPaint f83593W;

    /* JADX INFO: renamed from: X */
    private TimeInterpolator f83594X;

    /* JADX INFO: renamed from: Y */
    private TimeInterpolator f83595Y;

    /* JADX INFO: renamed from: Z */
    private float f83596Z;

    /* JADX INFO: renamed from: a */
    private final View f83597a;

    /* JADX INFO: renamed from: a0 */
    private float f83598a0;

    /* JADX INFO: renamed from: b */
    private float f83599b;

    /* JADX INFO: renamed from: b0 */
    private float f83600b0;

    /* JADX INFO: renamed from: c */
    private boolean f83601c;

    /* JADX INFO: renamed from: c0 */
    private ColorStateList f83602c0;

    /* JADX INFO: renamed from: d */
    private float f83603d;

    /* JADX INFO: renamed from: d0 */
    private float f83604d0;

    /* JADX INFO: renamed from: e */
    private float f83605e;

    /* JADX INFO: renamed from: e0 */
    private float f83606e0;

    /* JADX INFO: renamed from: f */
    private int f83607f;

    /* JADX INFO: renamed from: f0 */
    private float f83608f0;

    /* JADX INFO: renamed from: g */
    private final Rect f83609g;

    /* JADX INFO: renamed from: g0 */
    private ColorStateList f83610g0;

    /* JADX INFO: renamed from: h */
    private final Rect f83611h;

    /* JADX INFO: renamed from: h0 */
    private float f83612h0;

    /* JADX INFO: renamed from: i */
    private final RectF f83613i;

    /* JADX INFO: renamed from: i0 */
    private float f83614i0;

    /* JADX INFO: renamed from: j0 */
    private float f83616j0;

    /* JADX INFO: renamed from: k0 */
    private StaticLayout f83618k0;

    /* JADX INFO: renamed from: l0 */
    private float f83620l0;

    /* JADX INFO: renamed from: m0 */
    private float f83622m0;

    /* JADX INFO: renamed from: n */
    private ColorStateList f83623n;

    /* JADX INFO: renamed from: n0 */
    private float f83624n0;

    /* JADX INFO: renamed from: o */
    private ColorStateList f83625o;

    /* JADX INFO: renamed from: o0 */
    private CharSequence f83626o0;

    /* JADX INFO: renamed from: p */
    private int f83627p;

    /* JADX INFO: renamed from: q */
    private float f83629q;

    /* JADX INFO: renamed from: r */
    private float f83631r;

    /* JADX INFO: renamed from: s */
    private float f83633s;

    /* JADX INFO: renamed from: t */
    private float f83635t;

    /* JADX INFO: renamed from: t0 */
    private StaticLayoutBuilderConfigurer f83636t0;

    /* JADX INFO: renamed from: u */
    private float f83637u;

    /* JADX INFO: renamed from: v */
    private float f83638v;

    /* JADX INFO: renamed from: w */
    private Typeface f83639w;

    /* JADX INFO: renamed from: x */
    private Typeface f83640x;

    /* JADX INFO: renamed from: y */
    private Typeface f83641y;

    /* JADX INFO: renamed from: z */
    private Typeface f83642z;

    /* JADX INFO: renamed from: j */
    private int f83615j = 16;

    /* JADX INFO: renamed from: k */
    private int f83617k = 16;

    /* JADX INFO: renamed from: l */
    private float f83619l = 15.0f;

    /* JADX INFO: renamed from: m */
    private float f83621m = 15.0f;

    /* JADX INFO: renamed from: F */
    private TextUtils.TruncateAt f83576F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J */
    private boolean f83580J = true;

    /* JADX INFO: renamed from: p0 */
    private int f83628p0 = 1;

    /* JADX INFO: renamed from: q0 */
    private float f83630q0 = 0.0f;

    /* JADX INFO: renamed from: r0 */
    private float f83632r0 = 1.0f;

    /* JADX INFO: renamed from: s0 */
    private int f83634s0 = StaticLayoutBuilderCompat.f83742o;

    public CollapsingTextHelper(View view) {
        this.f83597a = view;
        TextPaint textPaint = new TextPaint(TsExtractor.TS_STREAM_TYPE_AC3);
        this.f83592V = textPaint;
        this.f83593W = new TextPaint(textPaint);
        this.f83611h = new Rect();
        this.f83609g = new Rect();
        this.f83613i = new RectF();
        this.f83605e = m76799e();
        m76845Y(view.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: C0 */
    private void m76783C0(float f3) {
        m76802h(f3);
        boolean z2 = f83569u0 && this.f83584N != 1.0f;
        this.f83581K = z2;
        if (z2) {
            m76809n();
        }
        ViewCompat.m27938m0(this.f83597a);
    }

    /* JADX INFO: renamed from: M */
    private Layout.Alignment m76784M() {
        int iM27752b = GravityCompat.m27752b(this.f83615j, this.f83579I ? 1 : 0) & 7;
        if (iM27752b == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iM27752b != 5) {
            return this.f83579I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f83579I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: O0 */
    private boolean m76785O0() {
        return this.f83628p0 > 1 && (!this.f83579I || this.f83601c) && !this.f83581K;
    }

    /* JADX INFO: renamed from: P */
    private void m76786P(TextPaint textPaint) {
        textPaint.setTextSize(this.f83621m);
        textPaint.setTypeface(this.f83639w);
        textPaint.setLetterSpacing(this.f83612h0);
    }

    /* JADX INFO: renamed from: Q */
    private void m76787Q(TextPaint textPaint) {
        textPaint.setTextSize(this.f83619l);
        textPaint.setTypeface(this.f83642z);
        textPaint.setLetterSpacing(this.f83614i0);
    }

    /* JADX INFO: renamed from: S */
    private void m76788S(float f3) {
        if (this.f83601c) {
            this.f83613i.set(f3 < this.f83605e ? this.f83609g : this.f83611h);
            return;
        }
        this.f83613i.left = m76792X(this.f83609g.left, this.f83611h.left, f3, this.f83594X);
        this.f83613i.top = m76792X(this.f83629q, this.f83631r, f3, this.f83594X);
        this.f83613i.right = m76792X(this.f83609g.right, this.f83611h.right, f3, this.f83594X);
        this.f83613i.bottom = m76792X(this.f83609g.bottom, this.f83611h.bottom, f3, this.f83594X);
    }

    /* JADX INFO: renamed from: T */
    private static boolean m76789T(float f3, float f4) {
        return Math.abs(f3 - f4) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: U */
    private boolean m76790U() {
        return ViewCompat.m27870F(this.f83597a) == 1;
    }

    /* JADX INFO: renamed from: W */
    private boolean m76791W(CharSequence charSequence, boolean z2) {
        return (z2 ? TextDirectionHeuristicsCompat.f35810d : TextDirectionHeuristicsCompat.f35809c).mo27599a(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: X */
    private static float m76792X(float f3, float f4, float f5, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f5 = timeInterpolator.getInterpolation(f5);
        }
        return AnimationUtils.m74721a(f3, f4, f5);
    }

    /* JADX INFO: renamed from: Z */
    private float m76793Z(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: a */
    private static int m76794a(int i3, int i4, float f3) {
        float f4 = 1.0f - f3;
        return Color.argb(Math.round((Color.alpha(i3) * f4) + (Color.alpha(i4) * f3)), Math.round((Color.red(i3) * f4) + (Color.red(i4) * f3)), Math.round((Color.green(i3) * f4) + (Color.green(i4) * f3)), Math.round((Color.blue(i3) * f4) + (Color.blue(i4) * f3)));
    }

    /* JADX INFO: renamed from: b */
    private void m76795b(boolean z2) {
        StaticLayout staticLayout;
        m76804i(1.0f, z2);
        CharSequence charSequence = this.f83578H;
        if (charSequence != null && (staticLayout = this.f83618k0) != null) {
            this.f83626o0 = TextUtils.ellipsize(charSequence, this.f83592V, staticLayout.getWidth(), this.f83576F);
        }
        CharSequence charSequence2 = this.f83626o0;
        float fM76793Z = 0.0f;
        if (charSequence2 != null) {
            this.f83620l0 = m76793Z(this.f83592V, charSequence2);
        } else {
            this.f83620l0 = 0.0f;
        }
        int iM27752b = GravityCompat.m27752b(this.f83617k, this.f83579I ? 1 : 0);
        int i3 = iM27752b & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
        if (i3 == 48) {
            this.f83631r = this.f83611h.top;
        } else if (i3 != 80) {
            this.f83631r = this.f83611h.centerY() - ((this.f83592V.descent() - this.f83592V.ascent()) / 2.0f);
        } else {
            this.f83631r = this.f83611h.bottom + this.f83592V.ascent();
        }
        int i4 = iM27752b & 8388615;
        if (i4 == 1) {
            this.f83635t = this.f83611h.centerX() - (this.f83620l0 / 2.0f);
        } else if (i4 != 5) {
            this.f83635t = this.f83611h.left;
        } else {
            this.f83635t = this.f83611h.right - this.f83620l0;
        }
        m76804i(0.0f, z2);
        StaticLayout staticLayout2 = this.f83618k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f83618k0;
        if (staticLayout3 == null || this.f83628p0 <= 1) {
            CharSequence charSequence3 = this.f83578H;
            if (charSequence3 != null) {
                fM76793Z = m76793Z(this.f83592V, charSequence3);
            }
        } else {
            fM76793Z = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f83618k0;
        this.f83627p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iM27752b2 = GravityCompat.m27752b(this.f83615j, this.f83579I ? 1 : 0);
        int i5 = iM27752b2 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
        if (i5 == 48) {
            this.f83629q = this.f83609g.top;
        } else if (i5 != 80) {
            this.f83629q = this.f83609g.centerY() - (height / 2.0f);
        } else {
            this.f83629q = (this.f83609g.bottom - height) + this.f83592V.descent();
        }
        int i6 = iM27752b2 & 8388615;
        if (i6 == 1) {
            this.f83633s = this.f83609g.centerX() - (fM76793Z / 2.0f);
        } else if (i6 != 5) {
            this.f83633s = this.f83609g.left;
        } else {
            this.f83633s = this.f83609g.right - fM76793Z;
        }
        m76805j();
        m76783C0(this.f83599b);
    }

    /* JADX INFO: renamed from: c */
    private void m76796c() {
        m76801g(this.f83599b);
    }

    /* JADX INFO: renamed from: c0 */
    private static boolean m76797c0(Rect rect, int i3, int i4, int i5, int i6) {
        return rect.left == i3 && rect.top == i4 && rect.right == i5 && rect.bottom == i6;
    }

    /* JADX INFO: renamed from: d */
    private float m76798d(float f3) {
        float f4 = this.f83605e;
        return f3 <= f4 ? AnimationUtils.m74722b(1.0f, 0.0f, this.f83603d, f4, f3) : AnimationUtils.m74722b(0.0f, 1.0f, f4, 1.0f, f3);
    }

    /* JADX INFO: renamed from: e */
    private float m76799e() {
        float f3 = this.f83603d;
        return f3 + ((1.0f - f3) * 0.5f);
    }

    /* JADX INFO: renamed from: f */
    private boolean m76800f(CharSequence charSequence) {
        boolean zM76790U = m76790U();
        return this.f83580J ? m76791W(charSequence, zM76790U) : zM76790U;
    }

    /* JADX INFO: renamed from: g */
    private void m76801g(float f3) {
        float f4;
        m76788S(f3);
        if (!this.f83601c) {
            this.f83637u = m76792X(this.f83633s, this.f83635t, f3, this.f83594X);
            this.f83638v = m76792X(this.f83629q, this.f83631r, f3, this.f83594X);
            m76783C0(f3);
            f4 = f3;
        } else if (f3 < this.f83605e) {
            this.f83637u = this.f83633s;
            this.f83638v = this.f83629q;
            m76783C0(0.0f);
            f4 = 0.0f;
        } else {
            this.f83637u = this.f83635t;
            this.f83638v = this.f83631r - Math.max(0, this.f83607f);
            m76783C0(1.0f);
            f4 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AnimationUtils.f82172b;
        m76803h0(1.0f - m76792X(0.0f, 1.0f, 1.0f - f3, timeInterpolator));
        m76811s0(m76792X(1.0f, 0.0f, f3, timeInterpolator));
        if (this.f83625o != this.f83623n) {
            this.f83592V.setColor(m76794a(m76815y(), m76871w(), f4));
        } else {
            this.f83592V.setColor(m76871w());
        }
        int i3 = Build.VERSION.SDK_INT;
        float f5 = this.f83612h0;
        float f6 = this.f83614i0;
        if (f5 != f6) {
            this.f83592V.setLetterSpacing(m76792X(f6, f5, f3, timeInterpolator));
        } else {
            this.f83592V.setLetterSpacing(f5);
        }
        this.f83586P = m76792X(this.f83604d0, this.f83596Z, f3, null);
        this.f83587Q = m76792X(this.f83606e0, this.f83598a0, f3, null);
        this.f83588R = m76792X(this.f83608f0, this.f83600b0, f3, null);
        int iM76794a = m76794a(m76813x(this.f83610g0), m76813x(this.f83602c0), f3);
        this.f83589S = iM76794a;
        this.f83592V.setShadowLayer(this.f83586P, this.f83587Q, this.f83588R, iM76794a);
        if (this.f83601c) {
            this.f83592V.setAlpha((int) (m76798d(f3) * this.f83592V.getAlpha()));
            if (i3 >= 31) {
                TextPaint textPaint = this.f83592V;
                textPaint.setShadowLayer(this.f83586P, this.f83587Q, this.f83588R, MaterialColors.m75898a(this.f83589S, textPaint.getAlpha()));
            }
        }
        ViewCompat.m27938m0(this.f83597a);
    }

    /* JADX INFO: renamed from: h */
    private void m76802h(float f3) {
        m76804i(f3, false);
    }

    /* JADX INFO: renamed from: h0 */
    private void m76803h0(float f3) {
        this.f83622m0 = f3;
        ViewCompat.m27938m0(this.f83597a);
    }

    /* JADX INFO: renamed from: i */
    private void m76804i(float f3, boolean z2) {
        float f4;
        float f5;
        Typeface typeface;
        if (this.f83577G == null) {
            return;
        }
        float fWidth = this.f83611h.width();
        float fWidth2 = this.f83609g.width();
        if (m76789T(f3, 1.0f)) {
            f4 = this.f83621m;
            f5 = this.f83612h0;
            this.f83584N = 1.0f;
            typeface = this.f83639w;
        } else {
            float f6 = this.f83619l;
            float f7 = this.f83614i0;
            Typeface typeface2 = this.f83642z;
            if (m76789T(f3, 0.0f)) {
                this.f83584N = 1.0f;
            } else {
                this.f83584N = m76792X(this.f83619l, this.f83621m, f3, this.f83595Y) / this.f83619l;
            }
            float f8 = this.f83621m / this.f83619l;
            fWidth = (z2 || this.f83601c || fWidth2 * f8 <= fWidth) ? fWidth2 : Math.min(fWidth / f8, fWidth2);
            f4 = f6;
            f5 = f7;
            typeface = typeface2;
        }
        boolean z3 = false;
        if (fWidth > 0.0f) {
            boolean z4 = this.f83585O != f4;
            boolean z5 = this.f83616j0 != f5;
            boolean z6 = this.f83573C != typeface;
            StaticLayout staticLayout = this.f83618k0;
            boolean z7 = z4 || z5 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z6 || this.f83591U;
            this.f83585O = f4;
            this.f83616j0 = f5;
            this.f83573C = typeface;
            this.f83591U = false;
            this.f83592V.setLinearText(this.f83584N != 1.0f);
            z3 = z7;
        }
        if (this.f83578H == null || z3) {
            this.f83592V.setTextSize(this.f83585O);
            this.f83592V.setTypeface(this.f83573C);
            this.f83592V.setLetterSpacing(this.f83616j0);
            this.f83579I = m76800f(this.f83577G);
            StaticLayout staticLayoutM76806k = m76806k(m76785O0() ? this.f83628p0 : 1, fWidth, this.f83579I);
            this.f83618k0 = staticLayoutM76806k;
            this.f83578H = staticLayoutM76806k.getText();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m76805j() {
        Bitmap bitmap = this.f83582L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f83582L = null;
        }
    }

    /* JADX INFO: renamed from: k */
    private StaticLayout m76806k(int i3, float f3, boolean z2) {
        StaticLayout staticLayoutM76985a;
        try {
            staticLayoutM76985a = StaticLayoutBuilderCompat.m76984c(this.f83577G, this.f83592V, (int) f3).m76987e(this.f83576F).m76990h(z2).m76986d(i3 == 1 ? Layout.Alignment.ALIGN_NORMAL : m76784M()).m76989g(false).m76992j(i3).m76991i(this.f83630q0, this.f83632r0).m76988f(this.f83634s0).m76993k(this.f83636t0).m76985a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e3) {
            Log.e("CollapsingTextHelper", e3.getCause().getMessage(), e3);
            staticLayoutM76985a = null;
        }
        return (StaticLayout) Preconditions.m27670h(staticLayoutM76985a);
    }

    /* JADX INFO: renamed from: m */
    private void m76807m(Canvas canvas, float f3, float f4) {
        int alpha = this.f83592V.getAlpha();
        canvas.translate(f3, f4);
        if (!this.f83601c) {
            this.f83592V.setAlpha((int) (this.f83624n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f83592V;
                textPaint.setShadowLayer(this.f83586P, this.f83587Q, this.f83588R, MaterialColors.m75898a(this.f83589S, textPaint.getAlpha()));
            }
            this.f83618k0.draw(canvas);
        }
        if (!this.f83601c) {
            this.f83592V.setAlpha((int) (this.f83622m0 * alpha));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            TextPaint textPaint2 = this.f83592V;
            textPaint2.setShadowLayer(this.f83586P, this.f83587Q, this.f83588R, MaterialColors.m75898a(this.f83589S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f83618k0.getLineBaseline(0);
        CharSequence charSequence = this.f83626o0;
        float f5 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f5, this.f83592V);
        if (i3 >= 31) {
            this.f83592V.setShadowLayer(this.f83586P, this.f83587Q, this.f83588R, this.f83589S);
        }
        if (this.f83601c) {
            return;
        }
        String strTrim = this.f83626o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f83592V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f83618k0.getLineEnd(0), str.length()), 0.0f, f5, (Paint) this.f83592V);
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m76808m0(Typeface typeface) {
        CancelableFontCallback cancelableFontCallback = this.f83575E;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m77332c();
        }
        if (this.f83641y == typeface) {
            return false;
        }
        this.f83641y = typeface;
        Typeface typefaceM77368b = TypefaceUtils.m77368b(this.f83597a.getContext().getResources().getConfiguration(), typeface);
        this.f83640x = typefaceM77368b;
        if (typefaceM77368b == null) {
            typefaceM77368b = this.f83641y;
        }
        this.f83639w = typefaceM77368b;
        return true;
    }

    /* JADX INFO: renamed from: n */
    private void m76809n() {
        if (this.f83582L != null || this.f83609g.isEmpty() || TextUtils.isEmpty(this.f83578H)) {
            return;
        }
        m76801g(0.0f);
        int width = this.f83618k0.getWidth();
        int height = this.f83618k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f83582L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f83618k0.draw(new Canvas(this.f83582L));
        if (this.f83583M == null) {
            this.f83583M = new Paint(3);
        }
    }

    /* JADX INFO: renamed from: s */
    private float m76810s(int i3, int i4) {
        if (i4 == 17 || (i4 & 7) == 1) {
            return (i3 / 2.0f) - (this.f83620l0 / 2.0f);
        }
        if ((i4 & 8388613) == 8388613 || (i4 & 5) == 5) {
            return this.f83579I ? this.f83611h.left : this.f83611h.right - this.f83620l0;
        }
        return this.f83579I ? this.f83611h.right - this.f83620l0 : this.f83611h.left;
    }

    /* JADX INFO: renamed from: s0 */
    private void m76811s0(float f3) {
        this.f83624n0 = f3;
        ViewCompat.m27938m0(this.f83597a);
    }

    /* JADX INFO: renamed from: t */
    private float m76812t(RectF rectF, int i3, int i4) {
        if (i4 == 17 || (i4 & 7) == 1) {
            return (i3 / 2.0f) + (this.f83620l0 / 2.0f);
        }
        if ((i4 & 8388613) == 8388613 || (i4 & 5) == 5) {
            return this.f83579I ? rectF.left + this.f83620l0 : this.f83611h.right;
        }
        return this.f83579I ? this.f83611h.right : rectF.left + this.f83620l0;
    }

    /* JADX INFO: renamed from: x */
    private int m76813x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f83590T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m76814x0(Typeface typeface) {
        CancelableFontCallback cancelableFontCallback = this.f83574D;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m77332c();
        }
        if (this.f83572B == typeface) {
            return false;
        }
        this.f83572B = typeface;
        Typeface typefaceM77368b = TypefaceUtils.m77368b(this.f83597a.getContext().getResources().getConfiguration(), typeface);
        this.f83571A = typefaceM77368b;
        if (typefaceM77368b == null) {
            typefaceM77368b = this.f83572B;
        }
        this.f83642z = typefaceM77368b;
        return true;
    }

    /* JADX INFO: renamed from: y */
    private int m76815y() {
        return m76813x(this.f83623n);
    }

    /* JADX INFO: renamed from: A */
    public float m76816A() {
        m76787Q(this.f83593W);
        return (-this.f83593W.ascent()) + this.f83593W.descent();
    }

    /* JADX INFO: renamed from: A0 */
    public void m76817A0(float f3) {
        this.f83603d = f3;
        this.f83605e = m76799e();
    }

    /* JADX INFO: renamed from: B */
    public int m76818B() {
        return this.f83615j;
    }

    /* JADX INFO: renamed from: B0 */
    public void m76819B0(int i3) {
        this.f83634s0 = i3;
    }

    /* JADX INFO: renamed from: C */
    public float m76820C() {
        m76787Q(this.f83593W);
        return -this.f83593W.ascent();
    }

    /* JADX INFO: renamed from: D */
    public float m76821D() {
        return this.f83619l;
    }

    /* JADX INFO: renamed from: D0 */
    public void m76822D0(float f3) {
        this.f83630q0 = f3;
    }

    /* JADX INFO: renamed from: E */
    public Typeface m76823E() {
        Typeface typeface = this.f83642z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* JADX INFO: renamed from: E0 */
    public void m76824E0(float f3) {
        this.f83632r0 = f3;
    }

    /* JADX INFO: renamed from: F */
    public float m76825F() {
        return this.f83599b;
    }

    /* JADX INFO: renamed from: F0 */
    public void m76826F0(int i3) {
        if (i3 != this.f83628p0) {
            this.f83628p0 = i3;
            m76805j();
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: G */
    public float m76827G() {
        return this.f83605e;
    }

    /* JADX INFO: renamed from: G0 */
    public void m76828G0(TimeInterpolator timeInterpolator) {
        this.f83594X = timeInterpolator;
        m76846a0();
    }

    /* JADX INFO: renamed from: H */
    public int m76829H() {
        return this.f83634s0;
    }

    /* JADX INFO: renamed from: H0 */
    public void m76830H0(boolean z2) {
        this.f83580J = z2;
    }

    /* JADX INFO: renamed from: I */
    public int m76831I() {
        StaticLayout staticLayout = this.f83618k0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m76832I0(int[] iArr) {
        this.f83590T = iArr;
        if (!m76844V()) {
            return false;
        }
        m76846a0();
        return true;
    }

    /* JADX INFO: renamed from: J */
    public float m76833J() {
        return this.f83618k0.getSpacingAdd();
    }

    /* JADX INFO: renamed from: J0 */
    public void m76834J0(StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer) {
        if (this.f83636t0 != staticLayoutBuilderConfigurer) {
            this.f83636t0 = staticLayoutBuilderConfigurer;
            m76847b0(true);
        }
    }

    /* JADX INFO: renamed from: K */
    public float m76835K() {
        return this.f83618k0.getSpacingMultiplier();
    }

    /* JADX INFO: renamed from: K0 */
    public void m76836K0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f83577G, charSequence)) {
            this.f83577G = charSequence;
            this.f83578H = null;
            m76805j();
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: L */
    public int m76837L() {
        return this.f83628p0;
    }

    /* JADX INFO: renamed from: L0 */
    public void m76838L0(TimeInterpolator timeInterpolator) {
        this.f83595Y = timeInterpolator;
        m76846a0();
    }

    /* JADX INFO: renamed from: M0 */
    public void m76839M0(TextUtils.TruncateAt truncateAt) {
        this.f83576F = truncateAt;
        m76846a0();
    }

    /* JADX INFO: renamed from: N */
    public TimeInterpolator m76840N() {
        return this.f83594X;
    }

    /* JADX INFO: renamed from: N0 */
    public void m76841N0(Typeface typeface) {
        boolean zM76808m0 = m76808m0(typeface);
        boolean zM76814x0 = m76814x0(typeface);
        if (zM76808m0 || zM76814x0) {
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: O */
    public CharSequence m76842O() {
        return this.f83577G;
    }

    /* JADX INFO: renamed from: R */
    public TextUtils.TruncateAt m76843R() {
        return this.f83576F;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m76844V() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f83625o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f83623n) != null && colorStateList.isStateful());
    }

    /* JADX INFO: renamed from: Y */
    public void m76845Y(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f83641y;
            if (typeface != null) {
                this.f83640x = TypefaceUtils.m77368b(configuration, typeface);
            }
            Typeface typeface2 = this.f83572B;
            if (typeface2 != null) {
                this.f83571A = TypefaceUtils.m77368b(configuration, typeface2);
            }
            Typeface typeface3 = this.f83640x;
            if (typeface3 == null) {
                typeface3 = this.f83641y;
            }
            this.f83639w = typeface3;
            Typeface typeface4 = this.f83571A;
            if (typeface4 == null) {
                typeface4 = this.f83572B;
            }
            this.f83642z = typeface4;
            m76847b0(true);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m76846a0() {
        m76847b0(false);
    }

    /* JADX INFO: renamed from: b0 */
    public void m76847b0(boolean z2) {
        if ((this.f83597a.getHeight() <= 0 || this.f83597a.getWidth() <= 0) && !z2) {
            return;
        }
        m76795b(z2);
        m76796c();
    }

    /* JADX INFO: renamed from: d0 */
    public void m76848d0(ColorStateList colorStateList) {
        if (this.f83625o == colorStateList && this.f83623n == colorStateList) {
            return;
        }
        this.f83625o = colorStateList;
        this.f83623n = colorStateList;
        m76846a0();
    }

    /* JADX INFO: renamed from: e0 */
    public void m76849e0(int i3, int i4, int i5, int i6) {
        if (m76797c0(this.f83611h, i3, i4, i5, i6)) {
            return;
        }
        this.f83611h.set(i3, i4, i5, i6);
        this.f83591U = true;
    }

    /* JADX INFO: renamed from: f0 */
    public void m76850f0(Rect rect) {
        m76849e0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: g0 */
    public void m76851g0(int i3) {
        TextAppearance textAppearance = new TextAppearance(this.f83597a.getContext(), i3);
        if (textAppearance.m77359i() != null) {
            this.f83625o = textAppearance.m77359i();
        }
        if (textAppearance.m77360j() != 0.0f) {
            this.f83621m = textAppearance.m77360j();
        }
        ColorStateList colorStateList = textAppearance.f84090c;
        if (colorStateList != null) {
            this.f83602c0 = colorStateList;
        }
        this.f83598a0 = textAppearance.f84095h;
        this.f83600b0 = textAppearance.f84096i;
        this.f83596Z = textAppearance.f84097j;
        this.f83612h0 = textAppearance.f84099l;
        CancelableFontCallback cancelableFontCallback = this.f83575E;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m77332c();
        }
        this.f83575E = new CancelableFontCallback(new CancelableFontCallback.ApplyFont() { // from class: com.google.android.material.internal.CollapsingTextHelper.1
            @Override // com.google.android.material.resources.CancelableFontCallback.ApplyFont
            /* JADX INFO: renamed from: a */
            public void mo76876a(Typeface typeface) {
                CollapsingTextHelper.this.m76856l0(typeface);
            }
        }, textAppearance.m77355e());
        textAppearance.m77358h(this.f83597a.getContext(), this.f83575E);
        m76846a0();
    }

    /* JADX INFO: renamed from: i0 */
    public void m76852i0(ColorStateList colorStateList) {
        if (this.f83625o != colorStateList) {
            this.f83625o = colorStateList;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m76853j0(int i3) {
        if (this.f83617k != i3) {
            this.f83617k = i3;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m76854k0(float f3) {
        if (this.f83621m != f3) {
            this.f83621m = f3;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m76855l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f83578H == null || this.f83613i.width() <= 0.0f || this.f83613i.height() <= 0.0f) {
            return;
        }
        this.f83592V.setTextSize(this.f83585O);
        float f3 = this.f83637u;
        float f4 = this.f83638v;
        boolean z2 = this.f83581K && this.f83582L != null;
        float f5 = this.f83584N;
        if (f5 != 1.0f && !this.f83601c) {
            canvas.scale(f5, f5, f3, f4);
        }
        if (z2) {
            canvas.drawBitmap(this.f83582L, f3, f4, this.f83583M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!m76785O0() || (this.f83601c && this.f83599b <= this.f83605e)) {
            canvas.translate(f3, f4);
            this.f83618k0.draw(canvas);
        } else {
            m76807m(canvas, this.f83637u - this.f83618k0.getLineStart(0), f4);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: l0 */
    public void m76856l0(Typeface typeface) {
        if (m76808m0(typeface)) {
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public void m76857n0(int i3) {
        this.f83607f = i3;
    }

    /* JADX INFO: renamed from: o */
    public void m76858o(RectF rectF, int i3, int i4) {
        this.f83579I = m76800f(this.f83577G);
        rectF.left = Math.max(m76810s(i3, i4), this.f83611h.left);
        rectF.top = this.f83611h.top;
        rectF.right = Math.min(m76812t(rectF, i3, i4), this.f83611h.right);
        rectF.bottom = this.f83611h.top + m76864r();
    }

    /* JADX INFO: renamed from: o0 */
    public void m76859o0(int i3, int i4, int i5, int i6) {
        if (m76797c0(this.f83609g, i3, i4, i5, i6)) {
            return;
        }
        this.f83609g.set(i3, i4, i5, i6);
        this.f83591U = true;
    }

    /* JADX INFO: renamed from: p */
    public ColorStateList m76860p() {
        return this.f83625o;
    }

    /* JADX INFO: renamed from: p0 */
    public void m76861p0(Rect rect) {
        m76859o0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: q */
    public int m76862q() {
        return this.f83617k;
    }

    /* JADX INFO: renamed from: q0 */
    public void m76863q0(float f3) {
        if (this.f83614i0 != f3) {
            this.f83614i0 = f3;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: r */
    public float m76864r() {
        m76786P(this.f83593W);
        return -this.f83593W.ascent();
    }

    /* JADX INFO: renamed from: r0 */
    public void m76865r0(int i3) {
        TextAppearance textAppearance = new TextAppearance(this.f83597a.getContext(), i3);
        if (textAppearance.m77359i() != null) {
            this.f83623n = textAppearance.m77359i();
        }
        if (textAppearance.m77360j() != 0.0f) {
            this.f83619l = textAppearance.m77360j();
        }
        ColorStateList colorStateList = textAppearance.f84090c;
        if (colorStateList != null) {
            this.f83610g0 = colorStateList;
        }
        this.f83606e0 = textAppearance.f84095h;
        this.f83608f0 = textAppearance.f84096i;
        this.f83604d0 = textAppearance.f84097j;
        this.f83614i0 = textAppearance.f84099l;
        CancelableFontCallback cancelableFontCallback = this.f83574D;
        if (cancelableFontCallback != null) {
            cancelableFontCallback.m77332c();
        }
        this.f83574D = new CancelableFontCallback(new CancelableFontCallback.ApplyFont() { // from class: com.google.android.material.internal.CollapsingTextHelper.2
            @Override // com.google.android.material.resources.CancelableFontCallback.ApplyFont
            /* JADX INFO: renamed from: a */
            public void mo76876a(Typeface typeface) {
                CollapsingTextHelper.this.m76872w0(typeface);
            }
        }, textAppearance.m77355e());
        textAppearance.m77358h(this.f83597a.getContext(), this.f83574D);
        m76846a0();
    }

    /* JADX INFO: renamed from: t0 */
    public void m76866t0(ColorStateList colorStateList) {
        if (this.f83623n != colorStateList) {
            this.f83623n = colorStateList;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: u */
    public float m76867u() {
        return this.f83621m;
    }

    /* JADX INFO: renamed from: u0 */
    public void m76868u0(int i3) {
        if (this.f83615j != i3) {
            this.f83615j = i3;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: v */
    public Typeface m76869v() {
        Typeface typeface = this.f83639w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* JADX INFO: renamed from: v0 */
    public void m76870v0(float f3) {
        if (this.f83619l != f3) {
            this.f83619l = f3;
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: w */
    public int m76871w() {
        return m76813x(this.f83625o);
    }

    /* JADX INFO: renamed from: w0 */
    public void m76872w0(Typeface typeface) {
        if (m76814x0(typeface)) {
            m76846a0();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m76873y0(float f3) {
        float fM27401a = MathUtils.m27401a(f3, 0.0f, 1.0f);
        if (fM27401a != this.f83599b) {
            this.f83599b = fM27401a;
            m76796c();
        }
    }

    /* JADX INFO: renamed from: z */
    public int m76874z() {
        return this.f83627p;
    }

    /* JADX INFO: renamed from: z0 */
    public void m76875z0(boolean z2) {
        this.f83601c = z2;
    }
}

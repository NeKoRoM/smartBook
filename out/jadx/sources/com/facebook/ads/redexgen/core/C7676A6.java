package com.facebook.ads.redexgen.core;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.A6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7676A6 extends AbstractC8883U6 {
    public static byte[] A0k;
    public static String[] A0l = {"uilIZmuHzpP0N9Y8quer6Kb2u", "9UUD4l8CpJqeXgkdEQyriIYmJbPiqOP7", "EZE4mnuFogdbCIqsVVCLHtYnmK0aZj", "syebs7ncPc1rj4O1rMWtVdBIydy8e5", "8mpGklwdfsm8yo", "l0wQPHeYLTHnG4", "V5rJxyMt8frjvUGIYtzHbFROecFIJypl", "I99F1f62ejGluaFUQtWt4OKUQ"};
    public static final int A0m;
    public static final int A0n;
    public static final int A0o;
    public static final int A0p;
    public static final int A0q;
    public static final int A0r;
    public static final int A0s;
    public static final int A0t;
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Handler A08;
    public InputMethodManager A09;
    public LinearLayout A0A;
    public LinearLayout A0B;
    public TextView A0C;
    public C71551O A0D;
    public C8489Nj A0E;
    public C8490Nk A0F;
    public C8937Uy A0G;
    public C8581PD A0H;
    public EnumC8684Qs A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public final AbstractC71130h A0T;
    public final C9237Zs A0U;
    public final C8216JF A0V;
    public final FullScreenAdToolbar A0W;
    public final InterfaceC8634Q4 A0X;
    public final C8827TC A0Y;
    public final C8822T7 A0Z;
    public final C76379S A0a;
    public final AbstractC8799Sj A0b;
    public final AbstractC8797Sh A0c;
    public final AbstractC8793Sd A0d;
    public final AbstractC8741Rn A0e;
    public final AbstractC8701R9 A0f;
    public final AbstractC8700R8 A0g;
    public final C8503Nx A0h;
    public final C8449N5 A0i;
    public final Runnable A0j;

    public static String A0J(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0k, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0V() {
        byte[] bArr = {-15, -6, -9, -15, -7, -19, 1, -3, 3, 0, -15, -13, -70, -72, -57, -91, -76, -54, -101, -72, -68, -70, -69, -57, -38, -33, -31, -26, -27, -48, -34, -42, -27, -39, -32, -43, -42, -44, -58, -45, -60, -51, -54, -60, -52, -64, -57, -54, -51, -43, -58, -45, -58, -59, 45, Ascii.f52492US, 36, Ascii.SUB, 37, 45, -63};
        String[] strArr = A0l;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[4] = "nVqp18ph7ekHb6";
        strArr2[5] = "wg1nH4uIQgdKmM";
        A0k = bArr;
    }

    static {
        A0V();
        A0m = (int) (AbstractC8345LP.A02 * 4.0f);
        A0n = (int) (AbstractC8345LP.A02 * 8.0f);
        A0o = AbstractC72442p.A01(-1, 77);
        A0s = (int) (AbstractC8345LP.A02 * 26.0f);
        A0t = (int) (AbstractC8345LP.A02 * 12.0f);
        A0q = (int) (AbstractC8345LP.A02 * 12.0f);
        A0r = (int) (AbstractC8345LP.A02 * 44.0f);
        A0p = (int) (AbstractC8345LP.A02 * 8.0f);
    }

    public C7676A6(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, FullScreenAdToolbar fullScreenAdToolbar, AbstractC9379cD abstractC9379cD, C74786f c74786f, InterfaceC8453N9 interfaceC8453N9, int i3, InterfaceC8409MR interfaceC8409MR, C8216JF c8216jf, int i4, boolean z2, boolean z3, InterfaceC8634Q4 interfaceC8634Q4) {
        C71551O c71551oA00;
        super(c9237Zs, interfaceC8453N9, interfaceC8208J7, abstractC9379cD, i3, z2, z3, interfaceC8409MR);
        this.A03 = 0;
        this.A0J = false;
        this.A0Q = false;
        this.A0N = false;
        this.A0P = false;
        this.A0O = false;
        this.A0M = false;
        this.A07 = 0;
        this.A02 = 0;
        this.A0j = new RunnableC8629Pz(this);
        this.A0L = false;
        this.A0S = false;
        this.A01 = 0.0f;
        this.A0f = new C7706Aa(this);
        this.A0e = new C7699AT(this);
        this.A0d = new C7684AE(this);
        this.A0g = new C7679A9(this);
        this.A0b = new C7678A8(this);
        this.A0c = new C7677A7(this);
        this.A0W = fullScreenAdToolbar;
        this.A08 = new Handler(Looper.getMainLooper());
        this.A09 = (InputMethodManager) c9237Zs.getSystemService(A0J(24, 12, 58));
        this.A0T = C71140i.A01(c9237Zs, interfaceC8208J7, abstractC9379cD.A1U(), AbstractC8325L5.A00(abstractC9379cD.A1P().A0G().A05()), new HashMap(), false, true, abstractC9379cD.A1Q());
        this.A0U = c9237Zs;
        this.A0V = c8216jf;
        this.A0h = new C8503Nx(this.A0U, this.A0V);
        this.A0i = new C8449N5(this.A0U);
        this.A0X = interfaceC8634Q4;
        if (i4 == 1) {
            c71551oA00 = super.A05.A1O().A01();
        } else {
            c71551oA00 = super.A05.A1O().A00();
        }
        this.A0D = c71551oA00;
        this.A0Z = new C8822T7(this.A0U);
        this.A0Z.getEventBus().A03(this.A0f, this.A0e, this.A0d, this.A0g, this.A0b, this.A0c);
        this.A0a = new C76379S(c9237Zs, interfaceC8208J7, this.A0Z, abstractC9379cD.A1U());
        A0S();
        this.A0Z.setVideoURI(c74786f.A0S(super.A05.A1P().A0E().A08()));
        A0P();
        A0M();
        A0L();
        AbstractC8543Ob.A00(this.A0U, this, abstractC9379cD.A1P().A0E().A07());
        setupLayoutConfiguration(false);
        A0R();
        A0Q();
        postDelayed(new C8872Tv(this), 1000L);
        if (C8187Im.A1p(this.A0U)) {
            this.A0U.A0A().AHO(this.A0Z, super.A05.A1U(), true);
        }
        if (C8187Im.A1q(this.A0U)) {
            this.A0Y = new C8827TC(this.A0U, interfaceC8208J7, this.A0Z, super.A05.A1U(), this.A0a, null);
        } else {
            this.A0Y = null;
        }
        A0W(abstractC9379cD.A1P());
    }

    public static /* synthetic */ float A03(C7676A6 c7676a6, float f3) {
        float f4 = c7676a6.A01 + f3;
        c7676a6.A01 = f4;
        return f4;
    }

    public static /* synthetic */ int A05(C7676A6 c7676a6) {
        int i3 = c7676a6.A02;
        c7676a6.A02 = i3 + 1;
        return i3;
    }

    public static /* synthetic */ int A07(C7676A6 c7676a6) {
        int i3 = c7676a6.A07;
        c7676a6.A07 = i3 + 1;
        return i3;
    }

    private void A0K() {
        AbstractC8385M3.A0J(this.A0B);
        this.A0B = new LinearLayout(this.A0U);
        AbstractC8385M3.A0R(this.A0B, this.A0U);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.A0J ? this.A04 / 4 : this.A04 / 5);
        layoutParams.addRule(12);
        this.A0B.setLayoutParams(layoutParams);
        addView(this.A0B, 2);
    }

    private void A0L() {
        this.A0i.A06(-1, A0o);
        this.A0i.setPadding(A0t, A0t, A0t, A0t);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0s);
        layoutParams.addRule(12);
        addView(this.A0i, layoutParams);
    }

    private void A0M() {
        this.A0h.setPadding(A0q, A0q, A0q, A0q);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0r, A0r);
        layoutParams.setMargins(0, AbstractC8408MQ.A00, A0p, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        ViewGroup.LayoutParams videoViewParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A0Z, videoViewParams);
        addView(this.A0h, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0N() {
        if (super.A05.A17() && this.A0L) {
            this.A0L = false;
            A0f(A0J(36, 18, 42));
        }
    }

    private void A0O() {
        if (super.A05.A17() && this.A0L) {
            this.A0L = false;
            Map<String, String> mapA05 = new C8514O8().A03(null).A02(null).A05();
            mapA05.put(A0J(0, 12, 87), A0J(36, 18, 42));
            super.A07.A9w(super.A05.A1U(), mapA05);
        }
    }

    private void A0P() {
        postDelayed(new C8874Tx(this), C8187Im.A0N(this.A0U));
    }

    private void A0Q() {
        AbstractC8385M3.A0J(this.A0A);
        this.A0A = new LinearLayout(this.A0U);
        this.A0A.setOrientation(1);
        AbstractC8385M3.A0K(this.A0A);
        A0T();
        this.A0A.setBackgroundColor(-1);
        addView(this.A0A);
    }

    private void A0R() {
        View view = this.A0Z;
        if (super.A05.A17()) {
            view.setOnClickListener(new ViewOnClickListenerC8631Q1(this));
        }
        AbstractC8385M3.A0J(view);
        AbstractC8385M3.A0K(view);
        RelativeLayout.LayoutParams mediaLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
        mediaLayoutParams.addRule(15);
        addView(view, 1, mediaLayoutParams);
        this.A0C = new TextView(this.A0U);
        View mMediaView = this.A0C;
        AbstractC8385M3.A0K(mMediaView);
        this.A0C.setGravity(17);
        this.A0C.setTextColor(getColors().A05(true));
        this.A0C.setEllipsize(TextUtils.TruncateAt.END);
        this.A0C.setMaxLines(2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(A0n, A0n / 2, A0n, A0s);
        View mMediaView2 = this.A0C;
        addView(mMediaView2, layoutParams);
        View mMediaView3 = this.A0C;
        AbstractC8385M3.A0K(mMediaView3);
        this.A0H = new C8581PD(this.A0U, super.A05, super.A07, super.A0A, super.A0C, super.A09, getColors(), new C8877U0(this));
        View mMediaView4 = this.A0H;
        AbstractC8385M3.A0G(1001, mMediaView4);
        View mMediaView5 = this.A0H;
        addView(mMediaView5);
        A0U();
        A0K();
        if (C8187Im.A12(this.A0U)) {
            this.A0B.setOnClickListener(new ViewOnClickListenerC8623Pt(this));
            View mMediaView6 = this.A0W;
            if (mMediaView6 != null) {
                this.A0W.setCTAClickListener(new ViewOnClickListenerC8624Pu(this));
            }
        }
    }

    private void A0S() {
        this.A0Z.A0c(this.A0i);
        this.A0Z.A0c(this.A0h);
        if (!TextUtils.isEmpty(super.A05.A1P().A0E().A07())) {
            C75197V c75197v = new C75197V(this.A0U);
            this.A0Z.A0c(c75197v);
            c75197v.setImage(super.A05.A1P().A0E().A07());
        }
        this.A0Z.A0c(new C75127L(this.A0U));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0T() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.A05);
        if (this.A0K) {
            layoutParams.setMargins(0, this.A05 / 5, 0, 0);
            layoutParams.addRule(12);
            this.A0A.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, this.A05 + 1, 0, 0);
        }
        LinearLayout linearLayout = this.A0A;
        String[] strArr = A0l;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A0l[1] = "4k5LHuHIhnjzZvLx7p7MkTP5YYpiYy7M";
        linearLayout.setTranslationY(0.0f);
        this.A0A.setLayoutParams(layoutParams);
    }

    private void A0U() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, this.A0J ? this.A04 / 4 : this.A04 / 5);
        layoutParams.addRule(14);
        layoutParams.addRule(2, this.A0C.getId());
        layoutParams.setMargins(0, 0, 0, 0);
        this.A0H.setLayoutParams(layoutParams);
    }

    private void A0W(C71461F c71461f) {
        double dA00 = AbstractC8547Of.A00(c71461f);
        String strA07 = c71461f.A0F().A07();
        if (strA07 == null || strA07.trim().length() == 0) {
            AbstractC8385M3.A0N(this.A0B, 8);
            if (C8187Im.A12(this.A0U)) {
                this.A0B.setClickable(false);
            }
        } else {
            this.A0C.setText(strA07);
            if (C8187Im.A12(this.A0U)) {
                this.A0B.setClickable(true);
            }
        }
        if (dA00 > 0.0d) {
            this.A03 = (int) (((double) this.A06) / dA00);
        }
        this.A03 = this.A0J ? this.A04 : this.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0d(C76339O c76339o) {
        if (this.A0Z.getState() == EnumC8735Rh.A02 && C8187Im.A1U(this.A0U)) {
            postDelayed(new C8873Tw(this, c76339o), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0e(String str) {
        C8937Uy c8937Uy;
        AbstractC8385M3.A0J(this.A0G);
        C8876Tz c8876Tz = new C8876Tz(this);
        if (this.A0U.A0D() == null) {
            this.A0U.A0E().A93();
        }
        boolean zA02 = AbstractC8188In.A02(this.A0U);
        if (A0l[6].charAt(12) != 'v') {
            throw new RuntimeException();
        }
        String[] strArr = A0l;
        strArr[4] = "Q7cFr2gPd7sCHl";
        strArr[5] = "KP59UR8sut1qsy";
        if (zA02 || this.A0U.A0D() == null) {
            c8937Uy = new C8937Uy(this.A0U, c8876Tz);
        } else {
            c8937Uy = new C8937Uy(this.A0U, this.A0U.A0D(), c8876Tz);
        }
        this.A0G = c8937Uy;
        this.A0G.setOnTouchListener(new ViewOnTouchListenerC8625Pv(this));
        setUpBrowserControls(this.A0G);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 0.9f;
        this.A0A.addView(this.A0G, layoutParams);
        this.A0G.loadUrl(str);
    }

    private void A0f(String str) {
        Map<String, String> mapA05 = new C8514O8().A03(null).A02(null).A05();
        mapA05.put(A0J(0, 12, 87), str);
        this.A0V.A04(EnumC8215JE.A0J, mapA05);
        super.A0A.A4P(super.A05.A0Y());
        super.A07.AA9(super.A05.A1U(), mapA05);
        if (C8187Im.A2J(this.A0U)) {
            HashMap map = new HashMap();
            map.put(AbstractC9414cm.A03, Boolean.TRUE.toString());
            map.put(AbstractC9414cm.A04, Boolean.TRUE.toString());
            map.put(AbstractC9414cm.A05, Boolean.TRUE.toString());
            super.A07.AAI(super.A05.A1U(), map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0g(String str) {
        if (super.A05.A1M() > 0) {
            if (super.A05.A1b()) {
                boolean z2 = this.A0M;
                if (A0l[1].charAt(27) != 'i') {
                    throw new RuntimeException();
                }
                String[] strArr = A0l;
                strArr[4] = "wgFga5xemtqUSQ";
                strArr[5] = "c72BHAWejdxIIo";
                if (z2) {
                    return;
                }
            }
            this.A0M = true;
            A0f(str);
            return;
        }
        boolean zA16 = super.A05.A16();
        if (A0l[1].charAt(27) == 'i') {
            String[] strArr2 = A0l;
            strArr2[4] = "tZ3pnOdiXKjC0M";
            strArr2[5] = "WpWfv8IGy682Ke";
            if (!zA16) {
                return;
            }
        } else if (!zA16) {
            return;
        }
        A0N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0h(boolean z2) {
        this.A0K = z2;
        ObjectAnimator browserTransAnim = null;
        if (z2) {
            this.A02 = 0;
            this.A07 = 0;
            this.A0N = false;
            this.A0O = false;
            this.A0P = false;
            this.A0M = false;
        } else {
            Handler handler = this.A08;
            String[] strArr = A0l;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[2] = "oSgdFQK8N6jMCdYHFrH2lNgRRSqq6R";
            strArr2[3] = "578emeYNAgGRKMd25cCRfBfCVjWlDp";
            handler.removeCallbacksAndMessages(null);
        }
        String strA0J = A0J(60, 1, 17);
        if (z2) {
            browserTransAnim = ObjectAnimator.ofFloat(this.A0H, strA0J, this.A0H.getY(), this.A05 / 5);
        }
        LinearLayout linearLayout = this.A0A;
        float y2 = this.A0A.getY();
        int i3 = this.A05;
        if (z2) {
            i3 /= 5;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, strA0J, y2, i3);
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.A0Z, strA0J, this.A0Z.getY(), 0.0f);
        objectAnimatorOfFloat2.setDuration(500L);
        int height = this.A0Z.getHeight();
        int i4 = this.A05;
        if (z2) {
            i4 /= 5;
        }
        ValueAnimator duration = ValueAnimator.ofInt(height, i4).setDuration(500L);
        duration.addUpdateListener(new C8627Px(this));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, duration);
        if (browserTransAnim != null) {
            browserTransAnim.setDuration(500L);
            animatorSet.playTogether(browserTransAnim);
        }
        animatorSet.addListener(new C8628Py(this, z2));
        animatorSet.start();
    }

    private void A0i(boolean z2) {
        RelativeLayout.LayoutParams layoutParams;
        setupLayoutConfiguration(z2);
        AbstractC8385M3.A0J(this.A0Z);
        if (this.A0K) {
            layoutParams = new RelativeLayout.LayoutParams(-1, this.A05 / 5);
            layoutParams.addRule(14);
            layoutParams.addRule(10);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            A0Q();
        }
        this.A0Z.setTranslationY(0.0f);
        addView(this.A0Z, 1, layoutParams);
        A0K();
        A0U();
    }

    private final boolean A0j() {
        return this.A0K;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A0z() {
        A0O();
        if (C8187Im.A1p(this.A0U)) {
            this.A0U.A0A().AHC(this.A0Z);
        }
        if (this.A0Y != null) {
            C8827TC c8827tc = this.A0Y;
            if (A0l[6].charAt(12) != 'v') {
                throw new RuntimeException();
            }
            A0l[6] = "qZF2LURQ0N2avpQsVigAjVMCIAfnIk4T";
            c8827tc.A05();
        }
        if (this.A0Z != null) {
            this.A0Z.getEventBus().A04(this.A0f, this.A0e, this.A0d, this.A0g, this.A0b, this.A0c);
            AbstractC8385M3.A0H(this.A0Z);
            this.A0Z.A0V();
        }
        this.A0a.A0o();
        AbstractC8385M3.A0b(this.A0Z, this.A0i, this.A0h);
        super.A0C.A0V();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A11() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A12() {
        this.A0Z.setVolume(super.A05.A1P().A0E().A09() ? 0.0f : 1.0f);
        this.A0Z.A0b(EnumC8684Qs.A02, 20);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A13(boolean z2) {
        if (this.A0Z.A0j()) {
            return;
        }
        this.A0I = this.A0Z.getVideoStartReason();
        this.A0R = z2;
        this.A0Z.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A14(boolean z2) {
        if (this.A0Z.getState() != EnumC8735Rh.A06) {
            EnumC8684Qs enumC8684Qs = this.A0I;
            String[] strArr = A0l;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[4] = "XPxqC5lbhdZAQT";
            strArr2[5] = "OGUEg1S7IFb9ga";
            if (enumC8684Qs != null) {
                if (!this.A0R || z2) {
                    this.A0Z.A0b(this.A0I, 19);
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final boolean A15() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final boolean A16() {
        return false;
    }

    public C71551O getColors() {
        return this.A0D;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public C8633Q3 getFullScreenAdStyle() {
        return new C8633Q3(true, C8633Q3.A06, super.A05.A1O().A01(), ViewOnClickListenerC8921Ui.A08(super.A05), super.A05.A1O().A01().A07(true), super.A05.A1P().A0E().A07());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public C8377Lv getTouchDataRecorder() {
        return super.A09;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A0i(A0j());
        setupLayoutConfiguration(A0j());
        A0T();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            A14(false);
        } else {
            A13(false);
        }
    }

    private void setUpBrowserControls(C8937Uy c8937Uy) {
        AbstractC8385M3.A0J(this.A0E);
        this.A0E = new C8489Nj(this.A0U, c8937Uy);
        c8937Uy.setBrowserNavigationListener(this.A0E.getBrowserNavigationListener());
        AbstractC8385M3.A0K(this.A0E);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 0.1f;
        this.A0E.setListener(new C8875Ty(this));
        this.A0E.setOnTouchListener(new ViewOnTouchListenerC8626Pw(this));
        this.A0A.addView(this.A0E, layoutParams);
        AbstractC8385M3.A0J(this.A0F);
        this.A0F = new C8490Nk(this.A0U, null, R.attr.progressBarStyleHorizontal);
        this.A0A.addView(this.A0F, new LinearLayout.LayoutParams(-1, A0m));
    }

    private void setupLayoutConfiguration(boolean z2) {
        this.A0J = getResources().getConfiguration().orientation == 2;
        this.A0K = z2;
        this.A04 = Resources.getSystem().getDisplayMetrics().heightPixels;
        this.A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
        Point point = new Point();
        WindowManager windowManager = (WindowManager) this.A0U.getSystemService(A0J(54, 6, 127));
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics windowMetrics = windowManager.getCurrentWindowMetrics();
                point.y = windowMetrics.getBounds().bottom - windowMetrics.getBounds().top;
            } else {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (Build.VERSION.SDK_INT >= 17) {
                    defaultDisplay.getRealSize(point);
                } else {
                    try {
                        Integer num = (Integer) Display.class.getMethod(A0J(12, 12, 28), new Class[0]).invoke(defaultDisplay, new Object[0]);
                        point.y = num != null ? num.intValue() : 0;
                    } catch (Exception unused) {
                    }
                }
            }
        }
        this.A05 = point.y > 0 ? point.y : this.A04;
        this.A03 = this.A04;
    }
}

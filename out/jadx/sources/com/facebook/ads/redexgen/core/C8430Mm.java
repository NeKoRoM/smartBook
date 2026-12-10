package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8430Mm extends FrameLayout {
    public static byte[] A0C;
    public static String[] A0D = {"EYRP1PEEhxzmFZofVXiCCrEXWQs6qPAa", "IPRTBS", "NsAYUXCCkxBbK0XyUhCt1xHChz5fZfMK", "fEJJ0", "6651Qynk9CVpAvzNTMvYSQKVDYa6iazW", "nD7S5n7VHEDKGeK1PzI1a27Vk58dSaaa", "vFV0GS7SjmRPmH7mLZ5yrXn6gSrRknN8", "LPfldR2r"};
    public static final int A0E;
    public boolean A00;
    public final C9384cI A01;
    public final C9237Zs A02;
    public final InterfaceC8208J7 A03;
    public final C8216JF A04;
    public final C8377Lv A05;
    public final C8963VO A06;
    public final AbstractC8424Mg A07;
    public final AbstractC8737Rj A08;
    public final C8738Rk A09;
    public final String A0A;
    public final WeakReference<InterfaceC8429Ml> A0B;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C8430Mm(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, WeakReference<InterfaceC8429Ml> weakReference, int i3, int i4, int i5, int i6, C9384cI c9384cI, String str) {
        super(c9237Zs);
        this.A05 = new C8377Lv();
        this.A02 = c9237Zs;
        this.A03 = interfaceC8208J7;
        this.A01 = c9384cI;
        this.A0B = weakReference;
        this.A0A = str;
        AbstractC9379cD abstractC9379cDA0C = this.A01.A0C();
        if (abstractC9379cDA0C == null) {
            throw new IllegalStateException(A09(0, 32, 86));
        }
        AbstractC8385M3.A0M(this, -1);
        this.A04 = new C8216JF(this.A01.A6r(), this.A03);
        this.A08 = A06();
        this.A09 = A07(i3, i6, i4, i5);
        LinearLayout linearLayout = new LinearLayout(c9237Zs);
        linearLayout.setOrientation(1);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        this.A07 = A04(c74786f);
        if (this.A07 != null) {
            linearLayout.addView(this.A07, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        this.A06 = A02(abstractC9379cDA0C);
        linearLayout.addView(this.A06, new LinearLayout.LayoutParams(-1, -2));
    }

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = (byte) ((bArrCopyOfRange[i6] - i5) - 99);
            if (A0D[6].charAt(17) == 'I') {
                throw new RuntimeException();
            }
            A0D[6] = "HyV3wef6DGt1nbLL1fRSvAmBe6VeBas4";
            bArrCopyOfRange[i6] = b3;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0F() {
        A0C = new byte[]{-6, Ascii.f52484GS, -39, Ascii.f52484GS, Ascii.SUB, 45, Ascii.SUB, -39, Ascii.ESC, 46, 39, Ascii.f52484GS, 37, Ascii.f52488RS, -39, 34, 44, -39, Ascii.f52483FS, Ascii.SUB, 39, 39, 40, 45, -39, Ascii.ESC, Ascii.f52488RS, -39, 39, 46, 37, 37, 52, 64, 62, -1, 55, 50, 52, 54, 51, 64, 64, 60, -1, 50, 53, 68, -1, 51, 50, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 54, 67, -1, 52, 61, 58, 52, 60, 54, 53};
    }

    static {
        A0F();
        A0E = (int) (AbstractC8345LP.A02 * 40.0f);
    }

    private C8963VO A02(AbstractC9379cD abstractC9379cD) {
        C71551O c71551oA00;
        C71461F c71461fA1P = abstractC9379cD.A1P();
        C7783Br c7783Br = new C7783Br(this);
        if (getOrientation() == 1) {
            c71551oA00 = abstractC9379cD.A1O().A01();
        } else {
            C71421B c71421bA1O = abstractC9379cD.A1O();
            String[] strArr = A0D;
            if (strArr[1].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0D[7] = "bY8FFe1Y";
            c71551oA00 = c71421bA1O.A00();
        }
        C8963VO c8963vo = new C8963VO(this.A02, A0E, c71551oA00, c71461fA1P.A0G().A06(), A09(32, 31, InterfaceC13347c3.d.b.f99517h), this.A03, c7783Br, this.A09, this.A05, abstractC9379cD.A1Q());
        c8963vo.setInfo(c71461fA1P.A0F(), c71461fA1P.A0G(), this.A01.A6r(), abstractC9379cD.A1S().A01(), null, null);
        if (C8187Im.A1G(this.A02)) {
            c8963vo.A0C();
        }
        return c8963vo;
    }

    private AbstractC8424Mg A04(C74786f c74786f) {
        ViewOnClickListenerC8427Mj viewOnClickListenerC8427Mj = new ViewOnClickListenerC8427Mj(this);
        String strA0b = this.A01.A0b();
        if (A0H(c74786f, this.A01) && strA0b != null) {
            C8958VJ c8958vj = new C8958VJ(this.A02, this.A03, c74786f, this.A04, viewOnClickListenerC8427Mj);
            String strA6r = this.A01.A6r();
            String videoUrl = this.A01.A0E() != null ? this.A01.A0E().getUrl() : null;
            C8958VJ videoView = c8958vj.A0F(strA6r, strA0b, videoUrl, this.A01.A0O(), this.A01.A0N());
            if (C8187Im.A1K(this.A02)) {
                setViewAsCTA(videoView);
            }
            return videoView;
        }
        C8231JU c8231juA0E = this.A01.A0E();
        if (c8231juA0E == null) {
            return null;
        }
        C8961VM c8961vmA0F = new C8961VM(this.A02, viewOnClickListenerC8427Mj).A0F(c8231juA0E.getUrl());
        if (C8187Im.A1I(this.A02)) {
            setViewAsCTA(c8961vmA0F);
        }
        return c8961vmA0F;
    }

    private C8957VI A06() {
        return new C8957VI(this);
    }

    private C8738Rk A07(int i3, int i4, int i5, int i6) {
        C8738Rk c8738Rk = new C8738Rk(this, i3, i4, true, new WeakReference(this.A08), this.A02);
        c8738Rk.A0W(i5);
        c8738Rk.A0X(i6);
        return c8738Rk;
    }

    private void A0C() {
        String strA0J = this.A01.A0J();
        if (!TextUtils.isEmpty(strA0J)) {
            C8322L2 c8322l2 = new C8322L2();
            C9237Zs c9237Zs = this.A02;
            Uri uriA00 = AbstractC8325L5.A00(strA0J);
            String adChoicesLinkUrl = this.A01.A6r();
            C8322L2.A0M(c8322l2, c9237Zs, uriA00, adChoicesLinkUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D() {
        this.A04.A04(EnumC8215JE.A0A, null);
        if (!AbstractC72222T.A00(this.A02.A01()).A0O(this.A02, false)) {
            A0C();
            return;
        }
        AbstractC8458NE abstractC8458NEA01 = AbstractC8459NF.A01(this.A02, this.A03, this.A01.A6r(), this);
        if (abstractC8458NEA01 == null) {
            A0C();
            return;
        }
        AbstractC8385M3.A0T(this);
        addView(abstractC8458NEA01, new FrameLayout.LayoutParams(-1, -1));
        abstractC8458NEA01.A0K();
    }

    private void A0E() {
        if (getVisibility() == 0 && this.A00 && hasWindowFocus()) {
            this.A09.A0U();
        } else {
            this.A09.A0V();
        }
    }

    public static boolean A0H(C74786f c74786f, C9384cI c9384cI) {
        String strA0b = c9384cI.A0b();
        if (TextUtils.isEmpty(strA0b) || Build.VERSION.SDK_INT < 14) {
            return false;
        }
        String videoUrl = c74786f.A0S(strA0b);
        return !TextUtils.isEmpty(videoUrl);
    }

    public final void A0I() {
        if (this.A07 != null) {
            this.A07.A0A();
        }
        if (this.A09 != null) {
            this.A09.A0V();
        }
        AbstractC8385M3.A0J(this);
    }

    public final void A0J() {
        if (this.A07 != null) {
            AbstractC8424Mg abstractC8424Mg = this.A07;
            if (A0D[2].charAt(13) == 'c') {
                throw new RuntimeException();
            }
            String[] strArr = A0D;
            strArr[0] = "hgkEcT5pEsAUKYMkvVnojxGMD5WCOUSh";
            strArr[5] = "qBRuzdoZQfMYUt1SZmDdshQz8Ndd8EXP";
            abstractC8424Mg.A0B();
        }
    }

    private int getOrientation() {
        Activity activity = this.A02.A0D();
        if (activity != null) {
            return activity.getResources().getConfiguration().orientation;
        }
        return 1;
    }

    public C8738Rk getViewabilityChecker() {
        return this.A09;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A00 = true;
        A0E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00 = false;
        A0E();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A05.A06(this.A02, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        A0E();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        A0E();
    }

    private void setViewAsCTA(View view) {
        view.setOnClickListener(new ViewOnClickListenerC8428Mk(this));
    }
}

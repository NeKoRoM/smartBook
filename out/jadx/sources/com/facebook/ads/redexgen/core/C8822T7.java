package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.T7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8822T7 extends RelativeLayout implements InterfaceC8736Ri, InterfaceC8676Qk {
    public static byte[] A0E;
    public static String[] A0F = {"3L6CoO6YtrcW", "MjcsiBOYcGfrGyZBxeZgAjKXsDYhFJK", "NbVxNqWnj3", "Ob7MM92eIAC3XgmL", "XSQst8sM3v9Waw60ED5t21eOsn1IQUtw", "wvdS5a619fbySZdqvbmzcB7w", "WLvo7626w9dzVwCTBg7InBeeg1a7HKE3", "kYDrs41aRZaYTR0SA8npQuCfjZz7Tio6"};
    public static final C8798Si A0G;
    public static final C8789SZ A0H;
    public static final C8734Rg A0I;
    public static final C8692R0 A0J;
    public static final C8691Qz A0K;
    public static final C8688Qw A0L;
    public static final C8656QQ A0M;
    public static final C8655QP A0N;
    public int A00;
    public C8216JF A01;
    public C8681Qp A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final Handler A07;
    public final Handler A08;
    public final View.OnTouchListener A09;
    public final C9237Zs A0A;
    public final C76058w<AbstractC76068x, C76048v> A0B;
    public final List<InterfaceC8685Qt> A0C;
    public final InterfaceC8733Rf A0D;

    public static String A0F(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0F;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[6] = "HxnswxUpcuHv1wuLD4berTHtADZcXTin";
            strArr2[4] = "I3xDTi7RY5fAtwEllKfD6KKH3DCBcY9z";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 57);
            i6++;
        }
    }

    public static void A0I() {
        A0E = new byte[]{93, -80, -94, -96, 93, -79, -84, -79, -98, -87, 93, -76, -98, -79, -96, -91, 93, -79, -90, -86, -94, 125, -81, -84, -84, -97, -88, -82, -90, -77, 90, -101, -82, 90};
    }

    static {
        A0I();
        A0I = new C8734Rg();
        A0G = new C8798Si();
        A0J = new C8692R0();
        A0K = new C8691Qz();
        A0H = new C8789SZ();
        A0L = new C8688Qw();
        A0N = new C8655QP();
        A0M = new C8656QQ();
    }

    public C8822T7(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C76058w<>();
        this.A05 = true;
        this.A00 = 200;
        this.A09 = new ViewOnTouchListenerC8675Qj(this);
        this.A0A = c9237Zs;
        if (A0S(c9237Zs)) {
            this.A0D = new TextureViewSurfaceTextureListenerC8353LX(c9237Zs);
        } else {
            this.A0D = new TextureViewSurfaceTextureListenerC8352LW(c9237Zs);
        }
        A0G();
    }

    public C8822T7(C9237Zs c9237Zs, AttributeSet attributeSet) {
        super(c9237Zs, attributeSet);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C76058w<>();
        this.A05 = true;
        this.A00 = 200;
        this.A09 = new ViewOnTouchListenerC8675Qj(this);
        this.A0A = c9237Zs;
        if (A0S(c9237Zs)) {
            this.A0D = new TextureViewSurfaceTextureListenerC8353LX(c9237Zs, attributeSet);
        } else {
            this.A0D = new TextureViewSurfaceTextureListenerC8352LW(c9237Zs, attributeSet);
        }
        A0G();
    }

    public C8822T7(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        this.A0C = new ArrayList();
        this.A07 = new Handler();
        this.A08 = new Handler();
        this.A0B = new C76058w<>();
        this.A05 = true;
        this.A00 = 200;
        this.A09 = new ViewOnTouchListenerC8675Qj(this);
        this.A0A = c9237Zs;
        if (A0S(c9237Zs)) {
            this.A0D = new TextureViewSurfaceTextureListenerC8353LX(c9237Zs, attributeSet, i3);
        } else {
            this.A0D = new TextureViewSurfaceTextureListenerC8352LW(c9237Zs, attributeSet, i3);
        }
        A0G();
    }

    public static /* synthetic */ C8692R0 A0D() {
        C8692R0 c8692r0 = A0J;
        if (A0F[7].charAt(27) == '4') {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[5] = "Ykw7x5qbt5Y8x48JghoZKWeO";
        strArr[0] = "cKnPTPxPmv7r";
        return c8692r0;
    }

    private void A0G() {
        this.A06 = C8187Im.A0q(this.A0A);
        this.A0A.A0E().A3O();
        this.A0D.setRequestedVolume(1.0f);
        this.A0D.setVideoStateChangeListener(this);
        this.A02 = new C8681Qp(this.A0A, this.A0D);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
        setOnTouchListener(this.A09);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H() {
        this.A07.postDelayed(new C8826TB(this), this.A00);
    }

    private final void A0J() {
        for (InterfaceC8685Qt interfaceC8685Qt : this.A0C) {
            boolean z2 = interfaceC8685Qt instanceof AbstractC8802Sm;
            String[] strArr = A0F;
            if (strArr[6].charAt(13) != strArr[4].charAt(13)) {
                throw new RuntimeException();
            }
            A0F[3] = "f6iKlyOeYddBSkQQnaXOCc7KzH8j";
            if (z2) {
                A0Q((AbstractC8802Sm) interfaceC8685Qt);
            }
            interfaceC8685Qt.A9r(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(int i3) {
        if (C8187Im.A0w(this.A0A)) {
            Toast.makeText(this.A0A, A0F(21, 13, 1) + (i3 / 1000.0f) + A0F(0, 21, 4), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L(EnumC8215JE enumC8215JE) {
        if (this.A01 == null) {
            return;
        }
        this.A01.A04(enumC8215JE, null);
    }

    private void A0P(InterfaceC8685Qt interfaceC8685Qt) {
        if (interfaceC8685Qt instanceof AbstractC8802Sm) {
            A0R((AbstractC8802Sm) interfaceC8685Qt);
        }
        interfaceC8685Qt.AHD(this);
    }

    private void A0Q(AbstractC8802Sm abstractC8802Sm) {
        if (abstractC8802Sm.getParent() == null) {
            if (abstractC8802Sm instanceof C75197V) {
                this.A02.A00(abstractC8802Sm);
            } else {
                addView(abstractC8802Sm);
            }
        }
    }

    private void A0R(AbstractC8802Sm abstractC8802Sm) {
        if (abstractC8802Sm instanceof C75197V) {
            this.A02.A01(abstractC8802Sm);
        } else {
            AbstractC8385M3.A0J(abstractC8802Sm);
        }
    }

    private boolean A0S(C9237Zs c9237Zs) {
        return C8187Im.A2o(c9237Zs, C8720RS.A03());
    }

    public final void A0V() {
        this.A0D.setVideoStateChangeListener(null);
        this.A0D.destroy();
    }

    public final void A0W() {
        if (A0j()) {
            return;
        }
        this.A0D.A8o();
    }

    public final void A0X() {
        Iterator<InterfaceC8685Qt> it = this.A0C.iterator();
        while (it.hasNext()) {
            A0P(it.next());
        }
        this.A0C.clear();
    }

    public final void A0Y(int i3) {
        this.A07.removeCallbacksAndMessages(null);
        this.A0D.seekTo(i3);
    }

    public final void A0Z(int i3) {
        this.A0D.AH1(i3);
    }

    public final void A0a(EnumC8679Qn enumC8679Qn) {
        C8823T8 c8823t8 = new C8823T8(this);
        if (this.A06) {
            ExecutorC8379Lx.A00(c8823t8);
        } else {
            this.A08.post(c8823t8);
        }
        this.A0D.AGo(enumC8679Qn.A03());
    }

    public final void A0b(EnumC8684Qs enumC8684Qs, int i3) {
        if (this.A03 && this.A0D.getState() == EnumC8735Rh.A06) {
            this.A03 = false;
        }
        this.A0D.AGt(enumC8684Qs, i3);
        if (A0F[7].charAt(27) == '4') {
            throw new RuntimeException();
        }
        A0F[3] = "hMpnI8E";
    }

    public final void A0c(InterfaceC8685Qt interfaceC8685Qt) {
        this.A0C.add(interfaceC8685Qt);
    }

    public final void A0d(InterfaceC8685Qt interfaceC8685Qt) {
        this.A0C.remove(interfaceC8685Qt);
        A0P(interfaceC8685Qt);
    }

    public final void A0e(boolean z2, int i3) {
        if (A0j()) {
            return;
        }
        this.A0D.AEN(z2, i3);
    }

    public final void A0f(boolean z2, boolean z3, int i3) {
        this.A05 = z3;
        A0e(z2, i3);
    }

    public final boolean A0g() {
        return this.A0D.A90();
    }

    public final boolean A0h() {
        return this.A0D.A91();
    }

    public final boolean A0i() {
        return getVolume() == 0.0f;
    }

    public final boolean A0j() {
        return getState() == EnumC8735Rh.A05;
    }

    public final boolean A0k() {
        return A0j() && this.A0D.A9a();
    }

    public final boolean A0l() {
        return getState() == EnumC8735Rh.A0A;
    }

    public final boolean A0m() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8676Qk
    public final boolean A9R() {
        return A0S(this.A0A);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8676Qk
    public final boolean A9U() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8736Ri
    public final void AC1(final long j3, final long j4, final long j5, final float f3) {
        if (!C8187Im.A1q(this.A0A)) {
            return;
        }
        this.A0B.A02(new AbstractC8801Sl(j3, j4, j5, f3) { // from class: com.facebook.ads.redexgen.X.9Q
        });
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8736Ri
    public final void ACe() {
        A0e(true, 4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8736Ri
    public final void ACf() {
        A0b(EnumC8684Qs.A04, 6);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8736Ri
    public final void ADW(int i3, int i4) {
        C8824T9 c8824t9 = new C8824T9(this, i3, i4);
        if (this.A06) {
            ExecutorC8379Lx.A00(c8824t9);
        } else {
            this.A08.post(c8824t9);
        }
        A0H();
        if (A0F[3].length() == 1) {
            throw new RuntimeException();
        }
        A0F[7] = "9p5A7Zams3NJ3CBp1FBA5yfXzv5AdeGa";
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8736Ri
    public final void AEA(EnumC8735Rh enumC8735Rh) {
        int currentPositionInMillis = getCurrentPositionInMillis();
        int currentPositionMS = getDuration();
        C8825TA c8825ta = new C8825TA(this, enumC8735Rh, currentPositionInMillis, currentPositionMS);
        if (this.A06) {
            ExecutorC8379Lx.A00(c8825ta);
        } else {
            this.A08.post(c8825ta);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8676Qk
    public int getCurrentPositionInMillis() {
        return this.A0D.getCurrentPosition();
    }

    public int getDuration() {
        return this.A0D.getDuration();
    }

    public C76058w<AbstractC76068x, C76048v> getEventBus() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8676Qk
    public long getInitialBufferTime() {
        return this.A0D.getInitialBufferTime();
    }

    public EnumC8735Rh getState() {
        return this.A0D.getState();
    }

    public Handler getStateHandler() {
        return this.A08;
    }

    public TextureView getTextureView() {
        return (TextureView) this.A0D;
    }

    public int getVideoHeight() {
        return this.A0D.getVideoHeight();
    }

    public View getVideoImplView() {
        return this.A0D.getView();
    }

    public int getVideoProgressReportIntervalMs() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8676Qk
    public EnumC8684Qs getVideoStartReason() {
        return this.A0D.getStartReason();
    }

    public View getVideoView() {
        return this.A02;
    }

    public int getVideoWidth() {
        return this.A0D.getVideoWidth();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8676Qk
    public float getVolume() {
        return this.A0D.getVolume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.A0B.A02(A0M);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.A0B.A02(A0N);
        super.onDetachedFromWindow();
    }

    public void setControlsAnchorView(View view) {
        if (this.A0D != null) {
            this.A0D.setControlsAnchorView(view);
        }
    }

    public void setFunnelLoggingHandler(C8216JF c8216jf) {
        this.A01 = c8216jf;
    }

    public void setIsFullScreen(boolean z2) {
        this.A04 = z2;
        this.A0D.setFullScreen(z2);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setVideoMPD(String str) {
        this.A0D.setVideoMPD(str);
    }

    public void setVideoProgressReportIntervalMs(int i3) {
        this.A00 = i3;
    }

    public void setVideoURI(Uri uri) {
        if (uri == null) {
            A0X();
        } else {
            A0J();
            if (A0F[2].length() != 10) {
                throw new RuntimeException();
            }
            A0F[2] = "2vtziZXFfU";
            this.A0D.setup(uri);
        }
        this.A03 = false;
    }

    public void setVideoURI(String str) {
        this.A0A.A0E().A3V(str);
        setVideoURI(str != null ? AbstractC8325L5.A00(str) : null);
    }

    public void setVolume(float f3) {
        if (f3 == 1.0f) {
            A0L(EnumC8215JE.A0l);
            this.A0A.A0E().A3Z();
        } else {
            A0L(EnumC8215JE.A0k);
            this.A0A.A0E().A3Y();
        }
        this.A0D.setRequestedVolume(f3);
        getEventBus().A02(A0L);
    }
}

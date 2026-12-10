package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TextureViewSurfaceTextureListenerC8353LX extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC8717RP, InterfaceC8733Rf, InterfaceC8719RR {
    public static byte[] A0O;
    public static String[] A0P = {"HP", "vI", "IkPvJjq0d6kyiPKTTS2lCNhYTces79dt", "hRUerIi7AJ3jOkGNT2UiHpaxkSFge2bW", "Avvx3DFr2S27", "gmbQyyKnf6LsZqIL76N8lXPSt8AAYSbH", "tA8cc29oavr4xgkZce", "dMNAf6LzALyzJxRA4XpvvVCIX8V0s"};
    public static final String A0Q;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Uri A06;
    public Surface A07;
    public View A08;
    public MediaController A09;
    public C9237Zs A0A;
    public EnumC8684Qs A0B;
    public C8720RS A0C;
    public EnumC8735Rh A0D;
    public EnumC8735Rh A0E;
    public InterfaceC8736Ri A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0O, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0O = new byte[]{-54, -14, -14, -22, -17, -24, -93, -28, -17, -6, -28, -4, -10, -93, -9, -21, -11, -14, -6, -93, -28, -15, -93, -24, -5, -26, -24, -13, -9, -20, -14, -15, -93, -6, -20, -9, -21, -93, -10, -24, -9, -59, -28, -26, -18, -22, -11, -14, -8, -15, -25, -57, -11, -28, -6, -28, -27, -17, -24, -93, -14, -15, -93, -47, -14, -8, -22, -28, -9, -93, -28, -27, -14, -7, -24, -79, -93, -10, -14, -93, -6, -24, -93, -10, -20, -17, -24, -15, -9, -17, -4, -93, -20, -22, -15, -14, -11, -24, -93, -20, -9, -79, -22, Ascii.DC2, Ascii.DC2, 10, Ascii.f52489SI, 8, -61, 4, Ascii.f52489SI, Ascii.SUB, 4, Ascii.f52483FS, Ascii.SYN, -61, Ascii.ETB, Ascii.f52493VT, Ascii.NAK, Ascii.DC2, Ascii.SUB, -61, 4, 17, -61, 8, Ascii.ESC, 6, 8, 19, Ascii.ETB, Ascii.f52482FF, Ascii.DC2, 17, -61, Ascii.SUB, Ascii.f52482FF, Ascii.ETB, Ascii.f52493VT, -61, Ascii.SYN, 8, Ascii.ETB, -23, Ascii.DC2, Ascii.NAK, 8, 10, Ascii.NAK, Ascii.DC2, Ascii.CAN, 17, 7, -61, Ascii.DC2, 17, -61, -15, Ascii.DC2, Ascii.CAN, 10, 4, Ascii.ETB, -61, 4, 5, Ascii.DC2, Ascii.f52481EM, 8, -47, -61, Ascii.SYN, Ascii.DC2, -61, Ascii.SUB, 8, -61, Ascii.SYN, Ascii.f52482FF, Ascii.f52489SI, 8, 17, Ascii.ETB, Ascii.f52489SI, Ascii.f52483FS, -61, Ascii.f52482FF, 10, 17, Ascii.DC2, Ascii.NAK, 8, -61, Ascii.f52482FF, Ascii.ETB, -47, -11, 8, 3, 4, Ascii.f52490SO, -65, Ascii.DC2, 19, 0, 19, 4, -65, 2, 7, 0, Ascii.f52480CR, 6, 4, 3, -65, 19, Ascii.f52490SO, -65, -60, -62, -53, -62, -49, -58, -64};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (C8187Im.A1q(this.A0A)) {
            EnumC8735Rh enumC8735Rh = this.A0D;
            if (A0P[6].length() != 18) {
                throw new RuntimeException();
            }
            String[] strArr = A0P;
            strArr[0] = "Md";
            strArr[1] = "f0";
            if (enumC8735Rh == EnumC8735Rh.A08) {
                return;
            }
            if (!this.A0L) {
                this.A0L = true;
                this.A0A.A0E().AG0();
            }
            long currentPosition = getCurrentPosition();
            long currentPosition2 = getCurrentPosition();
            long jCurrentTimeMillis = System.currentTimeMillis();
            float volume = getVolume();
            if (this.A0F != null) {
                this.A0F.AC1(currentPosition, currentPosition2, jCurrentTimeMillis, volume);
            }
        }
    }

    static {
        A07();
        A0Q = TextureViewSurfaceTextureListenerC8353LX.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC8353LX(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A0D = EnumC8735Rh.A04;
        this.A0E = EnumC8735Rh.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC8684Qs.A03;
        this.A0K = false;
        this.A0L = false;
        this.A0A = c9237Zs;
    }

    public TextureViewSurfaceTextureListenerC8353LX(C9237Zs c9237Zs, AttributeSet attributeSet) {
        super(c9237Zs, attributeSet);
        this.A0D = EnumC8735Rh.A04;
        this.A0E = EnumC8735Rh.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC8684Qs.A03;
        this.A0K = false;
        this.A0L = false;
        this.A0A = c9237Zs;
    }

    public TextureViewSurfaceTextureListenerC8353LX(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        this.A0D = EnumC8735Rh.A04;
        this.A0E = EnumC8735Rh.A04;
        this.A0M = false;
        this.A0N = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC8684Qs.A03;
        this.A0K = false;
        this.A0L = false;
        this.A0A = c9237Zs;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a4  */
    private void A04() {
        this.A0C = new C8720RS(this.A0A);
        this.A0C.A0H(this);
        this.A0C.A0G(this);
        this.A0C.A0I(false);
        if (this.A0J && !this.A0I) {
            Activity activityA0D = this.A0A.A0D();
            if (activityA0D != null) {
                this.A09 = new MediaController(activityA0D);
                this.A09.setAnchorView(this.A08 == null ? this : this.A08);
                this.A09.setMediaPlayer(new C8726RY(this));
                this.A09.setEnabled(true);
            } else if (A0P[5].charAt(4) != 'y') {
                A0P[6] = "TO7k5EC8ZWp6tpojZW";
                this.A09 = null;
            } else {
                String[] strArr = A0P;
                strArr[0] = "fS";
                strArr[1] = "9d";
                this.A09 = null;
            }
        }
        if (this.A0G != null) {
            String str = this.A0G;
            if (A0P[6].length() != 18) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0P;
            strArr2[0] = "Pg";
            strArr2[1] = "vu";
            if (str.length() == 0 || this.A0K) {
                this.A0C.A0F(this.A0A.A01(), this.A06);
            }
        } else {
            this.A0C.A0F(this.A0A.A01(), this.A06);
        }
        setVideoState(EnumC8735Rh.A08);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }

    private void A05() {
        C8718RQ videoFormat;
        if (this.A0C != null && (videoFormat = this.A0C.A08()) != null) {
            A08(videoFormat.A01, videoFormat.A00);
        }
    }

    private void A06() {
        if (this.A07 != null) {
            this.A07.release();
            this.A07 = null;
        }
        if (this.A0C != null) {
            this.A0C.A09();
            this.A0C = null;
        }
        this.A09 = null;
        this.A0N = false;
        setVideoState(EnumC8735Rh.A04);
    }

    private void A08(int i3, int i4) {
        if (i3 != this.A03 || i4 != this.A02) {
            this.A03 = i3;
            this.A02 = i4;
            if (this.A03 != 0 && this.A02 != 0) {
                requestLayout();
            }
        }
    }

    public static boolean A09() {
        return C8720RS.A03();
    }

    public final /* synthetic */ void A0A() {
        Activity activity = this.A0A.A0D();
        if (activity != null && activity.isInMultiWindowMode()) {
            return;
        }
        A8o();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void A8o() {
        if (!this.A0H) {
            AEN(false, 3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final boolean A90() {
        return this.A0C != null && this.A0C.A0K();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final boolean A91() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final boolean A9a() {
        return this.A0M;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8717RP
    public final void AD7(String str, Exception exc) {
        this.A0A.A0E().AAr(str);
        this.A0A.A0E().A3T(1);
        setVideoState(EnumC8735Rh.A03);
        this.A0A.A07().AA0(A03(219, 7, 15), AbstractC75628E.A1N, new C75638F(exc));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        if (r3 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        r3 = com.facebook.ads.redexgen.core.EnumC8735Rh.A05;
        r2 = com.facebook.ads.redexgen.core.TextureViewSurfaceTextureListenerC8353LX.A0P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r2[4].length() == r2[7].length()) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        com.facebook.ads.redexgen.core.TextureViewSurfaceTextureListenerC8353LX.A0P[6] = "dNFvbzP2EYglZVOCcO";
        setVideoState(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
    
        if (r3 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return;
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8717RP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AD8(boolean z2, int i3) {
        if (this.A0C == null) {
            return;
        }
        switch (i3) {
            case 1:
                setVideoState(EnumC8735Rh.A04);
                return;
            case 2:
                A05();
                if (this.A01 < 0) {
                    return;
                }
                int i4 = this.A01;
                this.A01 = -1;
                if (this.A0F == null) {
                    return;
                }
                InterfaceC8736Ri interfaceC8736Ri = this.A0F;
                int seekFrom = getCurrentPosition();
                interfaceC8736Ri.ADW(i4, seekFrom);
                return;
            case 3:
                A05();
                this.A04 = System.currentTimeMillis();
                setRequestedVolume(this.A00);
                if (this.A05 > 0 && this.A05 < this.A0C.A07()) {
                    this.A0C.A0D(this.A05);
                    this.A05 = 0L;
                }
                if (this.A0C.A06() != 0 && !z2) {
                    boolean z3 = this.A0N;
                    if (A0P[5].charAt(4) == 'y') {
                        A0P[5] = "3r7lyS1P0Mh4AObuDTaZ0iezAfx5hfrS";
                    } else {
                        String[] strArr = A0P;
                        strArr[3] = "T7dswaxt6nrXidjLTysunwDPvSX4Ru7O";
                        strArr[2] = "ANtZP5BaeS0Nfv6aTfoZkiJnjx34FJZx";
                    }
                    break;
                }
                if (z2 || this.A0D == EnumC8735Rh.A06) {
                    return;
                }
                setVideoState(EnumC8735Rh.A07);
                EnumC8735Rh enumC8735Rh = this.A0E;
                String[] strArr2 = A0P;
                if (strArr2[3].charAt(16) != strArr2[2].charAt(16)) {
                    throw new RuntimeException();
                }
                A0P[6] = "MPZySUBjU8eQIDiJ8j";
                if (enumC8735Rh != EnumC8735Rh.A0A) {
                    return;
                }
                AGt(this.A0B, 8);
                this.A0E = EnumC8735Rh.A04;
                return;
            case 4:
                if (z2) {
                    setVideoState(EnumC8735Rh.A06);
                }
                if (this.A0C != null) {
                    this.A0C.A0I(false);
                    if (A0P[5].charAt(4) == 'y') {
                        String[] strArr3 = A0P;
                        strArr3[4] = "0npepmR7M4IL";
                        strArr3[7] = "iLUr5jfc2zzHXCQiIz3oIHQjifgBE";
                        if (!z2) {
                            this.A0C.A0A();
                        }
                    }
                }
                this.A0N = false;
                return;
            default:
                return;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8719RR
    public final void AE8(int i3, int i4, int i5, float f3) {
        A08(i3, i4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void AEN(boolean z2, int i3) {
        this.A0A.A0E().A3P(i3);
        this.A0E = EnumC8735Rh.A05;
        this.A0M = z2;
        if (this.A0C != null) {
            this.A0C.A0I(false);
        } else {
            setVideoState(EnumC8735Rh.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void AGo(int i3) {
        this.A0A.A0E().AAs(i3);
        setVideoState(EnumC8735Rh.A09);
        AH1(5);
        this.A05 = 0L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void AGt(EnumC8684Qs enumC8684Qs, int i3) {
        this.A0A.A0E().A3a(i3);
        this.A0M = false;
        this.A0E = EnumC8735Rh.A0A;
        this.A0B = enumC8684Qs;
        if (this.A0C == null) {
            setup(this.A06);
            return;
        }
        if (this.A0D != EnumC8735Rh.A07 && this.A0D != EnumC8735Rh.A05 && this.A0D != EnumC8735Rh.A06) {
            return;
        }
        this.A0C.A0I(true);
        EnumC8735Rh enumC8735Rh = EnumC8735Rh.A0A;
        String[] strArr = A0P;
        if (strArr[4].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0P;
        strArr2[0] = "Wi";
        strArr2[1] = "9L";
        setVideoState(enumC8735Rh);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void AH1(int i3) {
        this.A0A.A0E().A3c(i3);
        this.A0E = EnumC8735Rh.A04;
        if (this.A0C != null) {
            this.A0C.A0B();
            this.A0C.A09();
            this.A0C = null;
        }
        setVideoState(EnumC8735Rh.A04);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void destroy() {
        A06();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public int getCurrentPosition() {
        if (this.A0C != null) {
            return (int) this.A0C.A06();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public int getDuration() {
        if (this.A0C == null) {
            return 0;
        }
        return (int) this.A0C.A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public long getInitialBufferTime() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public EnumC8684Qs getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public EnumC8735Rh getState() {
        return this.A0D;
    }

    public EnumC8735Rh getTargetState() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public int getVideoHeight() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public int getVideoWidth() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (C8187Im.A2Y(getContext()) && !isHardwareAccelerated()) {
            setVideoState(EnumC8735Rh.A03);
            AH1(8);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        if (this.A07 != null) {
            this.A07.release();
        }
        this.A07 = new Surface(surfaceTexture);
        if (this.A0C == null) {
            return;
        }
        this.A0C.A0E(this.A07);
        if (this.A0D == EnumC8735Rh.A05 && !this.A0M) {
            AGt(this.A0B, 7);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (this.A07 != null) {
            this.A07.release();
            this.A07 = null;
            if (this.A0C != null) {
                this.A0C.A0E(null);
            }
        }
        if (this.A0D != EnumC8735Rh.A05) {
            AEN(false, 5);
            return true;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (this.A0C == null) {
            return;
        }
        if (this.A09 != null && this.A09.isShowing()) {
            return;
        }
        if (!z2) {
            if (this.A0D != EnumC8735Rh.A05) {
                if ((this.A0A.A0G().A01() || C8187Im.A1v(this.A0A)) && Build.VERSION.SDK_INT >= 24) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facebook.ads.redexgen.X.RX
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.A00.A0A();
                        }
                    }, 1000L);
                    return;
                } else {
                    A8o();
                    return;
                }
            }
            return;
        }
        if (this.A0D != EnumC8735Rh.A05 || this.A0M) {
            return;
        }
        AGt(this.A0B, 9);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public final void seekTo(int i3) {
        if (this.A0C != null) {
            this.A01 = getCurrentPosition();
            this.A0C.A0D(i3);
        } else {
            this.A05 = i3;
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.w(A0Q, A03(0, 102, 53));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setBackgroundPlaybackEnabled(boolean z2) {
        this.A0H = z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setControlsAnchorView(View view) {
        this.A08 = view;
        view.setOnTouchListener(new ViewOnTouchListenerC8728Ra(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(drawable);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.w(A0Q, A03(102, 94, 85));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setFullScreen(boolean z2) {
        this.A0J = z2;
        if (z2 && !this.A0I) {
            setOnTouchListener(new ViewOnTouchListenerC8727RZ(this));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setRequestedVolume(float f3) {
        this.A00 = f3;
        if (this.A0C != null && this.A0D != EnumC8735Rh.A08 && this.A0D != EnumC8735Rh.A04) {
            this.A0C.A0C(f3);
        }
    }

    public void setTestMode(boolean z2) {
        this.A0K = z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setVideoMPD(String str) {
        this.A0G = str;
    }

    private void setVideoState(EnumC8735Rh enumC8735Rh) {
        if (enumC8735Rh != this.A0D) {
            if (this.A0A.A04().A9O()) {
                String str = A03(196, 23, 81) + enumC8735Rh;
            }
            this.A0D = enumC8735Rh;
            if (this.A0D == EnumC8735Rh.A0A) {
                this.A0N = true;
            }
            if (this.A0F != null) {
                this.A0F.AEA(enumC8735Rh);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setVideoStateChangeListener(InterfaceC8736Ri interfaceC8736Ri) {
        this.A0F = interfaceC8736Ri;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8733Rf
    public void setup(Uri uri) {
        this.A0A.A0E().A3S();
        if (this.A0C != null) {
            A06();
        }
        this.A06 = uri;
        setSurfaceTextureListener(this);
        A04();
    }
}

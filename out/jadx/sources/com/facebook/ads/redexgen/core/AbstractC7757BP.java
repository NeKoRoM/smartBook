package com.facebook.ads.redexgen.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7757BP extends AbstractC8901UO implements InterfaceC8339LJ {
    public static byte[] A0L;
    public static String[] A0M = {"XgHadHW09EVAxZ9Csjyh8Iwd", "cGY", "0gnHO0byxZtUV0t5q6", "nitlVKI6s75UlUdu4qHy2TBluRJ6Vnqb", "dqu", "CAnKNEP5j3LNWAO1IgUwk41cBq", "Gj8h5dX0pUMTu0Q6FRM85YsFx7LjGw4a", "ydUjPQqek3X4wwrCfoz9Rz5n"};
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public RelativeLayout A00;
    public C8443Mz A01;
    public InterfaceC8583PF A02;
    public C8846TV A03;
    public C8652QM A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Path A09;
    public final RectF A0A;
    public final C9237Zs A0B;
    public final C8341LL A0C;
    public final InterfaceC8409MR A0D;
    public final C8554Om A0E;
    public final AbstractC8799Sj A0F;
    public final AbstractC8793Sd A0G;
    public final AbstractC8741Rn A0H;
    public final AbstractC8701R9 A0I;
    public final AbstractC8671Qf A0J;
    public final String A0K;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0M;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[1] = "5LW";
            strArr2[4] = "hlZ";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 11);
            i6++;
        }
    }

    public static void A06() {
        A0L = new byte[]{68, 70, 85, 72, 82, 84, 66, 75, 120, 68, 70, 85, 67};
    }

    public abstract void A1A(C9237Zs c9237Zs);

    static {
        A06();
        A0O = (int) (AbstractC8345LP.A02 * 1.0f);
        A0P = (int) (AbstractC8345LP.A02 * 4.0f);
        A0N = (int) (AbstractC8345LP.A02 * 6.0f);
    }

    public AbstractC7757BP(C8554Om c8554Om, boolean z2, String str, C8846TV c8846tv) {
        super(c8554Om, z2);
        this.A09 = new Path();
        this.A0A = new RectF();
        this.A0J = new C7762BU(this);
        this.A0F = new C7761BT(this);
        this.A0H = new C7760BS(this);
        this.A0G = new C7759BR(this);
        this.A0I = new C7758BQ(this);
        this.A0D = c8554Om.A0A();
        this.A0E = c8554Om;
        this.A03 = c8846tv;
        this.A0K = str;
        this.A0B = c8554Om.A05();
        this.A0C = C8341LL.A01(c8554Om.A05(), c8554Om.A04(), this);
        setGravity(17);
        setPadding(A0O, 0, A0O, A0O);
        AbstractC8385M3.A0M(this, 0);
        setUpView(this.A0B);
        this.A08 = new Paint();
        this.A08.setColor(-16777216);
        this.A08.setStyle(Paint.Style.FILL);
        this.A08.setAlpha(16);
        this.A08.setAntiAlias(true);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A02 == null) {
            return;
        }
        if ((A18() && this.A07) || (!A18() && this.A06)) {
            this.A02.ABD();
        }
    }

    private void A07(View view) {
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        AbstractC8385M3.A0K(view);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public boolean A0C() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0v() {
        super.A0v();
        this.A0C.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final void A14() {
        if (A18()) {
            this.A04.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final void A15() {
        if (A18()) {
            A16();
            C8652QM c8652qm = this.A04;
            EnumC8684Qs enumC8684Qs = EnumC8684Qs.A02;
            if (A0M[2].length() == 4) {
                throw new RuntimeException();
            }
            A0M[2] = "GrzUS";
            c8652qm.A05(enumC8684Qs);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final void A16() {
        float volume = this.A03.A0P().getVolume();
        if (A18()) {
            float newVolume = this.A04.getVolume();
            if (volume != newVolume) {
                C8652QM c8652qm = this.A04;
                if (A0M[5].length() == 9) {
                    throw new RuntimeException();
                }
                String[] strArr = A0M;
                strArr[1] = "cdp";
                strArr[4] = "iOc";
                c8652qm.setVolume(volume);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final boolean A17() {
        if (A18()) {
            boolean zA06 = this.A04.A06();
            if (A0M[2].length() == 4) {
                throw new RuntimeException();
            }
            A0M[2] = "SbvNib3Q04NWLkmSI4CaBbpy";
            if (zA06) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final boolean A18() {
        return this.A05;
    }

    public final /* synthetic */ void A19(View view) {
        getCtaButton().A09(A04(0, 13, 44));
    }

    public final void A1B(Map<String, String> extraParams) {
        this.A04.A02();
        if (A18()) {
            this.A04.A04(getAdEventManager(), this.A0K, extraParams);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8339LJ
    public final void ACa() {
        this.A0D.A4P(this.A0E.A04().A0Y());
    }

    public final RelativeLayout getMediaContainer() {
        return this.A00;
    }

    public final C8652QM getVideoView() {
        return this.A04;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.A09.reset();
        this.A0A.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A09.addRoundRect(this.A0A, A0N, A0N, Path.Direction.CW);
        canvas.drawPath(this.A09, this.A08);
        this.A0A.set(A0O, 0.0f, getWidth() - A0O, getHeight() - A0O);
        this.A09.addRoundRect(this.A0A, A0P, A0P, Path.Direction.CW);
        canvas.clipPath(this.A09);
        super.onDraw(canvas);
    }

    public void setAdTitleAndDescription(String str, String str2) {
        getTitleDescContainer().A03(str, str2, null, true, false);
    }

    public void setCTAInfo(C71561P c71561p, Map<String, String> extraData) {
        getCtaButton().setCta(c71561p, this.A0K, extraData);
    }

    public void setImageUrl(String str) {
        this.A01.setVisibility(0);
        this.A04.setVisibility(8);
        new AsyncTaskC8926Un(this.A01, this.A0B).A04().A06(new C8900UN(this, null)).A07(str);
    }

    public void setIsVideo(boolean z2) {
        this.A05 = z2;
    }

    public void setOnAssetsLoadedListener(InterfaceC8583PF interfaceC8583PF) {
        this.A02 = interfaceC8583PF;
    }

    public void setUpImageView(C9237Zs c9237Zs) {
        this.A01 = new C8443Mz(c9237Zs);
        if (C8187Im.A1C(c9237Zs)) {
            AbstractC8517OB.A00(this.A01, C8187Im.A1D(c9237Zs), new ViewOnClickListenerC8589PL(this));
        }
        A07(this.A01);
    }

    public void setUpMediaContainer(C9237Zs c9237Zs) {
        this.A00 = new RelativeLayout(c9237Zs);
        A07(this.A00);
        C8340LK c8340lkA0A = this.A0C.A0A(this.A0E.A04());
        this.A0E.A05().A0G().A00(c8340lkA0A.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A0C);
        if (this.A0E.A04().A17() && C8187Im.A2j(this.A0B)) {
            this.A00.setOnClickListener(new ViewOnClickListenerC8588PK(this));
        } else {
            if (!c8340lkA0A.A00) {
                return;
            }
            this.A00.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.PJ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A19(view);
                }
            });
        }
    }

    public void setUpVideoView(C9237Zs c9237Zs) {
        this.A04 = new C8652QM(c9237Zs, new C8216JF(this.A0K, getAdEventManager()));
        if (C8187Im.A1E(c9237Zs)) {
            AbstractC8517OB.A00(this.A04, C8187Im.A1F(c9237Zs), new ViewOnClickListenerC8590PM(this));
        }
        A07(this.A04);
    }

    private void setUpView(C9237Zs c9237Zs) {
        setUpImageView(c9237Zs);
        setUpVideoView(c9237Zs);
        setUpMediaContainer(c9237Zs);
        this.A00.addView(this.A01);
        this.A00.addView(this.A04);
        A1A(c9237Zs);
    }

    public void setVideoPlaceholderUrl(String str) {
        this.A04.setPlaceholderUrl(str);
    }

    public void setVideoUrl(String str) {
        this.A01.setVisibility(8);
        this.A04.setVisibility(0);
        this.A04.setVideoURI(str);
        this.A04.A03(this.A0J);
        this.A04.A03(this.A0F);
        this.A04.A03(this.A0H);
        this.A04.A03(this.A0G);
        this.A04.A03(this.A0I);
    }
}

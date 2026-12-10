package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7767BZ extends AbstractC8901UO {
    public C8443Mz A00;
    public InterfaceC8583PF A01;
    public C8652QM A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public RelativeLayout A06;
    public C8846TV A07;
    public final C9237Zs A08;
    public final AbstractC8799Sj A09;
    public final AbstractC8793Sd A0A;
    public final AbstractC8741Rn A0B;
    public final AbstractC8701R9 A0C;
    public final AbstractC8671Qf A0D;
    public final String A0E;
    public final Paint A0F;
    public final Path A0G;
    public final RectF A0H;
    public final C8554Om A0I;
    public static String[] A0J = {"MpRqvkZj1q70y", "JmeA7cKwz52Cf66UfzrPr0LMRH4SYAx7", "6sdDVsKAMYqDcEUPGSGZSzHS1QCr5tGd", "kTGZxaoWJV94XtNMqSwvdL", "Mc6tnSsqpweEwwZBrEzxWewdD5U0ZBnH", "pH8A6EuZ6tOwC2LEaYgoPeYfMAE", "hIXMP87egv28CzL5Z81pRvvAccgq29VA", "kjeLkimcHFb7T02SebLVQF"};
    public static final int A0L = (int) (AbstractC8345LP.A02 * 0.0f);
    public static final int A0M = (int) (AbstractC8345LP.A02 * 9.0f);
    public static final int A0K = (int) (AbstractC8345LP.A02 * 9.0f);

    public C7767BZ(C8554Om c8554Om, boolean z2, String str, C8846TV c8846tv) {
        super(c8554Om, z2);
        this.A0G = new Path();
        this.A0H = new RectF();
        this.A0D = new C7776Bk(this);
        this.A09 = new C7775Bj(this);
        this.A0B = new C7774Bi(this);
        this.A0A = new C7771Bf(this);
        this.A0C = new C7770Be(this);
        this.A0I = c8554Om;
        this.A07 = c8846tv;
        this.A0E = str;
        this.A08 = c8554Om.A05();
        setGravity(17);
        setPadding(A0L, 0, A0L, A0L);
        AbstractC8385M3.A0M(this, 0);
        setUpView(this.A08);
        this.A0F = new Paint();
        this.A0F.setColor(-16777216);
        this.A0F.setStyle(Paint.Style.FILL);
        this.A0F.setAlpha(16);
        this.A0F.setAntiAlias(true);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        if (this.A0I.A0B() != null && this.A02 != null) {
            C8449N5 c8449n5A0B = this.A0I.A0B();
            C8822T7 simpleVideoView = this.A02.getSimpleVideoView();
            if (A0J[2].charAt(30) != 'G') {
                throw new RuntimeException();
            }
            String[] strArr = A0J;
            strArr[6] = "7Tm7E6hvxl2lrINlaGqN4b4kJs9I709m";
            strArr[1] = "njm7q4dCrj2NJr9FsCrNNlLowJdEGDJD";
            c8449n5A0B.A9r(simpleVideoView);
            if (C8187Im.A2A(getContext())) {
                this.A0I.A0B().A07(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        if (this.A0I.A0B() != null) {
            this.A0I.A0B().A05();
            if (this.A02 != null) {
                this.A0I.A0B().AHD(this.A02.getSimpleVideoView());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public void A04() {
        if (this.A01 == null) {
            return;
        }
        if (!A18()) {
            if (!A18()) {
                return;
            } else {
                return;
            }
        }
        boolean z2 = this.A05;
        if (A0J[4].charAt(16) == 'S') {
            throw new RuntimeException();
        }
        A0J[4] = "H2PvwmHOgvOi5klEuL8elNjNTBtJADxS";
        if (!z2) {
            if (!A18() || !this.A04) {
                return;
            }
        }
        this.A01.ABD();
    }

    private void A05(View view) {
        RelativeLayout.LayoutParams layoutParams;
        if (view == null || (layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.addRule(13, -1);
        view.setLayoutParams(layoutParams);
    }

    public static void A06(View view) {
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        AbstractC8385M3.A0K(view);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A0C() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final void A14() {
        if (A18() && this.A02 != null) {
            C8652QM c8652qm = this.A02;
            if (A0J[4].charAt(16) == 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A0J;
            strArr[0] = "PPsdw83Xwgr8n";
            strArr[5] = "5ciU0wOzbld7CiHKSmuHpDfStOE";
            c8652qm.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final void A15() {
        if (A18()) {
            A16();
            if (this.A02 != null) {
                this.A02.A05(EnumC8684Qs.A02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final void A16() {
        float volume = this.A07.A0P().getVolume();
        if (!A18() || this.A02 == null) {
            return;
        }
        float newVolume = this.A02.getVolume();
        if (volume != newVolume) {
            this.A02.setVolume(volume);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final boolean A17() {
        return A18() && this.A02 != null && this.A02.A06();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8901UO
    public final boolean A18() {
        return this.A03;
    }

    public final void A19(Map<String, String> extraParams) {
        if (this.A02 != null) {
            this.A02.A02();
            if (A18()) {
                this.A02.A04(getAdEventManager(), this.A0E, extraParams);
            }
        }
    }

    public final C8652QM getVideoView() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.A0G.reset();
        this.A0H.set(0.0f, 0.0f, getWidth(), getHeight());
        int i3 = 0;
        int radius = getResources().getConfiguration().orientation;
        boolean z2 = radius == 1;
        if (z2) {
            i3 = A0K;
        }
        this.A0G.addRoundRect(this.A0H, i3, i3, Path.Direction.CW);
        canvas.drawPath(this.A0G, this.A0F);
        RectF rectF = this.A0H;
        int radius2 = A0L;
        float f3 = radius2;
        int width = getWidth();
        int radius3 = A0L;
        float f4 = width - radius3;
        int height = getHeight();
        int radius4 = A0L;
        rectF.set(f3, 0.0f, f4, height - radius4);
        if (z2) {
            i3 = A0M;
        }
        this.A0G.addRoundRect(this.A0H, i3, i3, Path.Direction.CW);
        canvas.clipPath(this.A0G);
        super.onDraw(canvas);
    }

    public void setCTAInfo(C71561P c71561p, Map<String, String> extraData) {
        getCtaButton().setCta(c71561p, this.A0E, extraData);
    }

    public void setImageUrl(String str) {
        if (this.A00 != null) {
            this.A00.setVisibility(0);
            new AsyncTaskC8926Un(this.A00, this.A08).A04().A06(new C8918Uf(this, null)).A07(str);
        }
        if (this.A02 != null) {
            this.A02.setVisibility(8);
        }
    }

    public void setIsVideo(boolean z2) {
        this.A03 = z2;
    }

    public void setOnAssetsLoadedListener(InterfaceC8583PF interfaceC8583PF) {
        this.A01 = interfaceC8583PF;
    }

    public void setUpImageView(C9237Zs c9237Zs) {
        this.A00 = new C8443Mz(c9237Zs);
        if (C8187Im.A1C(c9237Zs)) {
            AbstractC8517OB.A00(this.A00, C8187Im.A1D(c9237Zs), new ViewOnClickListenerC8528OM(this));
        }
        A06(this.A00);
    }

    public void setUpMediaContainer(C9237Zs c9237Zs) {
        this.A06 = new RelativeLayout(c9237Zs);
        A06(this.A06);
        if (this.A00 != null) {
            this.A06.addView(this.A00);
            A05(this.A00);
        }
        if (this.A02 != null) {
            this.A06.addView(this.A02);
            A05(this.A02);
        }
        addView(this.A06);
    }

    public void setUpVideoView(C9237Zs c9237Zs) {
        this.A02 = new C8652QM(c9237Zs, new C8216JF(this.A0E, getAdEventManager()));
        if (C8187Im.A1E(c9237Zs)) {
            AbstractC8517OB.A00(this.A02, C8187Im.A1F(c9237Zs), new ViewOnClickListenerC8529ON(this));
        }
        C8652QM c8652qm = this.A02;
        if (A0J[2].charAt(30) != 'G') {
            throw new RuntimeException();
        }
        A0J[4] = "tNSgYVifT5FMSy2OwNBjuNxtKDkDnPPF";
        A06(c8652qm);
    }

    private void setUpView(C9237Zs c9237Zs) {
        setUpImageView(c9237Zs);
        setUpVideoView(c9237Zs);
        setUpMediaContainer(c9237Zs);
    }

    public void setVideoPlaceholderUrl(String str) {
        if (this.A02 != null) {
            this.A02.setPlaceholderUrl(str);
        }
    }

    public void setVideoUrl(String str) {
        if (this.A00 != null) {
            this.A00.setVisibility(8);
        }
        C8652QM c8652qm = this.A02;
        String[] strArr = A0J;
        if (strArr[6].charAt(10) != strArr[1].charAt(10)) {
            throw new RuntimeException();
        }
        A0J[2] = "Key351avhXFGNIES0xzUdjVz8AR1nkGO";
        if (c8652qm != null) {
            this.A02.setVisibility(0);
            this.A02.setVideoURI(str);
            this.A02.A03(this.A0D);
            this.A02.A03(this.A09);
            this.A02.A03(this.A0B);
            this.A02.A03(this.A0A);
            this.A02.A03(this.A0C);
        }
    }
}

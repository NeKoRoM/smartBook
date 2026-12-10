package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8652QM extends FrameLayout {
    public static final int A08 = (int) (AbstractC8345LP.A02 * 16.0f);
    public C7782Bq A00;
    public C8827TC A01;
    public C76379S A02;
    public C8503Nx A03;
    public C75197V A04;
    public C75087G A05;
    public final C9237Zs A06;
    public final C8216JF A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(InterfaceC8208J7 interfaceC8208J7, String str, Map<String, String> map) {
        A02();
        this.A02 = new C76379S(this.A06, interfaceC8208J7, this.A00, str, null, map);
        if (C8187Im.A1q(this.A06)) {
            this.A01 = new C8827TC(this.A06, interfaceC8208J7, this.A00, str, this.A02, map);
        } else {
            this.A01 = null;
        }
    }

    public C8652QM(C9237Zs c9237Zs, C8216JF c8216jf) {
        super(c9237Zs);
        this.A07 = c8216jf;
        this.A06 = c9237Zs;
        setUpView(c9237Zs);
    }

    public final void A01() {
        this.A00.A0e(true, 10);
    }

    public final void A02() {
        if (this.A01 != null) {
            this.A01.A05();
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A02.A0o();
            this.A02 = null;
        }
    }

    public final void A03(AbstractC76068x abstractC76068x) {
        this.A00.getEventBus().A05(abstractC76068x);
    }

    public final void A05(EnumC8684Qs enumC8684Qs) {
        this.A00.A0b(enumC8684Qs, 13);
    }

    public final boolean A06() {
        return this.A00.A0l();
    }

    public C8822T7 getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return this.A00.getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C9237Zs c9237Zs) {
        this.A00.A0X();
        this.A04 = new C75197V(c9237Zs);
        this.A00.A0c(this.A04);
        this.A03 = new C8503Nx(c9237Zs, this.A07);
        this.A00.A0c(new C75768S(c9237Zs));
        this.A00.A0c(this.A03);
        this.A05 = new C75087G(c9237Zs, true, this.A07);
        this.A00.A0c(this.A05);
        this.A00.A0c(new C8540OY(this.A05, EnumC8697R5.A02, true, true));
        if (!this.A00.A0g()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(A08, A08, A08, A08);
        this.A03.setLayoutParams(layoutParams);
        this.A00.addView(this.A03);
    }

    private void setUpVideo(C9237Zs c9237Zs) {
        this.A00 = new C7782Bq(c9237Zs);
        this.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        AbstractC8385M3.A0K(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC8651QL(this));
    }

    private void setUpView(C9237Zs c9237Zs) {
        setUpVideo(c9237Zs);
        setUpPlugins(c9237Zs);
    }

    public void setVideoURI(String str) {
        this.A00.setVideoURI(str);
    }

    public void setVolume(float f3) {
        this.A00.setVolume(f3);
        this.A03.A09();
    }
}

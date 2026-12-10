package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.json.InterfaceC13347c3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9Z */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76449Z extends AbstractC8964VP {
    public static byte[] A0F;
    public static String[] A0G = {"tW3Su6P8GZp1yTngpwFy2DF2GhDzXnf2", "3HQabaXZCQWVf5CedpF1izNpaoU6B", "XHPkWVuaRS230ZzCiYR7qtQACoZnYKM5", "gQNAwnCobdMDtnebLpL2jf4350QwOymE", "dRJ3n5TbirTJDeON6upQokchUTJmTtSu", "43KhzPf8qbqk0SZtfSmXLCVXJtKHuuuO", "kYCENHGiqRDWZvuV9M2TmYzxFqbu31T5", "7NDfQDtGKt0HcNI2moZZTs031QkqKmSX"};
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public int A00;
    public int A01;
    public LinearLayout A02;
    public AbstractC9379cD A03;
    public C74786f A04;
    public C73063r A05;
    public C8535OT A06;
    public C8846TV A07;
    public AbstractC8737Rj A08;
    public C8738Rk A09;
    public String A0A;
    public List<C8650QK> A0B;
    public boolean A0C;
    public final C9237Zs A0D;
    public final C8377Lv A0E;

    public static String A0A(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0F = new byte[]{66, 71, 124, 71, 66, 87, 66, 124, 65, 86, 77, 71, 79, 70, Ascii.DC2, 5, Ascii.ETB, 1, Ascii.DC2, 4, 5, 4, 54, 9, 4, 5, Ascii.f52489SI, 33, 4, 36, 1, Ascii.DC4, 1, 34, Ascii.NAK, Ascii.f52490SO, 4, Ascii.f52482FF, 5};
    }

    static {
        A0C();
        A0H = (int) (AbstractC8345LP.A02 * 48.0f);
        A0I = (int) (AbstractC8345LP.A02 * 8.0f);
        A0J = (int) (AbstractC8345LP.A02 * 8.0f);
        A0L = (int) (AbstractC8345LP.A02 * 56.0f);
        A0K = (int) (AbstractC8345LP.A02 * 12.0f);
    }

    public C76449Z(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, InterfaceC8409MR interfaceC8409MR, C8003Fk c8003Fk) {
        super(c9237Zs, interfaceC8208J7, interfaceC8409MR, c8003Fk);
        this.A0E = new C8377Lv();
        this.A0C = false;
        super.A07 = true;
        super.A06 = new C8668Qc(c9237Zs, new C8944V5(), super.A0A.A0m(), interfaceC8409MR);
        this.A04 = c74786f;
        this.A0D = c9237Zs;
    }

    public C76449Z(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, InterfaceC8409MR interfaceC8409MR, C8005Fm c8005Fm) {
        super(c9237Zs, interfaceC8208J7, interfaceC8409MR, c8005Fm);
        this.A0E = new C8377Lv();
        this.A0C = false;
        this.A04 = c74786f;
        this.A0D = c9237Zs;
    }

    private AbstractC9379cD A00(Intent intent) {
        if (super.A07) {
            return (AbstractC9379cD) intent.getSerializableExtra(A0A(14, 25, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS));
        }
        return (AbstractC9379cD) intent.getSerializableExtra(A0A(0, 14, 36));
    }

    private final void A0D() {
        if (this.A02 != null) {
            this.A02.removeAllViews();
            if (A0G[3].charAt(5) != 'n') {
                throw new RuntimeException();
            }
            A0G[4] = "3JPxSaqJUpKyt95G35P4gQJAerHutmpA";
            this.A02 = null;
        }
        if (this.A05 != null) {
            this.A05.removeAllViews();
            this.A05.A1Q();
            this.A05 = null;
        }
        if (this.A06 != null) {
            this.A06.removeAllViews();
            this.A06 = null;
        }
    }

    private final void A0E(int i3, Bundle bundle) {
        int extraSpacing;
        int i4;
        int height;
        this.A02 = new LinearLayout(getContext());
        if (i3 == 1) {
            this.A02.setGravity(17);
        } else {
            this.A02.setGravity(48);
        }
        this.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A02.setOrientation(1);
        int i5 = AbstractC8345LP.A03.widthPixels;
        int i6 = AbstractC8345LP.A03.heightPixels;
        if (i3 == 1) {
            extraSpacing = Math.min(i5 - (A0I * 4), i6 / 2);
            i4 = (i5 - extraSpacing) / 8;
            height = i4 * 4;
        } else {
            extraSpacing = i6 - ((A0L + A0H) + (A0I * 4));
            i4 = A0I;
            height = i4 * 2;
        }
        this.A08 = new C8840TP(this);
        this.A09 = new C8738Rk(this, 1, new WeakReference(this.A08), this.A0D);
        this.A09.A0W(this.A00);
        this.A09.A0X(this.A01);
        this.A05 = new C73063r(this.A0D);
        this.A05.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.A07 = new C8846TV(this.A05, i3, this.A0B, this.A09, bundle);
        int extraSpacing2 = i4;
        int childSpacing = extraSpacing;
        this.A05.setAdapter(new C8841TQ(this.A0D, this.A0B, this.A03, super.A0C, this.A04, this.A09, this.A0E, getAudienceNetworkListener(), this.A0A, childSpacing, extraSpacing2, height, i3, this.A07, super.A0E));
        this.A05.A1f(this.A05.getOnScrollListener());
        if (i3 == 1) {
            A0G(this.A07);
        }
        this.A02.addView(this.A05);
        if (this.A06 != null) {
            this.A02.addView(this.A06);
        }
        if (C8187Im.A1p(this.A0D)) {
            this.A0D.A0A().AHO(this.A05, super.A0A.A1U(), false);
        }
        A0V(this.A02, false, i3);
    }

    private void A0F(AbstractC9379cD abstractC9379cD) {
        this.A03 = abstractC9379cD;
        this.A0A = this.A03.A1U();
        this.A00 = this.A03.A0O();
        this.A01 = this.A03.A0P();
        List<C71461F> listA1W = this.A03.A1W();
        List<AdInfo> adInfoList = new ArrayList<>(listA1W.size());
        this.A0B = adInfoList;
        for (int i3 = 0; i3 < listA1W.size(); i3++) {
            C71461F c71461f = listA1W.get(i3);
            List<C8650QK> list = this.A0B;
            int i4 = listA1W.size();
            list.add(new C8650QK(i3, i4, c71461f));
        }
    }

    private void A0G(C8846TV c8846tv) {
        new C7981FM().A0G(this.A05);
        c8846tv.A0Y(new C8839TO(this));
        this.A06 = new C8535OT(this.A0D, super.A05.A01(), this.A0B.size());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0J);
        layoutParams.setMargins(0, A0K, 0, 0);
        this.A06.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8964VP
    public final boolean A0b() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        AbstractC9379cD dataBundle = A00(intent);
        A0W(c74025q);
        A0F(dataBundle);
        A0E(c74025q.A05().getResources().getConfiguration().orientation, bundle);
        c74025q.A0A(new C8838TN(this, c74025q));
        AbstractC9379cD dataBundle2 = super.A0A;
        int unskippableSec = dataBundle2.A1P().A0E().A03();
        if (super.A07) {
            AbstractC9379cD dataBundle3 = super.A0A;
            unskippableSec = dataBundle3.A1P().A0E().A02();
        }
        if (unskippableSec > 0) {
            A0U(unskippableSec);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8964VP, com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        super.ACz(z2);
        if (this.A07 != null) {
            this.A07.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8964VP, com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        super.ADN(z2);
        this.A07.A0R();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
        if (this.A07 != null) {
            this.A07.A0W(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8964VP
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bundle bundle = new Bundle();
        AFx(bundle);
        A0D();
        A0E(configuration.orientation, bundle);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8964VP, com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        super.onDestroy();
        if (C8187Im.A1p(this.A0D)) {
            this.A0D.A0A().AHC(this.A05);
        }
        if (!TextUtils.isEmpty(this.A0A)) {
            super.A0C.A9x(this.A0A, new C8514O8().A03(this.A09).A02(this.A0E).A05());
        }
        A0D();
        this.A09.A0V();
        this.A09 = null;
        this.A08 = null;
        this.A0B = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0E.A06(this.A0D, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

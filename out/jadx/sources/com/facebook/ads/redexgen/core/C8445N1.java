package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.N1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8445N1 extends LinearLayout {
    public static final int A08 = (int) (AbstractC8345LP.A02 * 15.0f);
    public static final int A09 = (int) (AbstractC8345LP.A02 * 10.0f);
    public static final int A0A = (int) (AbstractC8345LP.A02 * 44.0f);
    public int A00;
    public boolean A01;
    public boolean A02;
    public final ImageView A03;
    public final LinearLayout A04;
    public final TextView A05;
    public final C9237Zs A06;
    public final C8525OJ A07;

    public C8445N1(C9237Zs c9237Zs, int i3, boolean z2) {
        super(c9237Zs);
        this.A01 = false;
        this.A06 = c9237Zs;
        this.A02 = z2;
        this.A03 = new ImageView(c9237Zs);
        this.A03.setPadding(A09, A09, A09, A09);
        this.A07 = new C8525OJ(c9237Zs, this.A02);
        this.A07.setProgress(0.0f);
        this.A07.setPadding(A09, A09, A09, A09);
        this.A05 = new TextView(c9237Zs);
        setOrientation(0);
        this.A04 = new LinearLayout(c9237Zs);
        this.A00 = i3;
        A00();
    }

    private void A00() {
        setToolbarActionMode(this.A00);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(A0A, A0A);
        AbstractC8385M3.A0Y(this.A05, true, 16);
        this.A05.setTextColor(-1);
        this.A05.setVisibility(8);
        this.A04.addView(this.A03, layoutParams2);
        this.A04.addView(this.A07, layoutParams2);
        addView(this.A04, layoutParams);
        LinearLayout.LayoutParams actionTextLayoutParams = new LinearLayout.LayoutParams(-2, -2);
        actionTextLayoutParams.gravity = 17;
        addView(this.A05, actionTextLayoutParams);
    }

    private void A01() {
        int i3;
        C8525OJ c8525oj = this.A07;
        int i4 = 8;
        if (this.A00 == 2 || this.A00 == 6) {
            i3 = this.A01 ? 4 : 0;
        } else {
            i3 = 8;
        }
        c8525oj.setVisibility(i3);
        ImageView imageView = this.A03;
        if (this.A00 == 5) {
            i4 = 4;
        } else if (this.A00 != 2 && this.A00 != 6) {
            i4 = 0;
        }
        imageView.setVisibility(i4);
    }

    public final void A02() {
        setVisibility(4);
    }

    public final void A03(float f3, int i3) {
        this.A07.A02(f3, i3);
    }

    public final void A04(C71551O c71551o, boolean z2, boolean z3) {
        int iA04 = c71551o.A04(z2);
        C8525OJ c8525oj = this.A07;
        int accentColor = AbstractC72442p.A01(iA04, 77);
        c8525oj.A03(accentColor, iA04, InterfaceC13347c3.d.b.f99517h);
        this.A03.setColorFilter(iA04);
        if (z3) {
            TextView textView = this.A05;
            int accentColor2 = AbstractC72442p.A01(-1, InterfaceC13347c3.d.b.f99517h);
            textView.setTextColor(accentColor2);
            return;
        }
        this.A05.setTextColor(iA04);
    }

    public final boolean A05() {
        return !this.A05.getText().toString().isEmpty();
    }

    public final boolean A06() {
        return (this.A00 == 2 || this.A00 == 4) ? false : true;
    }

    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public void setInitialUnskippableSeconds(int i3) {
        if (i3 > 0) {
            setToolbarActionMode(2);
        }
    }

    public void setProgress(float f3) {
        this.A07.setProgressWithAnimation(f3);
    }

    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A07.setOnClickListener(onClickListener);
    }

    public void setProgressImage(EnumC8393MB enumC8393MB) {
        this.A07.setImage(enumC8393MB);
    }

    public void setProgressImmediate(float f3) {
        this.A07.clearAnimation();
        this.A07.setProgress(f3);
    }

    public void setProgressSpinnerInvisible(boolean z2) {
        this.A01 = z2;
        A01();
    }

    public void setToolbarActionMode(int i3) {
        EnumC8393MB enumC8393MB;
        this.A06.A0E().ADn(i3);
        this.A00 = i3;
        A01();
        setVisibility(0);
        if (Build.VERSION.SDK_INT >= 16) {
            this.A03.setImageAlpha(255);
        }
        this.A03.setPadding(A09, A09, A09, A09);
        switch (i3) {
            case 0:
                enumC8393MB = EnumC8393MB.CROSS;
                break;
            case 1:
                enumC8393MB = !this.A02 ? EnumC8393MB.SKIP_ARROW : EnumC8393MB.REDESIGN_SKIP_ICON;
                break;
            case 2:
            default:
                enumC8393MB = EnumC8393MB.CROSS;
                break;
            case 3:
                enumC8393MB = EnumC8393MB.MINIMIZE_ARROW;
                break;
            case 4:
                enumC8393MB = EnumC8393MB.CROSS;
                this.A03.setVisibility(8);
                setVisibility(8);
                break;
            case 5:
                enumC8393MB = EnumC8393MB.CROSS;
                break;
            case 6:
                enumC8393MB = EnumC8393MB.CROSS;
                break;
            case 7:
                enumC8393MB = EnumC8393MB.CROSS;
                if (Build.VERSION.SDK_INT >= 16) {
                    this.A03.setImageAlpha(InterfaceC13347c3.d.b.f99517h);
                }
                this.A03.setPadding(A08, A08, A08, A08);
                break;
        }
        this.A03.setImageBitmap(AbstractC8394MC.A01(enumC8393MB));
        if (i3 == 1) {
            AbstractC8385M3.A0G(1005, this.A03);
            setVisibility(0);
        } else {
            AbstractC8385M3.A0G(1002, this.A03);
        }
    }

    public void setToolbarMessage(String str) {
        this.A05.setText(str);
        this.A05.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setToolbarMessageEnabled(boolean z2) {
        this.A05.setVisibility(z2 ? 0 : 4);
    }
}

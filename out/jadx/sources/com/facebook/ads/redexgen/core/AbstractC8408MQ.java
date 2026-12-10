package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8408MQ extends LinearLayout {
    public static int A00 = (int) (AbstractC8345LP.A02 * 56.0f);

    public abstract void A05();

    public abstract void A06();

    public abstract void A07();

    public abstract void A08(float f3, int i3);

    public abstract void A09(C71551O c71551o, boolean z2);

    public abstract boolean A0A();

    public abstract View getDetailsContainer();

    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    public abstract InterfaceC8407MP getToolbarListener();

    public abstract void setAdReportingVisible(boolean z2);

    public abstract void setCTAClickListener(View.OnClickListener onClickListener);

    public abstract void setCTAClickListener(ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui);

    public abstract void setFullscreen(boolean z2);

    public abstract void setPageDetails(C71661Z c71661z, String str, int i3, C71721f c71721f);

    public abstract void setPageDetailsVisible(boolean z2);

    public abstract void setProgress(float f3);

    public abstract void setProgressClickListener(View.OnClickListener onClickListener);

    public abstract void setProgressImage(EnumC8393MB enumC8393MB);

    public abstract void setProgressImmediate(float f3);

    public abstract void setProgressSpinnerInvisible(boolean z2);

    public abstract void setToolbarActionMessage(String str);

    public abstract void setToolbarActionMode(int i3);

    public abstract void setToolbarListener(InterfaceC8407MP interfaceC8407MP);

    public AbstractC8408MQ(Context context) {
        super(context);
    }
}

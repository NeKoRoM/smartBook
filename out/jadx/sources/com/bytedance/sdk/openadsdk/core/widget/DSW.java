package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes8.dex */
public class DSW extends com.bytedance.sdk.openadsdk.core.p176wN.AlY {

    /* JADX INFO: renamed from: Sg */
    private int f67067Sg;
    private float YFl;

    public DSW(Context context) {
        super(context);
        this.YFl = 2.25f;
        this.f67067Sg = 12;
        YFl();
    }

    public DSW(Context context, int i3, float f3) {
        super(context);
        this.YFl = f3;
        this.f67067Sg = i3;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public static com.bytedance.sdk.openadsdk.core.p176wN.AlY m59747Sg(Context context) {
        return new DSW(context, 28, 5.0f);
    }

    public static com.bytedance.sdk.openadsdk.core.p176wN.AlY YFl(Context context) {
        return new DSW(context);
    }

    private void YFl() {
        setBackground(AlY.YFl());
        setImageResource(C6133qO.AlY(getContext(), "tt_close_btn"));
        int iM60090tN = C6957GS.m60090tN(getContext(), this.YFl);
        setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.AlY, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iM60090tN = C6957GS.m60090tN(getContext(), this.f67067Sg);
            layoutParams.width = iM60090tN;
            layoutParams.height = iM60090tN;
        }
        super.setLayoutParams(layoutParams);
    }
}

package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC4272d0 extends Dialog {

    /* JADX INFO: renamed from: a */
    private ViewGroup f53772a;

    /* JADX INFO: renamed from: b */
    private AppLovinSdkUtils.Size f53773b;

    /* JADX INFO: renamed from: c */
    private Activity f53774c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f53775d;

    public DialogC4272d0(ViewGroup viewGroup, AppLovinSdkUtils.Size size, Activity activity) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        this.f53772a = viewGroup;
        this.f53773b = size;
        this.f53774c = activity;
        requestWindowFeature(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m47033a(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m47035b(View view) {
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f53775d.removeView(this.f53772a);
        super.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this.f53774c, this.f53773b.getWidth()), AppLovinSdkUtils.dpToPx(this.f53774c, this.f53773b.getHeight()));
        layoutParams.addRule(13);
        this.f53772a.setLayoutParams(layoutParams);
        int iDpToPx = AppLovinSdkUtils.dpToPx(this.f53774c, 60);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        ImageButton imageButton = new ImageButton(this.f53774c);
        imageButton.setLayoutParams(layoutParams2);
        imageButton.setImageDrawable(this.f53774c.getResources().getDrawable(C5388R.drawable.applovin_ic_x_mark));
        imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageButton.setColorFilter(-1);
        imageButton.setBackground(null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.su
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f59130b.m47033a(view);
            }
        });
        RelativeLayout relativeLayout = new RelativeLayout(this.f53774c);
        this.f53775d = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f53775d.setBackgroundColor(Integer.MIN_VALUE);
        this.f53775d.addView(imageButton);
        this.f53775d.addView(this.f53772a);
        this.f53775d.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.tu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f59307b.m47035b(view);
            }
        });
        setContentView(this.f53775d);
    }
}

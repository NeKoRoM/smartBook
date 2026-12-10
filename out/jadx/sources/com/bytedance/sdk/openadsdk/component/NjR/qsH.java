package com.bytedance.sdk.openadsdk.component.NjR;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes3.dex */
public class qsH {

    /* JADX INFO: renamed from: Sg */
    private static Drawable f65675Sg;
    private static boolean YFl;
    private TextView AlY;

    /* JADX INFO: renamed from: tN */
    private C6839lG f65676tN;

    /* JADX INFO: renamed from: tN */
    public static Drawable m58305tN() {
        return f65675Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58306Sg() {
        if (YFl) {
            return;
        }
        try {
            int iDSW = NjR.m58904Sg().DSW();
            if (iDSW != 0) {
                f65675Sg = C6707lG.YFl().getResources().getDrawable(iDSW);
            }
            YFl = true;
        } catch (Throwable unused) {
            YFl = true;
        }
    }

    public void YFl() {
        String strM58923vc = NjR.m58904Sg().m58923vc();
        if (TextUtils.isEmpty(strM58923vc)) {
            this.AlY.setVisibility(8);
        } else {
            this.AlY.setText(strM58923vc);
        }
        m58306Sg();
        try {
            Drawable drawable = f65675Sg;
            if (drawable == null) {
                this.f65676tN.setVisibility(8);
                return;
            }
            this.f65676tN.setImageDrawable(drawable);
            if (this.AlY.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f65676tN.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.f65676tN.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.f65676tN.setVisibility(8);
        }
    }

    public void YFl(AbstractC6474tN abstractC6474tN, Wwa wwa, float f3, float f4, boolean z2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (abstractC6474tN != null) {
            this.f65676tN = abstractC6474tN.getHostAppIcon();
            this.AlY = abstractC6474tN.getHostAppName();
            View userInfo = abstractC6474tN.getUserInfo();
            if (abstractC6474tN instanceof AlY) {
                C6839lG c6839lG = this.f65676tN;
                if (c6839lG != null && (layoutParams2 = c6839lG.getLayoutParams()) != null) {
                    if (wwa.SVa() == 1) {
                        int iM60090tN = C6957GS.m60090tN(this.f65676tN.getContext(), 40.0f);
                        layoutParams2.width = iM60090tN;
                        layoutParams2.height = iM60090tN;
                    } else {
                        int iM60090tN2 = C6957GS.m60090tN(this.f65676tN.getContext(), 30.0f);
                        layoutParams2.width = iM60090tN2;
                        layoutParams2.height = iM60090tN2;
                    }
                    this.f65676tN.setLayoutParams(layoutParams2);
                }
                if (this.AlY != null) {
                    if (wwa.SVa() == 1) {
                        this.AlY.setTextSize(30.0f);
                    } else {
                        this.AlY.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (wwa.SVa() == 1) {
                        layoutParams.height = C6957GS.m60090tN(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = C6957GS.m60090tN(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.NjR.qsH.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }
}

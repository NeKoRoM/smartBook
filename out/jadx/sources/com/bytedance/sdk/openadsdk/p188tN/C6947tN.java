package com.bytedance.sdk.openadsdk.p188tN;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.UZM;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6947tN implements UZM {
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private final Context f67418Sg;
    public YoT YFl;

    /* JADX INFO: renamed from: tN */
    private AlY f67419tN;

    /* JADX INFO: renamed from: wN */
    private UZM.YFl f67420wN;

    public C6947tN(Context context, String str, List<FilterWord> list, String str2, String str3) {
        if (!(context instanceof Activity)) {
            YoT.m57490Sg("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
        }
        this.f67418Sg = context;
        YFl(str, list, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY() {
        Context context = this.f67418Sg;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.YFl.isShowing()) {
            return;
        }
        this.YFl.show();
    }

    private void YFl(String str, List<FilterWord> list, String str2, String str3) {
        this.f67419tN = new AlY(this.f67418Sg, str, list, str3);
        YoT yoT = new YoT(this.f67418Sg, this.f67419tN.getDislikeManager());
        this.YFl = yoT;
        yoT.YFl(str, str2);
        this.YFl.YFl(str3);
        this.YFl.YFl(new YoT.YFl() { // from class: com.bytedance.sdk.openadsdk.tN.tN.1
            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58274Sg() {
                C6947tN.this.YFl();
            }

            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            public void YFl() {
            }

            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            public void YFl(int i3, FilterWord filterWord, String str4) {
                C6947tN.this.f67419tN.onSuggestionSubmit(str4);
                C6947tN.this.YFl();
            }

            @Override // com.bytedance.sdk.openadsdk.tN.YoT.YFl
            /* JADX INFO: renamed from: tN */
            public void mo58275tN() {
                C6947tN.this.YFl();
            }
        });
        this.f67419tN.YFl(new AlY.YFl() { // from class: com.bytedance.sdk.openadsdk.tN.tN.2
            @Override // com.bytedance.sdk.openadsdk.tN.AlY.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo60015Sg() {
                YoT.YFl("TTAdDislikeImpl", "onDislikeDismiss: ");
                try {
                    if (C6947tN.this.f67420wN != null) {
                        C6947tN.this.f67420wN.YFl();
                    }
                } catch (Throwable th) {
                    YoT.YFl("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.tN.AlY.YFl
            public void YFl() {
                C6947tN.this.YFl(true);
                if (C6947tN.this.f67419tN != null && C6947tN.this.f67419tN.isShowing()) {
                    C6947tN.this.f67419tN.hide();
                }
                C6947tN.this.AlY();
            }

            @Override // com.bytedance.sdk.openadsdk.tN.AlY.YFl
            public void YFl(int i3, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && C6947tN.this.f67420wN != null) {
                        C6947tN.this.f67420wN.YFl(i3, filterWord.getName());
                    }
                    YoT.YFl("TTAdDislikeImpl", "onDislikeSelected: " + i3 + ", " + filterWord.getName());
                } catch (Throwable th) {
                    YoT.YFl("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.UZM
    /* JADX INFO: renamed from: Sg */
    public void mo58966Sg() {
        AlY alY = this.f67419tN;
        if (alY != null) {
            alY.destroy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.UZM
    public void YFl() {
        Context context = this.f67418Sg;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.f67419tN.isShowing()) {
            return;
        }
        this.f67419tN.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.UZM
    public void YFl(UZM.YFl yFl) {
        this.f67420wN = yFl;
    }

    public void YFl(String str) {
        AlY alY = this.f67419tN;
        if (alY != null) {
            alY.YFl(str);
        }
    }

    public void YFl(boolean z2) {
        this.AlY = z2;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m60040tN() {
        return this.AlY;
    }
}

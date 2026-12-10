package com.p346my.target;

import android.content.Context;
import com.p346my.target.ads.Reward;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: renamed from: com.my.target.g2 */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17805g2 {

    /* JADX INFO: renamed from: com.my.target.g2$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
        void onClick();

        void onDismiss();

        void onDisplay();

        void onLoad();

        void onNoAd(IAdLoadingError iAdLoadingError);

        void onStartDisplaying();

        void onVideoCompleted();
    }

    /* JADX INFO: renamed from: com.my.target.g2$b */
    /* JADX INFO: loaded from: classes7.dex */
    public interface b {
        void onReward(Reward reward);
    }

    /* JADX INFO: renamed from: a */
    void mo116824a(Context context);

    /* JADX INFO: renamed from: a */
    void mo116825a(b bVar);

    /* JADX INFO: renamed from: b */
    String mo116826b();

    /* JADX INFO: renamed from: c */
    float mo116827c();

    void destroy();

    void dismiss();
}

package com.p346my.target;

import com.p346my.target.ads.MyTargetView;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: renamed from: com.my.target.j2 */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC17856j2 {

    /* JADX INFO: renamed from: com.my.target.j2$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117028a();

        /* JADX INFO: renamed from: a */
        void mo117029a(C17721b5 c17721b5);

        /* JADX INFO: renamed from: b */
        void mo117030b();

        /* JADX INFO: renamed from: c */
        void mo117031c();

        /* JADX INFO: renamed from: d */
        void mo117032d();

        void onClick();

        void onLoad();

        void onNoAd(IAdLoadingError iAdLoadingError);
    }

    /* JADX INFO: renamed from: a */
    void mo117023a();

    /* JADX INFO: renamed from: a */
    void mo117024a(MyTargetView.AdSize adSize);

    /* JADX INFO: renamed from: a */
    void mo117025a(a aVar);

    /* JADX INFO: renamed from: b */
    String mo117026b();

    /* JADX INFO: renamed from: c */
    float mo117027c();

    void destroy();

    void pause();

    void prepare();

    void start();

    void stop();
}

package com.mbridge.msdk.out;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class NativeListener {

    public interface FilpListener {
        void filpEvent(int i3);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface NativeAdListener {
        void onAdClick(Campaign campaign);

        void onAdFramesLoaded(List<Frame> list);

        void onAdLoadError(String str);

        void onAdLoaded(List<Campaign> list, int i3);

        void onLoggingImpression(int i3);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface NativeTrackingListener extends BaseTrackingListener {
        void onDismissLoading(Campaign campaign);

        void onDownloadFinish(Campaign campaign);

        void onDownloadProgress(int i3);

        void onDownloadStart(Campaign campaign);

        boolean onInterceptDefaultLoadingDialog();

        void onShowLoading(Campaign campaign);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class Template {
        private int adNum;

        /* JADX INFO: renamed from: id */
        private int f124969id;

        public Template(int i3, int i4) {
            this.f124969id = i3;
            this.adNum = i4;
        }

        public int getAdNum() {
            return this.adNum;
        }

        public int getId() {
            return this.f124969id;
        }

        public void setAdNum(int i3) {
            this.adNum = i3;
        }

        public void setId(int i3) {
            this.f124969id = i3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface TrackingExListener extends NativeTrackingListener {
        void onLeaveApp();
    }
}

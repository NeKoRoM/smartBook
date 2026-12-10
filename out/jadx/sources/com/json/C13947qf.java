package com.json;

/* JADX INFO: renamed from: com.ironsource.qf */
/* JADX INFO: loaded from: classes7.dex */
public class C13947qf {

    /* JADX INFO: renamed from: com.ironsource.qf$a */
    public enum a {
        None,
        Device,
        Controller
    }

    /* JADX INFO: renamed from: com.ironsource.qf$b */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        None,
        Loading,
        Loaded,
        Ready,
        Failed
    }

    /* JADX INFO: renamed from: com.ironsource.qf$c */
    /* JADX INFO: loaded from: classes8.dex */
    public enum c {
        Web,
        Native,
        None
    }

    /* JADX INFO: renamed from: com.ironsource.qf$d */
    /* JADX INFO: loaded from: classes12.dex */
    public enum d {
        MODE_0(0),
        MODE_1(1),
        MODE_2(2),
        MODE_3(3);


        /* JADX INFO: renamed from: a */
        private int f102661a;

        d(int i3) {
            this.f102661a = i3;
        }

        /* JADX INFO: renamed from: a */
        public int m97599a() {
            return this.f102661a;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qf$e */
    /* JADX INFO: loaded from: classes14.dex */
    public enum e {
        Banner,
        Interstitial,
        RewardedVideo,
        NativeAd,
        None
    }
}

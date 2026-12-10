package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes11.dex */
public interface BandwidthMeter {

    /* JADX INFO: loaded from: classes8.dex */
    public interface EventListener {
        void onBandwidthSample(int i3, long j3, long j4);
    }

    long getBitrateEstimate();
}

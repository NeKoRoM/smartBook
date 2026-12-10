package com.google.android.exoplayer2.source.rtsp;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class TransferRtpDataChannelFactory implements RtpDataChannel.Factory {

    /* JADX INFO: renamed from: a */
    private final long f78494a;

    public TransferRtpDataChannelFactory(long j3) {
        this.f78494a = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* JADX INFO: renamed from: a */
    public /* synthetic */ RtpDataChannel.Factory mo71825a() {
        return AbstractC10101a.m72117a(this);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* JADX INFO: renamed from: b */
    public RtpDataChannel mo71826b(int i3) {
        TransferRtpDataChannel transferRtpDataChannel = new TransferRtpDataChannel(this.f78494a);
        transferRtpDataChannel.mo70779b(RtpUtils.m71870a(i3 * 2));
        return transferRtpDataChannel;
    }
}

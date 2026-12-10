package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.upstream.DataSourceUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class UdpDataSourceRtpDataChannelFactory implements RtpDataChannel.Factory {

    /* JADX INFO: renamed from: a */
    private final long f78497a;

    public UdpDataSourceRtpDataChannelFactory(long j3) {
        this.f78497a = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* JADX INFO: renamed from: a */
    public RtpDataChannel.Factory mo71825a() {
        return new TransferRtpDataChannelFactory(this.f78497a);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel.Factory
    /* JADX INFO: renamed from: b */
    public RtpDataChannel mo71826b(int i3) throws IOException {
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel = new UdpDataSourceRtpDataChannel(this.f78497a);
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel2 = new UdpDataSourceRtpDataChannel(this.f78497a);
        try {
            udpDataSourceRtpDataChannel.mo70779b(RtpUtils.m71870a(0));
            int iMo71821c = udpDataSourceRtpDataChannel.mo71821c();
            boolean z2 = iMo71821c % 2 == 0;
            udpDataSourceRtpDataChannel2.mo70779b(RtpUtils.m71870a(z2 ? iMo71821c + 1 : iMo71821c - 1));
            if (z2) {
                udpDataSourceRtpDataChannel.m72116g(udpDataSourceRtpDataChannel2);
                return udpDataSourceRtpDataChannel;
            }
            udpDataSourceRtpDataChannel2.m72116g(udpDataSourceRtpDataChannel);
            return udpDataSourceRtpDataChannel2;
        } catch (IOException e3) {
            DataSourceUtil.m73287a(udpDataSourceRtpDataChannel);
            DataSourceUtil.m73287a(udpDataSourceRtpDataChannel2);
            throw e3;
        }
    }
}

package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC10205d;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class UdpDataSourceRtpDataChannel implements RtpDataChannel {

    /* JADX INFO: renamed from: a */
    private final UdpDataSource f78495a;

    /* JADX INFO: renamed from: b */
    private UdpDataSourceRtpDataChannel f78496b;

    public UdpDataSourceRtpDataChannel(long j3) {
        this.f78495a = new UdpDataSource(2000, Ints.m81710d(j3));
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        return this.f78495a.mo70779b(dataSpec);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: c */
    public int mo71821c() {
        int iM73406c = this.f78495a.m73406c();
        if (iM73406c == -1) {
            return -1;
        }
        return iM73406c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f78495a.close();
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel = this.f78496b;
        if (udpDataSourceRtpDataChannel != null) {
            udpDataSourceRtpDataChannel.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        this.f78495a.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: e */
    public String mo71822e() {
        int iMo71821c = mo71821c();
        Assertions.m73588g(iMo71821c != -1);
        return Util.m73963D("RTP/AVP;unicast;client_port=%d-%d", Integer.valueOf(iMo71821c), Integer.valueOf(iMo71821c + 1));
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: f */
    public boolean mo71823f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m72116g(UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel) {
        Assertions.m73582a(this != udpDataSourceRtpDataChannel);
        this.f78496b = udpDataSourceRtpDataChannel;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public /* synthetic */ Map getResponseHeaders() {
        return AbstractC10205d.m73565a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f78495a.getUri();
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: h */
    public RtspMessageChannel.InterleavedBinaryDataListener mo71824h() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws UdpDataSource.UdpDataSourceException {
        try {
            return this.f78495a.read(bArr, i3, i4);
        } catch (UdpDataSource.UdpDataSourceException e3) {
            if (e3.f80028b == 2002) {
                return -1;
            }
            throw e3;
        }
    }
}

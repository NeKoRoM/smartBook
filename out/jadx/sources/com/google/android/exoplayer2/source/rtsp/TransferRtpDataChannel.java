package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.BaseDataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class TransferRtpDataChannel extends BaseDataSource implements RtpDataChannel, RtspMessageChannel.InterleavedBinaryDataListener {

    /* JADX INFO: renamed from: e */
    private final LinkedBlockingQueue f78490e;

    /* JADX INFO: renamed from: f */
    private final long f78491f;

    /* JADX INFO: renamed from: g */
    private byte[] f78492g;

    /* JADX INFO: renamed from: h */
    private int f78493h;

    public TransferRtpDataChannel(long j3) {
        super(true);
        this.f78491f = j3;
        this.f78490e = new LinkedBlockingQueue();
        this.f78492g = new byte[0];
        this.f78493h = -1;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        this.f78493h = dataSpec.f80035a.getPort();
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: c */
    public int mo71821c() {
        return this.f78493h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: e */
    public String mo71822e() {
        Assertions.m73588g(this.f78493h != -1);
        return Util.m73963D("RTP/AVP/TCP;unicast;interleaved=%d-%d", Integer.valueOf(this.f78493h), Integer.valueOf(this.f78493h + 1));
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: f */
    public boolean mo71823f() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtspMessageChannel.InterleavedBinaryDataListener
    /* JADX INFO: renamed from: g */
    public void mo72048g(byte[] bArr) {
        this.f78490e.add(bArr);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.RtpDataChannel
    /* JADX INFO: renamed from: h */
    public RtspMessageChannel.InterleavedBinaryDataListener mo71824h() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int iMin = Math.min(i4, this.f78492g.length);
        System.arraycopy(this.f78492g, 0, bArr, i3, iMin);
        byte[] bArr2 = this.f78492g;
        this.f78492g = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (iMin == i4) {
            return iMin;
        }
        try {
            byte[] bArr3 = (byte[]) this.f78490e.poll(this.f78491f, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int iMin2 = Math.min(i4 - iMin, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i3 + iMin, iMin2);
            if (iMin2 < bArr3.length) {
                this.f78492g = Arrays.copyOfRange(bArr3, iMin2, bArr3.length);
            }
            return iMin + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }
}

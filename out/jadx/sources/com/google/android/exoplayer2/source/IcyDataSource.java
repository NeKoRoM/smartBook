package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class IcyDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f77002a;

    /* JADX INFO: renamed from: b */
    private final int f77003b;

    /* JADX INFO: renamed from: c */
    private final Listener f77004c;

    /* JADX INFO: renamed from: d */
    private final byte[] f77005d;

    /* JADX INFO: renamed from: e */
    private int f77006e;

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo70781a(ParsableByteArray parsableByteArray);
    }

    public IcyDataSource(DataSource dataSource, int i3, Listener listener) {
        Assertions.m73582a(i3 > 0);
        this.f77002a = dataSource;
        this.f77003b = i3;
        this.f77004c = listener;
        this.f77005d = new byte[1];
        this.f77006e = i3;
    }

    /* JADX INFO: renamed from: g */
    private boolean m70778g() {
        if (this.f77002a.read(this.f77005d, 0, 1) == -1) {
            return false;
        }
        int i3 = (this.f77005d[0] & 255) << 4;
        if (i3 == 0) {
            return true;
        }
        byte[] bArr = new byte[i3];
        int i4 = i3;
        int i5 = 0;
        while (i4 > 0) {
            int i6 = this.f77002a.read(bArr, i5, i4);
            if (i6 == -1) {
                return false;
            }
            i5 += i6;
            i4 -= i6;
        }
        while (i3 > 0 && bArr[i3 - 1] == 0) {
            i3--;
        }
        if (i3 > 0) {
            this.f77004c.mo70781a(new ParsableByteArray(bArr, i3));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f77002a.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f77002a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f77002a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (this.f77006e == 0) {
            if (!m70778g()) {
                return -1;
            }
            this.f77006e = this.f77003b;
        }
        int i5 = this.f77002a.read(bArr, i3, Math.min(this.f77006e, i4));
        if (i5 != -1) {
            this.f77006e -= i5;
        }
        return i5;
    }
}

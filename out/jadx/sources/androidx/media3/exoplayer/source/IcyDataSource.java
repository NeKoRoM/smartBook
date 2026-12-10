package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class IcyDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f42600a;

    /* JADX INFO: renamed from: b */
    private final int f42601b;

    /* JADX INFO: renamed from: c */
    private final Listener f42602c;

    /* JADX INFO: renamed from: d */
    private final byte[] f42603d;

    /* JADX INFO: renamed from: e */
    private int f42604e;

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo35978a(ParsableByteArray parsableByteArray);
    }

    public IcyDataSource(DataSource dataSource, int i3, Listener listener) {
        Assertions.m32640a(i3 > 0);
        this.f42600a = dataSource;
        this.f42601b = i3;
        this.f42602c = listener;
        this.f42603d = new byte[1];
        this.f42604e = i3;
    }

    /* JADX INFO: renamed from: d */
    private boolean m35977d() {
        if (this.f42600a.read(this.f42603d, 0, 1) == -1) {
            return false;
        }
        int i3 = (this.f42603d[0] & 255) << 4;
        if (i3 == 0) {
            return true;
        }
        byte[] bArr = new byte[i3];
        int i4 = i3;
        int i5 = 0;
        while (i4 > 0) {
            int i6 = this.f42600a.read(bArr, i5, i4);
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
            this.f42602c.mo35978a(new ParsableByteArray(bArr, i3));
        }
        return true;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f42600a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return this.f42600a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f42600a.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (this.f42604e == 0) {
            if (!m35977d()) {
                return -1;
            }
            this.f42604e = this.f42601b;
        }
        int i5 = this.f42600a.read(bArr, i3, Math.min(this.f42604e, i4));
        if (i5 != -1) {
            this.f42604e -= i5;
        }
        return i5;
    }
}

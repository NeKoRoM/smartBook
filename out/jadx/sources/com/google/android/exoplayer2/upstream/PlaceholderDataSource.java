package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class PlaceholderDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    public static final PlaceholderDataSource f80174a = new PlaceholderDataSource();

    /* JADX INFO: renamed from: b */
    public static final DataSource.Factory f80175b = new DataSource.Factory() { // from class: com.google.android.exoplayer2.upstream.i
        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public final DataSource createDataSource() {
            return PlaceholderDataSource.m73385g();
        }
    };

    private PlaceholderDataSource() {
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ PlaceholderDataSource m73385g() {
        return new PlaceholderDataSource();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public /* synthetic */ Map getResponseHeaders() {
        return AbstractC10205d.m73565a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        throw new UnsupportedOperationException();
    }
}

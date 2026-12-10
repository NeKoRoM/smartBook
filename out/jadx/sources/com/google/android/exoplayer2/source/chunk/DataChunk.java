package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class DataChunk extends Chunk {

    /* JADX INFO: renamed from: j */
    private byte[] f77484j;

    /* JADX INFO: renamed from: k */
    private volatile boolean f77485k;

    public DataChunk(DataSource dataSource, DataSpec dataSpec, int i3, Format format, int i4, Object obj, byte[] bArr) {
        super(dataSource, dataSpec, i3, format, i4, obj, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        this.f77484j = bArr == null ? Util.f80622f : bArr;
    }

    /* JADX INFO: renamed from: g */
    private void m71221g(int i3) {
        byte[] bArr = this.f77484j;
        if (bArr.length < i3 + Http2.INITIAL_MAX_FRAME_SIZE) {
            this.f77484j = Arrays.copyOf(bArr, bArr.length + Http2.INITIAL_MAX_FRAME_SIZE);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.f77485k = true;
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo71222e(byte[] bArr, int i3);

    /* JADX INFO: renamed from: f */
    public byte[] m71223f() {
        return this.f77484j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public final void load() {
        try {
            this.f77447i.mo70779b(this.f77440b);
            int i3 = 0;
            int i4 = 0;
            while (i3 != -1 && !this.f77485k) {
                m71221g(i4);
                i3 = this.f77447i.read(this.f77484j, i4, Http2.INITIAL_MAX_FRAME_SIZE);
                if (i3 != -1) {
                    i4 += i3;
                }
            }
            if (!this.f77485k) {
                mo71222e(this.f77484j, i4);
            }
        } finally {
            DataSourceUtil.m73287a(this.f77447i);
        }
    }
}

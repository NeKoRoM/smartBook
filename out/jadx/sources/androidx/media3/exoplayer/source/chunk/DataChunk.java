package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public abstract class DataChunk extends Chunk {

    /* JADX INFO: renamed from: j */
    private byte[] f43044j;

    /* JADX INFO: renamed from: k */
    private volatile boolean f43045k;

    public DataChunk(DataSource dataSource, DataSpec dataSpec, int i3, Format format, int i4, Object obj, byte[] bArr) {
        super(dataSource, dataSpec, i3, format, i4, obj, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        this.f43044j = bArr == null ? Util.f39948f : bArr;
    }

    /* JADX INFO: renamed from: g */
    private void m36355g(int i3) {
        byte[] bArr = this.f43044j;
        if (bArr.length < i3 + Http2.INITIAL_MAX_FRAME_SIZE) {
            this.f43044j = Arrays.copyOf(bArr, bArr.length + Http2.INITIAL_MAX_FRAME_SIZE);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.f43045k = true;
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo35094e(byte[] bArr, int i3);

    /* JADX INFO: renamed from: f */
    public byte[] m36356f() {
        return this.f43044j;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() {
        try {
            this.f43010i.mo33106b(this.f43003b);
            int i3 = 0;
            int i4 = 0;
            while (i3 != -1 && !this.f43045k) {
                m36355g(i4);
                i3 = this.f43010i.read(this.f43044j, i4, Http2.INITIAL_MAX_FRAME_SIZE);
                if (i3 != -1) {
                    i4 += i3;
                }
            }
            if (!this.f43045k) {
                mo35094e(this.f43044j, i4);
            }
        } finally {
            DataSourceUtil.m33122a(this.f43010i);
        }
    }
}

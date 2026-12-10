package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class DefaultLoadErrorHandlingPolicy implements LoadErrorHandlingPolicy {

    /* JADX INFO: renamed from: a */
    private final int f80120a;

    public DefaultLoadErrorHandlingPolicy() {
        this(-1);
    }

    public DefaultLoadErrorHandlingPolicy(int i3) {
        this.f80120a = i3;
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo73340a(long j3) {
        AbstractC10212h.m73581a(this, j3);
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: b */
    public int mo73341b(int i3) {
        int i4 = this.f80120a;
        if (i4 == -1) {
            return i3 == 7 ? 6 : 3;
        }
        return i4;
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: c */
    public long mo73342c(LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo) {
        IOException iOException = loadErrorInfo.f80146c;
        return ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.m73284a(iOException)) ? C16907C.TIME_UNSET : Math.min((loadErrorInfo.f80147d - 1) * 1000, 5000);
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: d */
    public LoadErrorHandlingPolicy.FallbackSelection mo73343d(LoadErrorHandlingPolicy.FallbackOptions fallbackOptions, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo) {
        if (!m73344e(loadErrorInfo.f80146c)) {
            return null;
        }
        if (fallbackOptions.m73357a(1)) {
            return new LoadErrorHandlingPolicy.FallbackSelection(1, 300000L);
        }
        if (fallbackOptions.m73357a(2)) {
            return new LoadErrorHandlingPolicy.FallbackSelection(2, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    protected boolean m73344e(IOException iOException) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i3 = ((HttpDataSource.InvalidResponseCodeException) iOException).f80130f;
        return i3 == 403 || i3 == 404 || i3 == 410 || i3 == 416 || i3 == 500 || i3 == 503;
    }
}

package androidx.media3.exoplayer.upstream;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public class DefaultLoadErrorHandlingPolicy implements LoadErrorHandlingPolicy {

    /* JADX INFO: renamed from: a */
    private final int f43472a;

    public DefaultLoadErrorHandlingPolicy() {
        this(-1);
    }

    public DefaultLoadErrorHandlingPolicy(int i3) {
        this.f43472a = i3;
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo36769a(long j3) {
        AbstractC3029e.m36819a(this, j3);
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: b */
    public int mo36770b(int i3) {
        int i4 = this.f43472a;
        if (i4 == -1) {
            return i3 == 7 ? 6 : 3;
        }
        return i4;
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: c */
    public LoadErrorHandlingPolicy.FallbackSelection mo36771c(LoadErrorHandlingPolicy.FallbackOptions fallbackOptions, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo) {
        if (!m36773e(loadErrorInfo.f43481c)) {
            return null;
        }
        if (fallbackOptions.m36774a(1)) {
            return new LoadErrorHandlingPolicy.FallbackSelection(1, 300000L);
        }
        if (fallbackOptions.m36774a(2)) {
            return new LoadErrorHandlingPolicy.FallbackSelection(2, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy
    /* JADX INFO: renamed from: d */
    public long mo36772d(LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo) {
        IOException iOException = loadErrorInfo.f43481c;
        return ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.m33119a(iOException)) ? C16907C.TIME_UNSET : Math.min((loadErrorInfo.f43482d - 1) * 1000, 5000);
    }

    /* JADX INFO: renamed from: e */
    protected boolean m36773e(IOException iOException) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i3 = ((HttpDataSource.InvalidResponseCodeException) iOException).f40145f;
        return i3 == 403 || i3 == 404 || i3 == 410 || i3 == 416 || i3 == 500 || i3 == 503;
    }
}

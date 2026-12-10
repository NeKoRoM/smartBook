package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.hls.HlsDataSourceFactory;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface HlsPlaylistTracker {

    /* JADX INFO: loaded from: classes7.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        HlsPlaylistTracker mo35366a(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface PlaylistEventListener {
        /* JADX INFO: renamed from: a */
        void mo35128a();

        /* JADX INFO: renamed from: c */
        boolean mo35130c(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class PlaylistResetException extends IOException {

        /* JADX INFO: renamed from: b */
        public final Uri f42076b;

        public PlaylistResetException(Uri uri) {
            this.f42076b = uri;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class PlaylistStuckException extends IOException {

        /* JADX INFO: renamed from: b */
        public final Uri f42077b;

        public PlaylistStuckException(Uri uri) {
            this.f42077b = uri;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface PrimaryPlaylistListener {
        /* JADX INFO: renamed from: J */
        void mo35146J(HlsMediaPlaylist hlsMediaPlaylist);
    }

    /* JADX INFO: renamed from: a */
    long mo35288a();

    /* JADX INFO: renamed from: b */
    void mo35289b(Uri uri);

    /* JADX INFO: renamed from: c */
    HlsMultivariantPlaylist mo35290c();

    /* JADX INFO: renamed from: d */
    void mo35291d(Uri uri);

    /* JADX INFO: renamed from: e */
    boolean mo35292e(Uri uri);

    /* JADX INFO: renamed from: f */
    boolean mo35293f();

    /* JADX INFO: renamed from: g */
    boolean mo35294g(Uri uri, long j3);

    /* JADX INFO: renamed from: h */
    void mo35295h();

    /* JADX INFO: renamed from: i */
    HlsMediaPlaylist mo35296i(Uri uri, boolean z2);

    /* JADX INFO: renamed from: k */
    void mo35297k(PlaylistEventListener playlistEventListener);

    /* JADX INFO: renamed from: l */
    void mo35298l(PlaylistEventListener playlistEventListener);

    /* JADX INFO: renamed from: n */
    void mo35299n(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, PrimaryPlaylistListener primaryPlaylistListener);

    void stop();
}

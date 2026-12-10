package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public interface HlsPlaylistTracker {

    /* JADX INFO: loaded from: classes4.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        HlsPlaylistTracker mo71771a(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface PlaylistEventListener {
        /* JADX INFO: renamed from: a */
        void mo71571a();

        /* JADX INFO: renamed from: c */
        boolean mo71572c(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2);
    }

    public static final class PlaylistResetException extends IOException {

        /* JADX INFO: renamed from: b */
        public final Uri f78174b;

        public PlaylistResetException(Uri uri) {
            this.f78174b = uri;
        }
    }

    public static final class PlaylistStuckException extends IOException {

        /* JADX INFO: renamed from: b */
        public final Uri f78175b;

        public PlaylistStuckException(Uri uri) {
            this.f78175b = uri;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface PrimaryPlaylistListener {
        /* JADX INFO: renamed from: H */
        void mo71584H(HlsMediaPlaylist hlsMediaPlaylist);
    }

    /* JADX INFO: renamed from: a */
    long mo71693a();

    /* JADX INFO: renamed from: b */
    void mo71694b(Uri uri);

    /* JADX INFO: renamed from: c */
    HlsMultivariantPlaylist mo71695c();

    /* JADX INFO: renamed from: d */
    void mo71696d(Uri uri);

    /* JADX INFO: renamed from: e */
    boolean mo71697e(Uri uri);

    /* JADX INFO: renamed from: f */
    boolean mo71698f();

    /* JADX INFO: renamed from: g */
    boolean mo71699g(Uri uri, long j3);

    /* JADX INFO: renamed from: h */
    void mo71700h();

    /* JADX INFO: renamed from: i */
    HlsMediaPlaylist mo71701i(Uri uri, boolean z2);

    /* JADX INFO: renamed from: j */
    void mo71702j(PlaylistEventListener playlistEventListener);

    /* JADX INFO: renamed from: k */
    void mo71703k(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, PrimaryPlaylistListener primaryPlaylistListener);

    /* JADX INFO: renamed from: l */
    void mo71704l(PlaylistEventListener playlistEventListener);

    void stop();
}

package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.util.Size;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface VideoSinkProvider {
    /* JADX INFO: renamed from: a */
    void mo36881a(VideoFrameMetadataListener videoFrameMetadataListener);

    /* JADX INFO: renamed from: b */
    void mo36882b(Format format);

    /* JADX INFO: renamed from: c */
    void mo36883c(Surface surface, Size size);

    /* JADX INFO: renamed from: d */
    VideoSink mo36884d();

    /* JADX INFO: renamed from: e */
    void mo36885e(List list);

    /* JADX INFO: renamed from: f */
    void mo36886f();

    /* JADX INFO: renamed from: g */
    void mo36887g(long j3);

    boolean isInitialized();

    void release();
}

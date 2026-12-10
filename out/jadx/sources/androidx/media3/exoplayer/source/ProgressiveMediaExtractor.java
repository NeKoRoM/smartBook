package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public interface ProgressiveMediaExtractor {

    /* JADX INFO: loaded from: classes5.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ProgressiveMediaExtractor mo36004a(PlayerId playerId);
    }

    /* JADX INFO: renamed from: a */
    long mo35873a();

    /* JADX INFO: renamed from: b */
    void mo35874b();

    /* JADX INFO: renamed from: c */
    void mo35875c(DataReader dataReader, Uri uri, Map map, long j3, long j4, ExtractorOutput extractorOutput);

    /* JADX INFO: renamed from: d */
    int mo35876d(PositionHolder positionHolder);

    void release();

    void seek(long j3, long j4);
}

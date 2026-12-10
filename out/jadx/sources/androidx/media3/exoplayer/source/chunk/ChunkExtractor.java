package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface ChunkExtractor {

    /* JADX INFO: loaded from: classes10.dex */
    public interface Factory {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface TrackOutputProvider {
        TrackOutput track(int i3, int i4);
    }

    /* JADX INFO: renamed from: a */
    boolean mo36322a(ExtractorInput extractorInput);

    /* JADX INFO: renamed from: b */
    void mo36323b(TrackOutputProvider trackOutputProvider, long j3, long j4);
}

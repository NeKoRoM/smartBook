package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class DefaultSsChunkSource implements SsChunkSource {

    /* JADX INFO: renamed from: a */
    private final LoaderErrorThrower f78615a;

    /* JADX INFO: renamed from: b */
    private final int f78616b;

    /* JADX INFO: renamed from: c */
    private final ChunkExtractor[] f78617c;

    /* JADX INFO: renamed from: d */
    private final DataSource f78618d;

    /* JADX INFO: renamed from: e */
    private final CmcdConfiguration f78619e;

    /* JADX INFO: renamed from: f */
    private ExoTrackSelection f78620f;

    /* JADX INFO: renamed from: g */
    private SsManifest f78621g;

    /* JADX INFO: renamed from: h */
    private int f78622h;

    /* JADX INFO: renamed from: i */
    private IOException f78623i;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Factory implements SsChunkSource.Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f78624a;

        public Factory(DataSource.Factory factory) {
            this.f78624a = factory;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource.Factory
        /* JADX INFO: renamed from: a */
        public SsChunkSource mo72155a(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i3, ExoTrackSelection exoTrackSelection, TransferListener transferListener, CmcdConfiguration cmcdConfiguration) {
            DataSource dataSourceCreateDataSource = this.f78624a.createDataSource();
            if (transferListener != null) {
                dataSourceCreateDataSource.mo70780d(transferListener);
            }
            return new DefaultSsChunkSource(loaderErrorThrower, ssManifest, i3, exoTrackSelection, dataSourceCreateDataSource, cmcdConfiguration);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class StreamElementIterator extends BaseMediaChunkIterator {

        /* JADX INFO: renamed from: e */
        private final SsManifest.StreamElement f78625e;

        /* JADX INFO: renamed from: f */
        private final int f78626f;

        public StreamElementIterator(SsManifest.StreamElement streamElement, int i3, int i4) {
            super(i4, streamElement.f78699k - 1);
            this.f78625e = streamElement;
            this.f78626f = i3;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: a */
        public long mo71225a() {
            return mo71226b() + this.f78625e.m72176c((int) m71166d());
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: b */
        public long mo71226b() {
            m71165c();
            return this.f78625e.m72178e((int) m71166d());
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i3, ExoTrackSelection exoTrackSelection, DataSource dataSource, CmcdConfiguration cmcdConfiguration) {
        this.f78615a = loaderErrorThrower;
        this.f78621g = ssManifest;
        this.f78616b = i3;
        this.f78620f = exoTrackSelection;
        this.f78618d = dataSource;
        this.f78619e = cmcdConfiguration;
        SsManifest.StreamElement streamElement = ssManifest.f78683f[i3];
        this.f78617c = new ChunkExtractor[exoTrackSelection.length()];
        for (int i4 = 0; i4 < this.f78617c.length; i4++) {
            int indexInTrackGroup = exoTrackSelection.getIndexInTrackGroup(i4);
            Format format = streamElement.f78698j[indexInTrackGroup];
            TrackEncryptionBox[] trackEncryptionBoxArr = format.f73600q != null ? ((SsManifest.ProtectionElement) Assertions.m73586e(ssManifest.f78682e)).f78688c : null;
            int i5 = streamElement.f78689a;
            this.f78617c[i4] = new BundledChunkExtractor(new FragmentedMp4Extractor(3, null, new Track(indexInTrackGroup, i5, streamElement.f78691c, C16907C.TIME_UNSET, ssManifest.f78684g, format, 0, trackEncryptionBoxArr, i5 == 2 ? 4 : 0, null, null)), streamElement.f78689a, format);
        }
    }

    /* JADX INFO: renamed from: i */
    private static MediaChunk m72151i(Format format, DataSource dataSource, Uri uri, int i3, long j3, long j4, long j5, int i4, Object obj, ChunkExtractor chunkExtractor, CmcdHeadersFactory cmcdHeadersFactory) {
        return new ContainerMediaChunk(dataSource, new DataSpec.Builder().m73302i(uri).m73298e(cmcdHeadersFactory == null ? ImmutableMap.m80234p() : cmcdHeadersFactory.m73241a()).m73294a(), format, i4, obj, j3, j4, j5, C16907C.TIME_UNSET, i3, 1, j3, chunkExtractor);
    }

    /* JADX INFO: renamed from: j */
    private long m72152j(long j3) {
        SsManifest ssManifest = this.f78621g;
        if (!ssManifest.f78681d) {
            return C16907C.TIME_UNSET;
        }
        SsManifest.StreamElement streamElement = ssManifest.f78683f[this.f78616b];
        int i3 = streamElement.f78699k - 1;
        return (streamElement.m72178e(i3) + streamElement.m72176c(i3)) - j3;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource
    /* JADX INFO: renamed from: a */
    public void mo72153a(ExoTrackSelection exoTrackSelection) {
        this.f78620f = exoTrackSelection;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: b */
    public long mo71213b(long j3, SeekParameters seekParameters) {
        SsManifest.StreamElement streamElement = this.f78621g.f78683f[this.f78616b];
        int iM72177d = streamElement.m72177d(j3);
        long jM72178e = streamElement.m72178e(iM72177d);
        return seekParameters.m68037a(j3, jM72178e, (jM72178e >= j3 || iM72177d >= streamElement.f78699k + (-1)) ? jM72178e : streamElement.m72178e(iM72177d + 1));
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: c */
    public boolean mo71214c(long j3, Chunk chunk, List list) {
        if (this.f78623i != null) {
            return false;
        }
        return this.f78620f.mo70851g(j3, chunk, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: d */
    public boolean mo71215d(Chunk chunk, boolean z2, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo73343d = loadErrorHandlingPolicy.mo73343d(TrackSelectionUtil.m72844c(this.f78620f), loadErrorInfo);
        if (z2 && fallbackSelectionMo73343d != null && fallbackSelectionMo73343d.f80142a == 2) {
            ExoTrackSelection exoTrackSelection = this.f78620f;
            if (exoTrackSelection.mo70847c(exoTrackSelection.mo70852i(chunk.f77442d), fallbackSelectionMo73343d.f80143b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource
    /* JADX INFO: renamed from: e */
    public void mo72154e(SsManifest ssManifest) {
        SsManifest.StreamElement[] streamElementArr = this.f78621g.f78683f;
        int i3 = this.f78616b;
        SsManifest.StreamElement streamElement = streamElementArr[i3];
        int i4 = streamElement.f78699k;
        SsManifest.StreamElement streamElement2 = ssManifest.f78683f[i3];
        if (i4 == 0 || streamElement2.f78699k == 0) {
            this.f78622h += i4;
        } else {
            int i5 = i4 - 1;
            long jM72178e = streamElement.m72178e(i5) + streamElement.m72176c(i5);
            long jM72178e2 = streamElement2.m72178e(0);
            if (jM72178e <= jM72178e2) {
                this.f78622h += i4;
            } else {
                this.f78622h += streamElement.m72177d(jM72178e2);
            }
        }
        this.f78621g = ssManifest;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: f */
    public void mo71216f(Chunk chunk) {
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public int getPreferredQueueSize(long j3, List list) {
        return (this.f78623i != null || this.f78620f.length() < 2) ? list.size() : this.f78620f.evaluateQueueSize(j3, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: h */
    public final void mo71217h(long j3, long j4, List list, ChunkHolder chunkHolder) {
        int iMo71218e;
        long j5 = j4;
        if (this.f78623i != null) {
            return;
        }
        SsManifest ssManifest = this.f78621g;
        SsManifest.StreamElement streamElement = ssManifest.f78683f[this.f78616b];
        if (streamElement.f78699k == 0) {
            chunkHolder.f77449b = !ssManifest.f78681d;
            return;
        }
        if (list.isEmpty()) {
            iMo71218e = streamElement.m72177d(j5);
        } else {
            iMo71218e = (int) (((MediaChunk) list.get(list.size() - 1)).mo71218e() - ((long) this.f78622h));
            if (iMo71218e < 0) {
                this.f78623i = new BehindLiveWindowException();
                return;
            }
        }
        if (iMo71218e >= streamElement.f78699k) {
            chunkHolder.f77449b = !this.f78621g.f78681d;
            return;
        }
        long j6 = j5 - j3;
        long jM72152j = m72152j(j3);
        int length = this.f78620f.length();
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[length];
        for (int i3 = 0; i3 < length; i3++) {
            mediaChunkIteratorArr[i3] = new StreamElementIterator(streamElement, this.f78620f.getIndexInTrackGroup(i3), iMo71218e);
        }
        this.f78620f.mo70470h(j3, j6, jM72152j, list, mediaChunkIteratorArr);
        long jM72178e = streamElement.m72178e(iMo71218e);
        long jM72176c = jM72178e + streamElement.m72176c(iMo71218e);
        if (!list.isEmpty()) {
            j5 = C16907C.TIME_UNSET;
        }
        long j7 = j5;
        int i4 = iMo71218e + this.f78622h;
        int selectedIndex = this.f78620f.getSelectedIndex();
        ChunkExtractor chunkExtractor = this.f78617c[selectedIndex];
        Uri uriM72174a = streamElement.m72174a(this.f78620f.getIndexInTrackGroup(selectedIndex), iMo71218e);
        CmcdConfiguration cmcdConfiguration = this.f78619e;
        chunkHolder.f77448a = m72151i(this.f78620f.getSelectedFormat(), this.f78618d, uriM72174a, i4, jM72178e, jM72176c, j7, this.f78620f.getSelectionReason(), this.f78620f.getSelectionData(), chunkExtractor, cmcdConfiguration == null ? null : new CmcdHeadersFactory(cmcdConfiguration, this.f78620f, j6, "s", this.f78621g.f78681d).m73242d(jM72176c - jM72178e).m73243e(CmcdHeadersFactory.m73240c(this.f78620f)));
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public void maybeThrowError() throws IOException {
        IOException iOException = this.f78623i;
        if (iOException != null) {
            throw iOException;
        }
        this.f78615a.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public void release() {
        for (ChunkExtractor chunkExtractor : this.f78617c) {
            chunkExtractor.release();
        }
    }
}

package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<SsChunkSource>> {

    /* JADX INFO: renamed from: b */
    private final SsChunkSource.Factory f78633b;

    /* JADX INFO: renamed from: c */
    private final TransferListener f78634c;

    /* JADX INFO: renamed from: d */
    private final LoaderErrorThrower f78635d;

    /* JADX INFO: renamed from: f */
    private final DrmSessionManager f78636f;

    /* JADX INFO: renamed from: g */
    private final CmcdConfiguration f78637g;

    /* JADX INFO: renamed from: h */
    private final DrmSessionEventListener.EventDispatcher f78638h;

    /* JADX INFO: renamed from: i */
    private final LoadErrorHandlingPolicy f78639i;

    /* JADX INFO: renamed from: j */
    private final MediaSourceEventListener.EventDispatcher f78640j;

    /* JADX INFO: renamed from: k */
    private final Allocator f78641k;

    /* JADX INFO: renamed from: l */
    private final TrackGroupArray f78642l;

    /* JADX INFO: renamed from: m */
    private final CompositeSequenceableLoaderFactory f78643m;

    /* JADX INFO: renamed from: n */
    private MediaPeriod.Callback f78644n;

    /* JADX INFO: renamed from: o */
    private SsManifest f78645o;

    /* JADX INFO: renamed from: p */
    private ChunkSampleStream[] f78646p;

    /* JADX INFO: renamed from: q */
    private SequenceableLoader f78647q;

    public SsMediaPeriod(SsManifest ssManifest, SsChunkSource.Factory factory, TransferListener transferListener, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, LoaderErrorThrower loaderErrorThrower, Allocator allocator) {
        this.f78645o = ssManifest;
        this.f78633b = factory;
        this.f78634c = transferListener;
        this.f78635d = loaderErrorThrower;
        this.f78637g = cmcdConfiguration;
        this.f78636f = drmSessionManager;
        this.f78638h = eventDispatcher;
        this.f78639i = loadErrorHandlingPolicy;
        this.f78640j = eventDispatcher2;
        this.f78641k = allocator;
        this.f78643m = compositeSequenceableLoaderFactory;
        this.f78642l = m72157h(ssManifest, drmSessionManager);
        ChunkSampleStream[] chunkSampleStreamArrM72158i = m72158i(0);
        this.f78646p = chunkSampleStreamArrM72158i;
        this.f78647q = compositeSequenceableLoaderFactory.mo70700a(chunkSampleStreamArrM72158i);
    }

    /* JADX INFO: renamed from: a */
    private ChunkSampleStream m72156a(ExoTrackSelection exoTrackSelection, long j3) {
        int iM71038c = this.f78642l.m71038c(exoTrackSelection.getTrackGroup());
        return new ChunkSampleStream(this.f78645o.f78683f[iM71038c].f78689a, null, null, this.f78633b.mo72155a(this.f78635d, this.f78645o, iM71038c, exoTrackSelection, this.f78634c, this.f78637g), this, this.f78641k, j3, this.f78636f, this.f78638h, this.f78639i, this.f78640j);
    }

    /* JADX INFO: renamed from: h */
    private static TrackGroupArray m72157h(SsManifest ssManifest, DrmSessionManager drmSessionManager) {
        TrackGroup[] trackGroupArr = new TrackGroup[ssManifest.f78683f.length];
        int i3 = 0;
        while (true) {
            SsManifest.StreamElement[] streamElementArr = ssManifest.f78683f;
            if (i3 >= streamElementArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            Format[] formatArr = streamElementArr[i3].f78698j;
            Format[] formatArr2 = new Format[formatArr.length];
            for (int i4 = 0; i4 < formatArr.length; i4++) {
                Format format = formatArr[i4];
                formatArr2[i4] = format.m67571c(drmSessionManager.mo69157c(format));
            }
            trackGroupArr[i3] = new TrackGroup(Integer.toString(i3), formatArr2);
            i3++;
        }
    }

    /* JADX INFO: renamed from: i */
    private static ChunkSampleStream[] m72158i(int i3) {
        return new ChunkSampleStream[i3];
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        for (ChunkSampleStream chunkSampleStream : this.f78646p) {
            if (chunkSampleStream.f77450b == 2) {
                return chunkSampleStream.m71202b(j3, seekParameters);
            }
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        return this.f78647q.continueLoading(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        ExoTrackSelection exoTrackSelection;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            SampleStream sampleStream = sampleStreamArr[i3];
            if (sampleStream != null) {
                ChunkSampleStream chunkSampleStream = (ChunkSampleStream) sampleStream;
                if (exoTrackSelectionArr[i3] == null || !zArr[i3]) {
                    chunkSampleStream.m71208y();
                    sampleStreamArr[i3] = null;
                } else {
                    ((SsChunkSource) chunkSampleStream.m71203n()).mo72153a(exoTrackSelectionArr[i3]);
                    arrayList.add(chunkSampleStream);
                }
            }
            if (sampleStreamArr[i3] == null && (exoTrackSelection = exoTrackSelectionArr[i3]) != null) {
                ChunkSampleStream chunkSampleStreamM72156a = m72156a(exoTrackSelection, j3);
                arrayList.add(chunkSampleStreamM72156a);
                sampleStreamArr[i3] = chunkSampleStreamM72156a;
                zArr2[i3] = true;
            }
        }
        ChunkSampleStream[] chunkSampleStreamArrM72158i = m72158i(arrayList.size());
        this.f78646p = chunkSampleStreamArrM72158i;
        arrayList.toArray(chunkSampleStreamArrM72158i);
        this.f78647q = this.f78643m.mo70700a(this.f78646p);
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        for (ChunkSampleStream chunkSampleStream : this.f78646p) {
            chunkSampleStream.discardBuffer(j3, z2);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f78644n = callback;
        callback.mo67545g(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f78647q.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f78647q.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.f78642l;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f78647q.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo67543e(ChunkSampleStream chunkSampleStream) {
        this.f78644n.mo67543e(this);
    }

    /* JADX INFO: renamed from: k */
    public void m72160k() {
        for (ChunkSampleStream chunkSampleStream : this.f78646p) {
            chunkSampleStream.m71208y();
        }
        this.f78644n = null;
    }

    /* JADX INFO: renamed from: l */
    public void m72161l(SsManifest ssManifest) {
        this.f78645o = ssManifest;
        for (ChunkSampleStream chunkSampleStream : this.f78646p) {
            ((SsChunkSource) chunkSampleStream.m71203n()).mo72154e(ssManifest);
        }
        this.f78644n.mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() {
        this.f78635d.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f78647q.reevaluateBuffer(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        for (ChunkSampleStream chunkSampleStream : this.f78646p) {
            chunkSampleStream.m71200B(j3);
        }
        return j3;
    }
}

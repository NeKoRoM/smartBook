package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    private final MediaPeriod[] f42664b;

    /* JADX INFO: renamed from: d */
    private final CompositeSequenceableLoaderFactory f42666d;

    /* JADX INFO: renamed from: h */
    private MediaPeriod.Callback f42669h;

    /* JADX INFO: renamed from: i */
    private TrackGroupArray f42670i;

    /* JADX INFO: renamed from: k */
    private SequenceableLoader f42672k;

    /* JADX INFO: renamed from: f */
    private final ArrayList f42667f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final HashMap f42668g = new HashMap();

    /* JADX INFO: renamed from: c */
    private final IdentityHashMap f42665c = new IdentityHashMap();

    /* JADX INFO: renamed from: j */
    private MediaPeriod[] f42671j = new MediaPeriod[0];

    /* JADX INFO: loaded from: classes5.dex */
    private static final class ForwardingTrackSelection implements ExoTrackSelection {

        /* JADX INFO: renamed from: a */
        private final ExoTrackSelection f42673a;

        /* JADX INFO: renamed from: b */
        private final TrackGroup f42674b;

        public ForwardingTrackSelection(ExoTrackSelection exoTrackSelection, TrackGroup trackGroup) {
            this.f42673a = exoTrackSelection;
            this.f42674b = trackGroup;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: a */
        public long mo36044a() {
            return this.f42673a.mo36044a();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: b */
        public boolean mo36045b(int i3, long j3) {
            return this.f42673a.mo36045b(i3, j3);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: c */
        public boolean mo36046c(int i3, long j3) {
            return this.f42673a.mo36046c(i3, j3);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: d */
        public void mo36047d() {
            this.f42673a.mo36047d();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public void disable() {
            this.f42673a.disable();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: e */
        public void mo36048e() {
            this.f42673a.mo36048e();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public void enable() {
            this.f42673a.enable();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingTrackSelection)) {
                return false;
            }
            ForwardingTrackSelection forwardingTrackSelection = (ForwardingTrackSelection) obj;
            return this.f42673a.equals(forwardingTrackSelection.f42673a) && this.f42674b.equals(forwardingTrackSelection.f42674b);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int evaluateQueueSize(long j3, List list) {
            return this.f42673a.evaluateQueueSize(j3, list);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: f */
        public void mo36049f(boolean z2) {
            this.f42673a.mo36049f(z2);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: g */
        public boolean mo36050g(long j3, Chunk chunk, List list) {
            return this.f42673a.mo36050g(j3, chunk, list);
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public Format getFormat(int i3) {
            return this.f42673a.getFormat(i3);
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public int getIndexInTrackGroup(int i3) {
            return this.f42673a.getIndexInTrackGroup(i3);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public Format getSelectedFormat() {
            return this.f42673a.getSelectedFormat();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return this.f42673a.getSelectedIndex();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectedIndexInTrackGroup() {
            return this.f42673a.getSelectedIndexInTrackGroup();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return this.f42673a.getSelectionData();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return this.f42673a.getSelectionReason();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public TrackGroup getTrackGroup() {
            return this.f42674b;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: h */
        public void mo35099h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
            this.f42673a.mo35099h(j3, j4, j5, list, mediaChunkIteratorArr);
        }

        public int hashCode() {
            return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f42674b.hashCode()) * 31) + this.f42673a.hashCode();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public int indexOf(int i3) {
            return this.f42673a.indexOf(i3);
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public int length() {
            return this.f42673a.length();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public void onPlaybackSpeed(float f3) {
            this.f42673a.onPlaybackSpeed(f3);
        }
    }

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, long[] jArr, MediaPeriod... mediaPeriodArr) {
        this.f42666d = compositeSequenceableLoaderFactory;
        this.f42664b = mediaPeriodArr;
        this.f42672k = compositeSequenceableLoaderFactory.mo35899a(new SequenceableLoader[0]);
        for (int i3 = 0; i3 < mediaPeriodArr.length; i3++) {
            long j3 = jArr[i3];
            if (j3 != 0) {
                this.f42664b[i3] = new TimeOffsetMediaPeriod(mediaPeriodArr[i3], j3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public MediaPeriod m36042a(int i3) {
        MediaPeriod mediaPeriod = this.f42664b[i3];
        return mediaPeriod instanceof TimeOffsetMediaPeriod ? ((TimeOffsetMediaPeriod) mediaPeriod).m36213a() : mediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: b */
    public boolean mo35129b(LoadingInfo loadingInfo) {
        if (this.f42667f.isEmpty()) {
            return this.f42672k.mo35129b(loadingInfo);
        }
        int size = this.f42667f.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((MediaPeriod) this.f42667f.get(i3)).mo35129b(loadingInfo);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo35131d(long j3, SeekParameters seekParameters) {
        MediaPeriod[] mediaPeriodArr = this.f42671j;
        return (mediaPeriodArr.length > 0 ? mediaPeriodArr[0] : this.f42664b[0]).mo35131d(j3, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        for (MediaPeriod mediaPeriod : this.f42671j) {
            mediaPeriod.discardBuffer(j3, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: e */
    public long mo35132e(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        Integer num;
        int[] iArr = new int[exoTrackSelectionArr.length];
        int[] iArr2 = new int[exoTrackSelectionArr.length];
        int i3 = 0;
        while (true) {
            num = null;
            if (i3 >= exoTrackSelectionArr.length) {
                break;
            }
            SampleStream sampleStream = sampleStreamArr[i3];
            num = sampleStream != null ? (Integer) this.f42665c.get(sampleStream) : null;
            iArr[i3] = num == null ? -1 : num.intValue();
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (exoTrackSelection != null) {
                String str = exoTrackSelection.getTrackGroup().f39524c;
                iArr2[i3] = Integer.parseInt(str.substring(0, str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER)));
            } else {
                iArr2[i3] = -1;
            }
            i3++;
        }
        this.f42665c.clear();
        int length = exoTrackSelectionArr.length;
        SampleStream[] sampleStreamArr2 = new SampleStream[length];
        SampleStream[] sampleStreamArr3 = new SampleStream[exoTrackSelectionArr.length];
        Object[] objArr = new ExoTrackSelection[exoTrackSelectionArr.length];
        ArrayList arrayList = new ArrayList(this.f42664b.length);
        long j4 = j3;
        int i4 = 0;
        while (i4 < this.f42664b.length) {
            for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
                sampleStreamArr3[i5] = iArr[i5] == i4 ? sampleStreamArr[i5] : num;
                if (iArr2[i5] == i4) {
                    ExoTrackSelection exoTrackSelection2 = (ExoTrackSelection) Assertions.m32644e(exoTrackSelectionArr[i5]);
                    objArr[i5] = new ForwardingTrackSelection(exoTrackSelection2, (TrackGroup) Assertions.m32644e((TrackGroup) this.f42668g.get(exoTrackSelection2.getTrackGroup())));
                } else {
                    objArr[i5] = num;
                }
            }
            int i6 = i4;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jMo35132e = this.f42664b[i4].mo35132e(objArr, zArr, sampleStreamArr3, zArr2, j4);
            if (i6 == 0) {
                j4 = jMo35132e;
            } else if (jMo35132e != j4) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z2 = false;
            for (int i7 = 0; i7 < exoTrackSelectionArr.length; i7++) {
                if (iArr2[i7] == i6) {
                    SampleStream sampleStream2 = (SampleStream) Assertions.m32644e(sampleStreamArr3[i7]);
                    sampleStreamArr2[i7] = sampleStreamArr3[i7];
                    this.f42665c.put(sampleStream2, Integer.valueOf(i6));
                    z2 = true;
                } else if (iArr[i7] == i6) {
                    Assertions.m32646g(sampleStreamArr3[i7] == 0);
                }
            }
            if (z2) {
                arrayList2.add(this.f42664b[i6]);
            }
            i4 = i6 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            num = null;
        }
        System.arraycopy(sampleStreamArr2, 0, sampleStreamArr, 0, length);
        MediaPeriod[] mediaPeriodArr = (MediaPeriod[]) arrayList.toArray(new MediaPeriod[0]);
        this.f42671j = mediaPeriodArr;
        this.f42672k = this.f42666d.mo35899a(mediaPeriodArr);
        return j4;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo35133f(MediaPeriod.Callback callback, long j3) {
        this.f42669h = callback;
        Collections.addAll(this.f42667f, this.f42664b);
        for (MediaPeriod mediaPeriod : this.f42664b) {
            mediaPeriod.mo35133f(this, j3);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo33808g(MediaPeriod mediaPeriod) {
        this.f42667f.remove(mediaPeriod);
        if (!this.f42667f.isEmpty()) {
            return;
        }
        int i3 = 0;
        for (MediaPeriod mediaPeriod2 : this.f42664b) {
            i3 += mediaPeriod2.getTrackGroups().f42897b;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f42664b;
            if (i4 >= mediaPeriodArr.length) {
                this.f42670i = new TrackGroupArray(trackGroupArr);
                ((MediaPeriod.Callback) Assertions.m32644e(this.f42669h)).mo33808g(this);
                return;
            }
            TrackGroupArray trackGroups = mediaPeriodArr[i4].getTrackGroups();
            int i6 = trackGroups.f42897b;
            int i7 = 0;
            while (i7 < i6) {
                TrackGroup trackGroupM36219b = trackGroups.m36219b(i7);
                TrackGroup trackGroupM32403b = trackGroupM36219b.m32403b(i4 + StringUtils.PROCESS_POSTFIX_DELIMITER + trackGroupM36219b.f39524c);
                this.f42668g.put(trackGroupM32403b, trackGroupM36219b);
                trackGroupArr[i5] = trackGroupM32403b;
                i7++;
                i5++;
            }
            i4++;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f42672k.getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f42672k.getNextLoadPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) Assertions.m32644e(this.f42670i);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo33809h(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m32644e(this.f42669h)).mo33809h(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        return this.f42672k.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public void maybeThrowPrepareError() {
        for (MediaPeriod mediaPeriod : this.f42664b) {
            mediaPeriod.maybeThrowPrepareError();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long readDiscontinuity() {
        long j3 = -9223372036854775807L;
        for (MediaPeriod mediaPeriod : this.f42671j) {
            long discontinuity = mediaPeriod.readDiscontinuity();
            if (discontinuity == C16907C.TIME_UNSET) {
                if (j3 != C16907C.TIME_UNSET && mediaPeriod.seekToUs(j3) != j3) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j3 == C16907C.TIME_UNSET) {
                for (MediaPeriod mediaPeriod2 : this.f42671j) {
                    if (mediaPeriod2 == mediaPeriod) {
                        break;
                    }
                    if (mediaPeriod2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j3 = discontinuity;
            } else if (discontinuity != j3) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j3;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f42672k.reevaluateBuffer(j3);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public long seekToUs(long j3) {
        long jSeekToUs = this.f42671j[0].seekToUs(j3);
        int i3 = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f42671j;
            if (i3 >= mediaPeriodArr.length) {
                return jSeekToUs;
            }
            if (mediaPeriodArr[i3].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i3++;
        }
    }
}

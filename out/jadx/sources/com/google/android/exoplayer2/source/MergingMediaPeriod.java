package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: b */
    private final MediaPeriod[] f77065b;

    /* JADX INFO: renamed from: d */
    private final CompositeSequenceableLoaderFactory f77067d;

    /* JADX INFO: renamed from: h */
    private MediaPeriod.Callback f77070h;

    /* JADX INFO: renamed from: i */
    private TrackGroupArray f77071i;

    /* JADX INFO: renamed from: k */
    private SequenceableLoader f77073k;

    /* JADX INFO: renamed from: f */
    private final ArrayList f77068f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final HashMap f77069g = new HashMap();

    /* JADX INFO: renamed from: c */
    private final IdentityHashMap f77066c = new IdentityHashMap();

    /* JADX INFO: renamed from: j */
    private MediaPeriod[] f77072j = new MediaPeriod[0];

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ForwardingTrackSelection implements ExoTrackSelection {

        /* JADX INFO: renamed from: a */
        private final ExoTrackSelection f77074a;

        /* JADX INFO: renamed from: b */
        private final TrackGroup f77075b;

        public ForwardingTrackSelection(ExoTrackSelection exoTrackSelection, TrackGroup trackGroup) {
            this.f77074a = exoTrackSelection;
            this.f77075b = trackGroup;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: a */
        public long mo70845a() {
            return this.f77074a.mo70845a();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: b */
        public boolean mo70846b(int i3, long j3) {
            return this.f77074a.mo70846b(i3, j3);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: c */
        public boolean mo70847c(int i3, long j3) {
            return this.f77074a.mo70847c(i3, j3);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: d */
        public void mo70848d() {
            this.f77074a.mo70848d();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public void disable() {
            this.f77074a.disable();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: e */
        public void mo70849e() {
            this.f77074a.mo70849e();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public void enable() {
            this.f77074a.enable();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingTrackSelection)) {
                return false;
            }
            ForwardingTrackSelection forwardingTrackSelection = (ForwardingTrackSelection) obj;
            return this.f77074a.equals(forwardingTrackSelection.f77074a) && this.f77075b.equals(forwardingTrackSelection.f77075b);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int evaluateQueueSize(long j3, List list) {
            return this.f77074a.evaluateQueueSize(j3, list);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: f */
        public void mo70850f(boolean z2) {
            this.f77074a.mo70850f(z2);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: g */
        public boolean mo70851g(long j3, Chunk chunk, List list) {
            return this.f77074a.mo70851g(j3, chunk, list);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public Format getFormat(int i3) {
            return this.f77074a.getFormat(i3);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getIndexInTrackGroup(int i3) {
            return this.f77074a.getIndexInTrackGroup(i3);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public Format getSelectedFormat() {
            return this.f77074a.getSelectedFormat();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectedIndex() {
            return this.f77074a.getSelectedIndex();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectedIndexInTrackGroup() {
            return this.f77074a.getSelectedIndexInTrackGroup();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public Object getSelectionData() {
            return this.f77074a.getSelectionData();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public int getSelectionReason() {
            return this.f77074a.getSelectionReason();
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public TrackGroup getTrackGroup() {
            return this.f77075b;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: h */
        public void mo70470h(long j3, long j4, long j5, List list, MediaChunkIterator[] mediaChunkIteratorArr) {
            this.f77074a.mo70470h(j3, j4, j5, list, mediaChunkIteratorArr);
        }

        public int hashCode() {
            return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f77075b.hashCode()) * 31) + this.f77074a.hashCode();
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        /* JADX INFO: renamed from: i */
        public int mo70852i(Format format) {
            return this.f77074a.mo70852i(format);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int indexOf(int i3) {
            return this.f77074a.indexOf(i3);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int length() {
            return this.f77074a.length();
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        public void onPlaybackSpeed(float f3) {
            this.f77074a.onPlaybackSpeed(f3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class TimeOffsetMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

        /* JADX INFO: renamed from: b */
        private final MediaPeriod f77076b;

        /* JADX INFO: renamed from: c */
        private final long f77077c;

        /* JADX INFO: renamed from: d */
        private MediaPeriod.Callback f77078d;

        public TimeOffsetMediaPeriod(MediaPeriod mediaPeriod, long j3) {
            this.f77076b = mediaPeriod;
            this.f77077c = j3;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: b */
        public long mo70674b(long j3, SeekParameters seekParameters) {
            return this.f77076b.mo70674b(j3 - this.f77077c, seekParameters) + this.f77077c;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean continueLoading(long j3) {
            return this.f77076b.continueLoading(j3 - this.f77077c);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: d */
        public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
            SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
            int i3 = 0;
            while (true) {
                SampleStream sampleStreamM70855b = null;
                if (i3 >= sampleStreamArr.length) {
                    break;
                }
                TimeOffsetSampleStream timeOffsetSampleStream = (TimeOffsetSampleStream) sampleStreamArr[i3];
                if (timeOffsetSampleStream != null) {
                    sampleStreamM70855b = timeOffsetSampleStream.m70855b();
                }
                sampleStreamArr2[i3] = sampleStreamM70855b;
                i3++;
            }
            long jMo70675d = this.f77076b.mo70675d(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j3 - this.f77077c);
            for (int i4 = 0; i4 < sampleStreamArr.length; i4++) {
                SampleStream sampleStream = sampleStreamArr2[i4];
                if (sampleStream == null) {
                    sampleStreamArr[i4] = null;
                } else {
                    SampleStream sampleStream2 = sampleStreamArr[i4];
                    if (sampleStream2 == null || ((TimeOffsetSampleStream) sampleStream2).m70855b() != sampleStream) {
                        sampleStreamArr[i4] = new TimeOffsetSampleStream(sampleStream, this.f77077c);
                    }
                }
            }
            return jMo70675d + this.f77077c;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void discardBuffer(long j3, boolean z2) {
            this.f77076b.discardBuffer(j3 - this.f77077c, z2);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* JADX INFO: renamed from: f */
        public void mo70676f(MediaPeriod.Callback callback, long j3) {
            this.f77078d = callback;
            this.f77076b.mo70676f(this, j3 - this.f77077c);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: g */
        public void mo67545g(MediaPeriod mediaPeriod) {
            ((MediaPeriod.Callback) Assertions.m73586e(this.f77078d)).mo67545g(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getBufferedPositionUs() {
            long bufferedPositionUs = this.f77076b.getBufferedPositionUs();
            if (bufferedPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f77077c + bufferedPositionUs;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            long nextLoadPositionUs = this.f77076b.getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f77077c + nextLoadPositionUs;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public TrackGroupArray getTrackGroups() {
            return this.f77076b.getTrackGroups();
        }

        @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo67543e(MediaPeriod mediaPeriod) {
            ((MediaPeriod.Callback) Assertions.m73586e(this.f77078d)).mo67543e(this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return this.f77076b.isLoading();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public void maybeThrowPrepareError() {
            this.f77076b.maybeThrowPrepareError();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long readDiscontinuity() {
            long discontinuity = this.f77076b.readDiscontinuity();
            return discontinuity == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : this.f77077c + discontinuity;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public void reevaluateBuffer(long j3) {
            this.f77076b.reevaluateBuffer(j3 - this.f77077c);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        public long seekToUs(long j3) {
            return this.f77076b.seekToUs(j3 - this.f77077c) + this.f77077c;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class TimeOffsetSampleStream implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final SampleStream f77079b;

        /* JADX INFO: renamed from: c */
        private final long f77080c;

        public TimeOffsetSampleStream(SampleStream sampleStream, long j3) {
            this.f77079b = sampleStream;
            this.f77080c = j3;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            int iMo70681a = this.f77079b.mo70681a(formatHolder, decoderInputBuffer, i3);
            if (iMo70681a == -4) {
                decoderInputBuffer.f75034h = Math.max(0L, decoderInputBuffer.f75034h + this.f77080c);
            }
            return iMo70681a;
        }

        /* JADX INFO: renamed from: b */
        public SampleStream m70855b() {
            return this.f77079b;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return this.f77079b.isReady();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() {
            this.f77079b.maybeThrowError();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            return this.f77079b.skipData(j3 - this.f77080c);
        }
    }

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, long[] jArr, MediaPeriod... mediaPeriodArr) {
        this.f77067d = compositeSequenceableLoaderFactory;
        this.f77065b = mediaPeriodArr;
        this.f77073k = compositeSequenceableLoaderFactory.mo70700a(new SequenceableLoader[0]);
        for (int i3 = 0; i3 < mediaPeriodArr.length; i3++) {
            long j3 = jArr[i3];
            if (j3 != 0) {
                this.f77065b[i3] = new TimeOffsetMediaPeriod(mediaPeriodArr[i3], j3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public MediaPeriod m70843a(int i3) {
        MediaPeriod mediaPeriod = this.f77065b[i3];
        return mediaPeriod instanceof TimeOffsetMediaPeriod ? ((TimeOffsetMediaPeriod) mediaPeriod).f77076b : mediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        MediaPeriod[] mediaPeriodArr = this.f77072j;
        return (mediaPeriodArr.length > 0 ? mediaPeriodArr[0] : this.f77065b[0]).mo70674b(j3, seekParameters);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        if (this.f77068f.isEmpty()) {
            return this.f77073k.continueLoading(j3);
        }
        int size = this.f77068f.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((MediaPeriod) this.f77068f.get(i3)).continueLoading(j3);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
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
            num = sampleStream != null ? (Integer) this.f77066c.get(sampleStream) : null;
            iArr[i3] = num == null ? -1 : num.intValue();
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i3];
            if (exoTrackSelection != null) {
                String str = exoTrackSelection.getTrackGroup().f77297c;
                iArr2[i3] = Integer.parseInt(str.substring(0, str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER)));
            } else {
                iArr2[i3] = -1;
            }
            i3++;
        }
        this.f77066c.clear();
        int length = exoTrackSelectionArr.length;
        SampleStream[] sampleStreamArr2 = new SampleStream[length];
        SampleStream[] sampleStreamArr3 = new SampleStream[exoTrackSelectionArr.length];
        Object[] objArr = new ExoTrackSelection[exoTrackSelectionArr.length];
        ArrayList arrayList = new ArrayList(this.f77065b.length);
        long j4 = j3;
        int i4 = 0;
        while (i4 < this.f77065b.length) {
            for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
                sampleStreamArr3[i5] = iArr[i5] == i4 ? sampleStreamArr[i5] : num;
                if (iArr2[i5] == i4) {
                    ExoTrackSelection exoTrackSelection2 = (ExoTrackSelection) Assertions.m73586e(exoTrackSelectionArr[i5]);
                    objArr[i5] = new ForwardingTrackSelection(exoTrackSelection2, (TrackGroup) Assertions.m73586e((TrackGroup) this.f77069g.get(exoTrackSelection2.getTrackGroup())));
                } else {
                    objArr[i5] = num;
                }
            }
            int i6 = i4;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jMo70675d = this.f77065b[i4].mo70675d(objArr, zArr, sampleStreamArr3, zArr2, j4);
            if (i6 == 0) {
                j4 = jMo70675d;
            } else if (jMo70675d != j4) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z2 = false;
            for (int i7 = 0; i7 < exoTrackSelectionArr.length; i7++) {
                if (iArr2[i7] == i6) {
                    SampleStream sampleStream2 = (SampleStream) Assertions.m73586e(sampleStreamArr3[i7]);
                    sampleStreamArr2[i7] = sampleStreamArr3[i7];
                    this.f77066c.put(sampleStream2, Integer.valueOf(i6));
                    z2 = true;
                } else if (iArr[i7] == i6) {
                    Assertions.m73588g(sampleStreamArr3[i7] == 0);
                }
            }
            if (z2) {
                arrayList2.add(this.f77065b[i6]);
            }
            i4 = i6 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            num = null;
        }
        System.arraycopy(sampleStreamArr2, 0, sampleStreamArr, 0, length);
        MediaPeriod[] mediaPeriodArr = (MediaPeriod[]) arrayList.toArray(new MediaPeriod[0]);
        this.f77072j = mediaPeriodArr;
        this.f77073k = this.f77067d.mo70700a(mediaPeriodArr);
        return j4;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        for (MediaPeriod mediaPeriod : this.f77072j) {
            mediaPeriod.discardBuffer(j3, z2);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f77070h = callback;
        Collections.addAll(this.f77068f, this.f77065b);
        for (MediaPeriod mediaPeriod : this.f77065b) {
            mediaPeriod.mo70676f(this, j3);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: g */
    public void mo67545g(MediaPeriod mediaPeriod) {
        this.f77068f.remove(mediaPeriod);
        if (!this.f77068f.isEmpty()) {
            return;
        }
        int i3 = 0;
        for (MediaPeriod mediaPeriod2 : this.f77065b) {
            i3 += mediaPeriod2.getTrackGroups().f77304b;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f77065b;
            if (i4 >= mediaPeriodArr.length) {
                this.f77071i = new TrackGroupArray(trackGroupArr);
                ((MediaPeriod.Callback) Assertions.m73586e(this.f77070h)).mo67545g(this);
                return;
            }
            TrackGroupArray trackGroups = mediaPeriodArr[i4].getTrackGroups();
            int i6 = trackGroups.f77304b;
            int i7 = 0;
            while (i7 < i6) {
                TrackGroup trackGroupM71037b = trackGroups.m71037b(i7);
                TrackGroup trackGroupM71031b = trackGroupM71037b.m71031b(i4 + StringUtils.PROCESS_POSTFIX_DELIMITER + trackGroupM71037b.f77297c);
                this.f77069g.put(trackGroupM71031b, trackGroupM71037b);
                trackGroupArr[i5] = trackGroupM71031b;
                i7++;
                i5++;
            }
            i4++;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.f77073k.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.f77073k.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) Assertions.m73586e(this.f77071i);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo67543e(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m73586e(this.f77070h)).mo67543e(this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f77073k.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() {
        for (MediaPeriod mediaPeriod : this.f77065b) {
            mediaPeriod.maybeThrowPrepareError();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        long j3 = -9223372036854775807L;
        for (MediaPeriod mediaPeriod : this.f77072j) {
            long discontinuity = mediaPeriod.readDiscontinuity();
            if (discontinuity == C16907C.TIME_UNSET) {
                if (j3 != C16907C.TIME_UNSET && mediaPeriod.seekToUs(j3) != j3) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j3 == C16907C.TIME_UNSET) {
                for (MediaPeriod mediaPeriod2 : this.f77072j) {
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

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
        this.f77073k.reevaluateBuffer(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        long jSeekToUs = this.f77072j[0].seekToUs(j3);
        int i3 = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f77072j;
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

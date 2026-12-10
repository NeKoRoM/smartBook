package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class EventSampleStream implements SampleStream {

    /* JADX INFO: renamed from: b */
    private final Format f77634b;

    /* JADX INFO: renamed from: d */
    private long[] f77636d;

    /* JADX INFO: renamed from: f */
    private boolean f77637f;

    /* JADX INFO: renamed from: g */
    private EventStream f77638g;

    /* JADX INFO: renamed from: h */
    private boolean f77639h;

    /* JADX INFO: renamed from: i */
    private int f77640i;

    /* JADX INFO: renamed from: c */
    private final EventMessageEncoder f77635c = new EventMessageEncoder();

    /* JADX INFO: renamed from: j */
    private long f77641j = C16907C.TIME_UNSET;

    public EventSampleStream(EventStream eventStream, Format format, boolean z2) {
        this.f77634b = format;
        this.f77638g = eventStream;
        this.f77636d = eventStream.f77708b;
        m71362d(eventStream, z2);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* JADX INFO: renamed from: a */
    public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
        int i4 = this.f77640i;
        boolean z2 = i4 == this.f77636d.length;
        if (z2 && !this.f77637f) {
            decoderInputBuffer.m69052l(4);
            return -4;
        }
        if ((i3 & 2) != 0 || !this.f77639h) {
            formatHolder.f73643b = this.f77634b;
            this.f77639h = true;
            return -5;
        }
        if (z2) {
            return -3;
        }
        if ((i3 & 1) == 0) {
            this.f77640i = i4 + 1;
        }
        if ((i3 & 4) == 0) {
            byte[] bArrM70295a = this.f77635c.m70295a(this.f77638g.f77707a[i4]);
            decoderInputBuffer.m69062n(bArrM70295a.length);
            decoderInputBuffer.f75032f.put(bArrM70295a);
        }
        decoderInputBuffer.f75034h = this.f77636d[i4];
        decoderInputBuffer.m69052l(1);
        return -4;
    }

    /* JADX INFO: renamed from: b */
    public String m71360b() {
        return this.f77638g.m71468a();
    }

    /* JADX INFO: renamed from: c */
    public void m71361c(long j3) {
        int iM74021e = Util.m74021e(this.f77636d, j3, true, false);
        this.f77640i = iM74021e;
        if (!this.f77637f || iM74021e != this.f77636d.length) {
            j3 = C16907C.TIME_UNSET;
        }
        this.f77641j = j3;
    }

    /* JADX INFO: renamed from: d */
    public void m71362d(EventStream eventStream, boolean z2) {
        int i3 = this.f77640i;
        long j3 = i3 == 0 ? -9223372036854775807L : this.f77636d[i3 - 1];
        this.f77637f = z2;
        this.f77638g = eventStream;
        long[] jArr = eventStream.f77708b;
        this.f77636d = jArr;
        long j4 = this.f77641j;
        if (j4 != C16907C.TIME_UNSET) {
            m71361c(j4);
        } else if (j3 != C16907C.TIME_UNSET) {
            this.f77640i = Util.m74021e(jArr, j3, false, false);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() {
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long j3) {
        int iMax = Math.max(this.f77640i, Util.m74021e(this.f77636d, j3, true, false));
        int i3 = iMax - this.f77640i;
        this.f77640i = iMax;
        return i3;
    }
}

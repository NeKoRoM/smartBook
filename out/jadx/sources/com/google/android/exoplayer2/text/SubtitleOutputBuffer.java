package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.DecoderOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class SubtitleOutputBuffer extends DecoderOutputBuffer implements Subtitle {

    /* JADX INFO: renamed from: f */
    private Subtitle f78830f;

    /* JADX INFO: renamed from: g */
    private long f78831g;

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo69043b() {
        super.mo69043b();
        this.f78830f = null;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        return ((Subtitle) Assertions.m73586e(this.f78830f)).getCues(j3 - this.f78831g);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        return ((Subtitle) Assertions.m73586e(this.f78830f)).getEventTime(i3) + this.f78831g;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return ((Subtitle) Assertions.m73586e(this.f78830f)).getEventTimeCount();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        return ((Subtitle) Assertions.m73586e(this.f78830f)).getNextEventTimeIndex(j3 - this.f78831g);
    }

    /* JADX INFO: renamed from: n */
    public void m72250n(long j3, Subtitle subtitle, long j4) {
        this.f75040c = j3;
        this.f78830f = subtitle;
        if (j4 != Long.MAX_VALUE) {
            j3 = j4;
        }
        this.f78831g = j3;
    }
}

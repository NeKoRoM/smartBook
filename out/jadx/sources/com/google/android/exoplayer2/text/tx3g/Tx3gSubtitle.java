package com.google.android.exoplayer2.text.tx3g;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class Tx3gSubtitle implements Subtitle {

    /* JADX INFO: renamed from: c */
    public static final Tx3gSubtitle f79149c = new Tx3gSubtitle();

    /* JADX INFO: renamed from: b */
    private final List f79150b;

    private Tx3gSubtitle() {
        this.f79150b = Collections.emptyList();
    }

    public Tx3gSubtitle(Cue cue) {
        this.f79150b = Collections.singletonList(cue);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        return j3 >= 0 ? this.f79150b : Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m73582a(i3 == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        return j3 < 0 ? 0 : -1;
    }
}

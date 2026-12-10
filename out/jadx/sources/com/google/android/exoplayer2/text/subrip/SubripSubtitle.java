package com.google.android.exoplayer2.text.subrip;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
final class SubripSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final Cue[] f79068b;

    /* JADX INFO: renamed from: c */
    private final long[] f79069c;

    public SubripSubtitle(Cue[] cueArr, long[] jArr) {
        this.f79068b = cueArr;
        this.f79069c = jArr;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        Cue cue;
        int iM74033i = Util.m74033i(this.f79069c, j3, true, false);
        return (iM74033i == -1 || (cue = this.f79068b[iM74033i]) == Cue.f78760t) ? Collections.emptyList() : Collections.singletonList(cue);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m73582a(i3 >= 0);
        Assertions.m73582a(i3 < this.f79069c.length);
        return this.f79069c[i3];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f79069c.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM74021e = Util.m74021e(this.f79069c, j3, false, false);
        if (iM74021e < this.f79069c.length) {
            return iM74021e;
        }
        return -1;
    }
}

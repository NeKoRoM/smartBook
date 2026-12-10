package com.google.android.exoplayer2.text.ttml;

import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class TtmlSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final TtmlNode f79137b;

    /* JADX INFO: renamed from: c */
    private final long[] f79138c;

    /* JADX INFO: renamed from: d */
    private final Map f79139d;

    /* JADX INFO: renamed from: f */
    private final Map f79140f;

    /* JADX INFO: renamed from: g */
    private final Map f79141g;

    public TtmlSubtitle(TtmlNode ttmlNode, Map map, Map map2, Map map3) {
        this.f79137b = ttmlNode;
        this.f79140f = map2;
        this.f79141g = map3;
        this.f79139d = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f79138c = ttmlNode.m72451j();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        return this.f79137b.m72450h(j3, this.f79139d, this.f79140f, this.f79141g);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        return this.f79138c[i3];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f79138c.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM74021e = Util.m74021e(this.f79138c, j3, false, false);
        if (iM74021e < this.f79138c.length) {
            return iM74021e;
        }
        return -1;
    }
}

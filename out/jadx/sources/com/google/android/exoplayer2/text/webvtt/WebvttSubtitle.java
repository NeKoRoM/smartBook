package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class WebvttSubtitle implements Subtitle {

    /* JADX INFO: renamed from: b */
    private final List f79204b;

    /* JADX INFO: renamed from: c */
    private final long[] f79205c;

    /* JADX INFO: renamed from: d */
    private final long[] f79206d;

    public WebvttSubtitle(List list) {
        this.f79204b = Collections.unmodifiableList(new ArrayList(list));
        this.f79205c = new long[list.size() * 2];
        for (int i3 = 0; i3 < list.size(); i3++) {
            WebvttCueInfo webvttCueInfo = (WebvttCueInfo) list.get(i3);
            int i4 = i3 * 2;
            long[] jArr = this.f79205c;
            jArr[i4] = webvttCueInfo.f79175b;
            jArr[i4 + 1] = webvttCueInfo.f79176c;
        }
        long[] jArr2 = this.f79205c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f79206d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m72592b(WebvttCueInfo webvttCueInfo, WebvttCueInfo webvttCueInfo2) {
        return Long.compare(webvttCueInfo.f79175b, webvttCueInfo2.f79175b);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public List getCues(long j3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < this.f79204b.size(); i3++) {
            long[] jArr = this.f79205c;
            int i4 = i3 * 2;
            if (jArr[i4] <= j3 && j3 < jArr[i4 + 1]) {
                WebvttCueInfo webvttCueInfo = (WebvttCueInfo) this.f79204b.get(i3);
                Cue cue = webvttCueInfo.f79174a;
                if (cue.f78771g == -3.4028235E38f) {
                    arrayList2.add(webvttCueInfo);
                } else {
                    arrayList.add(cue);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.exoplayer2.text.webvtt.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WebvttSubtitle.m72592b((WebvttCueInfo) obj, (WebvttCueInfo) obj2);
            }
        });
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList.add(((WebvttCueInfo) arrayList2.get(i5)).f79174a.m72208b().m72216h((-1) - i5, 1).m72209a());
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m73582a(i3 >= 0);
        Assertions.m73582a(i3 < this.f79206d.length);
        return this.f79206d[i3];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.f79206d.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM74021e = Util.m74021e(this.f79206d, j3, false, false);
        if (iM74021e < this.f79206d.length) {
            return iM74021e;
        }
        return -1;
    }
}

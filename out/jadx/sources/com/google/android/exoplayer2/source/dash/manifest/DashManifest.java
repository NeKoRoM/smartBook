package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DashManifest implements FilterableManifest<DashManifest> {

    /* JADX INFO: renamed from: a */
    public final long f77677a;

    /* JADX INFO: renamed from: b */
    public final long f77678b;

    /* JADX INFO: renamed from: c */
    public final long f77679c;

    /* JADX INFO: renamed from: d */
    public final boolean f77680d;

    /* JADX INFO: renamed from: e */
    public final long f77681e;

    /* JADX INFO: renamed from: f */
    public final long f77682f;

    /* JADX INFO: renamed from: g */
    public final long f77683g;

    /* JADX INFO: renamed from: h */
    public final long f77684h;

    /* JADX INFO: renamed from: i */
    public final UtcTimingElement f77685i;

    /* JADX INFO: renamed from: j */
    public final ServiceDescriptionElement f77686j;

    /* JADX INFO: renamed from: k */
    public final Uri f77687k;

    /* JADX INFO: renamed from: l */
    public final ProgramInformation f77688l;

    /* JADX INFO: renamed from: m */
    private final List f77689m;

    public DashManifest(long j3, long j4, long j5, boolean z2, long j6, long j7, long j8, long j9, ProgramInformation programInformation, UtcTimingElement utcTimingElement, ServiceDescriptionElement serviceDescriptionElement, Uri uri, List list) {
        this.f77677a = j3;
        this.f77678b = j4;
        this.f77679c = j5;
        this.f77680d = z2;
        this.f77681e = j6;
        this.f77682f = j7;
        this.f77683g = j8;
        this.f77684h = j9;
        this.f77688l = programInformation;
        this.f77685i = utcTimingElement;
        this.f77687k = uri;
        this.f77686j = serviceDescriptionElement;
        this.f77689m = list == null ? Collections.emptyList() : list;
    }

    /* JADX INFO: renamed from: b */
    private static ArrayList m71388b(List list, LinkedList linkedList) {
        StreamKey streamKey = (StreamKey) linkedList.poll();
        int i3 = streamKey.f76843b;
        ArrayList arrayList = new ArrayList();
        do {
            int i4 = streamKey.f76844c;
            AdaptationSet adaptationSet = (AdaptationSet) list.get(i4);
            List list2 = adaptationSet.f77669c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add((Representation) list2.get(streamKey.f76845d));
                streamKey = (StreamKey) linkedList.poll();
                if (streamKey.f76843b != i3) {
                    break;
                }
            } while (streamKey.f76844c == i4);
            arrayList.add(new AdaptationSet(adaptationSet.f77667a, adaptationSet.f77668b, arrayList2, adaptationSet.f77670d, adaptationSet.f77671e, adaptationSet.f77672f));
        } while (streamKey.f76843b == i3);
        linkedList.addFirst(streamKey);
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DashManifest copy(List list) {
        long j3;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j4 = 0;
        int i3 = 0;
        while (true) {
            int iM71391d = m71391d();
            j3 = C16907C.TIME_UNSET;
            if (i3 >= iM71391d) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f76843b != i3) {
                long jM71392e = m71392e(i3);
                if (jM71392e != C16907C.TIME_UNSET) {
                    j4 += jM71392e;
                }
            } else {
                Period periodM71390c = m71390c(i3);
                arrayList.add(new Period(periodM71390c.f77712a, periodM71390c.f77713b - j4, m71388b(periodM71390c.f77714c, linkedList), periodM71390c.f77715d));
            }
            i3++;
        }
        long j5 = this.f77678b;
        if (j5 != C16907C.TIME_UNSET) {
            j3 = j5 - j4;
        }
        return new DashManifest(this.f77677a, j3, this.f77679c, this.f77680d, this.f77681e, this.f77682f, this.f77683g, this.f77684h, this.f77688l, this.f77685i, this.f77686j, this.f77687k, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final Period m71390c(int i3) {
        return (Period) this.f77689m.get(i3);
    }

    /* JADX INFO: renamed from: d */
    public final int m71391d() {
        return this.f77689m.size();
    }

    /* JADX INFO: renamed from: e */
    public final long m71392e(int i3) {
        long j3;
        long j4;
        if (i3 == this.f77689m.size() - 1) {
            j3 = this.f77678b;
            if (j3 == C16907C.TIME_UNSET) {
                return C16907C.TIME_UNSET;
            }
            j4 = ((Period) this.f77689m.get(i3)).f77713b;
        } else {
            j3 = ((Period) this.f77689m.get(i3 + 1)).f77713b;
            j4 = ((Period) this.f77689m.get(i3)).f77713b;
        }
        return j3 - j4;
    }

    /* JADX INFO: renamed from: f */
    public final long m71393f(int i3) {
        return Util.m73960B0(m71392e(i3));
    }
}

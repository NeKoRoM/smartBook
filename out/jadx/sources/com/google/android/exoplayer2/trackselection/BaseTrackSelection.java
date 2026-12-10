package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public abstract class BaseTrackSelection implements ExoTrackSelection {

    /* JADX INFO: renamed from: a */
    protected final TrackGroup f79233a;

    /* JADX INFO: renamed from: b */
    protected final int f79234b;

    /* JADX INFO: renamed from: c */
    protected final int[] f79235c;

    /* JADX INFO: renamed from: d */
    private final int f79236d;

    /* JADX INFO: renamed from: e */
    private final Format[] f79237e;

    /* JADX INFO: renamed from: f */
    private final long[] f79238f;

    /* JADX INFO: renamed from: g */
    private int f79239g;

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        this(trackGroup, iArr, 0);
    }

    public BaseTrackSelection(TrackGroup trackGroup, int[] iArr, int i3) {
        int i4 = 0;
        Assertions.m73588g(iArr.length > 0);
        this.f79236d = i3;
        this.f79233a = (TrackGroup) Assertions.m73586e(trackGroup);
        int length = iArr.length;
        this.f79234b = length;
        this.f79237e = new Format[length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            this.f79237e[i5] = trackGroup.m71032c(iArr[i5]);
        }
        Arrays.sort(this.f79237e, new Comparator() { // from class: com.google.android.exoplayer2.trackselection.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseTrackSelection.m72609k((Format) obj, (Format) obj2);
            }
        });
        this.f79235c = new int[this.f79234b];
        while (true) {
            int i6 = this.f79234b;
            if (i4 >= i6) {
                this.f79238f = new long[i6];
                return;
            } else {
                this.f79235c[i4] = trackGroup.m71033d(this.f79237e[i4]);
                i4++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m72609k(Format format, Format format2) {
        return format2.f73593j - format.f73593j;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: a */
    public /* synthetic */ long mo70845a() {
        return AbstractC10154o.m72853a(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: b */
    public boolean mo70846b(int i3, long j3) {
        return this.f79238f[i3] > j3;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: c */
    public boolean mo70847c(int i3, long j3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zMo70846b = mo70846b(i3, jElapsedRealtime);
        int i4 = 0;
        while (i4 < this.f79234b && !zMo70846b) {
            zMo70846b = (i4 == i3 || mo70846b(i4, jElapsedRealtime)) ? false : true;
            i4++;
        }
        if (!zMo70846b) {
            return false;
        }
        long[] jArr = this.f79238f;
        jArr[i3] = Math.max(jArr[i3], Util.m74012b(jElapsedRealtime, j3, Long.MAX_VALUE));
        return true;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo70848d() {
        AbstractC10154o.m72854b(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public void disable() {
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo70849e() {
        AbstractC10154o.m72856d(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public void enable() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection baseTrackSelection = (BaseTrackSelection) obj;
        return this.f79233a == baseTrackSelection.f79233a && Arrays.equals(this.f79235c, baseTrackSelection.f79235c);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public int evaluateQueueSize(long j3, List list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo70850f(boolean z2) {
        AbstractC10154o.m72855c(this, z2);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: g */
    public /* synthetic */ boolean mo70851g(long j3, Chunk chunk, List list) {
        return AbstractC10154o.m72857e(this, j3, chunk, list);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final Format getFormat(int i3) {
        return this.f79237e[i3];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int getIndexInTrackGroup(int i3) {
        return this.f79235c[i3];
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public final Format getSelectedFormat() {
        return this.f79237e[getSelectedIndex()];
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public final int getSelectedIndexInTrackGroup() {
        return this.f79235c[getSelectedIndex()];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final TrackGroup getTrackGroup() {
        return this.f79233a;
    }

    public int hashCode() {
        if (this.f79239g == 0) {
            this.f79239g = (System.identityHashCode(this.f79233a) * 31) + Arrays.hashCode(this.f79235c);
        }
        return this.f79239g;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* JADX INFO: renamed from: i */
    public final int mo70852i(Format format) {
        for (int i3 = 0; i3 < this.f79234b; i3++) {
            if (this.f79237e[i3] == format) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int indexOf(int i3) {
        for (int i4 = 0; i4 < this.f79234b; i4++) {
            if (this.f79235c[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int length() {
        return this.f79235c.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    public void onPlaybackSpeed(float f3) {
    }
}

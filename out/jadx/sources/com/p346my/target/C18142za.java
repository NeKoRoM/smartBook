package com.p346my.target;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.my.target.za */
/* JADX INFO: loaded from: classes13.dex */
public final class C18142za extends AbstractC17804g1 {

    /* JADX INFO: renamed from: f */
    public boolean f129672f;

    /* JADX INFO: renamed from: g */
    public float f129673g;

    /* JADX INFO: renamed from: h */
    public Context f129674h;

    public C18142za(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, long j3) {
        super(interfaceC17873k2, arrayList, j3);
        this.f129672f = false;
        this.f129673g = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C18142za m118415a(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, long j3) {
        return new C18142za(interfaceC17873k2, arrayList, j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m118416a(float f3, long j3) {
        m118418b(f3, j3);
        AbstractC17864ja.m117089b("ViewabilityTracker: ViewabilityDurationStatTracker", "ViewabilityDuration tracked, kill self");
        mo116805b();
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116803a(View view) {
        this.f129674h = view.getContext().getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m118417a(boolean z2, float f3) {
        this.f129673g = Math.max(this.f129673g, f3);
        long jM118419d = m118419d();
        if (!z2 || jM118419d >= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            m118416a(this.f129673g, jM118419d);
            return;
        }
        AbstractC17864ja.m117089b("ViewabilityTracker: ViewabilityDurationStatTracker", "No need to send ViewabilityDurationStat (isVisible = true, currentDurationMillis = " + jM118419d + ")");
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: a */
    public void mo116804a(boolean z2, float f3, View view) {
        if (this.f129672f) {
            m118417a(z2, f3);
        } else if (m116823a(z2)) {
            this.f129672f = true;
            this.f129673g = f3;
            AbstractC17864ja.m117089b("ViewabilityTracker: ViewabilityDurationStatTracker", "Start tracking viewability");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m118418b(float f3, long j3) {
        float fMin = Math.min(j3, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) / 1000.0f;
        String strValueOf = String.valueOf((int) f3);
        String str = String.format(Locale.getDefault(), "%.1f", Float.valueOf(fMin));
        HashMap map = new HashMap();
        map.put("viewability_percent", strValueOf);
        map.put("viewability_duration", str);
        AbstractC17864ja.m117089b("ViewabilityTracker: ViewabilityDurationStatTracker", "Sending ViewabilityDuration stat (max visible percent = " + strValueOf + ", duration = " + str + " sec)");
        C17779ea.m116732c(this.f128109a, map, this.f129674h);
    }

    @Override // com.p346my.target.AbstractC17796fa
    /* JADX INFO: renamed from: c */
    public void mo116806c() {
        if (this.f129672f) {
            m118416a(this.f129673g, m118419d());
        } else {
            this.f128131e = 0L;
        }
        this.f129674h = null;
    }

    /* JADX INFO: renamed from: d */
    public final long m118419d() {
        return System.currentTimeMillis() - this.f128131e;
    }
}

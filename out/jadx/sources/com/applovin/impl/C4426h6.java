package com.applovin.impl;

import android.content.Context;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.h6 */
/* JADX INFO: loaded from: classes12.dex */
public final class C4426h6 implements InterfaceC4247ce {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4425h5.a f54876a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f54877b;

    /* JADX INFO: renamed from: c */
    private final int[] f54878c;

    /* JADX INFO: renamed from: d */
    private long f54879d;

    /* JADX INFO: renamed from: e */
    private long f54880e;

    /* JADX INFO: renamed from: f */
    private long f54881f;

    /* JADX INFO: renamed from: g */
    private float f54882g;

    /* JADX INFO: renamed from: h */
    private float f54883h;

    public C4426h6(Context context, InterfaceC4750n8 interfaceC4750n8) {
        this(new C5157u5.a(context), interfaceC4750n8);
    }

    public C4426h6(InterfaceC4425h5.a aVar, InterfaceC4750n8 interfaceC4750n8) {
        this.f54876a = aVar;
        SparseArray sparseArrayM48445a = m48445a(aVar, interfaceC4750n8);
        this.f54877b = sparseArrayM48445a;
        this.f54878c = new int[sparseArrayM48445a.size()];
        for (int i3 = 0; i3 < this.f54877b.size(); i3++) {
            this.f54878c[i3] = this.f54877b.keyAt(i3);
        }
        this.f54879d = C16907C.TIME_UNSET;
        this.f54880e = C16907C.TIME_UNSET;
        this.f54881f = C16907C.TIME_UNSET;
        this.f54882g = -3.4028235E38f;
        this.f54883h = -3.4028235E38f;
    }

    /* JADX INFO: renamed from: a */
    private static SparseArray m48445a(InterfaceC4425h5.a aVar, InterfaceC4750n8 interfaceC4750n8) {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, (InterfaceC4247ce) Class.forName("com.applovin.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(InterfaceC4247ce.class).getConstructor(InterfaceC4425h5.a.class).newInstance(aVar));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (InterfaceC4247ce) Class.forName("com.applovin.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC4247ce.class).getConstructor(InterfaceC4425h5.a.class).newInstance(aVar));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (InterfaceC4247ce) Class.forName("com.applovin.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(InterfaceC4247ce.class).getConstructor(InterfaceC4425h5.a.class).newInstance(aVar));
        } catch (Exception unused3) {
        }
        try {
            sparseArray.put(3, (InterfaceC4247ce) Class.forName("com.applovin.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC4247ce.class).getConstructor(null).newInstance(null));
        } catch (Exception unused4) {
        }
        sparseArray.put(4, new C4215bi.b(aVar, interfaceC4750n8));
        return sparseArray;
    }
}

package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C17149e implements InterfaceC17184z {

    /* JADX INFO: renamed from: a */
    private int f125565a;

    /* JADX INFO: renamed from: b */
    private long f125566b;

    /* JADX INFO: renamed from: c */
    private int f125567c;

    /* JADX INFO: renamed from: d */
    private final int f125568d;

    public C17149e() {
        this(2500, 1);
    }

    public C17149e(int i3, int i4) {
        this(i3, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, i4);
    }

    public C17149e(int i3, long j3, int i4) {
        this.f125566b = j3;
        this.f125565a = i3;
        this.f125568d = i4;
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17184z
    /* JADX INFO: renamed from: a */
    public final int mo114666a() {
        return this.f125565a;
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17184z
    /* JADX INFO: renamed from: a */
    public final boolean mo114667a(AbstractC17144ad abstractC17144ad) {
        int i3 = this.f125567c + 1;
        this.f125567c = i3;
        return i3 <= this.f125568d;
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17184z
    /* JADX INFO: renamed from: b */
    public final long mo114668b() {
        return this.f125566b;
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17184z
    /* JADX INFO: renamed from: c */
    public final int mo114669c() {
        return this.f125567c;
    }
}

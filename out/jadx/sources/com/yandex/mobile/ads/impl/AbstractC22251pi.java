package com.yandex.mobile.ads.impl;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pi */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22251pi implements gc1 {

    /* JADX INFO: renamed from: a */
    protected final cy1.C21441d f156752a = new cy1.C21441d();

    protected AbstractC22251pi() {
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139830b() {
        y20 y20Var = (y20) this;
        return y20Var.getPlaybackState() == 3 && y20Var.getPlayWhenReady() && y20Var.getPlaybackSuppressionReason() == 0;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean hasNextMediaItem() {
        y20 y20Var = (y20) this;
        cy1 currentTimeline = y20Var.getCurrentTimeline();
        if (currentTimeline.m135140c()) {
            return false;
        }
        int currentMediaItemIndex = y20Var.getCurrentMediaItemIndex();
        y20Var.m143039d();
        y20Var.m143040e();
        return currentTimeline.mo135126a(currentMediaItemIndex, 0, false) != -1;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean hasPreviousMediaItem() {
        y20 y20Var = (y20) this;
        cy1 currentTimeline = y20Var.getCurrentTimeline();
        if (currentTimeline.m135140c()) {
            return false;
        }
        int currentMediaItemIndex = y20Var.getCurrentMediaItemIndex();
        y20Var.m143039d();
        y20Var.m143040e();
        return currentTimeline.mo135138b(currentMediaItemIndex, 0, false) != -1;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean isCurrentMediaItemDynamic() {
        y20 y20Var = (y20) this;
        cy1 currentTimeline = y20Var.getCurrentTimeline();
        return !currentTimeline.m135140c() && currentTimeline.mo135135a(y20Var.getCurrentMediaItemIndex(), this.f156752a, 0L).f151209j;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean isCurrentMediaItemLive() {
        y20 y20Var = (y20) this;
        cy1 currentTimeline = y20Var.getCurrentTimeline();
        return !currentTimeline.m135140c() && currentTimeline.mo135135a(y20Var.getCurrentMediaItemIndex(), this.f156752a, 0L).m135163a();
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean isCurrentMediaItemSeekable() {
        y20 y20Var = (y20) this;
        cy1 currentTimeline = y20Var.getCurrentTimeline();
        return !currentTimeline.m135140c() && currentTimeline.mo135135a(y20Var.getCurrentMediaItemIndex(), this.f156752a, 0L).f151208i;
    }
}

package com.google.android.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public abstract class BasePlayer implements Player {

    /* JADX INFO: renamed from: a */
    protected final Timeline.Window f73324a;

    /* JADX INFO: renamed from: D */
    private int m67187D() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    /* JADX INFO: renamed from: E */
    private void m67188E(int i3) {
        mo67196F(getCurrentMediaItemIndex(), C16907C.TIME_UNSET, i3, true);
    }

    /* JADX INFO: renamed from: G */
    private void m67189G(long j3, int i3) {
        mo67196F(getCurrentMediaItemIndex(), j3, i3, false);
    }

    /* JADX INFO: renamed from: H */
    private void m67190H(int i3, int i4) {
        mo67196F(i3, C16907C.TIME_UNSET, i4, false);
    }

    /* JADX INFO: renamed from: I */
    private void m67191I(int i3) {
        int iM67194B = m67194B();
        if (iM67194B == -1) {
            return;
        }
        if (iM67194B == getCurrentMediaItemIndex()) {
            m67188E(i3);
        } else {
            m67190H(iM67194B, i3);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m67192J(long j3, int i3) {
        long currentPosition = getCurrentPosition() + j3;
        long duration = getDuration();
        if (duration != C16907C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        m67189G(Math.max(currentPosition, 0L), i3);
    }

    /* JADX INFO: renamed from: K */
    private void m67193K(int i3) {
        int iM67195C = m67195C();
        if (iM67195C == -1) {
            return;
        }
        if (iM67195C == getCurrentMediaItemIndex()) {
            m67188E(i3);
        } else {
            m67190H(iM67195C, i3);
        }
    }

    /* JADX INFO: renamed from: B */
    public final int m67194B() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.m68261u()) {
            return -1;
        }
        return currentTimeline.mo67158i(getCurrentMediaItemIndex(), m67187D(), getShuffleModeEnabled());
    }

    /* JADX INFO: renamed from: C */
    public final int m67195C() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.m68261u()) {
            return -1;
        }
        return currentTimeline.mo67161p(getCurrentMediaItemIndex(), m67187D(), getShuffleModeEnabled());
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo67196F(int i3, long j3, int i4, boolean z2);

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: d */
    public final long mo67197d() {
        Timeline currentTimeline = getCurrentTimeline();
        return currentTimeline.m68261u() ? C16907C.TIME_UNSET : currentTimeline.m68260r(getCurrentMediaItemIndex(), this.f73324a).m68292f();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: g */
    public final void mo67198g() {
        mo67379a(0, Integer.MAX_VALUE);
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean hasNextMediaItem() {
        return m67194B() != -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean hasPreviousMediaItem() {
        return m67195C() != -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentMediaItemDynamic() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.m68261u() && currentTimeline.m68260r(getCurrentMediaItemIndex(), this.f73324a).f74268k;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentMediaItemLive() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.m68261u() && currentTimeline.m68260r(getCurrentMediaItemIndex(), this.f73324a).m68294h();
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentMediaItemSeekable() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.m68261u() && currentTimeline.m68260r(getCurrentMediaItemIndex(), this.f73324a).f74267j;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: k */
    public final boolean mo67199k(int i3) {
        return mo67390v().m68007c(i3);
    }

    @Override // com.google.android.exoplayer2.Player
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // com.google.android.exoplayer2.Player
    public final void play() {
        setPlayWhenReady(true);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: q */
    public final void mo67200q() {
        m67192J(mo67385n(), 12);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: r */
    public final void mo67201r() {
        if (getCurrentTimeline().m68261u() || isPlayingAd()) {
            return;
        }
        boolean zHasPreviousMediaItem = hasPreviousMediaItem();
        if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
            if (zHasPreviousMediaItem) {
                m67193K(7);
            }
        } else if (!zHasPreviousMediaItem || getCurrentPosition() > mo67384m()) {
            m67189G(0L, 7);
        } else {
            m67193K(7);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekTo(int i3, long j3) {
        mo67196F(i3, j3, 10, false);
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekTo(long j3) {
        m67189G(j3, 5);
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekToDefaultPosition() {
        m67190H(getCurrentMediaItemIndex(), 4);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: u */
    public final void mo67202u() {
        if (getCurrentTimeline().m68261u() || isPlayingAd()) {
            return;
        }
        if (hasNextMediaItem()) {
            m67191I(9);
        } else if (isCurrentMediaItemLive() && isCurrentMediaItemDynamic()) {
            m67190H(getCurrentMediaItemIndex(), 9);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: y */
    public final void mo67203y() {
        m67192J(-mo67372A(), 11);
    }
}

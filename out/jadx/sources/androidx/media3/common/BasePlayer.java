package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class BasePlayer implements Player {

    /* JADX INFO: renamed from: a */
    protected final Timeline.Window f38834a = new Timeline.Window();

    protected BasePlayer() {
    }

    /* JADX INFO: renamed from: o */
    private int m31773o() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    /* JADX INFO: renamed from: q */
    private void m31774q(long j3, int i3) {
        mo31779p(getCurrentMediaItemIndex(), j3, i3, false);
    }

    /* JADX INFO: renamed from: b */
    public final int m31775b() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.m32362u()) {
            return -1;
        }
        return currentTimeline.mo32283i(getCurrentMediaItemIndex(), m31773o(), getShuffleModeEnabled());
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: d */
    public final long mo31776d() {
        Timeline currentTimeline = getCurrentTimeline();
        return currentTimeline.m32362u() ? C16907C.TIME_UNSET : currentTimeline.m32361r(getCurrentMediaItemIndex(), this.f38834a).m32393f();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: g */
    public final void mo31777g() {
        mo32148a(0, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.common.Player
    public final boolean hasNextMediaItem() {
        return m31775b() != -1;
    }

    @Override // androidx.media3.common.Player
    public final boolean hasPreviousMediaItem() {
        return m31778n() != -1;
    }

    @Override // androidx.media3.common.Player
    public final boolean isCurrentMediaItemDynamic() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.m32362u() && currentTimeline.m32361r(getCurrentMediaItemIndex(), this.f38834a).f39511k;
    }

    @Override // androidx.media3.common.Player
    public final boolean isCurrentMediaItemLive() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.m32362u() && currentTimeline.m32361r(getCurrentMediaItemIndex(), this.f38834a).m32395h();
    }

    @Override // androidx.media3.common.Player
    public final boolean isCurrentMediaItemSeekable() {
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.m32362u() && currentTimeline.m32361r(getCurrentMediaItemIndex(), this.f38834a).f39510j;
    }

    @Override // androidx.media3.common.Player
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    /* JADX INFO: renamed from: n */
    public final int m31778n() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.m32362u()) {
            return -1;
        }
        return currentTimeline.mo32287p(getCurrentMediaItemIndex(), m31773o(), getShuffleModeEnabled());
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo31779p(int i3, long j3, int i4, boolean z2);

    @Override // androidx.media3.common.Player
    public final void seekTo(long j3) {
        m31774q(j3, 5);
    }
}

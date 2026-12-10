package com.mbridge.msdk.playercommon.exoplayer2;

/* JADX INFO: loaded from: classes4.dex */
public interface ControlDispatcher {
    boolean dispatchSeekTo(Player player, int i3, long j3);

    boolean dispatchSetPlayWhenReady(Player player, boolean z2);

    boolean dispatchSetRepeatMode(Player player, int i3);

    boolean dispatchSetShuffleModeEnabled(Player player, boolean z2);

    boolean dispatchStop(Player player, boolean z2);
}

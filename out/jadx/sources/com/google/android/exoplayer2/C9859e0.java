package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: renamed from: com.google.android.exoplayer2.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C9859e0 implements ListenerSet.Event {
    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }
}

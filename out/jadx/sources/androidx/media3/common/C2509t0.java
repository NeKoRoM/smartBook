package androidx.media3.common;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.common.t0 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C2509t0 implements ListenerSet.Event {
    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }
}

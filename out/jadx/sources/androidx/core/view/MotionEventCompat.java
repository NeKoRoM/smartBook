package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes9.dex */
public final class MotionEventCompat {
    /* JADX INFO: renamed from: a */
    public static boolean m27804a(MotionEvent motionEvent, int i3) {
        return (motionEvent.getSource() & i3) == i3;
    }
}

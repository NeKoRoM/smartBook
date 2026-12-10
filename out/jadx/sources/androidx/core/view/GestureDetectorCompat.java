package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class GestureDetectorCompat {

    /* JADX INFO: renamed from: a */
    private final GestureDetector f35938a;

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f35938a = new GestureDetector(context, onGestureListener, handler);
    }

    /* JADX INFO: renamed from: a */
    public boolean m27750a(MotionEvent motionEvent) {
        return this.f35938a.onTouchEvent(motionEvent);
    }
}

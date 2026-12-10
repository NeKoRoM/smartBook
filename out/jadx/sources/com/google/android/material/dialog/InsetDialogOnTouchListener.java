package com.google.android.material.dialog;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class InsetDialogOnTouchListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: b */
    private final Dialog f83328b;

    /* JADX INFO: renamed from: c */
    private final int f83329c;

    /* JADX INFO: renamed from: d */
    private final int f83330d;

    /* JADX INFO: renamed from: f */
    private final int f83331f;

    public InsetDialogOnTouchListener(Dialog dialog, Rect rect) {
        this.f83328b = dialog;
        this.f83329c = rect.left;
        this.f83330d = rect.top;
        this.f83331f = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f83329c + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f83330d + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i3 = this.f83331f;
            motionEventObtain.setLocation((-i3) - 1, (-i3) - 1);
        }
        view.performClick();
        return this.f83328b.onTouchEvent(motionEventObtain);
    }
}

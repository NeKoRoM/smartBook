package com.dynatrace.android.ragetap.measure;

import android.view.MotionEvent;
import com.dynatrace.android.ragetap.detection.TapEventData;

/* JADX INFO: loaded from: classes5.dex */
public class MotionEventConverter {

    /* JADX INFO: renamed from: a */
    private final float f69116a;

    public MotionEventConverter(float f3) {
        float f4 = 1.0f / f3;
        this.f69116a = f4;
        if (Float.isNaN(f4) || Float.isInfinite(f4)) {
            throw new ArithmeticException("invalid value");
        }
    }

    /* JADX INFO: renamed from: a */
    public TapEventData m61642a(MotionEvent motionEvent, long j3) {
        int actionIndex = motionEvent.getActionIndex();
        return new TapEventData(this.f69116a * motionEvent.getX(actionIndex), motionEvent.getY(actionIndex) * this.f69116a, j3, motionEvent.getEventTime());
    }
}

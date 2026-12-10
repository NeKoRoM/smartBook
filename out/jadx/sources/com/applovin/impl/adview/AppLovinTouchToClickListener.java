package com.applovin.impl.adview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes14.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private final long f52916a;

    /* JADX INFO: renamed from: b */
    private final int f52917b;

    /* JADX INFO: renamed from: c */
    private final int f52918c;

    /* JADX INFO: renamed from: d */
    private final ClickRecognitionState f52919d;

    /* JADX INFO: renamed from: e */
    private long f52920e;

    /* JADX INFO: renamed from: f */
    private PointF f52921f;

    /* JADX INFO: renamed from: g */
    private boolean f52922g;

    /* JADX INFO: renamed from: h */
    private final Context f52923h;

    /* JADX INFO: renamed from: i */
    private final OnClickListener f52924i;

    /* JADX INFO: loaded from: classes11.dex */
    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnClickListener {
        void onClick(View view, MotionEvent motionEvent);
    }

    public AppLovinTouchToClickListener(C5018j c5018j, C5097sj c5097sj, Context context, OnClickListener onClickListener) {
        this.f52916a = ((Long) c5018j.m52027a(C5097sj.f58959h0)).longValue();
        this.f52917b = ((Integer) c5018j.m52027a(C5097sj.f58967i0)).intValue();
        this.f52918c = AppLovinSdkUtils.dpToPx(context, ((Integer) c5018j.m52027a(C5097sj.f59007n0)).intValue());
        this.f52919d = ClickRecognitionState.values()[((Integer) c5018j.m52027a(c5097sj)).intValue()];
        this.f52923h = context;
        this.f52924i = onClickListener;
    }

    /* JADX INFO: renamed from: a */
    private float m45859a(float f3) {
        return f3 / this.f52923h.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: a */
    private float m45860a(PointF pointF, PointF pointF2) {
        float f3 = pointF.x - pointF2.x;
        float f4 = pointF.y - pointF2.y;
        return m45859a((float) Math.sqrt((f3 * f3) + (f4 * f4)));
    }

    /* JADX INFO: renamed from: a */
    private void m45861a(View view, MotionEvent motionEvent) {
        this.f52924i.onClick(view, motionEvent);
        this.f52922g = true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m45862a(MotionEvent motionEvent) {
        if (this.f52918c <= 0) {
            return true;
        }
        Point pointM54346b = AbstractC5340z3.m54346b(this.f52923h);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i3 = this.f52918c;
        float f3 = i3;
        return rawX >= f3 && rawY >= f3 && rawX <= ((float) (pointM54346b.x - i3)) && rawY <= ((float) (pointM54346b.y - i3));
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.f52922g && this.f52919d == ClickRecognitionState.ACTION_POINTER_UP) {
                    m45861a(view, motionEvent);
                }
            } else if (!this.f52922g && this.f52919d == ClickRecognitionState.ACTION_UP) {
                m45861a(view, motionEvent);
            } else if (this.f52919d == ClickRecognitionState.DISABLED) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f52920e;
                float fM45860a = m45860a(this.f52921f, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.f52922g) {
                    long j3 = this.f52916a;
                    if ((j3 < 0 || jElapsedRealtime < j3) && ((i3 = this.f52917b) < 0 || fM45860a < i3)) {
                        m45861a(view, motionEvent);
                    }
                }
            }
        } else if (this.f52919d != ClickRecognitionState.ACTION_DOWN) {
            this.f52920e = SystemClock.elapsedRealtime();
            this.f52921f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.f52922g = false;
        } else if (m45862a(motionEvent)) {
            m45861a(view, motionEvent);
        }
        return true;
    }
}

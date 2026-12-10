package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lm */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnTouchListenerC22011lm implements View.OnTouchListener, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View.OnClickListener f155180a;

    /* JADX INFO: renamed from: b */
    private final int f155181b;

    /* JADX INFO: renamed from: c */
    private boolean f155182c;

    /* JADX INFO: renamed from: d */
    private float f155183d;

    /* JADX INFO: renamed from: e */
    private float f155184e;

    public ViewOnTouchListenerC22011lm(@NotNull Context context, @NotNull View.OnClickListener onClickListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(onClickListener, "onClickListener");
        this.f155180a = onClickListener;
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f155181b = scaledTouchSlop * scaledTouchSlop;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@Nullable View view) {
        this.f155180a.onClick(view);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(motionEvent, "motionEvent");
        int action = motionEvent.getAction();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        int i3 = action & 255;
        if (i3 == 0) {
            this.f155183d = x2;
            this.f155184e = y2;
            this.f155182c = true;
        } else {
            if (i3 == 1) {
                if (!this.f155182c) {
                    return true;
                }
                this.f155180a.onClick(view);
                return true;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    this.f155182c = false;
                }
            } else if (this.f155182c) {
                int i4 = (int) (x2 - this.f155183d);
                int i5 = (int) (y2 - this.f155184e);
                if ((i5 * i5) + (i4 * i4) > this.f155181b) {
                    this.f155182c = false;
                }
            }
        }
        return false;
    }
}

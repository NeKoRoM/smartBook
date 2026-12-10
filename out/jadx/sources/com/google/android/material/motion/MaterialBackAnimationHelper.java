package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.view.BackEventCompat;
import com.google.android.material.R;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public abstract class MaterialBackAnimationHelper<V extends View> {

    /* JADX INFO: renamed from: a */
    private final TimeInterpolator f83810a;

    /* JADX INFO: renamed from: b */
    protected final View f83811b;

    /* JADX INFO: renamed from: c */
    protected final int f83812c;

    /* JADX INFO: renamed from: d */
    protected final int f83813d;

    /* JADX INFO: renamed from: e */
    protected final int f83814e;

    /* JADX INFO: renamed from: f */
    private BackEventCompat f83815f;

    public MaterialBackAnimationHelper(View view) {
        this.f83811b = view;
        Context context = view.getContext();
        this.f83810a = MotionUtils.m77124g(context, R.attr.f81215i0, PathInterpolatorCompat.m28513a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f83812c = MotionUtils.m77123f(context, R.attr.f81195X, 300);
        this.f83813d = MotionUtils.m77123f(context, R.attr.f81201b0, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
        this.f83814e = MotionUtils.m77123f(context, R.attr.f81199a0, 100);
    }

    /* JADX INFO: renamed from: a */
    public float m77072a(float f3) {
        return this.f83810a.getInterpolation(f3);
    }

    /* JADX INFO: renamed from: b */
    protected BackEventCompat m77073b() {
        if (this.f83815f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        BackEventCompat backEventCompat = this.f83815f;
        this.f83815f = null;
        return backEventCompat;
    }

    /* JADX INFO: renamed from: c */
    public BackEventCompat m77074c() {
        BackEventCompat backEventCompat = this.f83815f;
        this.f83815f = null;
        return backEventCompat;
    }

    /* JADX INFO: renamed from: d */
    protected void m77075d(BackEventCompat backEventCompat) {
        this.f83815f = backEventCompat;
    }

    /* JADX INFO: renamed from: e */
    protected BackEventCompat m77076e(BackEventCompat backEventCompat) {
        if (this.f83815f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = this.f83815f;
        this.f83815f = backEventCompat;
        return backEventCompat2;
    }
}

package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: renamed from: com.my.target.x */
/* JADX INFO: loaded from: classes13.dex */
public final class C18099x extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final TextureView f129423a;

    /* JADX INFO: renamed from: b */
    public SurfaceView f129424b;

    /* JADX INFO: renamed from: c */
    public int f129425c;

    /* JADX INFO: renamed from: d */
    public int f129426d;

    /* JADX INFO: renamed from: e */
    public a f129427e;

    /* JADX INFO: renamed from: f */
    public int f129428f;

    /* JADX INFO: renamed from: com.my.target.x$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: p */
        void mo117272p();
    }

    public C18099x(Context context) {
        super(context);
        this.f129423a = new TextureView(context);
        m118189a();
    }

    /* JADX INFO: renamed from: a */
    public final void m118189a() {
        View view;
        C17881ka.m117172b(this.f129423a, "ad_video");
        if (getChildAt(0) != null) {
            removeViewAt(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        if (this.f129428f == 0) {
            view = this.f129423a;
        } else {
            if (this.f129424b == null) {
                this.f129424b = new SurfaceView(getContext());
            }
            view = this.f129424b;
        }
        addView(view, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public void m118190a(int i3, int i4) {
        this.f129425c = i3;
        this.f129426d = i4;
        requestLayout();
        invalidate();
    }

    @Nullable
    public Bitmap getScreenShot() {
        if (this.f129428f == 1) {
            return null;
        }
        try {
            return this.f129423a.getBitmap(getWidth(), getHeight());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @NonNull
    public TextureView getTextureView() {
        return this.f129423a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        a aVar;
        super.onAttachedToWindow();
        if (C17881ka.m117167a(this) || (aVar = this.f129427e) == null) {
            return;
        }
        aVar.mo117272p();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int i6 = this.f129425c;
        if (i6 <= 0 || (i5 = this.f129426d) <= 0) {
            super.onMeasure(i3, i4);
            return;
        }
        float f3 = i6 / i5;
        if (mode == 0 && mode2 == 0) {
            size = i6;
            size2 = i5;
        } else {
            if (mode == 0) {
                size = (int) (size2 * f3);
            } else if (mode2 == 0) {
                size2 = (int) (size / f3);
            } else if (AbstractC18020s1.m117868a(f3, 1.0f) != -1) {
                i6 = size;
                i5 = size2;
                size2 = (int) (size / f3);
            } else {
                i6 = size;
                i5 = size2;
                size = (int) (size2 * f3);
            }
            i6 = size;
            i5 = size2;
        }
        this.f129423a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        SurfaceView surfaceView = this.f129424b;
        if (surfaceView != null) {
            surfaceView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(i6, i5);
    }

    public void setAdVideoViewListener(@Nullable a aVar) {
        this.f129427e = aVar;
    }

    public void setExoPlayer(@Nullable ExoPlayer exoPlayer) {
        if (exoPlayer == null) {
            return;
        }
        int i3 = this.f129428f;
        if (i3 == 0) {
            exoPlayer.setVideoSurfaceView(null);
            exoPlayer.setVideoTextureView(this.f129423a);
        } else {
            if (i3 != 1) {
                return;
            }
            exoPlayer.setVideoTextureView(null);
            exoPlayer.setVideoSurfaceView(this.f129424b);
        }
    }

    public void setViewMode(int i3) {
        if (this.f129428f == i3) {
            return;
        }
        this.f129428f = i3;
        m118189a();
    }
}

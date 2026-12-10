package com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc;

import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.YFl.vc.vc */
/* JADX INFO: loaded from: classes7.dex */
public class SurfaceHolderCallbackC5504vc implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: b */
    private final WeakReference f62324b;

    public SurfaceHolderCallbackC5504vc(SurfaceHolder.Callback callback) {
        this.f62324b = new WeakReference(callback);
    }

    /* JADX INFO: renamed from: a */
    public SurfaceHolder.Callback m55770a() {
        return (SurfaceHolder.Callback) this.f62324b.get();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback) this.f62324b.get();
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i3, i4, i5);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback) this.f62324b.get();
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback) this.f62324b.get();
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }
}

package com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.YFl.vc.tN */
/* JADX INFO: loaded from: classes14.dex */
public class SurfaceHolderCallbackC5503tN extends C5505wN implements SurfaceHolder.Callback, InterfaceC5502Sg {

    /* JADX INFO: renamed from: f */
    private static final ArrayList f62320f = new ArrayList();

    /* JADX INFO: renamed from: b */
    private WeakReference f62321b;

    /* JADX INFO: renamed from: c */
    private SurfaceHolderCallbackC5504vc f62322c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5502Sg.YFl f62323d;

    public SurfaceHolderCallbackC5503tN(Context context) {
        super(context);
        m55769b();
    }

    /* JADX INFO: renamed from: b */
    private void m55769b() {
        SurfaceHolderCallbackC5504vc surfaceHolderCallbackC5504vc = new SurfaceHolderCallbackC5504vc(this);
        this.f62322c = surfaceHolderCallbackC5504vc;
        f62320f.add(surfaceHolderCallbackC5504vc);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg
    public void YFl(int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i4;
        layoutParams.width = i3;
        setLayoutParams(layoutParams);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg
    /* JADX INFO: renamed from: a */
    public void mo55767a(YFl yFl) {
        this.f62321b = new WeakReference(yFl);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator it = f62320f.iterator();
        while (it.hasNext()) {
            SurfaceHolderCallbackC5504vc surfaceHolderCallbackC5504vc = (SurfaceHolderCallbackC5504vc) it.next();
            if (surfaceHolderCallbackC5504vc != null && surfaceHolderCallbackC5504vc.m55770a() == null) {
                holder.removeCallback(surfaceHolderCallbackC5504vc);
                it.remove();
            }
        }
        holder.addCallback(this.f62322c);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg
    public View getView() {
        return this;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
    }

    public void setWindowVisibilityChangedListener(InterfaceC5502Sg.YFl yFl) {
        this.f62323d = yFl;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        WeakReference weakReference = this.f62321b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((YFl) this.f62321b.get()).YFl(surfaceHolder, i3, i4, i5);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference weakReference = this.f62321b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((YFl) this.f62321b.get()).YFl(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference weakReference = this.f62321b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((YFl) this.f62321b.get()).mo55768Sg(surfaceHolder);
    }
}

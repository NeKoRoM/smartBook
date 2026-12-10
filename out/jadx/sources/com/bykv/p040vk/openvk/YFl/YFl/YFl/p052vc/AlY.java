package com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class AlY extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC5502Sg {

    /* JADX INFO: renamed from: b */
    private YFl f62318b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5502Sg.YFl f62319c;

    public AlY(Context context) {
        this(context, null);
    }

    public AlY(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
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
        this.f62318b = yFl;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.InterfaceC5502Sg
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        YFl yFl = this.f62318b;
        if (yFl != null) {
            yFl.YFl(surfaceTexture, i3, i4);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        YFl yFl = this.f62318b;
        if (yFl != null) {
            return yFl.YFl(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
    }

    public void setWindowVisibilityChangedListener(InterfaceC5502Sg.YFl yFl) {
        this.f62319c = yFl;
    }
}

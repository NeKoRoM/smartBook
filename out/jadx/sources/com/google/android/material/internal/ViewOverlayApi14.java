package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class ViewOverlayApi14 implements ViewOverlayImpl {

    /* JADX INFO: renamed from: a */
    protected OverlayViewGroup f83775a;

    /* JADX INFO: loaded from: classes3.dex */
    @SuppressLint({"ViewConstructor", "PrivateApi"})
    static class OverlayViewGroup extends ViewGroup {

        /* JADX INFO: renamed from: g */
        static Method f83776g;

        /* JADX INFO: renamed from: b */
        ViewGroup f83777b;

        /* JADX INFO: renamed from: c */
        View f83778c;

        /* JADX INFO: renamed from: d */
        ArrayList f83779d;

        /* JADX INFO: renamed from: f */
        private boolean f83780f;

        static {
            try {
                Class cls = Integer.TYPE;
                f83776g = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        /* JADX INFO: renamed from: b */
        private void m77031b() {
            if (this.f83780f) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        /* JADX INFO: renamed from: c */
        private void m77032c() {
            if (getChildCount() == 0) {
                ArrayList arrayList = this.f83779d;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f83780f = true;
                    this.f83777b.removeView(this);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private void m77033d(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f83777b.getLocationOnScreen(iArr2);
            this.f83778c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* JADX INFO: renamed from: a */
        public void m77034a(Drawable drawable) {
            m77031b();
            if (this.f83779d == null) {
                this.f83779d = new ArrayList();
            }
            if (this.f83779d.contains(drawable)) {
                return;
            }
            this.f83779d.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f83777b.getLocationOnScreen(iArr);
            this.f83778c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f83778c.getWidth(), this.f83778c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList arrayList = this.f83779d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Drawable) this.f83779d.get(i3)).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m77035e(Drawable drawable) {
            ArrayList arrayList = this.f83779d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m77032c();
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f83777b == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f83777b == null) {
                invalidate(rect);
                return null;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            int[] iArr2 = new int[2];
            m77033d(iArr2);
            rect.offset(iArr2[0], iArr2[1]);
            return super.invalidateChildInParent(iArr, rect);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f83779d) != null && arrayList.contains(drawable));
        }
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* JADX INFO: renamed from: a */
    public void mo77029a(Drawable drawable) {
        this.f83775a.m77035e(drawable);
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* JADX INFO: renamed from: b */
    public void mo77030b(Drawable drawable) {
        this.f83775a.m77034a(drawable);
    }
}

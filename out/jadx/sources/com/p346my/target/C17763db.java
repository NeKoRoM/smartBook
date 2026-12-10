package com.p346my.target;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.db */
/* JADX INFO: loaded from: classes13.dex */
public final class C17763db extends View {

    /* JADX INFO: renamed from: a */
    public a f128004a;

    /* JADX INFO: renamed from: b */
    public boolean f128005b;

    /* JADX INFO: renamed from: c */
    public boolean f128006c;

    /* JADX INFO: renamed from: com.my.target.db$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116697a(boolean z2);
    }

    public C17763db(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m116694a() {
        boolean z2;
        a aVar = this.f128004a;
        if (aVar == null) {
            return;
        }
        if (m116696b()) {
            z2 = true;
        } else if (this.f128006c) {
            return;
        } else {
            z2 = false;
        }
        aVar.mo116697a(z2);
    }

    /* JADX INFO: renamed from: a */
    public final void m116695a(boolean z2) {
        this.f128005b = z2;
        this.f128006c = hasWindowFocus();
        m116694a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m116696b() {
        return this.f128005b && this.f128006c;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m116695a(true);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m116695a(false);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        setMeasuredDimension(1, 1);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        this.f128006c = z2;
        m116694a();
    }

    public void setStateChangedListener(@Nullable a aVar) {
        this.f128004a = aVar;
    }
}

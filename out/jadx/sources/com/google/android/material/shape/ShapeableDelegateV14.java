package com.google.android.material.shape;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
class ShapeableDelegateV14 extends ShapeableDelegate {
    @Override // com.google.android.material.shape.ShapeableDelegate
    /* JADX INFO: renamed from: a */
    void mo77727a(View view) {
        if (this.f84410c == null || this.f84411d.isEmpty() || !mo77734i()) {
            return;
        }
        view.invalidate();
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    /* JADX INFO: renamed from: i */
    boolean mo77734i() {
        return true;
    }
}

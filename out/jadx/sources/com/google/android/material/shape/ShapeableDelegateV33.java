package com.google.android.material.shape;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
class ShapeableDelegateV33 extends ShapeableDelegate {
    @DoNotInline
    /* JADX INFO: renamed from: k */
    private void m77741k(View view) {
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.shape.ShapeableDelegateV33.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (ShapeableDelegateV33.this.f84412e.isEmpty()) {
                    return;
                }
                outline.setPath(ShapeableDelegateV33.this.f84412e);
            }
        });
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    /* JADX INFO: renamed from: a */
    void mo77727a(View view) {
        view.setClipToOutline(!mo77734i());
        if (mo77734i()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // com.google.android.material.shape.ShapeableDelegate
    /* JADX INFO: renamed from: i */
    boolean mo77734i() {
        return this.f84408a;
    }
}

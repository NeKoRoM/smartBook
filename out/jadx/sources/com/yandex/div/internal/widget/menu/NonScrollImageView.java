package com.yandex.div.internal.widget.menu;

import android.graphics.Rect;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes12.dex */
class NonScrollImageView extends AppCompatImageView {
    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rect, boolean z2) {
        return false;
    }
}

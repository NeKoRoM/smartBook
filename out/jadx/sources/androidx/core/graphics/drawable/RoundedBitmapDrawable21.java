package androidx.core.graphics.drawable;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class RoundedBitmapDrawable21 extends RoundedBitmapDrawable {
    @Override // androidx.core.graphics.drawable.RoundedBitmapDrawable
    /* JADX INFO: renamed from: b */
    void mo27256b(int i3, int i4, int i5, Rect rect, Rect rect2) {
        Gravity.apply(i3, i4, i5, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        m27257e();
        outline.setRoundRect(this.f35557g, m27255a());
    }
}

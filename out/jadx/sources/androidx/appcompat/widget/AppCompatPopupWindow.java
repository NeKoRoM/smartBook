package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.core.widget.PopupWindowCompat;

/* JADX INFO: loaded from: classes6.dex */
class AppCompatPopupWindow extends PopupWindow {

    /* JADX INFO: renamed from: b */
    private static final boolean f3127b = false;

    /* JADX INFO: renamed from: a */
    private boolean f3128a;

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        m1409a(context, attributeSet, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private void m1409a(Context context, AttributeSet attributeSet, int i3, int i4) {
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, attributeSet, R.styleable.f2039i2, i3, i4);
        if (tintTypedArrayM1830v.m1849s(R.styleable.f2049k2)) {
            m1410b(tintTypedArrayM1830v.m1831a(R.styleable.f2049k2, false));
        }
        setBackgroundDrawable(tintTypedArrayM1830v.m1837g(R.styleable.f2044j2));
        tintTypedArrayM1830v.m1850w();
    }

    /* JADX INFO: renamed from: b */
    private void m1410b(boolean z2) {
        if (f3127b) {
            this.f3128a = z2;
        } else {
            PopupWindowCompat.m28739a(this, z2);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i3, int i4) {
        if (f3127b && this.f3128a) {
            i4 -= view.getHeight();
        }
        super.showAsDropDown(view, i3, i4);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i3, int i4, int i5) {
        if (f3127b && this.f3128a) {
            i4 -= view.getHeight();
        }
        super.showAsDropDown(view, i3, i4, i5);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i3, int i4, int i5, int i6) {
        if (f3127b && this.f3128a) {
            i4 -= view.getHeight();
        }
        super.update(view, i3, i4, i5, i6);
    }
}

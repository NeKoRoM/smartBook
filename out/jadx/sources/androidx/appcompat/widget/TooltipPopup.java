package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
class TooltipPopup {

    /* JADX INFO: renamed from: a */
    private final Context f3591a;

    /* JADX INFO: renamed from: b */
    private final View f3592b;

    /* JADX INFO: renamed from: c */
    private final TextView f3593c;

    /* JADX INFO: renamed from: d */
    private final WindowManager.LayoutParams f3594d;

    /* JADX INFO: renamed from: e */
    private final Rect f3595e;

    /* JADX INFO: renamed from: f */
    private final int[] f3596f;

    /* JADX INFO: renamed from: g */
    private final int[] f3597g;

    TooltipPopup(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f3594d = layoutParams;
        this.f3595e = new Rect();
        this.f3596f = new int[2];
        this.f3597g = new int[2];
        this.f3591a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f1837u, (ViewGroup) null);
        this.f3592b = viewInflate;
        this.f3593c = (TextView) viewInflate.findViewById(R.id.f1815y);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.f1857a;
        layoutParams.flags = 24;
    }

    /* JADX INFO: renamed from: a */
    private void m1927a(View view, int i3, int i4, boolean z2, WindowManager.LayoutParams layoutParams) {
        int height;
        int i5;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f3591a.getResources().getDimensionPixelOffset(R.dimen.f1721m);
        if (view.getWidth() < dimensionPixelOffset) {
            i3 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f3591a.getResources().getDimensionPixelOffset(R.dimen.f1720l);
            height = i4 + dimensionPixelOffset2;
            i5 = i4 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i5 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f3591a.getResources().getDimensionPixelOffset(z2 ? R.dimen.f1723o : R.dimen.f1722n);
        View viewM1928b = m1928b(view);
        if (viewM1928b == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewM1928b.getWindowVisibleDisplayFrame(this.f3595e);
        Rect rect = this.f3595e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f3591a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f3595e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewM1928b.getLocationOnScreen(this.f3597g);
        view.getLocationOnScreen(this.f3596f);
        int[] iArr = this.f3596f;
        int i6 = iArr[0];
        int[] iArr2 = this.f3597g;
        int i7 = i6 - iArr2[0];
        iArr[0] = i7;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i7 + i3) - (viewM1928b.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f3592b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f3592b.getMeasuredHeight();
        int i8 = this.f3596f[1];
        int i9 = ((i5 + i8) - dimensionPixelOffset3) - measuredHeight;
        int i10 = i8 + height + dimensionPixelOffset3;
        if (z2) {
            if (i9 >= 0) {
                layoutParams.y = i9;
                return;
            } else {
                layoutParams.y = i10;
                return;
            }
        }
        if (measuredHeight + i10 <= this.f3595e.height()) {
            layoutParams.y = i10;
        } else {
            layoutParams.y = i9;
        }
    }

    /* JADX INFO: renamed from: b */
    private static View m1928b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* JADX INFO: renamed from: c */
    void m1929c() {
        if (m1930d()) {
            ((WindowManager) this.f3591a.getSystemService("window")).removeView(this.f3592b);
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m1930d() {
        return this.f3592b.getParent() != null;
    }

    /* JADX INFO: renamed from: e */
    void m1931e(View view, int i3, int i4, boolean z2, CharSequence charSequence) {
        if (m1930d()) {
            m1929c();
        }
        this.f3593c.setText(charSequence);
        m1927a(view, i3, i4, z2, this.f3594d);
        ((WindowManager) this.f3591a.getSystemService("window")).addView(this.f3592b, this.f3594d);
    }
}

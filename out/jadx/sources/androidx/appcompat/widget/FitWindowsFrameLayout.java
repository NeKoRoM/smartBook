package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class FitWindowsFrameLayout extends FrameLayout implements FitWindowsViewGroup {

    /* JADX INFO: renamed from: b */
    private FitWindowsViewGroup.OnFitSystemWindowsListener f3262b;

    public FitWindowsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        FitWindowsViewGroup.OnFitSystemWindowsListener onFitSystemWindowsListener = this.f3262b;
        if (onFitSystemWindowsListener != null) {
            onFitSystemWindowsListener.mo722a(rect);
        }
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(FitWindowsViewGroup.OnFitSystemWindowsListener onFitSystemWindowsListener) {
        this.f3262b = onFitSystemWindowsListener;
    }
}

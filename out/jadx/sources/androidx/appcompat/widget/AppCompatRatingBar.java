package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes6.dex */
public class AppCompatRatingBar extends RatingBar {

    /* JADX INFO: renamed from: b */
    private final AppCompatProgressBarHelper f3136b;

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1666L);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        ThemeUtils.m1819a(this, getContext());
        AppCompatProgressBarHelper appCompatProgressBarHelper = new AppCompatProgressBarHelper(this);
        this.f3136b = appCompatProgressBarHelper;
        appCompatProgressBarHelper.mo1414c(attributeSet, i3);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        Bitmap bitmapM1413b = this.f3136b.m1413b();
        if (bitmapM1413b != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM1413b.getWidth() * getNumStars(), i3, 0), getMeasuredHeight());
        }
    }
}

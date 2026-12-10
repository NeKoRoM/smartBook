package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes10.dex */
public class AppCompatSeekBar extends SeekBar {

    /* JADX INFO: renamed from: b */
    private final AppCompatSeekBarHelper f3137b;

    public AppCompatSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1668N);
    }

    public AppCompatSeekBar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        ThemeUtils.m1819a(this, getContext());
        AppCompatSeekBarHelper appCompatSeekBarHelper = new AppCompatSeekBarHelper(this);
        this.f3137b = appCompatSeekBarHelper;
        appCompatSeekBarHelper.mo1414c(attributeSet, i3);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f3137b.m1424h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f3137b.m1425i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f3137b.m1423g(canvas);
    }
}

package com.google.android.material.timepicker;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
class TimePickerView extends ConstraintLayout implements TimePickerControls {

    /* JADX INFO: renamed from: b */
    private final Chip f85119b;

    /* JADX INFO: renamed from: c */
    private final Chip f85120c;

    /* JADX INFO: renamed from: d */
    private final ClockHandView f85121d;

    /* JADX INFO: renamed from: f */
    private final ClockFaceView f85122f;

    /* JADX INFO: renamed from: g */
    private final MaterialButtonToggleGroup f85123g;

    /* JADX INFO: renamed from: h */
    private final View.OnClickListener f85124h;

    /* JADX INFO: renamed from: i */
    private OnPeriodChangeListener f85125i;

    /* JADX INFO: renamed from: j */
    private OnSelectionChange f85126j;

    /* JADX INFO: renamed from: k */
    private OnDoubleTapListener f85127k;

    /* JADX INFO: loaded from: classes.dex */
    interface OnDoubleTapListener {
        /* JADX INFO: renamed from: g */
        void mo78594g();
    }

    /* JADX INFO: loaded from: classes4.dex */
    interface OnPeriodChangeListener {
        /* JADX INFO: renamed from: c */
        void mo78622c(int i3);
    }

    /* JADX INFO: loaded from: classes4.dex */
    interface OnSelectionChange {
        /* JADX INFO: renamed from: d */
        void mo78623d(int i3);
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f85124h = new View.OnClickListener() { // from class: com.google.android.material.timepicker.TimePickerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TimePickerView.this.f85126j != null) {
                    TimePickerView.this.f85126j.mo78623d(((Integer) view.getTag(R.id.f81434g0)).intValue());
                }
            }
        };
        LayoutInflater.from(context).inflate(R.layout.f81496s, this);
        this.f85122f = (ClockFaceView) findViewById(R.id.f81445m);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.f81455r);
        this.f85123g = materialButtonToggleGroup;
        materialButtonToggleGroup.m75354b(new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            /* JADX INFO: renamed from: a */
            public final void mo75367a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i4, boolean z2) {
                this.f85136a.m78648s(materialButtonToggleGroup2, i4, z2);
            }
        });
        this.f85119b = (Chip) findViewById(R.id.f81463w);
        this.f85120c = (Chip) findViewById(R.id.f81459t);
        this.f85121d = (ClockHandView) findViewById(R.id.f81447n);
        m78643F();
        m78642D();
    }

    /* JADX INFO: renamed from: D */
    private void m78642D() {
        this.f85119b.setTag(R.id.f81434g0, 12);
        this.f85120c.setTag(R.id.f81434g0, 10);
        this.f85119b.setOnClickListener(this.f85124h);
        this.f85120c.setOnClickListener(this.f85124h);
        this.f85119b.setAccessibilityClassName("android.view.View");
        this.f85120c.setAccessibilityClassName("android.view.View");
    }

    /* JADX INFO: renamed from: F */
    private void m78643F() {
        final GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.google.android.material.timepicker.TimePickerView.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                OnDoubleTapListener onDoubleTapListener = TimePickerView.this.f85127k;
                if (onDoubleTapListener == null) {
                    return false;
                }
                onDoubleTapListener.mo78594g();
                return true;
            }
        });
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.google.android.material.timepicker.TimePickerView.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (((Checkable) view).isChecked()) {
                    return gestureDetector.onTouchEvent(motionEvent);
                }
                return false;
            }
        };
        this.f85119b.setOnTouchListener(onTouchListener);
        this.f85120c.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: renamed from: H */
    private void m78644H(Chip chip, boolean z2) {
        chip.setChecked(z2);
        ViewCompat.m27962y0(chip, z2 ? 2 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m78648s(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z2) {
        OnPeriodChangeListener onPeriodChangeListener;
        if (z2 && (onPeriodChangeListener = this.f85125i) != null) {
            onPeriodChangeListener.mo78622c(i3 == R.id.f81453q ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: A */
    void m78649A(OnDoubleTapListener onDoubleTapListener) {
        this.f85127k = onDoubleTapListener;
    }

    /* JADX INFO: renamed from: B */
    void m78650B(OnPeriodChangeListener onPeriodChangeListener) {
        this.f85125i = onPeriodChangeListener;
    }

    /* JADX INFO: renamed from: C */
    void m78651C(OnSelectionChange onSelectionChange) {
        this.f85126j = onSelectionChange;
    }

    /* JADX INFO: renamed from: E */
    public void m78652E(String[] strArr, int i3) {
        this.f85122f.m78554F(strArr, i3);
    }

    /* JADX INFO: renamed from: G */
    public void m78653G() {
        this.f85123g.setVisibility(0);
    }

    /* JADX INFO: renamed from: I */
    public void m78654I(int i3, int i4, int i5) {
        this.f85123g.m75355e(i3 == 1 ? R.id.f81453q : R.id.f81451p);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i5));
        String str2 = String.format(locale, "%02d", Integer.valueOf(i4));
        if (!TextUtils.equals(this.f85119b.getText(), str)) {
            this.f85119b.setText(str);
        }
        if (TextUtils.equals(this.f85120c.getText(), str2)) {
            return;
        }
        this.f85120c.setText(str2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (view == this && i3 == 0) {
            this.f85120c.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m78655q(ClockHandView.OnRotateListener onRotateListener) {
        this.f85121d.m78567b(onRotateListener);
    }

    /* JADX INFO: renamed from: r */
    int m78656r() {
        return this.f85122f.m78552A();
    }

    /* JADX INFO: renamed from: t */
    public void m78657t(int i3) {
        m78644H(this.f85119b, i3 == 12);
        m78644H(this.f85120c, i3 == 10);
    }

    /* JADX INFO: renamed from: u */
    public void m78658u(boolean z2) {
        this.f85121d.m78572n(z2);
    }

    /* JADX INFO: renamed from: v */
    void m78659v(int i3) {
        this.f85122f.m78553E(i3);
    }

    /* JADX INFO: renamed from: w */
    public void m78660w(float f3, boolean z2) {
        this.f85121d.m78576r(f3, z2);
    }

    /* JADX INFO: renamed from: x */
    public void m78661x(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.m27958w0(this.f85119b, accessibilityDelegateCompat);
    }

    /* JADX INFO: renamed from: y */
    public void m78662y(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.m27958w0(this.f85120c, accessibilityDelegateCompat);
    }

    /* JADX INFO: renamed from: z */
    public void m78663z(ClockHandView.OnActionUpListener onActionUpListener) {
        this.f85121d.m78578u(onActionUpListener);
    }
}

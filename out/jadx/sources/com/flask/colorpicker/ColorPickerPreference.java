package com.flask.colorpicker;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.view.View;
import android.widget.ImageView;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;

/* JADX INFO: loaded from: classes9.dex */
public class ColorPickerPreference extends Preference {

    /* JADX INFO: renamed from: b */
    protected boolean f72462b;

    /* JADX INFO: renamed from: c */
    protected boolean f72463c;

    /* JADX INFO: renamed from: d */
    protected boolean f72464d;

    /* JADX INFO: renamed from: f */
    protected int f72465f;

    /* JADX INFO: renamed from: g */
    protected ColorPickerView.WHEEL_TYPE f72466g;

    /* JADX INFO: renamed from: h */
    protected int f72467h;

    /* JADX INFO: renamed from: i */
    private boolean f72468i;

    /* JADX INFO: renamed from: j */
    private String f72469j;

    /* JADX INFO: renamed from: k */
    private String f72470k;

    /* JADX INFO: renamed from: l */
    private String f72471l;

    /* JADX INFO: renamed from: m */
    protected ImageView f72472m;

    /* JADX INFO: renamed from: a */
    public static int m66497a(int i3, float f3) {
        return Color.argb(Color.alpha(i3), Math.max((int) (Color.red(i3) * f3), 0), Math.max((int) (Color.green(i3) * f3), 0), Math.max((int) (Color.blue(i3) * f3), 0));
    }

    /* JADX INFO: renamed from: b */
    public void m66498b(int i3) {
        if (callChangeListener(Integer.valueOf(i3))) {
            this.f72465f = i3;
            persistInt(i3);
            notifyChanged();
        }
    }

    @Override // android.preference.Preference
    protected void onBindView(View view) {
        super.onBindView(view);
        int iM66497a = isEnabled() ? this.f72465f : m66497a(this.f72465f, 0.5f);
        ImageView imageView = (ImageView) view.findViewById(R.id.f72511a);
        this.f72472m = imageView;
        Drawable drawable = imageView.getDrawable();
        ColorCircleDrawable colorCircleDrawable = (drawable == null || !(drawable instanceof ColorCircleDrawable)) ? null : (ColorCircleDrawable) drawable;
        if (colorCircleDrawable == null) {
            colorCircleDrawable = new ColorCircleDrawable(iM66497a);
        }
        this.f72472m.setImageDrawable(colorCircleDrawable);
    }

    @Override // android.preference.Preference
    protected void onClick() {
        ColorPickerDialogBuilder colorPickerDialogBuilderM66533l = ColorPickerDialogBuilder.m66526r(getContext()).m66535n(this.f72469j).m66530h(this.f72465f).m66536o(this.f72464d).m66538q(this.f72466g).m66529d(this.f72467h).m66537p(this.f72468i).m66534m(this.f72471l, new ColorPickerClickListener() { // from class: com.flask.colorpicker.ColorPickerPreference.1
            @Override // com.flask.colorpicker.builder.ColorPickerClickListener
            /* JADX INFO: renamed from: a */
            public void mo66499a(DialogInterface dialogInterface, int i3, Integer[] numArr) {
                ColorPickerPreference.this.m66498b(i3);
            }
        }).m66533l(this.f72470k, null);
        boolean z2 = this.f72462b;
        if (!z2 && !this.f72463c) {
            colorPickerDialogBuilderM66533l.m66532j();
        } else if (!z2) {
            colorPickerDialogBuilderM66533l.m66531i();
        } else if (!this.f72463c) {
            colorPickerDialogBuilderM66533l.m66527b();
        }
        colorPickerDialogBuilderM66533l.m66528c().show();
    }

    @Override // android.preference.Preference
    protected void onSetInitialValue(boolean z2, Object obj) {
        m66498b(z2 ? getPersistedInt(0) : ((Integer) obj).intValue());
    }
}

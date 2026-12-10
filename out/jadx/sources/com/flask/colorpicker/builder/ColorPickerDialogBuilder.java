package com.flask.colorpicker.builder;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.R;
import com.flask.colorpicker.Utils;
import com.flask.colorpicker.slider.AlphaSlider;
import com.flask.colorpicker.slider.LightnessSlider;

/* JADX INFO: loaded from: classes4.dex */
public class ColorPickerDialogBuilder {

    /* JADX INFO: renamed from: a */
    private AlertDialog.Builder f72567a;

    /* JADX INFO: renamed from: b */
    private LinearLayout f72568b;

    /* JADX INFO: renamed from: c */
    private ColorPickerView f72569c;

    /* JADX INFO: renamed from: d */
    private LightnessSlider f72570d;

    /* JADX INFO: renamed from: e */
    private AlphaSlider f72571e;

    /* JADX INFO: renamed from: f */
    private EditText f72572f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f72573g;

    /* JADX INFO: renamed from: h */
    private boolean f72574h;

    /* JADX INFO: renamed from: i */
    private boolean f72575i;

    /* JADX INFO: renamed from: j */
    private boolean f72576j;

    /* JADX INFO: renamed from: k */
    private boolean f72577k;

    /* JADX INFO: renamed from: l */
    private boolean f72578l;

    /* JADX INFO: renamed from: m */
    private int f72579m;

    /* JADX INFO: renamed from: n */
    private int f72580n;

    /* JADX INFO: renamed from: o */
    private int f72581o;

    /* JADX INFO: renamed from: p */
    private Integer[] f72582p;

    /* JADX INFO: renamed from: com.flask.colorpicker.builder.ColorPickerDialogBuilder$2 */
    /* JADX INFO: loaded from: classes5.dex */
    class DialogInterfaceOnClickListenerC96262 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ColorPickerClickListener f72585b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ColorPickerDialogBuilder f72586c;

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            this.f72586c.m66525k(dialogInterface, this.f72585b);
        }
    }

    private ColorPickerDialogBuilder(Context context) {
        this(context, 0);
    }

    private ColorPickerDialogBuilder(Context context, int i3) {
        this.f72574h = true;
        this.f72575i = true;
        this.f72576j = true;
        this.f72577k = false;
        this.f72578l = false;
        this.f72579m = 1;
        this.f72580n = 0;
        this.f72581o = 0;
        this.f72582p = new Integer[]{null, null, null, null, null};
        this.f72580n = m66522e(context, R.dimen.f72510e);
        this.f72581o = m66522e(context, R.dimen.f72506a);
        this.f72567a = new AlertDialog.Builder(context, i3);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f72568b = linearLayout;
        linearLayout.setOrientation(1);
        this.f72568b.setGravity(1);
        LinearLayout linearLayout2 = this.f72568b;
        int i4 = this.f72580n;
        linearLayout2.setPadding(i4, this.f72581o, i4, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        ColorPickerView colorPickerView = new ColorPickerView(context);
        this.f72569c = colorPickerView;
        this.f72568b.addView(colorPickerView, layoutParams);
        this.f72567a.setView(this.f72568b);
    }

    /* JADX INFO: renamed from: e */
    private static int m66522e(Context context, int i3) {
        return (int) (context.getResources().getDimension(i3) + 0.5f);
    }

    /* JADX INFO: renamed from: f */
    private int m66523f(Integer[] numArr) {
        Integer numM66524g = m66524g(numArr);
        if (numM66524g == null) {
            return -1;
        }
        return numArr[numM66524g.intValue()].intValue();
    }

    /* JADX INFO: renamed from: g */
    private Integer m66524g(Integer[] numArr) {
        int i3 = 0;
        int iValueOf = 0;
        while (i3 < numArr.length && numArr[i3] != null) {
            i3++;
            iValueOf = Integer.valueOf(i3 / 2);
        }
        return iValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m66525k(DialogInterface dialogInterface, ColorPickerClickListener colorPickerClickListener) {
        colorPickerClickListener.mo66499a(dialogInterface, this.f72569c.getSelectedColor(), this.f72569c.getAllColors());
    }

    /* JADX INFO: renamed from: r */
    public static ColorPickerDialogBuilder m66526r(Context context) {
        return new ColorPickerDialogBuilder(context);
    }

    /* JADX INFO: renamed from: b */
    public ColorPickerDialogBuilder m66527b() {
        this.f72574h = false;
        this.f72575i = true;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public AlertDialog m66528c() {
        Context context = this.f72567a.getContext();
        ColorPickerView colorPickerView = this.f72569c;
        Integer[] numArr = this.f72582p;
        colorPickerView.m66511k(numArr, m66524g(numArr).intValue());
        this.f72569c.setShowBorder(this.f72576j);
        if (this.f72574h) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, m66522e(context, R.dimen.f72509d));
            LightnessSlider lightnessSlider = new LightnessSlider(context);
            this.f72570d = lightnessSlider;
            lightnessSlider.setLayoutParams(layoutParams);
            this.f72568b.addView(this.f72570d);
            this.f72569c.setLightnessSlider(this.f72570d);
            this.f72570d.setColor(m66523f(this.f72582p));
            this.f72570d.setShowBorder(this.f72576j);
        }
        if (this.f72575i) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, m66522e(context, R.dimen.f72509d));
            AlphaSlider alphaSlider = new AlphaSlider(context);
            this.f72571e = alphaSlider;
            alphaSlider.setLayoutParams(layoutParams2);
            this.f72568b.addView(this.f72571e);
            this.f72569c.setAlphaSlider(this.f72571e);
            this.f72571e.setColor(m66523f(this.f72582p));
            this.f72571e.setShowBorder(this.f72576j);
        }
        if (this.f72577k) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            EditText editText = (EditText) View.inflate(context, R.layout.f72513a, null);
            this.f72572f = editText;
            editText.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
            this.f72572f.setSingleLine();
            this.f72572f.setVisibility(8);
            this.f72572f.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f72575i ? 9 : 7)});
            this.f72568b.addView(this.f72572f, layoutParams3);
            this.f72572f.setText(Utils.m66519e(m66523f(this.f72582p), this.f72575i));
            this.f72569c.setColorEdit(this.f72572f);
        }
        if (this.f72578l) {
            LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.f72514b, null);
            this.f72573g = linearLayout;
            linearLayout.setVisibility(8);
            this.f72568b.addView(this.f72573g);
            if (this.f72582p.length == 0) {
                ((ImageView) View.inflate(context, R.layout.f72515c, null)).setImageDrawable(new ColorDrawable(-1));
            } else {
                int i3 = 0;
                while (true) {
                    Integer[] numArr2 = this.f72582p;
                    if (i3 >= numArr2.length || i3 >= this.f72579m || numArr2[i3] == null) {
                        break;
                    }
                    LinearLayout linearLayout2 = (LinearLayout) View.inflate(context, R.layout.f72515c, null);
                    ((ImageView) linearLayout2.findViewById(R.id.f72512b)).setImageDrawable(new ColorDrawable(this.f72582p[i3].intValue()));
                    this.f72573g.addView(linearLayout2);
                    i3++;
                }
            }
            this.f72573g.setVisibility(0);
            this.f72569c.m66509i(this.f72573g, m66524g(this.f72582p));
        }
        return this.f72567a.create();
    }

    /* JADX INFO: renamed from: d */
    public ColorPickerDialogBuilder m66529d(int i3) {
        this.f72569c.setDensity(i3);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public ColorPickerDialogBuilder m66530h(int i3) {
        this.f72582p[0] = Integer.valueOf(i3);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public ColorPickerDialogBuilder m66531i() {
        this.f72574h = true;
        this.f72575i = false;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public ColorPickerDialogBuilder m66532j() {
        this.f72574h = false;
        this.f72575i = false;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public ColorPickerDialogBuilder m66533l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f72567a.mo587e(charSequence, onClickListener);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public ColorPickerDialogBuilder m66534m(CharSequence charSequence, final ColorPickerClickListener colorPickerClickListener) {
        this.f72567a.mo590h(charSequence, new DialogInterface.OnClickListener() { // from class: com.flask.colorpicker.builder.ColorPickerDialogBuilder.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i3) {
                ColorPickerDialogBuilder.this.m66525k(dialogInterface, colorPickerClickListener);
            }
        });
        return this;
    }

    /* JADX INFO: renamed from: n */
    public ColorPickerDialogBuilder m66535n(String str) {
        this.f72567a.setTitle(str);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public ColorPickerDialogBuilder m66536o(boolean z2) {
        this.f72576j = z2;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public ColorPickerDialogBuilder m66537p(boolean z2) {
        this.f72577k = z2;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public ColorPickerDialogBuilder m66538q(ColorPickerView.WHEEL_TYPE wheel_type) {
        this.f72569c.setRenderer(ColorWheelRendererBuilder.m66539a(wheel_type));
        return this;
    }
}

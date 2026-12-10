package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment implements TimePickerView.OnDoubleTapListener {

    /* JADX INFO: renamed from: g */
    private TimePickerView f85056g;

    /* JADX INFO: renamed from: h */
    private ViewStub f85057h;

    /* JADX INFO: renamed from: i */
    private TimePickerClockPresenter f85058i;

    /* JADX INFO: renamed from: j */
    private TimePickerTextInputPresenter f85059j;

    /* JADX INFO: renamed from: k */
    private TimePickerPresenter f85060k;

    /* JADX INFO: renamed from: l */
    private int f85061l;

    /* JADX INFO: renamed from: m */
    private int f85062m;

    /* JADX INFO: renamed from: o */
    private CharSequence f85064o;

    /* JADX INFO: renamed from: q */
    private CharSequence f85066q;

    /* JADX INFO: renamed from: s */
    private CharSequence f85068s;

    /* JADX INFO: renamed from: t */
    private MaterialButton f85069t;

    /* JADX INFO: renamed from: u */
    private Button f85070u;

    /* JADX INFO: renamed from: w */
    private TimeModel f85072w;

    /* JADX INFO: renamed from: b */
    private final Set f85052b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    private final Set f85053c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    private final Set f85054d = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    private final Set f85055f = new LinkedHashSet();

    /* JADX INFO: renamed from: n */
    private int f85063n = 0;

    /* JADX INFO: renamed from: p */
    private int f85065p = 0;

    /* JADX INFO: renamed from: r */
    private int f85067r = 0;

    /* JADX INFO: renamed from: v */
    private int f85071v = 0;

    /* JADX INFO: renamed from: x */
    private int f85073x = 0;

    public static final class Builder {
    }

    /* JADX INFO: renamed from: Z */
    private Pair m78587Z(int i3) {
        if (i3 == 0) {
            return new Pair(Integer.valueOf(this.f85061l), Integer.valueOf(R.string.f81556u));
        }
        if (i3 == 1) {
            return new Pair(Integer.valueOf(this.f85062m), Integer.valueOf(R.string.f81553r));
        }
        throw new IllegalArgumentException("no icon for mode: " + i3);
    }

    /* JADX INFO: renamed from: a0 */
    private int m78588a0() {
        int i3 = this.f85073x;
        if (i3 != 0) {
            return i3;
        }
        TypedValue typedValueM77333a = MaterialAttributes.m77333a(requireContext(), R.attr.f81191T);
        if (typedValueM77333a == null) {
            return 0;
        }
        return typedValueM77333a.data;
    }

    /* JADX INFO: renamed from: b0 */
    private TimePickerPresenter m78589b0(int i3, TimePickerView timePickerView, ViewStub viewStub) {
        if (i3 != 0) {
            if (this.f85059j == null) {
                this.f85059j = new TimePickerTextInputPresenter((LinearLayout) viewStub.inflate(), this.f85072w);
            }
            this.f85059j.m78639f();
            return this.f85059j;
        }
        TimePickerClockPresenter timePickerClockPresenter = this.f85058i;
        if (timePickerClockPresenter == null) {
            timePickerClockPresenter = new TimePickerClockPresenter(timePickerView, this.f85072w);
        }
        this.f85058i = timePickerClockPresenter;
        return timePickerClockPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ void m78590c0() {
        TimePickerPresenter timePickerPresenter = this.f85060k;
        if (timePickerPresenter instanceof TimePickerTextInputPresenter) {
            ((TimePickerTextInputPresenter) timePickerPresenter).m78641j();
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m78591d0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        TimeModel timeModel = (TimeModel) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f85072w = timeModel;
        if (timeModel == null) {
            this.f85072w = new TimeModel();
        }
        this.f85071v = bundle.getInt("TIME_PICKER_INPUT_MODE", this.f85072w.f85083d != 1 ? 0 : 1);
        this.f85063n = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f85064o = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.f85065p = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.f85066q = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.f85067r = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.f85068s = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.f85073x = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    /* JADX INFO: renamed from: e0 */
    private void m78592e0() {
        Button button = this.f85070u;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public void m78593f0(MaterialButton materialButton) {
        if (materialButton == null || this.f85056g == null || this.f85057h == null) {
            return;
        }
        TimePickerPresenter timePickerPresenter = this.f85060k;
        if (timePickerPresenter != null) {
            timePickerPresenter.mo78621a();
        }
        TimePickerPresenter timePickerPresenterM78589b0 = m78589b0(this.f85071v, this.f85056g, this.f85057h);
        this.f85060k = timePickerPresenterM78589b0;
        timePickerPresenterM78589b0.show();
        this.f85060k.invalidate();
        Pair pairM78587Z = m78587Z(this.f85071v);
        materialButton.setIconResource(((Integer) pairM78587Z.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) pairM78587Z.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnDoubleTapListener
    /* JADX INFO: renamed from: g */
    public void mo78594g() {
        this.f85071v = 1;
        m78593f0(this.f85069t);
        this.f85059j.m78641j();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f85054d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        m78591d0(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m78588a0());
        Context context = dialog.getContext();
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, null, R.attr.f81190S, R.style.f81581T);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R.styleable.f81902b5, R.attr.f81190S, R.style.f81581T);
        this.f85062m = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81924d5, 0);
        this.f85061l = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81935e5, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.f81913c5, 0);
        typedArrayObtainStyledAttributes.recycle();
        materialShapeDrawable.m77553P(context);
        materialShapeDrawable.m77560a0(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(materialShapeDrawable);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        materialShapeDrawable.m77559Z(ViewCompat.m27963z(window.getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.f81497t, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(R.id.f81396B);
        this.f85056g = timePickerView;
        timePickerView.m78649A(this);
        this.f85057h = (ViewStub) viewGroup2.findViewById(R.id.f81464x);
        this.f85069t = (MaterialButton) viewGroup2.findViewById(R.id.f81466z);
        TextView textView = (TextView) viewGroup2.findViewById(R.id.f81439j);
        int i3 = this.f85063n;
        if (i3 != 0) {
            textView.setText(i3);
        } else if (!TextUtils.isEmpty(this.f85064o)) {
            textView.setText(this.f85064o);
        }
        m78593f0(this.f85069t);
        Button button = (Button) viewGroup2.findViewById(R.id.f81395A);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = MaterialTimePicker.this.f85052b.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                MaterialTimePicker.this.dismiss();
            }
        });
        int i4 = this.f85065p;
        if (i4 != 0) {
            button.setText(i4);
        } else if (!TextUtils.isEmpty(this.f85066q)) {
            button.setText(this.f85066q);
        }
        Button button2 = (Button) viewGroup2.findViewById(R.id.f81465y);
        this.f85070u = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = MaterialTimePicker.this.f85053c.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                MaterialTimePicker.this.dismiss();
            }
        });
        int i5 = this.f85067r;
        if (i5 != 0) {
            this.f85070u.setText(i5);
        } else if (!TextUtils.isEmpty(this.f85068s)) {
            this.f85070u.setText(this.f85068s);
        }
        m78592e0();
        this.f85069t.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.MaterialTimePicker.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                materialTimePicker.f85071v = materialTimePicker.f85071v == 0 ? 1 : 0;
                MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
                materialTimePicker2.m78593f0(materialTimePicker2.f85069t);
            }
        });
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f85060k = null;
        this.f85058i = null;
        this.f85059j = null;
        TimePickerView timePickerView = this.f85056g;
        if (timePickerView != null) {
            timePickerView.m78649A(null);
            this.f85056g = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f85055f.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f85072w);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f85071v);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f85063n);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.f85064o);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.f85065p);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.f85066q);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.f85067r);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.f85068s);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.f85073x);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f85060k instanceof TimePickerTextInputPresenter) {
            view.postDelayed(new Runnable() { // from class: com.google.android.material.timepicker.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f85133b.m78590c0();
                }
            }, 100L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setCancelable(boolean z2) {
        super.setCancelable(z2);
        m78592e0();
    }
}

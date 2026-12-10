package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.dialog.InsetDialogOnTouchListener;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.EdgeToEdgeUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class MaterialDatePicker<S> extends DialogFragment {

    /* JADX INFO: renamed from: G */
    static final Object f83218G = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: H */
    static final Object f83219H = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: I */
    static final Object f83220I = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: A */
    private CheckableImageButton f83221A;

    /* JADX INFO: renamed from: B */
    private MaterialShapeDrawable f83222B;

    /* JADX INFO: renamed from: C */
    private Button f83223C;

    /* JADX INFO: renamed from: D */
    private boolean f83224D;

    /* JADX INFO: renamed from: E */
    private CharSequence f83225E;

    /* JADX INFO: renamed from: F */
    private CharSequence f83226F;

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f83227b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    private final LinkedHashSet f83228c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    private final LinkedHashSet f83229d = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    private final LinkedHashSet f83230f = new LinkedHashSet();

    /* JADX INFO: renamed from: g */
    private int f83231g;

    /* JADX INFO: renamed from: h */
    private DateSelector f83232h;

    /* JADX INFO: renamed from: i */
    private PickerFragment f83233i;

    /* JADX INFO: renamed from: j */
    private CalendarConstraints f83234j;

    /* JADX INFO: renamed from: k */
    private DayViewDecorator f83235k;

    /* JADX INFO: renamed from: l */
    private MaterialCalendar f83236l;

    /* JADX INFO: renamed from: m */
    private int f83237m;

    /* JADX INFO: renamed from: n */
    private CharSequence f83238n;

    /* JADX INFO: renamed from: o */
    private boolean f83239o;

    /* JADX INFO: renamed from: p */
    private int f83240p;

    /* JADX INFO: renamed from: q */
    private int f83241q;

    /* JADX INFO: renamed from: r */
    private CharSequence f83242r;

    /* JADX INFO: renamed from: s */
    private int f83243s;

    /* JADX INFO: renamed from: t */
    private CharSequence f83244t;

    /* JADX INFO: renamed from: u */
    private int f83245u;

    /* JADX INFO: renamed from: v */
    private CharSequence f83246v;

    /* JADX INFO: renamed from: w */
    private int f83247w;

    /* JADX INFO: renamed from: x */
    private CharSequence f83248x;

    /* JADX INFO: renamed from: y */
    private TextView f83249y;

    /* JADX INFO: renamed from: z */
    private TextView f83250z;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Builder<S> {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface InputMode {
    }

    /* JADX INFO: renamed from: X */
    private static Drawable m76406X(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AppCompatResources.m875b(context, com.google.android.material.R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AppCompatResources.m875b(context, com.google.android.material.R.drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: Y */
    private void m76407Y(Window window) {
        if (this.f83224D) {
            return;
        }
        final View viewFindViewById = requireView().findViewById(com.google.android.material.R.id.f81437i);
        EdgeToEdgeUtils.m76881a(window, true, ViewUtils.m77043h(viewFindViewById), null);
        final int paddingTop = viewFindViewById.getPaddingTop();
        final int i3 = viewFindViewById.getLayoutParams().height;
        ViewCompat.m27887N0(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.datepicker.MaterialDatePicker.3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
                int i4 = windowInsetsCompat.m28190f(WindowInsetsCompat.Type.m28256h()).f35485b;
                if (i3 >= 0) {
                    viewFindViewById.getLayoutParams().height = i3 + i4;
                    View view2 = viewFindViewById;
                    view2.setLayoutParams(view2.getLayoutParams());
                }
                View view3 = viewFindViewById;
                view3.setPadding(view3.getPaddingLeft(), paddingTop + i4, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
                return windowInsetsCompat;
            }
        });
        this.f83224D = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public DateSelector m76408Z() {
        if (this.f83232h == null) {
            this.f83232h = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f83232h;
    }

    /* JADX INFO: renamed from: a0 */
    private static CharSequence m76409a0(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* JADX INFO: renamed from: b0 */
    private String m76410b0() {
        return m76408Z().mo76337i1(requireContext());
    }

    /* JADX INFO: renamed from: d0 */
    private static int m76411d0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.google.android.material.R.dimen.f81370n0);
        int i3 = Month.m76431d().f83268f;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(com.google.android.material.R.dimen.f81374p0) * i3) + ((i3 - 1) * resources.getDimensionPixelOffset(com.google.android.material.R.dimen.f81382t0));
    }

    /* JADX INFO: renamed from: f0 */
    private int m76412f0(Context context) {
        int i3 = this.f83231g;
        return i3 != 0 ? i3 : m76408Z().mo76338m(context);
    }

    /* JADX INFO: renamed from: g0 */
    private void m76413g0(Context context) {
        this.f83221A.setTag(f83220I);
        this.f83221A.setImageDrawable(m76406X(context));
        this.f83221A.setChecked(this.f83240p != 0);
        ViewCompat.m27958w0(this.f83221A, null);
        m76421p0(this.f83221A);
        this.f83221A.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f83327b.m76417k0(view);
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    static boolean m76414h0(Context context) {
        return m76418l0(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m76415i0() {
        return getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: j0 */
    static boolean m76416j0(Context context) {
        return m76418l0(context, com.google.android.material.R.attr.f81221l0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public /* synthetic */ void m76417k0(View view) {
        this.f83223C.setEnabled(m76408Z().mo76333D0());
        this.f83221A.toggle();
        this.f83240p = this.f83240p == 1 ? 0 : 1;
        m76421p0(this.f83221A);
        m76419m0();
    }

    /* JADX INFO: renamed from: l0 */
    static boolean m76418l0(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(MaterialAttributes.m77336d(context, com.google.android.material.R.attr.f81184M, MaterialCalendar.class.getCanonicalName()), new int[]{i3});
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z2;
    }

    /* JADX INFO: renamed from: m0 */
    private void m76419m0() {
        int iM76412f0 = m76412f0(requireContext());
        MaterialCalendar materialCalendarM76383i0 = MaterialCalendar.m76383i0(m76408Z(), iM76412f0, this.f83234j, this.f83235k);
        this.f83236l = materialCalendarM76383i0;
        PickerFragment pickerFragmentM76428S = materialCalendarM76383i0;
        if (this.f83240p == 1) {
            pickerFragmentM76428S = MaterialTextInputPicker.m76428S(m76408Z(), iM76412f0, this.f83234j);
        }
        this.f83233i = pickerFragmentM76428S;
        m76420o0();
        m76424n0(m76422c0());
        FragmentTransaction fragmentTransactionM31024q = getChildFragmentManager().m31024q();
        fragmentTransactionM31024q.m31141s(com.google.android.material.R.id.f81406L, this.f83233i);
        fragmentTransactionM31024q.mo30760l();
        this.f83233i.mo76386Q(new OnSelectionChangedListener<S>() { // from class: com.google.android.material.datepicker.MaterialDatePicker.4
            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* JADX INFO: renamed from: a */
            public void mo76425a() {
                MaterialDatePicker.this.f83223C.setEnabled(false);
            }

            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* JADX INFO: renamed from: b */
            public void mo76426b(Object obj) {
                MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
                materialDatePicker.m76424n0(materialDatePicker.m76422c0());
                MaterialDatePicker.this.f83223C.setEnabled(MaterialDatePicker.this.m76408Z().mo76333D0());
            }
        });
    }

    /* JADX INFO: renamed from: o0 */
    private void m76420o0() {
        this.f83249y.setText((this.f83240p == 1 && m76415i0()) ? this.f83226F : this.f83225E);
    }

    /* JADX INFO: renamed from: p0 */
    private void m76421p0(CheckableImageButton checkableImageButton) {
        this.f83221A.setContentDescription(this.f83240p == 1 ? checkableImageButton.getContext().getString(com.google.android.material.R.string.f81530Z) : checkableImageButton.getContext().getString(com.google.android.material.R.string.f81534b0));
    }

    /* JADX INFO: renamed from: c0 */
    public String m76422c0() {
        return m76408Z().mo76331A1(getContext());
    }

    /* JADX INFO: renamed from: e0 */
    public final Object m76423e0() {
        return m76408Z().mo76335H0();
    }

    /* JADX INFO: renamed from: n0 */
    void m76424n0(String str) {
        this.f83250z.setContentDescription(m76410b0());
        this.f83250z.setText(str);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f83229d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f83231g = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f83232h = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f83234j = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f83235k = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f83237m = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f83238n = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f83240p = bundle.getInt("INPUT_MODE_KEY");
        this.f83241q = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f83242r = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f83243s = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f83244t = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f83245u = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f83246v = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f83247w = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f83248x = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f83238n;
        if (text == null) {
            text = requireContext().getResources().getText(this.f83237m);
        }
        this.f83225E = text;
        this.f83226F = m76409a0(text);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m76412f0(requireContext()));
        Context context = dialog.getContext();
        this.f83239o = m76414h0(context);
        this.f83222B = new MaterialShapeDrawable(context, null, com.google.android.material.R.attr.f81184M, com.google.android.material.R.style.f81576O);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, com.google.android.material.R.styleable.f81779P3, com.google.android.material.R.attr.f81184M, com.google.android.material.R.style.f81576O);
        int color = typedArrayObtainStyledAttributes.getColor(com.google.android.material.R.styleable.f81789Q3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f83222B.m77553P(context);
        this.f83222B.m77560a0(ColorStateList.valueOf(color));
        this.f83222B.m77559Z(ViewCompat.m27963z(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f83239o ? com.google.android.material.R.layout.f81475F : com.google.android.material.R.layout.f81474E, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.f83235k;
        if (dayViewDecorator != null) {
            dayViewDecorator.m76369h(context);
        }
        if (this.f83239o) {
            viewInflate.findViewById(com.google.android.material.R.id.f81406L).setLayoutParams(new LinearLayout.LayoutParams(m76411d0(context), -2));
        } else {
            viewInflate.findViewById(com.google.android.material.R.id.f81407M).setLayoutParams(new LinearLayout.LayoutParams(m76411d0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(com.google.android.material.R.id.f81414T);
        this.f83250z = textView;
        ViewCompat.m27962y0(textView, 1);
        this.f83221A = (CheckableImageButton) viewInflate.findViewById(com.google.android.material.R.id.f81415U);
        this.f83249y = (TextView) viewInflate.findViewById(com.google.android.material.R.id.f81419Y);
        m76413g0(context);
        this.f83223C = (Button) viewInflate.findViewById(com.google.android.material.R.id.f81427d);
        if (m76408Z().mo76333D0()) {
            this.f83223C.setEnabled(true);
        } else {
            this.f83223C.setEnabled(false);
        }
        this.f83223C.setTag(f83218G);
        CharSequence charSequence = this.f83242r;
        if (charSequence != null) {
            this.f83223C.setText(charSequence);
        } else {
            int i3 = this.f83241q;
            if (i3 != 0) {
                this.f83223C.setText(i3);
            }
        }
        CharSequence charSequence2 = this.f83244t;
        if (charSequence2 != null) {
            this.f83223C.setContentDescription(charSequence2);
        } else if (this.f83243s != 0) {
            this.f83223C.setContentDescription(getContext().getResources().getText(this.f83243s));
        }
        this.f83223C.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialDatePicker.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = MaterialDatePicker.this.f83227b.iterator();
                while (it.hasNext()) {
                    ((MaterialPickerOnPositiveButtonClickListener) it.next()).m76427a(MaterialDatePicker.this.m76423e0());
                }
                MaterialDatePicker.this.dismiss();
            }
        });
        Button button = (Button) viewInflate.findViewById(com.google.android.material.R.id.f81421a);
        button.setTag(f83219H);
        CharSequence charSequence3 = this.f83246v;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i4 = this.f83245u;
            if (i4 != 0) {
                button.setText(i4);
            }
        }
        CharSequence charSequence4 = this.f83248x;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f83247w != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f83247w));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialDatePicker.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = MaterialDatePicker.this.f83228c.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                MaterialDatePicker.this.dismiss();
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f83230f.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f83231g);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f83232h);
        CalendarConstraints.Builder builder = new CalendarConstraints.Builder(this.f83234j);
        MaterialCalendar materialCalendar = this.f83236l;
        Month monthM76389d0 = materialCalendar == null ? null : materialCalendar.m76389d0();
        if (monthM76389d0 != null) {
            builder.m76310b(monthM76389d0.f83270h);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", builder.m76309a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f83235k);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f83237m);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f83238n);
        bundle.putInt("INPUT_MODE_KEY", this.f83240p);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f83241q);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f83242r);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f83243s);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f83244t);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f83245u);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f83246v);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f83247w);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f83248x);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f83239o) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f83222B);
            m76407Y(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(com.google.android.material.R.dimen.f81378r0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f83222B, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(requireDialog(), rect));
        }
        m76419m0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.f83233i.m76466R();
        super.onStop();
    }
}

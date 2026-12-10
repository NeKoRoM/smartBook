package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public class AppCompatSpinner extends Spinner implements TintableBackgroundView {

    /* JADX INFO: renamed from: k */
    private static final int[] f3144k = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: b */
    private final AppCompatBackgroundHelper f3145b;

    /* JADX INFO: renamed from: c */
    private final Context f3146c;

    /* JADX INFO: renamed from: d */
    private ForwardingListener f3147d;

    /* JADX INFO: renamed from: f */
    private SpinnerAdapter f3148f;

    /* JADX INFO: renamed from: g */
    private final boolean f3149g;

    /* JADX INFO: renamed from: h */
    private SpinnerPopup f3150h;

    /* JADX INFO: renamed from: i */
    int f3151i;

    /* JADX INFO: renamed from: j */
    final Rect f3152j;

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Api16Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1429a(@NonNull ViewTreeObserver viewTreeObserver, @Nullable ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Api17Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m1430a(@NonNull View view) {
            return view.getTextAlignment();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m1431b(@NonNull View view) {
            return view.getTextDirection();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m1432c(@NonNull View view, int i3) {
            view.setTextAlignment(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m1433d(@NonNull View view, int i3) {
            view.setTextDirection(i3);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static final class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1434a(@NonNull android.widget.ThemedSpinnerAdapter themedSpinnerAdapter, @Nullable Resources.Theme theme) {
            if (ObjectsCompat.m27654a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @VisibleForTesting
    class DialogPopup implements SpinnerPopup, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b */
        AlertDialog f3156b;

        /* JADX INFO: renamed from: c */
        private ListAdapter f3157c;

        /* JADX INFO: renamed from: d */
        private CharSequence f3158d;

        DialogPopup() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: a */
        public boolean mo1435a() {
            AlertDialog alertDialog = this.f3156b;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: b */
        public Drawable mo1436b() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: c */
        public void mo1437c(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        public void dismiss() {
            AlertDialog alertDialog = this.f3156b;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f3156b = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: e */
        public void mo1438e(int i3) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: f */
        public void mo1439f(int i3) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: g */
        public void mo1440g(int i3, int i4) {
            if (this.f3157c == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f3158d;
            if (charSequence != null) {
                builder.setTitle(charSequence);
            }
            AlertDialog alertDialogCreate = builder.mo591i(this.f3157c, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f3156b = alertDialogCreate;
            ListView listViewM582e = alertDialogCreate.m582e();
            Api17Impl.m1433d(listViewM582e, i3);
            Api17Impl.m1432c(listViewM582e, i4);
            this.f3156b.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: h */
        public int mo1441h() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: k */
        public int mo1442k() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: l */
        public void mo1443l(int i3) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: m */
        public CharSequence mo1444m() {
            return this.f3158d;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: n */
        public void mo1445n(CharSequence charSequence) {
            this.f3158d = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: o */
        public void mo1446o(ListAdapter listAdapter) {
            this.f3157c = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            AppCompatSpinner.this.setSelection(i3);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i3, this.f3157c.getItemId(i3));
            }
            dismiss();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class DropDownAdapter implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: b */
        private SpinnerAdapter f3160b;

        /* JADX INFO: renamed from: c */
        private ListAdapter f3161c;

        public DropDownAdapter(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f3160b = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f3161c = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && AbstractC0462a.m1941a(spinnerAdapter)) {
                    Api23Impl.m1434a(AbstractC0463b.m1942a(spinnerAdapter), theme);
                } else if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() == null) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f3161c;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i3, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i3) {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i3);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i3);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i3) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            return getDropDownView(i3, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i3) {
            ListAdapter listAdapter = this.f3161c;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i3);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f3160b;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    class DropdownPopup extends ListPopupWindow implements SpinnerPopup {

        /* JADX INFO: renamed from: L */
        private CharSequence f3162L;

        /* JADX INFO: renamed from: M */
        ListAdapter f3163M;

        /* JADX INFO: renamed from: N */
        private final Rect f3164N;

        /* JADX INFO: renamed from: O */
        private int f3165O;

        public DropdownPopup(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3);
            this.f3164N = new Rect();
            m1630C(AppCompatSpinner.this);
            m1636I(true);
            m1641O(0);
            m1638K(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.1
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView adapterView, View view, int i4, long j3) {
                    AppCompatSpinner.this.setSelection(i4);
                    if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                        DropdownPopup dropdownPopup = DropdownPopup.this;
                        AppCompatSpinner.this.performItemClick(view, i4, dropdownPopup.f3163M.getItemId(i4));
                    }
                    DropdownPopup.this.dismiss();
                }
            });
        }

        /* JADX INFO: renamed from: S */
        void m1448S() {
            int i3;
            Drawable drawableM1644b = m1644b();
            if (drawableM1644b != null) {
                drawableM1644b.getPadding(AppCompatSpinner.this.f3152j);
                i3 = ViewUtils.m1938b(AppCompatSpinner.this) ? AppCompatSpinner.this.f3152j.right : -AppCompatSpinner.this.f3152j.left;
            } else {
                Rect rect = AppCompatSpinner.this.f3152j;
                rect.right = 0;
                rect.left = 0;
                i3 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i4 = appCompatSpinner.f3151i;
            if (i4 == -2) {
                int iM1427a = appCompatSpinner.m1427a((SpinnerAdapter) this.f3163M, m1644b());
                int i5 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f3152j;
                int i6 = (i5 - rect2.left) - rect2.right;
                if (iM1427a > i6) {
                    iM1427a = i6;
                }
                m1632E(Math.max(iM1427a, (width - paddingLeft) - paddingRight));
            } else if (i4 == -1) {
                m1632E((width - paddingLeft) - paddingRight);
            } else {
                m1632E(i4);
            }
            m1649l(ViewUtils.m1938b(AppCompatSpinner.this) ? i3 + (((width - paddingRight) - m1657y()) - m1449T()) : i3 + paddingLeft + m1449T());
        }

        /* JADX INFO: renamed from: T */
        public int m1449T() {
            return this.f3165O;
        }

        /* JADX INFO: renamed from: U */
        boolean m1450U(View view) {
            return ViewCompat.m27908Y(view) && view.getGlobalVisibleRect(this.f3164N);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: f */
        public void mo1439f(int i3) {
            this.f3165O = i3;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: g */
        public void mo1440g(int i3, int i4) {
            ViewTreeObserver viewTreeObserver;
            boolean zMo1050a = mo1050a();
            m1448S();
            m1635H(2);
            super.show();
            ListView listViewMo1052j = mo1052j();
            listViewMo1052j.setChoiceMode(1);
            Api17Impl.m1433d(listViewMo1052j, i3);
            Api17Impl.m1432c(listViewMo1052j, i4);
            m1642P(AppCompatSpinner.this.getSelectedItemPosition());
            if (zMo1050a || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    DropdownPopup dropdownPopup = DropdownPopup.this;
                    if (!dropdownPopup.m1450U(AppCompatSpinner.this)) {
                        DropdownPopup.this.dismiss();
                    } else {
                        DropdownPopup.this.m1448S();
                        DropdownPopup.super.show();
                    }
                }
            };
            viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
            m1637J(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.3
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeGlobalOnLayoutListener(onGlobalLayoutListener);
                    }
                }
            });
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: m */
        public CharSequence mo1444m() {
            return this.f3162L;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: n */
        public void mo1445n(CharSequence charSequence) {
            this.f3162L = charSequence;
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.SpinnerPopup
        /* JADX INFO: renamed from: o */
        public void mo1446o(ListAdapter listAdapter) {
            super.mo1446o(listAdapter);
            this.f3163M = listAdapter;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.AppCompatSpinner.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        boolean f3172b;

        SavedState(Parcel parcel) {
            super(parcel);
            this.f3172b = parcel.readByte() != 0;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeByte(this.f3172b ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @VisibleForTesting
    interface SpinnerPopup {
        /* JADX INFO: renamed from: a */
        boolean mo1435a();

        /* JADX INFO: renamed from: b */
        Drawable mo1436b();

        /* JADX INFO: renamed from: c */
        void mo1437c(Drawable drawable);

        void dismiss();

        /* JADX INFO: renamed from: e */
        void mo1438e(int i3);

        /* JADX INFO: renamed from: f */
        void mo1439f(int i3);

        /* JADX INFO: renamed from: g */
        void mo1440g(int i3, int i4);

        /* JADX INFO: renamed from: h */
        int mo1441h();

        /* JADX INFO: renamed from: k */
        int mo1442k();

        /* JADX INFO: renamed from: l */
        void mo1443l(int i3);

        /* JADX INFO: renamed from: m */
        CharSequence mo1444m();

        /* JADX INFO: renamed from: n */
        void mo1445n(CharSequence charSequence);

        /* JADX INFO: renamed from: o */
        void mo1446o(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.f1669O);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i3, int i4) {
        this(context, attributeSet, i3, i4, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.AppCompatSpinner] */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i3, int i4, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrM1847q;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i3);
        this.f3152j = new Rect();
        ThemeUtils.m1819a(this, getContext());
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, attributeSet, androidx.appcompat.R.styleable.f1900H2, i3, 0);
        this.f3145b = new AppCompatBackgroundHelper(this);
        if (theme != null) {
            this.f3146c = new ContextThemeWrapper(context, theme);
        } else {
            int iM1844n = tintTypedArrayM1830v.m1844n(androidx.appcompat.R.styleable.f1925M2, 0);
            if (iM1844n != 0) {
                this.f3146c = new ContextThemeWrapper(context, iM1844n);
            } else {
                this.f3146c = context;
            }
        }
        ?? r11 = -1;
        ?? r2 = 0;
        try {
            if (i4 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3144k, i3, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i4 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i4 != 0) {
                            DialogPopup dialogPopup = new DialogPopup();
                            this.f3150h = dialogPopup;
                            dialogPopup.mo1445n(tintTypedArrayM1830v.m1845o(androidx.appcompat.R.styleable.f1915K2));
                        } else if (i4 == 1) {
                            final DropdownPopup dropdownPopup = new DropdownPopup(this.f3146c, attributeSet, i3);
                            TintTypedArray tintTypedArrayM1830v2 = TintTypedArray.m1830v(this.f3146c, attributeSet, androidx.appcompat.R.styleable.f1900H2, i3, 0);
                            this.f3151i = tintTypedArrayM1830v2.m1843m(androidx.appcompat.R.styleable.f1920L2, -2);
                            dropdownPopup.m1645c(tintTypedArrayM1830v2.m1837g(androidx.appcompat.R.styleable.f1910J2));
                            dropdownPopup.mo1445n(tintTypedArrayM1830v.m1845o(androidx.appcompat.R.styleable.f1915K2));
                            tintTypedArrayM1830v2.m1850w();
                            this.f3150h = dropdownPopup;
                            this.f3147d = new ForwardingListener(this) { // from class: androidx.appcompat.widget.AppCompatSpinner.1
                                @Override // androidx.appcompat.widget.ForwardingListener
                                /* JADX INFO: renamed from: b */
                                public ShowableListMenu mo1018b() {
                                    return dropdownPopup;
                                }

                                @Override // androidx.appcompat.widget.ForwardingListener
                                /* JADX INFO: renamed from: c */
                                public boolean mo1019c() {
                                    if (AppCompatSpinner.this.getInternalPopup().mo1435a()) {
                                        return true;
                                    }
                                    AppCompatSpinner.this.m1428b();
                                    return true;
                                }
                            };
                        }
                        charSequenceArrM1847q = tintTypedArrayM1830v.m1847q(androidx.appcompat.R.styleable.f1905I2);
                        if (charSequenceArrM1847q != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM1847q);
                            arrayAdapter.setDropDownViewResource(androidx.appcompat.R.layout.f1838v);
                            setAdapter(arrayAdapter);
                        }
                        tintTypedArrayM1830v.m1850w();
                        this.f3149g = true;
                        spinnerAdapter = this.f3148f;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f3148f = null;
                        }
                        this.f3145b.m1335e(attributeSet, i3);
                    }
                } catch (Exception e4) {
                    e = e4;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r2 != 0) {
                        r2.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i4 != 0) {
                DialogPopup dialogPopup2 = new DialogPopup();
                this.f3150h = dialogPopup2;
                dialogPopup2.mo1445n(tintTypedArrayM1830v.m1845o(androidx.appcompat.R.styleable.f1915K2));
            } else if (i4 == 1) {
                final DropdownPopup dropdownPopup2 = new DropdownPopup(this.f3146c, attributeSet, i3);
                TintTypedArray tintTypedArrayM1830v3 = TintTypedArray.m1830v(this.f3146c, attributeSet, androidx.appcompat.R.styleable.f1900H2, i3, 0);
                this.f3151i = tintTypedArrayM1830v3.m1843m(androidx.appcompat.R.styleable.f1920L2, -2);
                dropdownPopup2.m1645c(tintTypedArrayM1830v3.m1837g(androidx.appcompat.R.styleable.f1910J2));
                dropdownPopup2.mo1445n(tintTypedArrayM1830v.m1845o(androidx.appcompat.R.styleable.f1915K2));
                tintTypedArrayM1830v3.m1850w();
                this.f3150h = dropdownPopup2;
                this.f3147d = new ForwardingListener(this) { // from class: androidx.appcompat.widget.AppCompatSpinner.1
                    @Override // androidx.appcompat.widget.ForwardingListener
                    /* JADX INFO: renamed from: b */
                    public ShowableListMenu mo1018b() {
                        return dropdownPopup2;
                    }

                    @Override // androidx.appcompat.widget.ForwardingListener
                    /* JADX INFO: renamed from: c */
                    public boolean mo1019c() {
                        if (AppCompatSpinner.this.getInternalPopup().mo1435a()) {
                            return true;
                        }
                        AppCompatSpinner.this.m1428b();
                        return true;
                    }
                };
            }
            charSequenceArrM1847q = tintTypedArrayM1830v.m1847q(androidx.appcompat.R.styleable.f1905I2);
            if (charSequenceArrM1847q != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM1847q);
                arrayAdapter2.setDropDownViewResource(androidx.appcompat.R.layout.f1838v);
                setAdapter(arrayAdapter2);
            }
            tintTypedArrayM1830v.m1850w();
            this.f3149g = true;
            spinnerAdapter = this.f3148f;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f3148f = null;
            }
            this.f3145b.m1335e(attributeSet, i3);
        } catch (Throwable th2) {
            th = th2;
            r2 = r11;
        }
    }

    /* JADX INFO: renamed from: a */
    int m1427a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i3 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f3152j);
        Rect rect = this.f3152j;
        return iMax2 + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: b */
    void m1428b() {
        this.f3150h.mo1440g(Api17Impl.m1431b(this), Api17Impl.m1430a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1332b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        SpinnerPopup spinnerPopup = this.f3150h;
        return spinnerPopup != null ? spinnerPopup.mo1442k() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        SpinnerPopup spinnerPopup = this.f3150h;
        return spinnerPopup != null ? spinnerPopup.mo1441h() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f3150h != null ? this.f3151i : super.getDropDownWidth();
    }

    @VisibleForTesting
    final SpinnerPopup getInternalPopup() {
        return this.f3150h;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        SpinnerPopup spinnerPopup = this.f3150h;
        return spinnerPopup != null ? spinnerPopup.mo1436b() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f3146c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        SpinnerPopup spinnerPopup = this.f3150h;
        return spinnerPopup != null ? spinnerPopup.mo1444m() : super.getPrompt();
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1333c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1334d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SpinnerPopup spinnerPopup = this.f3150h;
        if (spinnerPopup == null || !spinnerPopup.mo1435a()) {
            return;
        }
        this.f3150h.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f3150h == null || View.MeasureSpec.getMode(i3) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m1427a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i3)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f3172b || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.AppCompatSpinner.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!AppCompatSpinner.this.getInternalPopup().mo1435a()) {
                    AppCompatSpinner.this.m1428b();
                }
                ViewTreeObserver viewTreeObserver2 = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    Api16Impl.m1429a(viewTreeObserver2, this);
                }
            }
        });
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SpinnerPopup spinnerPopup = this.f3150h;
        savedState.f3172b = spinnerPopup != null && spinnerPopup.mo1435a();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener forwardingListener = this.f3147d;
        if (forwardingListener == null || !forwardingListener.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        SpinnerPopup spinnerPopup = this.f3150h;
        if (spinnerPopup == null) {
            return super.performClick();
        }
        if (spinnerPopup.mo1435a()) {
            return true;
        }
        m1428b();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f3149g) {
            this.f3148f = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f3150h != null) {
            Context context = this.f3146c;
            if (context == null) {
                context = getContext();
            }
            this.f3150h.mo1446o(new DropDownAdapter(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1336f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1337g(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i3) {
        SpinnerPopup spinnerPopup = this.f3150h;
        if (spinnerPopup == null) {
            super.setDropDownHorizontalOffset(i3);
        } else {
            spinnerPopup.mo1439f(i3);
            this.f3150h.mo1443l(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i3) {
        SpinnerPopup spinnerPopup = this.f3150h;
        if (spinnerPopup != null) {
            spinnerPopup.mo1438e(i3);
        } else {
            super.setDropDownVerticalOffset(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i3) {
        if (this.f3150h != null) {
            this.f3151i = i3;
        } else {
            super.setDropDownWidth(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        SpinnerPopup spinnerPopup = this.f3150h;
        if (spinnerPopup != null) {
            spinnerPopup.mo1437c(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i3) {
        setPopupBackgroundDrawable(AppCompatResources.m875b(getPopupContext(), i3));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        SpinnerPopup spinnerPopup = this.f3150h;
        if (spinnerPopup != null) {
            spinnerPopup.mo1445n(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1339i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f3145b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1340j(mode);
        }
    }
}

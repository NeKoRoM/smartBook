package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class RangeDateSelector implements DateSelector<Pair<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new Parcelable.Creator<RangeDateSelector>() { // from class: com.google.android.material.datepicker.RangeDateSelector.3
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f83293f = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f83294g = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i3) {
            return new RangeDateSelector[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private CharSequence f83290b;

    /* JADX INFO: renamed from: c */
    private String f83291c;

    /* JADX INFO: renamed from: d */
    private final String f83292d = " ";

    /* JADX INFO: renamed from: f */
    private Long f83293f = null;

    /* JADX INFO: renamed from: g */
    private Long f83294g = null;

    /* JADX INFO: renamed from: h */
    private Long f83295h = null;

    /* JADX INFO: renamed from: i */
    private Long f83296i = null;

    /* JADX INFO: renamed from: j */
    private SimpleDateFormat f83297j;

    /* JADX INFO: renamed from: f */
    private void m76472f(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f83291c.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    /* JADX INFO: renamed from: h */
    private boolean m76473h(long j3, long j4) {
        return j3 <= j4;
    }

    /* JADX INFO: renamed from: i */
    private void m76474i(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f83291c);
        textInputLayout2.setError(" ");
    }

    /* JADX INFO: renamed from: j */
    private void m76475j(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.f83290b = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.f83290b = null;
        } else {
            this.f83290b = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m76476k(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, OnSelectionChangedListener onSelectionChangedListener) {
        Long l2 = this.f83295h;
        if (l2 == null || this.f83296i == null) {
            m76472f(textInputLayout, textInputLayout2);
            onSelectionChangedListener.mo76425a();
        } else if (m76473h(l2.longValue(), this.f83296i.longValue())) {
            this.f83293f = this.f83295h;
            this.f83294g = this.f83296i;
            onSelectionChangedListener.mo76426b(mo76335H0());
        } else {
            m76474i(textInputLayout, textInputLayout2);
            onSelectionChangedListener.mo76425a();
        }
        m76475j(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: A1 */
    public String mo76331A1(Context context) {
        Resources resources = context.getResources();
        Long l2 = this.f83293f;
        if (l2 == null && this.f83294g == null) {
            return resources.getString(R.string.f81524T);
        }
        Long l3 = this.f83294g;
        if (l3 == null) {
            return resources.getString(R.string.f81522R, DateStrings.m76342c(l2.longValue()));
        }
        if (l2 == null) {
            return resources.getString(R.string.f81521Q, DateStrings.m76342c(l3.longValue()));
        }
        Pair pairM76340a = DateStrings.m76340a(l2, l3);
        return resources.getString(R.string.f81523S, pairM76340a.f35869a, pairM76340a.f35870b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: C1 */
    public Collection mo76332C1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(this.f83293f, this.f83294g));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: D0 */
    public boolean mo76333D0() {
        Long l2 = this.f83293f;
        return (l2 == null || this.f83294g == null || !m76473h(l2.longValue(), this.f83294g.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: G0 */
    public Collection mo76334G0() {
        ArrayList arrayList = new ArrayList();
        Long l2 = this.f83293f;
        if (l2 != null) {
            arrayList.add(l2);
        }
        Long l3 = this.f83294g;
        if (l3 != null) {
            arrayList.add(l3);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: L0 */
    public void mo76336L0(long j3) {
        Long l2 = this.f83293f;
        if (l2 == null) {
            this.f83293f = Long.valueOf(j3);
        } else if (this.f83294g == null && m76473h(l2.longValue(), j3)) {
            this.f83294g = Long.valueOf(j3);
        } else {
            this.f83294g = null;
            this.f83293f = Long.valueOf(j3);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Pair mo76335H0() {
        return new Pair(this.f83293f, this.f83294g);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: i1 */
    public String mo76337i1(Context context) {
        Resources resources = context.getResources();
        Pair pairM76340a = DateStrings.m76340a(this.f83293f, this.f83294g);
        Object obj = pairM76340a.f35869a;
        String string = obj == null ? resources.getString(R.string.f81509E) : (String) obj;
        Object obj2 = pairM76340a.f35870b;
        return resources.getString(R.string.f81507C, string, obj2 == null ? resources.getString(R.string.f81509E) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: m */
    public int mo76338m(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return MaterialAttributes.m77336d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R.dimen.f81380s0) ? R.attr.f81185N : R.attr.f81183L, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: s */
    public View mo76339s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, final OnSelectionChangedListener onSelectionChangedListener) {
        View viewInflate = layoutInflater.inflate(R.layout.f81477H, viewGroup, false);
        final TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.f81418X);
        final TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R.id.f81417W);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (ManufacturerUtils.m76893b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f83291c = viewInflate.getResources().getString(R.string.f81517M);
        SimpleDateFormat simpleDateFormatM76496g = this.f83297j;
        boolean z2 = simpleDateFormatM76496g != null;
        if (!z2) {
            simpleDateFormatM76496g = UtcDates.m76496g();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM76496g;
        Long l2 = this.f83293f;
        if (l2 != null) {
            editText.setText(simpleDateFormat.format(l2));
            this.f83295h = this.f83293f;
        }
        Long l3 = this.f83294g;
        if (l3 != null) {
            editText2.setText(simpleDateFormat.format(l3));
            this.f83296i = this.f83294g;
        }
        String pattern = z2 ? simpleDateFormat.toPattern() : UtcDates.m76497h(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new DateFormatTextWatcher(pattern, simpleDateFormat, textInputLayout, calendarConstraints) { // from class: com.google.android.material.datepicker.RangeDateSelector.1
            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* JADX INFO: renamed from: h */
            void mo76328h() {
                RangeDateSelector.this.f83295h = null;
                RangeDateSelector.this.m76476k(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }

            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* JADX INFO: renamed from: i */
            void mo76329i(Long l4) {
                RangeDateSelector.this.f83295h = l4;
                RangeDateSelector.this.m76476k(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }
        });
        editText2.addTextChangedListener(new DateFormatTextWatcher(pattern, simpleDateFormat, textInputLayout2, calendarConstraints) { // from class: com.google.android.material.datepicker.RangeDateSelector.2
            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* JADX INFO: renamed from: h */
            void mo76328h() {
                RangeDateSelector.this.f83296i = null;
                RangeDateSelector.this.m76476k(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }

            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* JADX INFO: renamed from: i */
            void mo76329i(Long l4) {
                RangeDateSelector.this.f83296i = l4;
                RangeDateSelector.this.m76476k(textInputLayout, textInputLayout2, onSelectionChangedListener);
            }
        });
        AbstractC10650e.m76521c(editText, editText2);
        return viewInflate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeValue(this.f83293f);
        parcel.writeValue(this.f83294g);
    }
}

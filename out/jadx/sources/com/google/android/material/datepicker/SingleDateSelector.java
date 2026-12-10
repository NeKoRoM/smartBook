package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new Parcelable.Creator<SingleDateSelector>() { // from class: com.google.android.material.datepicker.SingleDateSelector.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f83307c = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i3) {
            return new SingleDateSelector[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private CharSequence f83306b;

    /* JADX INFO: renamed from: c */
    private Long f83307c;

    /* JADX INFO: renamed from: d */
    private SimpleDateFormat f83308d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m76483d() {
        this.f83307c = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: A1 */
    public String mo76331A1(Context context) {
        Resources resources = context.getResources();
        Long l2 = this.f83307c;
        if (l2 == null) {
            return resources.getString(R.string.f81511G);
        }
        return resources.getString(R.string.f81510F, DateStrings.m76352m(l2.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: C1 */
    public Collection mo76332C1() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: D0 */
    public boolean mo76333D0() {
        return this.f83307c != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: G0 */
    public Collection mo76334G0() {
        ArrayList arrayList = new ArrayList();
        Long l2 = this.f83307c;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: L0 */
    public void mo76336L0(long j3) {
        this.f83307c = Long.valueOf(j3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long mo76335H0() {
        return this.f83307c;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: i1 */
    public String mo76337i1(Context context) {
        Resources resources = context.getResources();
        Long l2 = this.f83307c;
        return resources.getString(R.string.f81508D, l2 == null ? resources.getString(R.string.f81509E) : DateStrings.m76352m(l2.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: m */
    public int mo76338m(Context context) {
        return MaterialAttributes.m77336d(context, R.attr.f81185N, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* JADX INFO: renamed from: s */
    public View mo76339s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, final OnSelectionChangedListener onSelectionChangedListener) {
        View viewInflate = layoutInflater.inflate(R.layout.f81476G, viewGroup, false);
        final TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.f81416V);
        EditText editText = textInputLayout.getEditText();
        if (ManufacturerUtils.m76893b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatM76496g = this.f83308d;
        boolean z2 = simpleDateFormatM76496g != null;
        if (!z2) {
            simpleDateFormatM76496g = UtcDates.m76496g();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM76496g;
        String pattern = z2 ? simpleDateFormat.toPattern() : UtcDates.m76497h(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l2 = this.f83307c;
        if (l2 != null) {
            editText.setText(simpleDateFormat.format(l2));
        }
        editText.addTextChangedListener(new DateFormatTextWatcher(pattern, simpleDateFormat, textInputLayout, calendarConstraints) { // from class: com.google.android.material.datepicker.SingleDateSelector.1
            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* JADX INFO: renamed from: h */
            void mo76328h() {
                SingleDateSelector.this.f83306b = textInputLayout.getError();
                onSelectionChangedListener.mo76425a();
            }

            @Override // com.google.android.material.datepicker.DateFormatTextWatcher
            /* JADX INFO: renamed from: i */
            void mo76329i(Long l3) {
                if (l3 == null) {
                    SingleDateSelector.this.m76483d();
                } else {
                    SingleDateSelector.this.mo76336L0(l3.longValue());
                }
                SingleDateSelector.this.f83306b = null;
                onSelectionChangedListener.mo76426b(SingleDateSelector.this.mo76335H0());
            }
        });
        AbstractC10650e.m76521c(editText);
        return viewInflate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeValue(this.f83307c);
    }
}

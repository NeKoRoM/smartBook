package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class MaterialTextInputPicker<S> extends PickerFragment<S> {

    /* JADX INFO: renamed from: c */
    private int f83261c;

    /* JADX INFO: renamed from: d */
    private DateSelector f83262d;

    /* JADX INFO: renamed from: f */
    private CalendarConstraints f83263f;

    /* JADX INFO: renamed from: S */
    static MaterialTextInputPicker m76428S(DateSelector dateSelector, int i3, CalendarConstraints calendarConstraints) {
        MaterialTextInputPicker materialTextInputPicker = new MaterialTextInputPicker();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i3);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        materialTextInputPicker.setArguments(bundle);
        return materialTextInputPicker;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f83261c = bundle.getInt("THEME_RES_ID_KEY");
        this.f83262d = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f83263f = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f83262d.mo76339s(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f83261c)), viewGroup, bundle, this.f83263f, new OnSelectionChangedListener<S>() { // from class: com.google.android.material.datepicker.MaterialTextInputPicker.1
            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* JADX INFO: renamed from: a */
            public void mo76425a() {
                Iterator it = MaterialTextInputPicker.this.f83289b.iterator();
                while (it.hasNext()) {
                    ((OnSelectionChangedListener) it.next()).mo76425a();
                }
            }

            @Override // com.google.android.material.datepicker.OnSelectionChangedListener
            /* JADX INFO: renamed from: b */
            public void mo76426b(Object obj) {
                Iterator it = MaterialTextInputPicker.this.f83289b.iterator();
                while (it.hasNext()) {
                    ((OnSelectionChangedListener) it.next()).mo76426b(obj);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f83261c);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f83262d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f83263f);
    }
}

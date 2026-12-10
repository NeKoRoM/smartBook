package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes14.dex */
abstract class PickerFragment<S> extends Fragment {

    /* JADX INFO: renamed from: b */
    protected final LinkedHashSet f83289b = new LinkedHashSet();

    PickerFragment() {
    }

    /* JADX INFO: renamed from: Q */
    boolean mo76386Q(OnSelectionChangedListener onSelectionChangedListener) {
        return this.f83289b.add(onSelectionChangedListener);
    }

    /* JADX INFO: renamed from: R */
    void m76466R() {
        this.f83289b.clear();
    }
}

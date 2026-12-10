package com.google.android.material.internal;

import android.widget.Checkable;
import androidx.annotation.RestrictTo;
import com.google.android.material.internal.MaterialCheckable;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public interface MaterialCheckable<T extends MaterialCheckable<T>> extends Checkable {

    /* JADX INFO: loaded from: classes.dex */
    public interface OnCheckedChangeListener<C> {
        /* JADX INFO: renamed from: a */
        void mo76771a(Object obj, boolean z2);
    }

    int getId();

    void setInternalOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener);
}

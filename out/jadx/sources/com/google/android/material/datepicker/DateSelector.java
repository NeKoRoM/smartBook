package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public interface DateSelector<S> extends Parcelable {
    /* JADX INFO: renamed from: A1 */
    String mo76331A1(Context context);

    /* JADX INFO: renamed from: C1 */
    Collection mo76332C1();

    /* JADX INFO: renamed from: D0 */
    boolean mo76333D0();

    /* JADX INFO: renamed from: G0 */
    Collection mo76334G0();

    /* JADX INFO: renamed from: H0 */
    Object mo76335H0();

    /* JADX INFO: renamed from: L0 */
    void mo76336L0(long j3);

    /* JADX INFO: renamed from: i1 */
    String mo76337i1(Context context);

    /* JADX INFO: renamed from: m */
    int mo76338m(Context context);

    /* JADX INFO: renamed from: s */
    View mo76339s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, OnSelectionChangedListener onSelectionChangedListener);
}

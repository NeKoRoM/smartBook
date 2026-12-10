package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class DaysOfWeekAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: f */
    private static final int f83172f;

    /* JADX INFO: renamed from: b */
    private final Calendar f83173b;

    /* JADX INFO: renamed from: c */
    private final int f83174c;

    /* JADX INFO: renamed from: d */
    private final int f83175d;

    static {
        f83172f = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public DaysOfWeekAdapter() {
        Calendar calendarM76507r = UtcDates.m76507r();
        this.f83173b = calendarM76507r;
        this.f83174c = calendarM76507r.getMaximum(7);
        this.f83175d = calendarM76507r.getFirstDayOfWeek();
    }

    public DaysOfWeekAdapter(int i3) {
        Calendar calendarM76507r = UtcDates.m76507r();
        this.f83173b = calendarM76507r;
        this.f83174c = calendarM76507r.getMaximum(7);
        this.f83175d = i3;
    }

    /* JADX INFO: renamed from: b */
    private int m76370b(int i3) {
        int i4 = i3 + this.f83175d;
        int i5 = this.f83174c;
        return i4 > i5 ? i4 - i5 : i4;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i3) {
        if (i3 >= this.f83174c) {
            return null;
        }
        return Integer.valueOf(m76370b(i3));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f83174c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f81500w, viewGroup, false);
        }
        this.f83173b.set(7, m76370b(i3));
        textView.setText(this.f83173b.getDisplayName(7, f83172f, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.f81512H), this.f83173b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}

package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes11.dex */
class MonthsPagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: j */
    private final CalendarConstraints f83280j;

    /* JADX INFO: renamed from: k */
    private final DateSelector f83281k;

    /* JADX INFO: renamed from: l */
    private final DayViewDecorator f83282l;

    /* JADX INFO: renamed from: m */
    private final MaterialCalendar.OnDayClickListener f83283m;

    /* JADX INFO: renamed from: n */
    private final int f83284n;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l */
        final TextView f83287l;

        /* JADX INFO: renamed from: m */
        final MaterialCalendarGridView f83288m;

        ViewHolder(LinearLayout linearLayout, boolean z2) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.f81402H);
            this.f83287l = textView;
            ViewCompat.m27960x0(textView, true);
            this.f83288m = (MaterialCalendarGridView) linearLayout.findViewById(R.id.f81398D);
            if (z2) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    MonthsPagerAdapter(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, MaterialCalendar.OnDayClickListener onDayClickListener) {
        Month monthM76304l = calendarConstraints.m76304l();
        Month monthM76300h = calendarConstraints.m76300h();
        Month monthM76303k = calendarConstraints.m76303k();
        if (monthM76304l.compareTo(monthM76303k) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthM76303k.compareTo(monthM76300h) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f83284n = (MonthAdapter.f83272i * MaterialCalendar.m76381f0(context)) + (MaterialDatePicker.m76414h0(context) ? MaterialCalendar.m76381f0(context) : 0);
        this.f83280j = calendarConstraints;
        this.f83281k = dateSelector;
        this.f83282l = dayViewDecorator;
        this.f83283m = onDayClickListener;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f83280j.m76302j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i3) {
        return this.f83280j.m76304l().m76438k(i3).m76437j();
    }

    /* JADX INFO: renamed from: i */
    Month m76461i(int i3) {
        return this.f83280j.m76304l().m76438k(i3);
    }

    /* JADX INFO: renamed from: j */
    CharSequence m76462j(int i3) {
        return m76461i(i3).m76436i();
    }

    /* JADX INFO: renamed from: k */
    int m76463k(Month month) {
        return this.f83280j.m76304l().m76439l(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i3) {
        Month monthM76438k = this.f83280j.m76304l().m76438k(i3);
        viewHolder.f83287l.setText(monthM76438k.m76436i());
        final MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) viewHolder.f83288m.findViewById(R.id.f81398D);
        if (materialCalendarGridView.getAdapter() == null || !monthM76438k.equals(materialCalendarGridView.getAdapter().f83274b)) {
            MonthAdapter monthAdapter = new MonthAdapter(monthM76438k, this.f83281k, this.f83280j, this.f83282l);
            materialCalendarGridView.setNumColumns(monthM76438k.f83268f);
            materialCalendarGridView.setAdapter((ListAdapter) monthAdapter);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m76458q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.datepicker.MonthsPagerAdapter.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i4, long j3) {
                if (materialCalendarGridView.getAdapter().m76459r(i4)) {
                    MonthsPagerAdapter.this.f83283m.mo76395a(materialCalendarGridView.getAdapter().getItem(i4).longValue());
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f81502y, viewGroup, false);
        if (!MaterialDatePicker.m76414h0(viewGroup.getContext())) {
            return new ViewHolder(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f83284n));
        return new ViewHolder(linearLayout, true);
    }
}

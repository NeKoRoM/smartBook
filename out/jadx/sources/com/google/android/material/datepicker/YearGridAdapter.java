package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes14.dex */
class YearGridAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: j */
    private final MaterialCalendar f83317j;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l */
        final TextView f83320l;

        ViewHolder(TextView textView) {
            super(textView);
            this.f83320l = textView;
        }
    }

    YearGridAdapter(MaterialCalendar materialCalendar) {
        this.f83317j = materialCalendar;
    }

    /* JADX INFO: renamed from: i */
    private View.OnClickListener m76514i(final int i3) {
        return new View.OnClickListener() { // from class: com.google.android.material.datepicker.YearGridAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YearGridAdapter.this.f83317j.m76392k0(YearGridAdapter.this.f83317j.m76387b0().m76298f(Month.m76429b(i3, YearGridAdapter.this.f83317j.m76389d0().f83266c)));
                YearGridAdapter.this.f83317j.m76393l0(MaterialCalendar.CalendarSelector.DAY);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f83317j.m76387b0().m76305o();
    }

    /* JADX INFO: renamed from: j */
    int m76515j(int i3) {
        return i3 - this.f83317j.m76387b0().m76304l().f83267d;
    }

    /* JADX INFO: renamed from: k */
    int m76516k(int i3) {
        return this.f83317j.m76387b0().m76304l().f83267d + i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i3) {
        int iM76516k = m76516k(i3);
        viewHolder.f83320l.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM76516k)));
        TextView textView = viewHolder.f83320l;
        textView.setContentDescription(DateStrings.m76350k(textView.getContext(), iM76516k));
        CalendarStyle calendarStyleM76388c0 = this.f83317j.m76388c0();
        Calendar calendarM76505p = UtcDates.m76505p();
        CalendarItemStyle calendarItemStyle = calendarM76505p.get(1) == iM76516k ? calendarStyleM76388c0.f83155f : calendarStyleM76388c0.f83153d;
        Iterator it = this.f83317j.m76390e0().mo76334G0().iterator();
        while (it.hasNext()) {
            calendarM76505p.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarM76505p.get(1) == iM76516k) {
                calendarItemStyle = calendarStyleM76388c0.f83154e;
            }
        }
        calendarItemStyle.m76315d(viewHolder.f83320l);
        viewHolder.f83320l.setOnClickListener(m76514i(iM76516k));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new ViewHolder((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f81470A, viewGroup, false));
    }
}

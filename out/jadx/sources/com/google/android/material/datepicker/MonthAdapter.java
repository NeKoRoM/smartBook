package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.util.Pair;
import com.google.android.material.R;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
class MonthAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: i */
    static final int f83272i = UtcDates.m76507r().getMaximum(4);

    /* JADX INFO: renamed from: j */
    private static final int f83273j = (UtcDates.m76507r().getMaximum(5) + UtcDates.m76507r().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: b */
    final Month f83274b;

    /* JADX INFO: renamed from: c */
    final DateSelector f83275c;

    /* JADX INFO: renamed from: d */
    private Collection f83276d;

    /* JADX INFO: renamed from: f */
    CalendarStyle f83277f;

    /* JADX INFO: renamed from: g */
    final CalendarConstraints f83278g;

    /* JADX INFO: renamed from: h */
    final DayViewDecorator f83279h;

    MonthAdapter(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f83274b = month;
        this.f83275c = dateSelector;
        this.f83278g = calendarConstraints;
        this.f83279h = dayViewDecorator;
        this.f83276d = dateSelector.mo76334G0();
    }

    /* JADX INFO: renamed from: c */
    private String m76442c(Context context, long j3) {
        return DateStrings.m76344e(context, j3, m76445l(j3), m76455k(j3), m76452g(j3));
    }

    /* JADX INFO: renamed from: f */
    private void m76443f(Context context) {
        if (this.f83277f == null) {
            this.f83277f = new CalendarStyle(context);
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m76444j(long j3) {
        Iterator it = this.f83275c.mo76334G0().iterator();
        while (it.hasNext()) {
            if (UtcDates.m76490a(j3) == UtcDates.m76490a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    private boolean m76445l(long j3) {
        return UtcDates.m76505p().getTimeInMillis() == j3;
    }

    /* JADX INFO: renamed from: o */
    private void m76446o(TextView textView, long j3, int i3) {
        CalendarItemStyle calendarItemStyle;
        boolean z2;
        CalendarItemStyle calendarItemStyle2;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strM76442c = m76442c(context, j3);
        textView.setContentDescription(strM76442c);
        boolean zMo76311n = this.f83278g.m76299g().mo76311n(j3);
        if (zMo76311n) {
            textView.setEnabled(true);
            boolean zM76444j = m76444j(j3);
            textView.setSelected(zM76444j);
            if (zM76444j) {
                calendarItemStyle2 = this.f83277f.f83151b;
            } else {
                calendarItemStyle2 = m76445l(j3) ? this.f83277f.f83152c : this.f83277f.f83150a;
            }
            calendarItemStyle = calendarItemStyle2;
            z2 = zM76444j;
        } else {
            textView.setEnabled(false);
            calendarItemStyle = this.f83277f.f83156g;
            z2 = false;
        }
        DayViewDecorator dayViewDecorator = this.f83279h;
        if (dayViewDecorator == null || i3 == -1) {
            calendarItemStyle.m76315d(textView);
            return;
        }
        Month month = this.f83274b;
        int i4 = month.f83267d;
        int i5 = month.f83266c;
        ColorStateList colorStateListM76362a = dayViewDecorator.m76362a(context, i4, i5, i3, zMo76311n, z2);
        boolean z3 = z2;
        calendarItemStyle.m76316e(textView, colorStateListM76362a, this.f83279h.m76368g(context, i4, i5, i3, zMo76311n, z3));
        Drawable drawableM76364c = this.f83279h.m76364c(context, i4, i5, i3, zMo76311n, z3);
        Drawable drawableM76366e = this.f83279h.m76366e(context, i4, i5, i3, zMo76311n, z3);
        Drawable drawableM76365d = this.f83279h.m76365d(context, i4, i5, i3, zMo76311n, z3);
        boolean z4 = z2;
        textView.setCompoundDrawables(drawableM76364c, drawableM76366e, drawableM76365d, this.f83279h.m76363b(context, i4, i5, i3, zMo76311n, z4));
        textView.setContentDescription(this.f83279h.m76367f(context, i4, i5, i3, zMo76311n, z4, strM76442c));
    }

    /* JADX INFO: renamed from: p */
    private void m76447p(MaterialCalendarGridView materialCalendarGridView, long j3) {
        if (Month.m76430c(j3).equals(this.f83274b)) {
            int iM76435h = this.f83274b.m76435h(j3);
            m76446o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m76448a(iM76435h) - materialCalendarGridView.getFirstVisiblePosition()), j3, iM76435h);
        }
    }

    /* JADX INFO: renamed from: a */
    int m76448a(int i3) {
        return m76449b() + (i3 - 1);
    }

    /* JADX INFO: renamed from: b */
    int m76449b() {
        return this.f83274b.m76433e(this.f83278g.m76301i());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i3) {
        if (i3 < m76449b() || i3 > m76456m()) {
            return null;
        }
        return Long.valueOf(this.f83274b.m76434g(m76457n(i3)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i3, View view, ViewGroup viewGroup) {
        int i4;
        m76443f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f81499v, viewGroup, false);
        }
        int iM76449b = i3 - m76449b();
        if (iM76449b >= 0) {
            Month month = this.f83274b;
            if (iM76449b >= month.f83269g) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i4 = -1;
            } else {
                i4 = iM76449b + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i4)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i4 = -1;
        }
        Long item = getItem(i3);
        if (item == null) {
            return textView;
        }
        m76446o(textView, item.longValue(), i4);
        return textView;
    }

    /* JADX INFO: renamed from: g */
    boolean m76452g(long j3) {
        Iterator it = this.f83275c.mo76332C1().iterator();
        while (it.hasNext()) {
            Object obj = ((Pair) it.next()).f35870b;
            if (obj != null && ((Long) obj).longValue() == j3) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f83273j;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3 / this.f83274b.f83268f;
    }

    /* JADX INFO: renamed from: h */
    boolean m76453h(int i3) {
        return i3 % this.f83274b.f83268f == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    boolean m76454i(int i3) {
        return (i3 + 1) % this.f83274b.f83268f == 0;
    }

    /* JADX INFO: renamed from: k */
    boolean m76455k(long j3) {
        Iterator it = this.f83275c.mo76332C1().iterator();
        while (it.hasNext()) {
            Object obj = ((Pair) it.next()).f35869a;
            if (obj != null && ((Long) obj).longValue() == j3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    int m76456m() {
        return (m76449b() + this.f83274b.f83269g) - 1;
    }

    /* JADX INFO: renamed from: n */
    int m76457n(int i3) {
        return (i3 - m76449b()) + 1;
    }

    /* JADX INFO: renamed from: q */
    public void m76458q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f83276d.iterator();
        while (it.hasNext()) {
            m76447p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f83275c;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.mo76334G0().iterator();
            while (it2.hasNext()) {
                m76447p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f83276d = this.f83275c.mo76334G0();
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m76459r(int i3) {
        return i3 >= m76449b() && i3 <= m76456m();
    }
}

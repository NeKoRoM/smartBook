package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: b */
    private final Calendar f83215b;

    /* JADX INFO: renamed from: c */
    private final boolean f83216c;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f83215b = UtcDates.m76507r();
        if (MaterialDatePicker.m76414h0(getContext())) {
            setNextFocusLeftId(R.id.f81421a);
            setNextFocusRightId(R.id.f81427d);
        }
        this.f83216c = MaterialDatePicker.m76416j0(getContext());
        ViewCompat.m27958w0(this, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendarGridView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28386r0(null);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m76396b(int i3, Rect rect) {
        if (i3 == 33) {
            setSelection(getAdapter().m76456m());
        } else if (i3 == 130) {
            setSelection(getAdapter().m76449b());
        } else {
            super.onFocusChanged(true, i3, rect);
        }
    }

    /* JADX INFO: renamed from: e */
    private View m76397e(int i3) {
        return getChildAt(i3 - getFirstVisiblePosition());
    }

    /* JADX INFO: renamed from: f */
    private static int m76398f(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* JADX INFO: renamed from: g */
    private static boolean m76399g(Long l2, Long l3, Long l4, Long l5) {
        return l2 == null || l3 == null || l4 == null || l5 == null || l4.longValue() > l3.longValue() || l5.longValue() < l2.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MonthAdapter getAdapter() {
        return (MonthAdapter) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int iM76448a;
        int iM76398f;
        int iM76448a2;
        int iM76398f2;
        int i3;
        int width;
        int right;
        int right2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        MonthAdapter adapter = getAdapter();
        DateSelector dateSelector = adapter.f83275c;
        CalendarStyle calendarStyle = adapter.f83277f;
        int iMax = Math.max(adapter.m76449b(), getFirstVisiblePosition());
        int iMin = Math.min(adapter.m76456m(), getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        Iterator it = dateSelector.mo76332C1().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object obj = pair.f35869a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (pair.f35870b != null) {
                Long l2 = (Long) obj;
                long jLongValue = l2.longValue();
                Long l3 = (Long) pair.f35870b;
                long jLongValue2 = l3.longValue();
                if (!m76399g(item, item2, l2, l3)) {
                    boolean zM77050o = ViewUtils.m77050o(this);
                    if (jLongValue < item.longValue()) {
                        if (adapter.m76453h(iMax)) {
                            right2 = 0;
                        } else {
                            right2 = !zM77050o ? materialCalendarGridView.m76397e(iMax - 1).getRight() : materialCalendarGridView.m76397e(iMax - 1).getLeft();
                        }
                        iM76398f = right2;
                        iM76448a = iMax;
                    } else {
                        materialCalendarGridView.f83215b.setTimeInMillis(jLongValue);
                        iM76448a = adapter.m76448a(materialCalendarGridView.f83215b.get(5));
                        iM76398f = m76398f(materialCalendarGridView.m76397e(iM76448a));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if (adapter.m76454i(iMin)) {
                            right = getWidth();
                        } else {
                            right = !zM77050o ? materialCalendarGridView.m76397e(iMin).getRight() : materialCalendarGridView.m76397e(iMin).getLeft();
                        }
                        iM76398f2 = right;
                        iM76448a2 = iMin;
                    } else {
                        materialCalendarGridView.f83215b.setTimeInMillis(jLongValue2);
                        iM76448a2 = adapter.m76448a(materialCalendarGridView.f83215b.get(5));
                        iM76398f2 = m76398f(materialCalendarGridView.m76397e(iM76448a2));
                    }
                    int itemId = (int) adapter.getItemId(iM76448a);
                    int i4 = iMax;
                    int i5 = iMin;
                    int itemId2 = (int) adapter.getItemId(iM76448a2);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        MonthAdapter monthAdapter = adapter;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View viewM76397e = materialCalendarGridView.m76397e(numColumns);
                        int top = viewM76397e.getTop() + calendarStyle.f83150a.m76314c();
                        Iterator it2 = it;
                        int bottom = viewM76397e.getBottom() - calendarStyle.f83150a.m76313b();
                        if (zM77050o) {
                            int i6 = iM76448a2 > numColumns2 ? 0 : iM76398f2;
                            int width2 = numColumns > iM76448a ? getWidth() : iM76398f;
                            i3 = i6;
                            width = width2;
                        } else {
                            i3 = numColumns > iM76448a ? 0 : iM76398f;
                            width = iM76448a2 > numColumns2 ? getWidth() : iM76398f2;
                        }
                        canvas.drawRect(i3, top, width, bottom, calendarStyle.f83157h);
                        itemId++;
                        materialCalendarGridView = this;
                        itemId2 = itemId2;
                        adapter = monthAdapter;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    iMax = i4;
                    iMin = i5;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z2, int i3, Rect rect) {
        if (z2) {
            m76396b(i3, rect);
        } else {
            super.onFocusChanged(false, i3, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (!super.onKeyDown(i3, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m76449b()) {
            return true;
        }
        if (19 != i3) {
            return false;
        }
        setSelection(getAdapter().m76449b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i3, int i4) {
        if (!this.f83216c) {
            super.onMeasure(i3, i4);
            return;
        }
        super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof MonthAdapter)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i3) {
        if (i3 < getAdapter().m76449b()) {
            super.setSelection(getAdapter().m76449b());
        } else {
            super.setSelection(i3);
        }
    }
}

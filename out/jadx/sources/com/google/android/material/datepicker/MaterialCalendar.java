package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public final class MaterialCalendar<S> extends PickerFragment<S> {

    /* JADX INFO: renamed from: q */
    static final Object f83176q = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: r */
    static final Object f83177r = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: s */
    static final Object f83178s = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: t */
    static final Object f83179t = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: c */
    private int f83180c;

    /* JADX INFO: renamed from: d */
    private DateSelector f83181d;

    /* JADX INFO: renamed from: f */
    private CalendarConstraints f83182f;

    /* JADX INFO: renamed from: g */
    private DayViewDecorator f83183g;

    /* JADX INFO: renamed from: h */
    private Month f83184h;

    /* JADX INFO: renamed from: i */
    private CalendarSelector f83185i;

    /* JADX INFO: renamed from: j */
    private CalendarStyle f83186j;

    /* JADX INFO: renamed from: k */
    private RecyclerView f83187k;

    /* JADX INFO: renamed from: l */
    private RecyclerView f83188l;

    /* JADX INFO: renamed from: m */
    private View f83189m;

    /* JADX INFO: renamed from: n */
    private View f83190n;

    /* JADX INFO: renamed from: o */
    private View f83191o;

    /* JADX INFO: renamed from: p */
    private View f83192p;

    /* JADX INFO: loaded from: classes12.dex */
    enum CalendarSelector {
        DAY,
        YEAR
    }

    /* JADX INFO: loaded from: classes14.dex */
    interface OnDayClickListener {
        /* JADX INFO: renamed from: a */
        void mo76395a(long j3);
    }

    /* JADX INFO: renamed from: Z */
    private void m76379Z(View view, final MonthsPagerAdapter monthsPagerAdapter) {
        final MaterialButton materialButton = (MaterialButton) view.findViewById(R.id.f81399E);
        materialButton.setTag(f83179t);
        ViewCompat.m27958w0(materialButton, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendar.6
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28311C0(MaterialCalendar.this.f83192p.getVisibility() == 0 ? MaterialCalendar.this.getString(R.string.f81536c0) : MaterialCalendar.this.getString(R.string.f81532a0));
            }
        });
        View viewFindViewById = view.findViewById(R.id.f81401G);
        this.f83189m = viewFindViewById;
        viewFindViewById.setTag(f83177r);
        View viewFindViewById2 = view.findViewById(R.id.f81400F);
        this.f83190n = viewFindViewById2;
        viewFindViewById2.setTag(f83178s);
        this.f83191o = view.findViewById(R.id.f81409O);
        this.f83192p = view.findViewById(R.id.f81404J);
        m76393l0(CalendarSelector.DAY);
        materialButton.setText(this.f83184h.m76436i());
        this.f83188l.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.7
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i3) {
                if (i3 == 0) {
                    recyclerView.announceForAccessibility(materialButton.getText());
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i3, int i4) {
                int iFindFirstVisibleItemPosition = i3 < 0 ? MaterialCalendar.this.m76391h0().findFirstVisibleItemPosition() : MaterialCalendar.this.m76391h0().findLastVisibleItemPosition();
                MaterialCalendar.this.f83184h = monthsPagerAdapter.m76461i(iFindFirstVisibleItemPosition);
                materialButton.setText(monthsPagerAdapter.m76462j(iFindFirstVisibleItemPosition));
            }
        });
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MaterialCalendar.this.m76394n0();
            }
        });
        this.f83190n.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int iFindFirstVisibleItemPosition = MaterialCalendar.this.m76391h0().findFirstVisibleItemPosition() + 1;
                if (iFindFirstVisibleItemPosition < MaterialCalendar.this.f83188l.getAdapter().getItemCount()) {
                    MaterialCalendar.this.m76392k0(monthsPagerAdapter.m76461i(iFindFirstVisibleItemPosition));
                }
            }
        });
        this.f83189m.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int iFindLastVisibleItemPosition = MaterialCalendar.this.m76391h0().findLastVisibleItemPosition() - 1;
                if (iFindLastVisibleItemPosition >= 0) {
                    MaterialCalendar.this.m76392k0(monthsPagerAdapter.m76461i(iFindLastVisibleItemPosition));
                }
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    private RecyclerView.ItemDecoration m76380a0() {
        return new RecyclerView.ItemDecoration() { // from class: com.google.android.material.datepicker.MaterialCalendar.5

            /* JADX INFO: renamed from: a */
            private final Calendar f83202a = UtcDates.m76507r();

            /* JADX INFO: renamed from: b */
            private final Calendar f83203b = UtcDates.m76507r();

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
                if ((recyclerView.getAdapter() instanceof YearGridAdapter) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                    YearGridAdapter yearGridAdapter = (YearGridAdapter) recyclerView.getAdapter();
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                    for (Pair pair : MaterialCalendar.this.f83181d.mo76332C1()) {
                        Object obj = pair.f35869a;
                        if (obj != null && pair.f35870b != null) {
                            this.f83202a.setTimeInMillis(((Long) obj).longValue());
                            this.f83203b.setTimeInMillis(((Long) pair.f35870b).longValue());
                            int iM76515j = yearGridAdapter.m76515j(this.f83202a.get(1));
                            int iM76515j2 = yearGridAdapter.m76515j(this.f83203b.get(1));
                            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iM76515j);
                            View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iM76515j2);
                            int iM39820u0 = iM76515j / gridLayoutManager.m39820u0();
                            int iM39820u1 = iM76515j2 / gridLayoutManager.m39820u0();
                            int i3 = iM39820u0;
                            while (i3 <= iM39820u1) {
                                View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.m39820u0() * i3);
                                if (viewFindViewByPosition3 != null) {
                                    canvas.drawRect((i3 != iM39820u0 || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), viewFindViewByPosition3.getTop() + MaterialCalendar.this.f83186j.f83153d.m76314c(), (i3 != iM39820u1 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), viewFindViewByPosition3.getBottom() - MaterialCalendar.this.f83186j.f83153d.m76313b(), MaterialCalendar.this.f83186j.f83157h);
                                }
                                i3++;
                            }
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: f0 */
    static int m76381f0(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.f81372o0);
    }

    /* JADX INFO: renamed from: g0 */
    private static int m76382g0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f81388w0) + resources.getDimensionPixelOffset(R.dimen.f81390x0) + resources.getDimensionPixelOffset(R.dimen.f81386v0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f81376q0);
        int i3 = MonthAdapter.f83272i;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R.dimen.f81372o0) * i3) + ((i3 - 1) * resources.getDimensionPixelOffset(R.dimen.f81384u0)) + resources.getDimensionPixelOffset(R.dimen.f81368m0);
    }

    /* JADX INFO: renamed from: i0 */
    public static MaterialCalendar m76383i0(DateSelector dateSelector, int i3, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i3);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.m76303k());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    /* JADX INFO: renamed from: j0 */
    private void m76384j0(final int i3) {
        this.f83188l.post(new Runnable() { // from class: com.google.android.material.datepicker.MaterialCalendar.11
            @Override // java.lang.Runnable
            public void run() {
                MaterialCalendar.this.f83188l.smoothScrollToPosition(i3);
            }
        });
    }

    /* JADX INFO: renamed from: m0 */
    private void m76385m0() {
        ViewCompat.m27958w0(this.f83188l, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendar.4
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28339R0(false);
            }
        });
    }

    @Override // com.google.android.material.datepicker.PickerFragment
    /* JADX INFO: renamed from: Q */
    public boolean mo76386Q(OnSelectionChangedListener onSelectionChangedListener) {
        return super.mo76386Q(onSelectionChangedListener);
    }

    /* JADX INFO: renamed from: b0 */
    CalendarConstraints m76387b0() {
        return this.f83182f;
    }

    /* JADX INFO: renamed from: c0 */
    CalendarStyle m76388c0() {
        return this.f83186j;
    }

    /* JADX INFO: renamed from: d0 */
    Month m76389d0() {
        return this.f83184h;
    }

    /* JADX INFO: renamed from: e0 */
    public DateSelector m76390e0() {
        return this.f83181d;
    }

    /* JADX INFO: renamed from: h0 */
    LinearLayoutManager m76391h0() {
        return (LinearLayoutManager) this.f83188l.getLayoutManager();
    }

    /* JADX INFO: renamed from: k0 */
    void m76392k0(Month month) {
        MonthsPagerAdapter monthsPagerAdapter = (MonthsPagerAdapter) this.f83188l.getAdapter();
        int iM76463k = monthsPagerAdapter.m76463k(month);
        int iM76463k2 = iM76463k - monthsPagerAdapter.m76463k(this.f83184h);
        boolean z2 = Math.abs(iM76463k2) > 3;
        boolean z3 = iM76463k2 > 0;
        this.f83184h = month;
        if (z2 && z3) {
            this.f83188l.scrollToPosition(iM76463k - 3);
            m76384j0(iM76463k);
        } else if (!z2) {
            m76384j0(iM76463k);
        } else {
            this.f83188l.scrollToPosition(iM76463k + 3);
            m76384j0(iM76463k);
        }
    }

    /* JADX INFO: renamed from: l0 */
    void m76393l0(CalendarSelector calendarSelector) {
        this.f83185i = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f83187k.getLayoutManager().scrollToPosition(((YearGridAdapter) this.f83187k.getAdapter()).m76515j(this.f83184h.f83267d));
            this.f83191o.setVisibility(0);
            this.f83192p.setVisibility(8);
            this.f83189m.setVisibility(8);
            this.f83190n.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f83191o.setVisibility(8);
            this.f83192p.setVisibility(0);
            this.f83189m.setVisibility(0);
            this.f83190n.setVisibility(0);
            m76392k0(this.f83184h);
        }
    }

    /* JADX INFO: renamed from: n0 */
    void m76394n0() {
        CalendarSelector calendarSelector = this.f83185i;
        CalendarSelector calendarSelector2 = CalendarSelector.YEAR;
        if (calendarSelector == calendarSelector2) {
            m76393l0(CalendarSelector.DAY);
        } else if (calendarSelector == CalendarSelector.DAY) {
            m76393l0(calendarSelector2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f83180c = bundle.getInt("THEME_RES_ID_KEY");
        this.f83181d = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f83182f = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f83183g = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f83184h = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3;
        final int i4;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f83180c);
        this.f83186j = new CalendarStyle(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthM76304l = this.f83182f.m76304l();
        if (MaterialDatePicker.m76414h0(contextThemeWrapper)) {
            i3 = R.layout.f81503z;
            i4 = 1;
        } else {
            i3 = R.layout.f81501x;
            i4 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i3, viewGroup, false);
        viewInflate.setMinimumHeight(m76382g0(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(R.id.f81405K);
        ViewCompat.m27958w0(gridView, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendar.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28386r0(null);
            }
        });
        int iM76301i = this.f83182f.m76301i();
        gridView.setAdapter((ListAdapter) (iM76301i > 0 ? new DaysOfWeekAdapter(iM76301i) : new DaysOfWeekAdapter()));
        gridView.setNumColumns(monthM76304l.f83268f);
        gridView.setEnabled(false);
        this.f83188l = (RecyclerView) viewInflate.findViewById(R.id.f81408N);
        this.f83188l.setLayoutManager(new SmoothCalendarLayoutManager(getContext(), i4, false) { // from class: com.google.android.material.datepicker.MaterialCalendar.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                if (i4 == 0) {
                    iArr[0] = MaterialCalendar.this.f83188l.getWidth();
                    iArr[1] = MaterialCalendar.this.f83188l.getWidth();
                } else {
                    iArr[0] = MaterialCalendar.this.f83188l.getHeight();
                    iArr[1] = MaterialCalendar.this.f83188l.getHeight();
                }
            }
        });
        this.f83188l.setTag(f83176q);
        MonthsPagerAdapter monthsPagerAdapter = new MonthsPagerAdapter(contextThemeWrapper, this.f83181d, this.f83182f, this.f83183g, new OnDayClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.3
            @Override // com.google.android.material.datepicker.MaterialCalendar.OnDayClickListener
            /* JADX INFO: renamed from: a */
            public void mo76395a(long j3) {
                if (MaterialCalendar.this.f83182f.m76299g().mo76311n(j3)) {
                    MaterialCalendar.this.f83181d.mo76336L0(j3);
                    Iterator it = MaterialCalendar.this.f83289b.iterator();
                    while (it.hasNext()) {
                        ((OnSelectionChangedListener) it.next()).mo76426b(MaterialCalendar.this.f83181d.mo76335H0());
                    }
                    MaterialCalendar.this.f83188l.getAdapter().notifyDataSetChanged();
                    if (MaterialCalendar.this.f83187k != null) {
                        MaterialCalendar.this.f83187k.getAdapter().notifyDataSetChanged();
                    }
                }
            }
        });
        this.f83188l.setAdapter(monthsPagerAdapter);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.f81469c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.f81409O);
        this.f83187k = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f83187k.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f83187k.setAdapter(new YearGridAdapter(this));
            this.f83187k.addItemDecoration(m76380a0());
        }
        if (viewInflate.findViewById(R.id.f81399E) != null) {
            m76379Z(viewInflate, monthsPagerAdapter);
        }
        if (!MaterialDatePicker.m76414h0(contextThemeWrapper)) {
            new PagerSnapHelper().attachToRecyclerView(this.f83188l);
        }
        this.f83188l.scrollToPosition(monthsPagerAdapter.m76463k(this.f83184h));
        m76385m0();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f83180c);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f83181d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f83182f);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f83183g);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f83184h);
    }
}

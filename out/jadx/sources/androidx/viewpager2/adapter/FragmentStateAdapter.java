package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.RequiresOptIn;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter<FragmentViewHolder> implements StatefulAdapter {

    /* JADX INFO: renamed from: j */
    final Lifecycle f48198j;

    /* JADX INFO: renamed from: k */
    final FragmentManager f48199k;

    /* JADX INFO: renamed from: o */
    private FragmentMaxLifecycleEnforcer f48203o;

    /* JADX INFO: renamed from: l */
    final LongSparseArray f48200l = new LongSparseArray();

    /* JADX INFO: renamed from: m */
    private final LongSparseArray f48201m = new LongSparseArray();

    /* JADX INFO: renamed from: n */
    private final LongSparseArray f48202n = new LongSparseArray();

    /* JADX INFO: renamed from: p */
    FragmentEventDispatcher f48204p = new FragmentEventDispatcher();

    /* JADX INFO: renamed from: q */
    boolean f48205q = false;

    /* JADX INFO: renamed from: r */
    private boolean f48206r = false;

    /* JADX INFO: loaded from: classes14.dex */
    private static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i3, int i4) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i3, int i4, Object obj) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i3, int i4) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i3, int i4, int i5) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i3, int i4) {
            onChanged();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresOptIn
    public @interface ExperimentalFragmentStateAdapterApi {
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class FragmentEventDispatcher {

        /* JADX INFO: renamed from: a */
        private List f48216a = new CopyOnWriteArrayList();

        FragmentEventDispatcher() {
        }

        /* JADX INFO: renamed from: a */
        public List m41343a(Fragment fragment, Lifecycle.State state) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f48216a.iterator();
            while (it.hasNext()) {
                arrayList.add(((FragmentTransactionCallback) it.next()).m41352a(fragment, state));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public void m41344b(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((FragmentTransactionCallback.OnPostEventListener) it.next()).mo41356a();
            }
        }

        /* JADX INFO: renamed from: c */
        public List m41345c(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f48216a.iterator();
            while (it.hasNext()) {
                arrayList.add(((FragmentTransactionCallback) it.next()).m41353b(fragment));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public List m41346d(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f48216a.iterator();
            while (it.hasNext()) {
                arrayList.add(((FragmentTransactionCallback) it.next()).m41354c(fragment));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: e */
        public List m41347e(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f48216a.iterator();
            while (it.hasNext()) {
                arrayList.add(((FragmentTransactionCallback) it.next()).m41355d(fragment));
            }
            return arrayList;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    class FragmentMaxLifecycleEnforcer {

        /* JADX INFO: renamed from: a */
        private ViewPager2.OnPageChangeCallback f48217a;

        /* JADX INFO: renamed from: b */
        private RecyclerView.AdapterDataObserver f48218b;

        /* JADX INFO: renamed from: c */
        private LifecycleEventObserver f48219c;

        /* JADX INFO: renamed from: d */
        private ViewPager2 f48220d;

        /* JADX INFO: renamed from: e */
        private long f48221e = -1;

        FragmentMaxLifecycleEnforcer() {
        }

        /* JADX INFO: renamed from: a */
        private ViewPager2 m41348a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        /* JADX INFO: renamed from: b */
        void m41349b(RecyclerView recyclerView) {
            this.f48220d = m41348a(recyclerView);
            ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int i3) {
                    FragmentMaxLifecycleEnforcer.this.m41351d(false);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i3) {
                    FragmentMaxLifecycleEnforcer.this.m41351d(false);
                }
            };
            this.f48217a = onPageChangeCallback;
            this.f48220d.m41398h(onPageChangeCallback);
            DataSetChangeObserver dataSetChangeObserver = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public void onChanged() {
                    FragmentMaxLifecycleEnforcer.this.m41351d(true);
                }
            };
            this.f48218b = dataSetChangeObserver;
            FragmentStateAdapter.this.registerAdapterDataObserver(dataSetChangeObserver);
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.p504lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.m41351d(false);
                }
            };
            this.f48219c = lifecycleEventObserver;
            FragmentStateAdapter.this.f48198j.mo31327a(lifecycleEventObserver);
        }

        /* JADX INFO: renamed from: c */
        void m41350c(RecyclerView recyclerView) {
            m41348a(recyclerView).m41403p(this.f48217a);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.f48218b);
            FragmentStateAdapter.this.f48198j.mo31330d(this.f48219c);
            this.f48220d = null;
        }

        /* JADX INFO: renamed from: d */
        void m41351d(boolean z2) {
            int currentItem;
            Fragment fragment;
            if (FragmentStateAdapter.this.m41331A() || this.f48220d.getScrollState() != 0 || FragmentStateAdapter.this.f48200l.m2334i() || FragmentStateAdapter.this.getItemCount() == 0 || (currentItem = this.f48220d.getCurrentItem()) >= FragmentStateAdapter.this.getItemCount()) {
                return;
            }
            long itemId = FragmentStateAdapter.this.getItemId(currentItem);
            if ((itemId != this.f48221e || z2) && (fragment = (Fragment) FragmentStateAdapter.this.f48200l.m2331e(itemId)) != null && fragment.isAdded()) {
                this.f48221e = itemId;
                FragmentTransaction fragmentTransactionM31024q = FragmentStateAdapter.this.f48199k.m31024q();
                ArrayList arrayList = new ArrayList();
                Fragment fragment2 = null;
                for (int i3 = 0; i3 < FragmentStateAdapter.this.f48200l.m2339p(); i3++) {
                    long jM2335l = FragmentStateAdapter.this.f48200l.m2335l(i3);
                    Fragment fragment3 = (Fragment) FragmentStateAdapter.this.f48200l.m2340q(i3);
                    if (fragment3.isAdded()) {
                        if (jM2335l != this.f48221e) {
                            Lifecycle.State state = Lifecycle.State.STARTED;
                            fragmentTransactionM31024q.mo30766v(fragment3, state);
                            arrayList.add(FragmentStateAdapter.this.f48204p.m41343a(fragment3, state));
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.setMenuVisibility(jM2335l == this.f48221e);
                    }
                }
                if (fragment2 != null) {
                    Lifecycle.State state2 = Lifecycle.State.RESUMED;
                    fragmentTransactionM31024q.mo30766v(fragment2, state2);
                    arrayList.add(FragmentStateAdapter.this.f48204p.m41343a(fragment2, state2));
                }
                if (fragmentTransactionM31024q.mo30764q()) {
                    return;
                }
                fragmentTransactionM31024q.mo30760l();
                Collections.reverse(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FragmentStateAdapter.this.f48204p.m41344b((List) it.next());
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class FragmentTransactionCallback {

        /* JADX INFO: renamed from: a */
        private static final OnPostEventListener f48226a = new OnPostEventListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentTransactionCallback.1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.FragmentTransactionCallback.OnPostEventListener
            /* JADX INFO: renamed from: a */
            public void mo41356a() {
            }
        };

        public interface OnPostEventListener {
            /* JADX INFO: renamed from: a */
            void mo41356a();
        }

        /* JADX INFO: renamed from: a */
        public OnPostEventListener m41352a(Fragment fragment, Lifecycle.State state) {
            return f48226a;
        }

        /* JADX INFO: renamed from: b */
        public OnPostEventListener m41353b(Fragment fragment) {
            return f48226a;
        }

        /* JADX INFO: renamed from: c */
        public OnPostEventListener m41354c(Fragment fragment) {
            return f48226a;
        }

        /* JADX INFO: renamed from: d */
        public OnPostEventListener m41355d(Fragment fragment) {
            return f48226a;
        }
    }

    public FragmentStateAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.f48199k = fragmentManager;
        this.f48198j = lifecycle;
        super.setHasStableIds(true);
    }

    /* JADX INFO: renamed from: k */
    private static String m41322k(String str, long j3) {
        return str + j3;
    }

    /* JADX INFO: renamed from: l */
    private void m41323l(int i3) {
        long itemId = getItemId(i3);
        if (this.f48200l.m2330d(itemId)) {
            return;
        }
        Fragment fragmentMo41335j = mo41335j(i3);
        fragmentMo41335j.setInitialSavedState((Fragment.SavedState) this.f48201m.m2331e(itemId));
        this.f48200l.m2336m(itemId, fragmentMo41335j);
    }

    /* JADX INFO: renamed from: n */
    private boolean m41324n(long j3) {
        View view;
        if (this.f48202n.m2330d(j3)) {
            return true;
        }
        Fragment fragment = (Fragment) this.f48200l.m2331e(j3);
        return (fragment == null || (view = fragment.getView()) == null || view.getParent() == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m41325o(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    /* JADX INFO: renamed from: p */
    private Long m41326p(int i3) {
        Long lValueOf = null;
        for (int i4 = 0; i4 < this.f48202n.m2339p(); i4++) {
            if (((Integer) this.f48202n.m2340q(i4)).intValue() == i3) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.f48202n.m2335l(i4));
            }
        }
        return lValueOf;
    }

    /* JADX INFO: renamed from: v */
    private static long m41327v(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    /* JADX INFO: renamed from: x */
    private void m41328x(long j3) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.f48200l.m2331e(j3);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!m41334i(j3)) {
            this.f48201m.m2337n(j3);
        }
        if (!fragment.isAdded()) {
            this.f48200l.m2337n(j3);
            return;
        }
        if (m41331A()) {
            this.f48206r = true;
            return;
        }
        if (fragment.isAdded() && m41334i(j3)) {
            List listM41347e = this.f48204p.m41347e(fragment);
            Fragment.SavedState savedStateM30950D1 = this.f48199k.m30950D1(fragment);
            this.f48204p.m41344b(listM41347e);
            this.f48201m.m2336m(j3, savedStateM30950D1);
        }
        List listM41346d = this.f48204p.m41346d(fragment);
        try {
            this.f48199k.m31024q().mo30765r(fragment).mo30760l();
            this.f48200l.m2337n(j3);
        } finally {
            this.f48204p.m41344b(listM41346d);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m41329y() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                fragmentStateAdapter.f48205q = false;
                fragmentStateAdapter.m41336m();
            }
        };
        this.f48198j.mo31327a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    lifecycleOwner.getLifecycle().mo31330d(this);
                }
            }
        });
        handler.postDelayed(runnable, 10000L);
    }

    /* JADX INFO: renamed from: z */
    private void m41330z(final Fragment fragment, final FrameLayout frameLayout) {
        this.f48199k.m31027r1(new FragmentManager.FragmentLifecycleCallbacks() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment2, View view, Bundle bundle) {
                if (fragment2 == fragment) {
                    fragmentManager.m30980P1(this);
                    FragmentStateAdapter.this.m41333h(view, frameLayout);
                }
            }
        }, false);
    }

    /* JADX INFO: renamed from: A */
    boolean m41331A() {
        return this.f48199k.m30991W0();
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    /* JADX INFO: renamed from: d */
    public final Parcelable mo41332d() {
        Bundle bundle = new Bundle(this.f48200l.m2339p() + this.f48201m.m2339p());
        for (int i3 = 0; i3 < this.f48200l.m2339p(); i3++) {
            long jM2335l = this.f48200l.m2335l(i3);
            Fragment fragment = (Fragment) this.f48200l.m2331e(jM2335l);
            if (fragment != null && fragment.isAdded()) {
                this.f48199k.m31025q1(bundle, m41322k("f#", jM2335l), fragment);
            }
        }
        for (int i4 = 0; i4 < this.f48201m.m2339p(); i4++) {
            long jM2335l2 = this.f48201m.m2335l(i4);
            if (m41334i(jM2335l2)) {
                bundle.putParcelable(m41322k("s#", jM2335l2), (Parcelable) this.f48201m.m2331e(jM2335l2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: h */
    void m41333h(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: renamed from: i */
    public boolean m41334i(long j3) {
        return j3 >= 0 && j3 < ((long) getItemCount());
    }

    /* JADX INFO: renamed from: j */
    public abstract Fragment mo41335j(int i3);

    /* JADX INFO: renamed from: m */
    void m41336m() {
        if (!this.f48206r || m41331A()) {
            return;
        }
        ArraySet arraySet = new ArraySet();
        for (int i3 = 0; i3 < this.f48200l.m2339p(); i3++) {
            long jM2335l = this.f48200l.m2335l(i3);
            if (!m41334i(jM2335l)) {
                arraySet.add(Long.valueOf(jM2335l));
                this.f48202n.m2337n(jM2335l);
            }
        }
        if (!this.f48205q) {
            this.f48206r = false;
            for (int i4 = 0; i4 < this.f48200l.m2339p(); i4++) {
                long jM2335l2 = this.f48200l.m2335l(i4);
                if (!m41324n(jM2335l2)) {
                    arraySet.add(Long.valueOf(jM2335l2));
                }
            }
        }
        Iterator<E> it = arraySet.iterator();
        while (it.hasNext()) {
            m41328x(((Long) it.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Preconditions.m27663a(this.f48203o == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f48203o = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.m41349b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f48203o.m41350c(recyclerView);
        this.f48203o = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(FragmentViewHolder fragmentViewHolder, int i3) {
        long itemId = fragmentViewHolder.getItemId();
        int id = fragmentViewHolder.m41358g().getId();
        Long lM41326p = m41326p(id);
        if (lM41326p != null && lM41326p.longValue() != itemId) {
            m41328x(lM41326p.longValue());
            this.f48202n.m2337n(lM41326p.longValue());
        }
        this.f48202n.m2336m(itemId, Integer.valueOf(id));
        m41323l(i3);
        if (ViewCompat.m27908Y(fragmentViewHolder.m41358g())) {
            m41342w(fragmentViewHolder);
        }
        m41336m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final FragmentViewHolder onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return FragmentViewHolder.m41357f(viewGroup);
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final void restoreState(Parcelable parcelable) {
        if (!this.f48201m.m2334i() || !this.f48200l.m2334i()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (m41325o(str, "f#")) {
                this.f48200l.m2336m(m41327v(str, "f#"), this.f48199k.m31036x0(bundle, str));
            } else {
                if (!m41325o(str, "s#")) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                long jM41327v = m41327v(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (m41334i(jM41327v)) {
                    this.f48201m.m2336m(jM41327v, savedState);
                }
            }
        }
        if (this.f48200l.m2334i()) {
            return;
        }
        this.f48206r = true;
        this.f48205q = true;
        m41336m();
        m41329y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final boolean onFailedToRecycleView(FragmentViewHolder fragmentViewHolder) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z2) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void onViewAttachedToWindow(FragmentViewHolder fragmentViewHolder) {
        m41342w(fragmentViewHolder);
        m41336m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void onViewRecycled(FragmentViewHolder fragmentViewHolder) {
        Long lM41326p = m41326p(fragmentViewHolder.m41358g().getId());
        if (lM41326p != null) {
            m41328x(lM41326p.longValue());
            this.f48202n.m2337n(lM41326p.longValue());
        }
    }

    /* JADX INFO: renamed from: w */
    void m41342w(final FragmentViewHolder fragmentViewHolder) {
        Fragment fragment = (Fragment) this.f48200l.m2331e(fragmentViewHolder.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutM41358g = fragmentViewHolder.m41358g();
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.isAdded() && view == null) {
            m41330z(fragment, frameLayoutM41358g);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutM41358g) {
                m41333h(view, frameLayoutM41358g);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            m41333h(view, frameLayoutM41358g);
            return;
        }
        if (m41331A()) {
            if (this.f48199k.m30979O0()) {
                return;
            }
            this.f48198j.mo31327a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                @Override // androidx.p504lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (FragmentStateAdapter.this.m41331A()) {
                        return;
                    }
                    lifecycleOwner.getLifecycle().mo31330d(this);
                    if (ViewCompat.m27908Y(fragmentViewHolder.m41358g())) {
                        FragmentStateAdapter.this.m41342w(fragmentViewHolder);
                    }
                }
            });
            return;
        }
        m41330z(fragment, frameLayoutM41358g);
        List listM41345c = this.f48204p.m41345c(fragment);
        try {
            fragment.setMenuVisibility(false);
            this.f48199k.m31024q().m31135e(fragment, "f" + fragmentViewHolder.getItemId()).mo30766v(fragment, Lifecycle.State.STARTED).mo30760l();
            this.f48203o.m41351d(false);
        } finally {
            this.f48204p.m41344b(listM41345c);
        }
    }
}

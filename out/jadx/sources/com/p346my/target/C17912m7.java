package com.p346my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.p346my.target.nativeads.views.IconAdView;
import com.p346my.target.nativeads.views.MediaAdView;
import com.p346my.target.nativeads.views.PromoCardRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.m7 */
/* JADX INFO: loaded from: classes8.dex */
public class C17912m7 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f128538a;

    /* JADX INFO: renamed from: b */
    public List f128539b;

    /* JADX INFO: renamed from: c */
    public WeakReference f128540c;

    /* JADX INFO: renamed from: d */
    public WeakReference f128541d;

    /* JADX INFO: renamed from: e */
    public WeakReference f128542e;

    /* JADX INFO: renamed from: f */
    public WeakReference f128543f;

    /* JADX INFO: renamed from: g */
    public boolean f128544g;

    /* JADX INFO: renamed from: com.my.target.m7$a */
    /* JADX INFO: loaded from: classes4.dex */
    public class a implements Iterator {

        /* JADX INFO: renamed from: a */
        public int f128545a = 0;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewGroup f128546b;

        public a(ViewGroup viewGroup) {
            this.f128546b = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f128546b;
            int i3 = this.f128545a;
            this.f128545a = i3 + 1;
            return viewGroup.getChildAt(i3);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f128545a < this.f128546b.getChildCount();
        }
    }

    public C17912m7(ViewGroup viewGroup, MediaAdView mediaAdView) {
        this.f128544g = false;
        this.f128538a = new WeakReference(viewGroup);
        if (mediaAdView != null) {
            this.f128540c = new WeakReference(mediaAdView);
        }
        m117341f(viewGroup);
    }

    public C17912m7(ViewGroup viewGroup, List list, MediaAdView mediaAdView, final InterfaceC18026s7 interfaceC18026s7) {
        this.f128544g = false;
        this.f128538a = new WeakReference(viewGroup);
        if (mediaAdView != null) {
            this.f128540c = new WeakReference(mediaAdView);
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.my.target.zc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                interfaceC18026s7.onBannerClick(view, view.getId() == C17692R.id.nativeads_call_to_action ? 2 : 1);
            }
        };
        if (list != null && !list.isEmpty()) {
            this.f128539b = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view != null) {
                    this.f128539b.add(new WeakReference(view));
                    if (view instanceof MediaAdView) {
                        this.f128544g = true;
                    } else {
                        view.setOnClickListener(onClickListener);
                    }
                }
            }
        }
        m117335b(viewGroup, onClickListener);
    }

    /* JADX INFO: renamed from: a */
    public static C17912m7 m117321a(ViewGroup viewGroup, MediaAdView mediaAdView) {
        return new C17912m7(viewGroup, mediaAdView);
    }

    /* JADX INFO: renamed from: a */
    public static C17912m7 m117322a(ViewGroup viewGroup, List list, MediaAdView mediaAdView, InterfaceC18026s7 interfaceC18026s7) {
        return new C17912m7(viewGroup, list, mediaAdView, interfaceC18026s7);
    }

    /* JADX INFO: renamed from: a */
    public static C17912m7 m117323a(ViewGroup viewGroup, List list, InterfaceC18026s7 interfaceC18026s7) {
        return new C17912m7(viewGroup, list, null, interfaceC18026s7);
    }

    /* JADX INFO: renamed from: c */
    public static C17912m7 m117325c(ViewGroup viewGroup) {
        return new C17912m7(viewGroup, null);
    }

    /* JADX INFO: renamed from: d */
    public static Iterable m117326d(final ViewGroup viewGroup) {
        return new Iterable() { // from class: com.my.target.yc
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                return C17912m7.m117327e(viewGroup);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Iterator m117327e(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public void m117328a() {
        WeakReference weakReference = this.f128540c;
        if (weakReference != null) {
            weakReference.clear();
            this.f128540c = null;
        }
        List list = this.f128539b;
        if (list == null) {
            ViewGroup viewGroup = (ViewGroup) this.f128538a.get();
            if (viewGroup != null) {
                m117334b(viewGroup);
                return;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null) {
                view.setOnClickListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117329a(View view, View.OnClickListener onClickListener) {
        if (this.f128539b == null) {
            view.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117330a(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        if (m117332a(viewGroup)) {
            return;
        }
        for (View view : m117326d(viewGroup)) {
            m117329a(view, onClickListener);
            if (!m117331a(view) && (view instanceof ViewGroup)) {
                m117330a((ViewGroup) view, onClickListener);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m117331a(View view) {
        if (!(view instanceof IconAdView)) {
            return false;
        }
        this.f128541d = new WeakReference((IconAdView) view);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final boolean m117332a(ViewGroup viewGroup) {
        if (viewGroup instanceof PromoCardRecyclerView) {
            this.f128543f = new WeakReference((InterfaceC17828h8) viewGroup);
            return true;
        }
        if (this.f128540c != null || !(viewGroup instanceof MediaAdView)) {
            return false;
        }
        this.f128540c = new WeakReference((MediaAdView) viewGroup);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C17836i m117333b() {
        WeakReference weakReference = this.f128542e;
        if (weakReference != null) {
            return (C17836i) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m117334b(ViewGroup viewGroup) {
        for (View view : m117326d(viewGroup)) {
            if (!(view instanceof RecyclerView) && !(view instanceof MediaAdView) && !(view instanceof C17836i)) {
                view.setOnClickListener(null);
                if (view instanceof ViewGroup) {
                    m117334b((ViewGroup) view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117335b(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        if (m117332a(viewGroup)) {
            return;
        }
        m117329a((View) viewGroup, onClickListener);
        for (View view : m117326d(viewGroup)) {
            if (!m117336b(view) && !m117331a(view)) {
                m117329a(view, onClickListener);
                if (view instanceof ViewGroup) {
                    m117330a((ViewGroup) view, onClickListener);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m117336b(View view) {
        if (!(view instanceof C17836i)) {
            return false;
        }
        this.f128542e = new WeakReference((C17836i) view);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public Context m117337c() {
        ViewGroup viewGroup = (ViewGroup) this.f128538a.get();
        if (viewGroup != null) {
            return viewGroup.getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public IconAdView m117338d() {
        WeakReference weakReference = this.f128541d;
        if (weakReference != null) {
            return (IconAdView) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public MediaAdView m117339e() {
        WeakReference weakReference = this.f128540c;
        if (weakReference != null) {
            return (MediaAdView) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC17828h8 m117340f() {
        WeakReference weakReference = this.f128543f;
        if (weakReference != null) {
            return (InterfaceC17828h8) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m117341f(ViewGroup viewGroup) {
        if (this.f128540c == null && (viewGroup instanceof MediaAdView)) {
            this.f128540c = new WeakReference((MediaAdView) viewGroup);
        } else if (viewGroup instanceof IconAdView) {
            this.f128541d = new WeakReference((IconAdView) viewGroup);
        } else {
            for (View view : m117326d(viewGroup)) {
                if ((view instanceof ViewGroup) && m117341f((ViewGroup) view)) {
                    return true;
                }
            }
        }
        return (this.f128540c == null || this.f128541d == null) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public ViewGroup m117342g() {
        return (ViewGroup) this.f128538a.get();
    }

    /* JADX INFO: renamed from: h */
    public boolean m117343h() {
        return this.f128539b == null || this.f128544g;
    }
}

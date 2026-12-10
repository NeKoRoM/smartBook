package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class RecyclerViewAccessibilityDelegate extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: d */
    final RecyclerView f46858d;

    /* JADX INFO: renamed from: e */
    private final ItemDelegate f46859e;

    /* JADX INFO: loaded from: classes10.dex */
    public static class ItemDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: d */
        final RecyclerViewAccessibilityDelegate f46860d;

        /* JADX INFO: renamed from: e */
        private Map f46861e = new WeakHashMap();

        public ItemDelegate(RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
            this.f46860d = recyclerViewAccessibilityDelegate;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: a */
        public boolean mo27689a(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo27689a(view, accessibilityEvent) : super.mo27689a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: b */
        public AccessibilityNodeProviderCompat mo21005b(View view) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo21005b(view) : super.mo21005b(view);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: f */
        public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo27691f(view, accessibilityEvent);
            } else {
                super.mo27691f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f46860d.m40128o() || this.f46860d.f46858d.getLayoutManager() == null) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                return;
            }
            this.f46860d.f46858d.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo20895g(view, accessibilityNodeInfoCompat);
            } else {
                super.mo20895g(view, accessibilityNodeInfoCompat);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: h */
        public void mo27692h(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo27692h(view, accessibilityEvent);
            } else {
                super.mo27692h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: i */
        public boolean mo27693i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(viewGroup);
            return accessibilityDelegateCompat != null ? accessibilityDelegateCompat.mo27693i(viewGroup, view, accessibilityEvent) : super.mo27693i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: j */
        public boolean mo27694j(View view, int i3, Bundle bundle) {
            if (this.f46860d.m40128o() || this.f46860d.f46858d.getLayoutManager() == null) {
                return super.mo27694j(view, i3, bundle);
            }
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            if (accessibilityDelegateCompat != null) {
                if (accessibilityDelegateCompat.mo27694j(view, i3, bundle)) {
                    return true;
                }
            } else if (super.mo27694j(view, i3, bundle)) {
                return true;
            }
            return this.f46860d.f46858d.getLayoutManager().performAccessibilityActionForItem(view, i3, bundle);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: l */
        public void mo27695l(View view, int i3) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo27695l(view, i3);
            } else {
                super.mo27695l(view, i3);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: m */
        public void mo27696m(View view, AccessibilityEvent accessibilityEvent) {
            AccessibilityDelegateCompat accessibilityDelegateCompat = (AccessibilityDelegateCompat) this.f46861e.get(view);
            if (accessibilityDelegateCompat != null) {
                accessibilityDelegateCompat.mo27696m(view, accessibilityEvent);
            } else {
                super.mo27696m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: renamed from: n */
        AccessibilityDelegateCompat m40129n(View view) {
            return (AccessibilityDelegateCompat) this.f46861e.remove(view);
        }

        /* JADX INFO: renamed from: o */
        void m40130o(View view) {
            AccessibilityDelegateCompat accessibilityDelegateCompatM27945q = ViewCompat.m27945q(view);
            if (accessibilityDelegateCompatM27945q == null || accessibilityDelegateCompatM27945q == this) {
                return;
            }
            this.f46861e.put(view, accessibilityDelegateCompatM27945q);
        }
    }

    public RecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        this.f46858d = recyclerView;
        AccessibilityDelegateCompat accessibilityDelegateCompatMo40127n = mo40127n();
        if (accessibilityDelegateCompatMo40127n == null || !(accessibilityDelegateCompatMo40127n instanceof ItemDelegate)) {
            this.f46859e = new ItemDelegate(this);
        } else {
            this.f46859e = (ItemDelegate) accessibilityDelegateCompatMo40127n;
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: f */
    public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo27691f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m40128o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: g */
    public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo20895g(view, accessibilityNodeInfoCompat);
        if (m40128o() || this.f46858d.getLayoutManager() == null) {
            return;
        }
        this.f46858d.getLayoutManager().onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: j */
    public boolean mo27694j(View view, int i3, Bundle bundle) {
        if (super.mo27694j(view, i3, bundle)) {
            return true;
        }
        if (m40128o() || this.f46858d.getLayoutManager() == null) {
            return false;
        }
        return this.f46858d.getLayoutManager().performAccessibilityAction(i3, bundle);
    }

    /* JADX INFO: renamed from: n */
    public AccessibilityDelegateCompat mo40127n() {
        return this.f46859e;
    }

    /* JADX INFO: renamed from: o */
    boolean m40128o() {
        return this.f46858d.hasPendingAdapterUpdates();
    }
}

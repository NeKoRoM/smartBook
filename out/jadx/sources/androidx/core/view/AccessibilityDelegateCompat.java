package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: c */
    private static final View.AccessibilityDelegate f35905c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    private final View.AccessibilityDelegate f35906a;

    /* JADX INFO: renamed from: b */
    private final View.AccessibilityDelegate f35907b;

    static final class AccessibilityDelegateAdapter extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        final AccessibilityDelegateCompat f35908a;

        AccessibilityDelegateAdapter(AccessibilityDelegateCompat accessibilityDelegateCompat) {
            this.f35908a = accessibilityDelegateCompat;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f35908a.mo27689a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            AccessibilityNodeProviderCompat accessibilityNodeProviderCompatMo21005b = this.f35908a.mo21005b(view);
            if (accessibilityNodeProviderCompatMo21005b != null) {
                return (AccessibilityNodeProvider) accessibilityNodeProviderCompatMo21005b.m28437e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f35908a.mo27691f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28299g1 = AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo);
            accessibilityNodeInfoCompatM28299g1.m28337Q0(ViewCompat.m27918c0(view));
            accessibilityNodeInfoCompatM28299g1.m28309B0(ViewCompat.m27906X(view));
            accessibilityNodeInfoCompatM28299g1.m28325K0(ViewCompat.m27951t(view));
            accessibilityNodeInfoCompatM28299g1.m28349W0(ViewCompat.m27886N(view));
            this.f35908a.mo20895g(view, accessibilityNodeInfoCompatM28299g1);
            accessibilityNodeInfoCompatM28299g1.m28367f(accessibilityNodeInfo.getText(), view);
            List listM27686c = AccessibilityDelegateCompat.m27686c(view);
            for (int i3 = 0; i3 < listM27686c.size(); i3++) {
                accessibilityNodeInfoCompatM28299g1.m28358b((AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM27686c.get(i3));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f35908a.mo27692h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f35908a.mo27693i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
            return this.f35908a.mo27694j(view, i3, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i3) {
            this.f35908a.mo27695l(view, i3);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f35908a.mo27696m(view, accessibilityEvent);
        }
    }

    public AccessibilityDelegateCompat() {
        this(f35905c);
    }

    public AccessibilityDelegateCompat(View.AccessibilityDelegate accessibilityDelegate) {
        this.f35906a = accessibilityDelegate;
        this.f35907b = new AccessibilityDelegateAdapter(this);
    }

    /* JADX INFO: renamed from: c */
    static List m27686c(View view) {
        List list = (List) view.getTag(R.id.f34991V);
        return list == null ? Collections.emptyList() : list;
    }

    /* JADX INFO: renamed from: e */
    private boolean m27687e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM28305r = AccessibilityNodeInfoCompat.m28305r(view.createAccessibilityNodeInfo().getText());
            for (int i3 = 0; clickableSpanArrM28305r != null && i3 < clickableSpanArrM28305r.length; i3++) {
                if (clickableSpan.equals(clickableSpanArrM28305r[i3])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private boolean m27688k(int i3, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.f34992W);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i3)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m27687e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo27689a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f35906a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public AccessibilityNodeProviderCompat mo21005b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f35906a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new AccessibilityNodeProviderCompat(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    View.AccessibilityDelegate m27690d() {
        return this.f35907b;
    }

    /* JADX INFO: renamed from: f */
    public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
        this.f35906a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.f35906a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.m28369f1());
    }

    /* JADX INFO: renamed from: h */
    public void mo27692h(View view, AccessibilityEvent accessibilityEvent) {
        this.f35906a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo27693i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f35906a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo27694j(View view, int i3, Bundle bundle) {
        List listM27686c = m27686c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i4 = 0; i4 < listM27686c.size(); i4++) {
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = (AccessibilityNodeInfoCompat.AccessibilityActionCompat) listM27686c.get(i4);
            if (accessibilityActionCompat.m28403b() == i3) {
                zPerformAccessibilityAction = accessibilityActionCompat.m28405d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f35906a.performAccessibilityAction(view, i3, bundle);
        }
        return (zPerformAccessibilityAction || i3 != R.id.f34996a || bundle == null) ? zPerformAccessibilityAction : m27688k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: l */
    public void mo27695l(View view, int i3) {
        this.f35906a.sendAccessibilityEvent(view, i3);
    }

    /* JADX INFO: renamed from: m */
    public void mo27696m(View view, AccessibilityEvent accessibilityEvent) {
        this.f35906a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}

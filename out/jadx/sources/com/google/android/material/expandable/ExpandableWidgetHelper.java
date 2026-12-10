package com.google.android.material.expandable;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandableWidgetHelper {

    /* JADX INFO: renamed from: a */
    private final View f83367a;

    /* JADX INFO: renamed from: b */
    private boolean f83368b = false;

    /* JADX INFO: renamed from: c */
    private int f83369c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public ExpandableWidgetHelper(ExpandableWidget expandableWidget) {
        this.f83367a = (View) expandableWidget;
    }

    /* JADX INFO: renamed from: a */
    private void m76575a() {
        ViewParent parent = this.f83367a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m26256p(this.f83367a);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m76576b() {
        return this.f83369c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m76577c() {
        return this.f83368b;
    }

    /* JADX INFO: renamed from: d */
    public void m76578d(Bundle bundle) {
        this.f83368b = bundle.getBoolean(MRAIDCommunicatorUtil.STATES_EXPANDED, false);
        this.f83369c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f83368b) {
            m76575a();
        }
    }

    /* JADX INFO: renamed from: e */
    public Bundle m76579e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(MRAIDCommunicatorUtil.STATES_EXPANDED, this.f83368b);
        bundle.putInt("expandedComponentIdHint", this.f83369c);
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public void m76580f(int i3) {
        this.f83369c = i3;
    }
}

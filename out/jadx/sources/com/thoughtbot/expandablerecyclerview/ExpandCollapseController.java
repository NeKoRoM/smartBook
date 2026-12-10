package com.thoughtbot.expandablerecyclerview;

import com.thoughtbot.expandablerecyclerview.listeners.ExpandCollapseListener;
import com.thoughtbot.expandablerecyclerview.models.ExpandableGroup;
import com.thoughtbot.expandablerecyclerview.models.ExpandableList;
import com.thoughtbot.expandablerecyclerview.models.ExpandableListPosition;

/* JADX INFO: loaded from: classes6.dex */
public class ExpandCollapseController {

    /* JADX INFO: renamed from: a */
    private ExpandCollapseListener f131170a;

    /* JADX INFO: renamed from: b */
    private ExpandableList f131171b;

    public ExpandCollapseController(ExpandableList expandableList, ExpandCollapseListener expandCollapseListener) {
        this.f131171b = expandableList;
        this.f131170a = expandCollapseListener;
    }

    /* JADX INFO: renamed from: a */
    private void m119684a(ExpandableListPosition expandableListPosition) {
        ExpandableList expandableList = this.f131171b;
        expandableList.f131179b[expandableListPosition.f131181a] = false;
        ExpandCollapseListener expandCollapseListener = this.f131170a;
        if (expandCollapseListener != null) {
            expandCollapseListener.mo119689a(expandableList.m119708c(expandableListPosition) + 1, ((ExpandableGroup) this.f131171b.f131178a.get(expandableListPosition.f131181a)).m119701c());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m119685b(ExpandableListPosition expandableListPosition) {
        ExpandableList expandableList = this.f131171b;
        expandableList.f131179b[expandableListPosition.f131181a] = true;
        ExpandCollapseListener expandCollapseListener = this.f131170a;
        if (expandCollapseListener != null) {
            expandCollapseListener.mo119691g(expandableList.m119708c(expandableListPosition) + 1, ((ExpandableGroup) this.f131171b.f131178a.get(expandableListPosition.f131181a)).m119701c());
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m119686c(ExpandableGroup expandableGroup) {
        return this.f131171b.f131179b[this.f131171b.f131178a.indexOf(expandableGroup)];
    }

    /* JADX INFO: renamed from: d */
    public boolean m119687d(int i3) {
        ExpandableListPosition expandableListPositionM119709d = this.f131171b.m119709d(i3);
        boolean z2 = this.f131171b.f131179b[expandableListPositionM119709d.f131181a];
        if (z2) {
            m119684a(expandableListPositionM119709d);
        } else {
            m119685b(expandableListPositionM119709d);
        }
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m119688e(ExpandableGroup expandableGroup) {
        ExpandableList expandableList = this.f131171b;
        ExpandableListPosition expandableListPositionM119709d = expandableList.m119709d(expandableList.m119707b(expandableGroup));
        boolean z2 = this.f131171b.f131179b[expandableListPositionM119709d.f131181a];
        if (z2) {
            m119684a(expandableListPositionM119709d);
        } else {
            m119685b(expandableListPositionM119709d);
        }
        return z2;
    }
}

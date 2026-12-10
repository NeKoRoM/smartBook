package com.thoughtbot.expandablerecyclerview.models;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ExpandableList {

    /* JADX INFO: renamed from: a */
    public List f131178a;

    /* JADX INFO: renamed from: b */
    public boolean[] f131179b;

    public ExpandableList(List list) {
        this.f131178a = list;
        this.f131179b = new boolean[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f131179b[i3] = false;
        }
    }

    /* JADX INFO: renamed from: f */
    private int m119705f(int i3) {
        if (this.f131179b[i3]) {
            return ((ExpandableGroup) this.f131178a.get(i3)).m119701c() + 1;
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public ExpandableGroup m119706a(ExpandableListPosition expandableListPosition) {
        return (ExpandableGroup) this.f131178a.get(expandableListPosition.f131181a);
    }

    /* JADX INFO: renamed from: b */
    public int m119707b(ExpandableGroup expandableGroup) {
        int iIndexOf = this.f131178a.indexOf(expandableGroup);
        int iM119705f = 0;
        for (int i3 = 0; i3 < iIndexOf; i3++) {
            iM119705f += m119705f(i3);
        }
        return iM119705f;
    }

    /* JADX INFO: renamed from: c */
    public int m119708c(ExpandableListPosition expandableListPosition) {
        int i3 = expandableListPosition.f131181a;
        int iM119705f = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            iM119705f += m119705f(i4);
        }
        return iM119705f;
    }

    /* JADX INFO: renamed from: d */
    public ExpandableListPosition m119709d(int i3) {
        int i4 = i3;
        for (int i5 = 0; i5 < this.f131178a.size(); i5++) {
            int iM119705f = m119705f(i5);
            if (i4 == 0) {
                return ExpandableListPosition.m119712b(2, i5, -1, i3);
            }
            if (i4 < iM119705f) {
                return ExpandableListPosition.m119712b(1, i5, i4 - 1, i3);
            }
            i4 -= iM119705f;
        }
        throw new RuntimeException("Unknown state");
    }

    /* JADX INFO: renamed from: e */
    public int m119710e() {
        int iM119705f = 0;
        for (int i3 = 0; i3 < this.f131178a.size(); i3++) {
            iM119705f += m119705f(i3);
        }
        return iM119705f;
    }
}

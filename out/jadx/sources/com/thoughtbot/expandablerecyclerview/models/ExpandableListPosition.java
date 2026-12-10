package com.thoughtbot.expandablerecyclerview.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class ExpandableListPosition {

    /* JADX INFO: renamed from: e */
    private static ArrayList f131180e = new ArrayList(5);

    /* JADX INFO: renamed from: a */
    public int f131181a;

    /* JADX INFO: renamed from: b */
    public int f131182b;

    /* JADX INFO: renamed from: c */
    int f131183c;

    /* JADX INFO: renamed from: d */
    public int f131184d;

    private ExpandableListPosition() {
    }

    /* JADX INFO: renamed from: a */
    private static ExpandableListPosition m119711a() {
        synchronized (f131180e) {
            if (f131180e.size() <= 0) {
                return new ExpandableListPosition();
            }
            ExpandableListPosition expandableListPosition = (ExpandableListPosition) f131180e.remove(0);
            expandableListPosition.m119713c();
            return expandableListPosition;
        }
    }

    /* JADX INFO: renamed from: b */
    public static ExpandableListPosition m119712b(int i3, int i4, int i5, int i6) {
        ExpandableListPosition expandableListPositionM119711a = m119711a();
        expandableListPositionM119711a.f131184d = i3;
        expandableListPositionM119711a.f131181a = i4;
        expandableListPositionM119711a.f131182b = i5;
        expandableListPositionM119711a.f131183c = i6;
        return expandableListPositionM119711a;
    }

    /* JADX INFO: renamed from: c */
    private void m119713c() {
        this.f131181a = 0;
        this.f131182b = 0;
        this.f131183c = 0;
        this.f131184d = 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExpandableListPosition expandableListPosition = (ExpandableListPosition) obj;
        return this.f131181a == expandableListPosition.f131181a && this.f131182b == expandableListPosition.f131182b && this.f131183c == expandableListPosition.f131183c && this.f131184d == expandableListPosition.f131184d;
    }

    public int hashCode() {
        return (((((this.f131181a * 31) + this.f131182b) * 31) + this.f131183c) * 31) + this.f131184d;
    }

    public String toString() {
        return "ExpandableListPosition{groupPos=" + this.f131181a + ", childPos=" + this.f131182b + ", flatListPos=" + this.f131183c + ", type=" + this.f131184d + '}';
    }
}

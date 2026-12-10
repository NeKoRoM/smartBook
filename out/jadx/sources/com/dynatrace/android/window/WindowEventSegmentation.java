package com.dynatrace.android.window;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class WindowEventSegmentation {

    /* JADX INFO: renamed from: a */
    private final List f69143a;

    /* JADX INFO: renamed from: b */
    private final List f69144b;

    public WindowEventSegmentation(List list, List list2) {
        this.f69143a = Collections.unmodifiableList(list);
        this.f69144b = Collections.unmodifiableList(list2);
    }

    /* JADX INFO: renamed from: a */
    public List m61666a() {
        return this.f69144b;
    }

    /* JADX INFO: renamed from: b */
    public List m61667b() {
        return this.f69143a;
    }
}

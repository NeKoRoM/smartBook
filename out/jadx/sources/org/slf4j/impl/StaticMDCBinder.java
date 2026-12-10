package org.slf4j.impl;

import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes14.dex */
public class StaticMDCBinder {

    /* JADX INFO: renamed from: a */
    public static final StaticMDCBinder f187572a = new StaticMDCBinder();

    private StaticMDCBinder() {
    }

    /* JADX INFO: renamed from: b */
    public static final StaticMDCBinder m165344b() {
        return f187572a;
    }

    /* JADX INFO: renamed from: a */
    public MDCAdapter m165345a() {
        return new NOPMDCAdapter();
    }
}

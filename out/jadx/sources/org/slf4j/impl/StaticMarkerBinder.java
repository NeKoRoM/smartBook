package org.slf4j.impl;

import org.slf4j.IMarkerFactory;
import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.spi.MarkerFactoryBinder;

/* JADX INFO: loaded from: classes10.dex */
public class StaticMarkerBinder implements MarkerFactoryBinder {

    /* JADX INFO: renamed from: b */
    public static final StaticMarkerBinder f187573b = new StaticMarkerBinder();

    /* JADX INFO: renamed from: a */
    final IMarkerFactory f187574a = new BasicMarkerFactory();

    private StaticMarkerBinder() {
    }

    /* JADX INFO: renamed from: b */
    public static StaticMarkerBinder m165346b() {
        return f187573b;
    }

    /* JADX INFO: renamed from: a */
    public IMarkerFactory m165347a() {
        return this.f187574a;
    }
}

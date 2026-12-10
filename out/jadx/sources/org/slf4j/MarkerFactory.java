package org.slf4j;

import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMarkerBinder;

/* JADX INFO: loaded from: classes11.dex */
public class MarkerFactory {

    /* JADX INFO: renamed from: a */
    static IMarkerFactory f187521a;

    static {
        try {
            f187521a = m165277a();
        } catch (Exception e3) {
            Util.m165331d("Unexpected failure while binding MarkerFactory", e3);
        } catch (NoClassDefFoundError unused) {
            f187521a = new BasicMarkerFactory();
        }
    }

    /* JADX INFO: renamed from: a */
    private static IMarkerFactory m165277a() {
        try {
            return StaticMarkerBinder.m165346b().m165347a();
        } catch (NoSuchMethodError unused) {
            return StaticMarkerBinder.f187573b.m165347a();
        }
    }
}

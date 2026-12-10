package org.apache.commons.lang3.text;

import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public abstract class StrLookup<V> {

    /* JADX INFO: renamed from: a */
    private static final StrLookup f185730a = new MapStrLookup(null);

    /* JADX INFO: renamed from: b */
    private static final StrLookup f185731b = new SystemPropertiesStrLookup();

    /* JADX INFO: loaded from: classes5.dex */
    static class MapStrLookup<V> extends StrLookup<V> {

        /* JADX INFO: renamed from: c */
        private final Map f185732c;

        MapStrLookup(Map map) {
            this.f185732c = map;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class SystemPropertiesStrLookup extends StrLookup<String> {
        private SystemPropertiesStrLookup() {
        }
    }

    protected StrLookup() {
    }
}

package org.apache.commons.lang3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes9.dex */
public class LocaleUtils {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentMap f185365a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private static final ConcurrentMap f185366b = new ConcurrentHashMap();

    /* JADX INFO: loaded from: classes2.dex */
    static class SyncAvoid {

        /* JADX INFO: renamed from: a */
        private static final List f185367a;

        /* JADX INFO: renamed from: b */
        private static final Set f185368b;

        static {
            ArrayList arrayList = new ArrayList(Arrays.asList(Locale.getAvailableLocales()));
            f185367a = Collections.unmodifiableList(arrayList);
            f185368b = Collections.unmodifiableSet(new HashSet(arrayList));
        }
    }

    /* JADX INFO: renamed from: a */
    public static Locale m163077a(Locale locale) {
        return locale != null ? locale : Locale.getDefault();
    }
}

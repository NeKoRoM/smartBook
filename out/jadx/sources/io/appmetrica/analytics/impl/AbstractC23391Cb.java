package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cb */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC23391Cb {
    /* JADX INFO: renamed from: a */
    public static final ArrayList m144018a(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        if (locales == null) {
            return arrayList;
        }
        int size = locales.size();
        for (int i3 = 0; i3 < size; i3++) {
            Locale locale = locales.get(i3);
            if (locale != null) {
                arrayList.add(AbstractC23922Yd.m144787a(locale));
            }
        }
        return arrayList;
    }
}

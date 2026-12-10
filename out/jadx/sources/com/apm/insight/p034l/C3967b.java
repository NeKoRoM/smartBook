package com.apm.insight.p034l;

import com.kursx.smartbook.p211db.model.Word;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: renamed from: com.apm.insight.l.b */
/* JADX INFO: loaded from: classes11.dex */
public class C3967b {

    /* JADX INFO: renamed from: a */
    private static DateFormat f52241a;

    /* JADX INFO: renamed from: a */
    public static DateFormat m44907a() {
        if (f52241a == null) {
            f52241a = new SimpleDateFormat(Word.DATE_YYYY_MM_DD_HH_MM_SS, Locale.getDefault());
        }
        return f52241a;
    }
}

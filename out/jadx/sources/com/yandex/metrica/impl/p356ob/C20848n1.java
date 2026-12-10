package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n1 */
/* JADX INFO: loaded from: classes13.dex */
public class C20848n1 {

    /* JADX INFO: renamed from: a */
    private static final Pattern f148232a = Pattern.compile("com\\.yandex\\.metrica\\.(?!push)");

    /* JADX INFO: renamed from: b */
    private static final Pattern f148233b = Pattern.compile("com\\.yandex\\.metrica\\.push\\..*");

    /* JADX INFO: renamed from: a */
    private boolean m132628a(@NonNull List<StackTraceElement> list, @NonNull Pattern pattern) {
        Iterator<StackTraceElement> it = list.iterator();
        while (it.hasNext()) {
            if (pattern.matcher(it.next().getClassName()).find()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m132629a(@NonNull List<StackTraceElement> list) {
        return m132628a(list, f148232a);
    }

    /* JADX INFO: renamed from: b */
    public boolean m132630b(@NonNull List<StackTraceElement> list) {
        return m132628a(list, f148233b);
    }
}

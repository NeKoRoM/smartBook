package androidx.compose.material3;

import java.util.Locale;

/* JADX INFO: renamed from: androidx.compose.material3.e */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC1314e {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m13623a(DatePickerFormatter datePickerFormatter, Long l2, Locale locale, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatDate");
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return datePickerFormatter.mo11421b(l2, locale, z2);
    }
}

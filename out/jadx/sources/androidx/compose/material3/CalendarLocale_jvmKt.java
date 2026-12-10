package androidx.compose.material3;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\n\" \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f*\n\u0010\u000f\"\u00020\u000e2\u00020\u000e¨\u0006\u0010"}, m150671d2 = {"", "minDigits", "maxDigits", "", "isGroupingUsed", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IIIZ)Ljava/lang/String;", "Ljava/text/NumberFormat;", "a", "(IIZ)Ljava/text/NumberFormat;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "cachedFormatters", "Ljava/util/Locale;", "CalendarLocale", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CalendarLocale_jvmKt {

    /* JADX INFO: renamed from: a */
    private static final WeakHashMap f16454a = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    private static final NumberFormat m10988a(int i3, int i4, boolean z2) {
        String str = i3 + '.' + i4 + '.' + z2 + '.' + Locale.getDefault().toLanguageTag();
        WeakHashMap weakHashMap = f16454a;
        Object obj = weakHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance();
            integerInstance.setGroupingUsed(z2);
            integerInstance.setMinimumIntegerDigits(i3);
            integerInstance.setMaximumIntegerDigits(i4);
            weakHashMap.put(str, integerInstance);
            obj2 = integerInstance;
        }
        return (NumberFormat) obj2;
    }

    /* JADX INFO: renamed from: b */
    public static final String m10989b(int i3, int i4, int i5, boolean z2) {
        return m10988a(i4, i5, z2).format(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m10990c(int i3, int i4, int i5, boolean z2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i4 = 1;
        }
        if ((i6 & 2) != 0) {
            i5 = 40;
        }
        if ((i6 & 4) != 0) {
            z2 = false;
        }
        return m10989b(i3, i4, i5, z2);
    }
}

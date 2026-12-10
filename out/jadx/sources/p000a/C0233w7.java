package p000a;

import android.util.Log;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import timber.log.Timber;

/* JADX INFO: renamed from: a.w7 */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class C0233w7 extends Timber.DebugTree {

    /* JADX INFO: renamed from: e */
    public static final List f1233e = CollectionsKt.m151045q("authCode", "clientId", "dynatraceApplicationId", "client_id");

    @Override // timber.log.Timber.DebugTree, timber.log.Timber.Tree
    /* JADX INFO: renamed from: j */
    public final void mo150j(int i3, String str, String message, Throwable th) {
        int iMin;
        Intrinsics.m151744j(message, "message");
        for (String str2 : f1233e) {
            message = new Regex("\"?" + str2 + "\"?.*?[&,\n]").m157912j(message, "\"" + str2 + "\":\"***\"");
        }
        String str3 = "SPAY_SDK " + str;
        if (message.length() < 4000) {
            if (i3 == 7) {
                Log.wtf(str3, message);
                return;
            } else {
                Log.println(i3, str3, message);
                return;
            }
        }
        int length = message.length();
        int i4 = 0;
        while (i4 < length) {
            int iJ0 = StringsKt.m158033j0(message, '\n', i4, false, 4, null);
            if (iJ0 == -1) {
                iJ0 = length;
            }
            while (true) {
                iMin = Math.min(iJ0, i4 + 4000);
                String strSubstring = message.substring(i4, iMin);
                Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                if (i3 == 7) {
                    Log.wtf(str3, strSubstring);
                } else {
                    Log.println(i3, str3, strSubstring);
                }
                if (iMin >= iJ0) {
                    break;
                } else {
                    i4 = iMin;
                }
            }
            i4 = iMin + 1;
        }
    }
}

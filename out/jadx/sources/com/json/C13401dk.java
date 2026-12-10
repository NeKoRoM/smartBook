package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.dk */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0002J%\u0010\t\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0003\u0010\nJ\u0006\u0010\u000b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0007R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/dk;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Ljava/lang/StackTraceElement;", "stackTrace", "", "depth", "a", "([Ljava/lang/StackTraceElement;I)Ljava/lang/String;", "c", "Ljava/lang/String;", PglCryptUtils.KEY_MESSAGE, "I", "logLevel", "<init>", "(Ljava/lang/String;I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13401dk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int logLevel;

    public C13401dk(@Nullable String str, int i3) {
        this.message = str;
        this.logLevel = i3;
    }

    /* JADX INFO: renamed from: a */
    private final String m94299a(StackTraceElement[] stackTrace, int depth) {
        List listN;
        List listN2;
        if (stackTrace.length <= depth) {
            return "";
        }
        String className = stackTrace[depth].getClassName();
        Intrinsics.m151743i(className, "stackTrace[depth]\n              .className");
        List listM157915n = new Regex("\\.").m157915n(className, 0);
        if (!listM157915n.isEmpty()) {
            ListIterator listIterator = listM157915n.listIterator(listM157915n.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listN = CollectionsKt.m151042n();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listN = CollectionsKt.m151119f1(listM157915n, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
            break;
        }
        String[] strArr = (String[]) listN.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        if (!StringsKt.m158007W(str, "$", false, 2, null)) {
            return str;
        }
        List listM157915n2 = new Regex("\\$").m157915n(str, 0);
        if (listM157915n2.isEmpty()) {
            listN2 = CollectionsKt.m151042n();
        } else {
            ListIterator listIterator2 = listM157915n2.listIterator(listM157915n2.size());
            while (listIterator2.hasPrevious()) {
                if (((String) listIterator2.previous()).length() != 0) {
                    listN2 = CollectionsKt.m151119f1(listM157915n2, listIterator2.nextIndex() + 1);
                }
            }
            listN2 = CollectionsKt.m151042n();
        }
        return ((String[]) listN2.toArray(new String[0]))[0];
    }

    /* JADX INFO: renamed from: b */
    private final String m94300b() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Intrinsics.m151743i(stackTrace, "stackTrace");
        String strM94299a = m94299a(stackTrace, 6);
        String strM94301b = m94301b(stackTrace, 6);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strM94299a, strM94301b}, 2));
        Intrinsics.m151743i(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: b */
    private final String m94301b(StackTraceElement[] stackTrace, int depth) {
        List listN;
        int i3;
        List listN2;
        List listN3;
        if (stackTrace.length <= depth) {
            return "";
        }
        String className = stackTrace[depth].getClassName();
        Intrinsics.m151743i(className, "stackTrace[depth]\n              .className");
        List listM157915n = new Regex("\\.").m157915n(className, 0);
        if (!listM157915n.isEmpty()) {
            ListIterator listIterator = listM157915n.listIterator(listM157915n.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listN = CollectionsKt.m151042n();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listN = CollectionsKt.m151119f1(listM157915n, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
            break;
        }
        String[] strArr = (String[]) listN.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        if (StringsKt.m158007W(str, "$", false, 2, null)) {
            List listM157915n2 = new Regex("\\$").m157915n(str, 0);
            if (listM157915n2.isEmpty()) {
                listN3 = CollectionsKt.m151042n();
            } else {
                ListIterator listIterator2 = listM157915n2.listIterator(listM157915n2.size());
                while (listIterator2.hasPrevious()) {
                    if (((String) listIterator2.previous()).length() != 0) {
                        listN3 = CollectionsKt.m151119f1(listM157915n2, listIterator2.nextIndex() + 1);
                    }
                }
                listN3 = CollectionsKt.m151042n();
            }
            return ((String[]) listN3.toArray(new String[0]))[1] + '.' + stackTrace[depth].getMethodName();
        }
        String methodName = stackTrace[depth].getMethodName();
        Intrinsics.m151743i(methodName, "stackTrace[depth].methodName");
        if (!StringsKt.m158007W(methodName, "$", false, 2, null) || stackTrace.length <= (i3 = depth + 1)) {
            String methodName2 = stackTrace[depth].getMethodName();
            Intrinsics.m151743i(methodName2, "stackTrace[depth].methodName");
            return methodName2;
        }
        String className2 = stackTrace[i3].getClassName();
        Intrinsics.m151743i(className2, "stackTrace[depth + 1]\n                .className");
        List listM157915n3 = new Regex("\\$").m157915n(className2, 0);
        if (!listM157915n3.isEmpty()) {
            ListIterator listIterator3 = listM157915n3.listIterator(listM157915n3.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    listN2 = CollectionsKt.m151042n();
                    break;
                }
                if (((String) listIterator3.previous()).length() != 0) {
                    listN2 = CollectionsKt.m151119f1(listM157915n3, listIterator3.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listN2 = CollectionsKt.m151042n();
            break;
        }
        String[] strArr2 = (String[]) listN2.toArray(new String[0]);
        if (strArr2.length <= 1) {
            String methodName3 = stackTrace[i3].getMethodName();
            Intrinsics.m151743i(methodName3, "{\n              stackTra….methodName\n            }");
            return methodName3;
        }
        return strArr2[1] + '.' + stackTrace[i3].getMethodName();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getLogLevel() {
        return this.logLevel;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m94303c() {
        String str = this.message;
        if (str == null || str.length() == 0) {
            return m94300b();
        }
        return m94300b() + " - " + this.message;
    }
}

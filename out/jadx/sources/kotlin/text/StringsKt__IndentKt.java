package kotlin.text;

import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000e2\u0006\u0010\r\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"", "marginPrefix", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "newIndent", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "f", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "c", "(Ljava/lang/String;)I", "indent", "Lkotlin/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/StringsKt")
@SourceDebugExtension
public class StringsKt__IndentKt extends StringsKt__AppendableKt {
    /* JADX INFO: renamed from: b */
    private static final Function1 m157935b(final String str) {
        return str.length() == 0 ? new Function1<String, String>() { // from class: kotlin.text.StringsKt__IndentKt$getIndentFunction$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String line) {
                Intrinsics.m151744j(line, "line");
                return line;
            }
        } : new Function1<String, String>() { // from class: kotlin.text.StringsKt__IndentKt$getIndentFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String line) {
                Intrinsics.m151744j(line, "line");
                return str + line;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private static final int m157936c(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            if (!CharsKt.m157862c(str.charAt(i3))) {
                if (i3 == -1) {
                    return str.length();
                }
                return i3;
            }
            i3++;
        }
        i3 = -1;
        if (i3 == -1) {
            return str.length();
        }
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static final String m157937d(String str, String newIndent) {
        String str2;
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(newIndent, "newIndent");
        List listV0 = StringsKt.m158056v0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV0) {
            if (!StringsKt.m158041n0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(m157936c((String) it.next())));
        }
        Integer num = (Integer) CollectionsKt.m151100N0(arrayList2);
        int i3 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listV0.size());
        Function1 function1M157935b = m157935b(newIndent);
        int iP = CollectionsKt.m151044p(listV0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listV0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            String str3 = (String) obj2;
            if ((i3 == 0 || i3 == iP) && StringsKt.m158041n0(str3)) {
                str3 = null;
            } else {
                String strV1 = StringsKt.m158077v1(str3, iIntValue);
                if (strV1 != null && (str2 = (String) function1M157935b.invoke(strV1)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i3 = i4;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.m151088B0(arrayList3, new StringBuilder(length), (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : "\n", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : null)).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public static final String m157938e(String str, String newIndent, String marginPrefix) {
        int i3;
        String str2;
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(newIndent, "newIndent");
        Intrinsics.m151744j(marginPrefix, "marginPrefix");
        if (StringsKt.m158041n0(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listV0 = StringsKt.m158056v0(str);
        int length = str.length() + (newIndent.length() * listV0.size());
        Function1 function1M157935b = m157935b(newIndent);
        int iP = CollectionsKt.m151044p(listV0);
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        for (Object obj : listV0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            String str3 = (String) obj;
            String strSubstring = null;
            if ((i4 == 0 || i4 == iP) && StringsKt.m158041n0(str3)) {
                str3 = null;
            } else {
                int length2 = str3.length();
                int i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!CharsKt.m157862c(str3.charAt(i6))) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    int i7 = i3;
                    if (StringsKt.m157970Q(str3, marginPrefix, i3, false, 4, null)) {
                        int length3 = i7 + marginPrefix.length();
                        Intrinsics.m151742h(str3, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str3.substring(length3);
                        Intrinsics.m151743i(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str2 = (String) function1M157935b.invoke(strSubstring)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i4 = i5;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.m151088B0(arrayList, new StringBuilder(length), (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : "\n", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : null)).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static String m157939f(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m157937d(str, "");
    }

    /* JADX INFO: renamed from: g */
    public static final String m157940g(String str, String marginPrefix) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(marginPrefix, "marginPrefix");
        return m157938e(str, "", marginPrefix);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ String m157941h(String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str2 = "|";
        }
        return m157940g(str, str2);
    }
}

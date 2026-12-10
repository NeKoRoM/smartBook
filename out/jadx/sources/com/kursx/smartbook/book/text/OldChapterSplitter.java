package com.kursx.smartbook.book.text;

import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0018j\b\u0012\u0004\u0012\u00020\u0004`\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0018\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/book/text/OldChapterSplitter;", "", "<init>", "()V", "", "part", "", "parts", "", "minimum", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/util/List;I)Z", "s", "c", "(Ljava/lang/String;)I", "previos", "a", "(Ljava/lang/String;)Z", "input", "Lkotlin/Function1;", "", "", "saveDividingCallback", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/ArrayList;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "pattern", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OldChapterSplitter {

    /* JADX INFO: renamed from: a */
    public static final OldChapterSplitter f106022a = new OldChapterSplitter();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Pattern pattern = Pattern.compile("[.…!?][ \\w\n]");

    private OldChapterSplitter() {
    }

    /* JADX INFO: renamed from: a */
    private final boolean m100333a(String previos) {
        String[] strArr = {"mr.", "mrs.", " pattern."};
        for (int i3 = 0; i3 < 3; i3++) {
            if (StringsKt.m157979y(previos, strArr[i3], true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private final int m100334c(String s2) {
        Matcher matcher = pattern.matcher(s2);
        if (matcher.find()) {
            return matcher.start();
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m100335d(String part, List parts, int minimum) {
        if (part.length() == 0) {
            return false;
        }
        int size = parts.size();
        if ((part.length() >= minimum || size <= 0 || (((String) parts.get(size - 1)).length() >= minimum && part.length() >= 2)) && ((size <= 0 || !m100333a((String) parts.get(size - 1))) && (size <= 0 || ((String) parts.get(size - 1)).length() >= minimum))) {
            parts.add(part);
            return true;
        }
        int i3 = size - 1;
        parts.set(i3, parts.get(i3) + (part.length() > 1 ? " " : "") + part);
        return false;
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ boolean m100336e(OldChapterSplitter oldChapterSplitter, String str, List list, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 25;
        }
        return oldChapterSplitter.m100335d(str, list, i3);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m100337b(String input, Function1 saveDividingCallback) {
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(saveDividingCallback, "saveDividingCallback");
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        String strSubstring = input;
        while (true) {
            try {
                int iM100334c = m100334c(strSubstring);
                if (iM100334c == -1) {
                    break;
                }
                int i5 = i4 + iM100334c;
                arrayList.add(Integer.valueOf(i5));
                i4 = i5 + 1;
                strSubstring = strSubstring.substring(iM100334c + 1);
                Intrinsics.m151743i(strSubstring, "substring(...)");
            } catch (IndexOutOfBoundsException e3) {
                LoggerKt.m108355b(e3, CollectionsKt.m151091E0(arrayList, StringUtils.COMMA, null, null, 0, null, null, 62, null));
                return CollectionsKt.m151036h(input);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.isEmpty()) {
            return CollectionsKt.m151036h(input);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            int iIntValue = ((Number) next).intValue();
            int i6 = iIntValue + 1;
            String strSubstring2 = input.substring(i3, i6);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            if (!m100336e(this, StringsKt.m158044o1(strSubstring2).toString(), arrayList3, 0, 4, null) && !arrayList2.isEmpty()) {
                arrayList2.remove(CollectionsKt.m151044p(arrayList2));
            }
            arrayList2.add(Integer.valueOf(iIntValue));
            i3 = i6;
        }
        String strSubstring3 = input.substring(i3);
        Intrinsics.m151743i(strSubstring3, "substring(...)");
        m100336e(this, StringsKt.m158044o1(strSubstring3).toString(), arrayList3, 0, 4, null);
        saveDividingCallback.invoke(arrayList2);
        return arrayList3;
    }
}

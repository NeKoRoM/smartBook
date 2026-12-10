package com.kursx.smartbook.book.text;

import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Splitter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/ChapterSplitter;", "", "<init>", "()V", "", "part", "", "parts", "", "minimum", "", "a", "(Ljava/lang/String;Ljava/util/List;I)Z", "language", "input", "Lkotlin/Function1;", "", "", "saveDividingCallback", "c", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChapterSplitter {

    /* JADX INFO: renamed from: a */
    public static final ChapterSplitter f106017a = new ChapterSplitter();

    private ChapterSplitter() {
    }

    /* JADX INFO: renamed from: a */
    private final boolean m100299a(String part, List parts, int minimum) {
        if (part.length() == 0) {
            return false;
        }
        int size = parts.size();
        if ((part.length() >= minimum || size <= 0 || (((String) parts.get(size - 1)).length() >= minimum && part.length() >= 2)) && (size <= 0 || ((String) parts.get(size - 1)).length() >= minimum)) {
            parts.add(part);
            return true;
        }
        int i3 = size - 1;
        parts.set(i3, parts.get(i3) + (part.length() > 1 ? " " : "") + part);
        return false;
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ boolean m100300b(ChapterSplitter chapterSplitter, String str, List list, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 25;
        }
        return chapterSplitter.m100299a(str, list, i3);
    }

    /* JADX INFO: renamed from: c */
    public final List m100301c(String language, String input, Function1 saveDividingCallback) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(saveDividingCallback, "saveDividingCallback");
        Pattern patternCompile = Pattern.compile(Splitter.INSTANCE.m108506b(language));
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList();
            Intrinsics.m151741g(patternCompile);
            for (String str : StringsKt.m157967N(input, patternCompile, 0, 2, null)) {
                if (m100300b(this, str, arrayList2, 0, 4, null)) {
                    Integer num = (Integer) CollectionsKt.m151095I0(arrayList);
                    int iIntValue = num != null ? num.intValue() : 0;
                    String str2 = (String) CollectionsKt.m151154x0(arrayList2, CollectionsKt.m151044p(arrayList2) - 1);
                    int iK0 = StringsKt.m158035k0(input, str, iIntValue + (str2 != null ? str2.length() : 0), false, 4, null) - 1;
                    if (iK0 > 0) {
                        arrayList.add(Integer.valueOf(iK0));
                    }
                }
            }
            saveDividingCallback.invoke(arrayList);
            return arrayList2;
        } catch (IndexOutOfBoundsException e3) {
            LoggerKt.m108355b(e3, CollectionsKt.m151091E0(arrayList, StringUtils.COMMA, null, null, 0, null, null, 62, null));
            Intrinsics.m151741g(patternCompile);
            return CollectionsKt.m151143r1(StringsKt.m157967N(input, patternCompile, 0, 2, null));
        }
    }
}

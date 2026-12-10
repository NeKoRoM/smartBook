package com.kursx.smartbook.shared;

import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/Splitter;", "", "", "regex", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Splitter {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final String f117990c;

    /* JADX INFO: renamed from: d */
    private static final String f117991d;

    /* JADX INFO: renamed from: e */
    private static final String f117992e;

    /* JADX INFO: renamed from: f */
    private static final String f117993f;

    /* JADX INFO: renamed from: g */
    private static final HashMap f117994g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String regex;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R0\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001ej\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/shared/Splitter$Companion;", "", "<init>", "()V", "", "language", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Ljava/lang/String;)[Ljava/lang/String;", "text", "regex", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "EMPTY_LINE", "Ljava/lang/String;", "LINE_BREAK", "notEndOfSentence", "QUOTAS", "SPACE", "dotPartWithoutQuotas", "dotPartWithQuotas", "endWithQuotas", "endWithoutQuotas", "ENGLISH_SENTENCE", "SENTENCE_END", "SENTENCE", "QUOTAS_SENTENCE", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sentencePattern", "Ljava/util/HashMap;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ String m108504c(Companion companion, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = "";
            }
            return companion.m108506b(str);
        }

        /* JADX INFO: renamed from: a */
        public final String[] m108505a(String language) {
            Intrinsics.m151744j(language, "language");
            return new String[]{"(\n\n|\r\n\r\n)", "(\n|\r\n)", m108506b(language)};
        }

        /* JADX WARN: Code duplicated, block: B:26:0x007f A[PHI: r3
          0x007f: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String) binds: [B:25:0x007d, B:28:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: b */
        public final String m108506b(String language) {
            Intrinsics.m151744j(language, "language");
            String str = (String) Splitter.f117994g.get(language);
            if (str == null) {
                if (Intrinsics.m151739e(language, "zh") || Intrinsics.m151739e(language, "zhtw") || Intrinsics.m151739e(language, "ja") || Intrinsics.m151739e(language, "ko")) {
                    str = "(?<=[….!?。！？])";
                } else if (Intrinsics.m151739e(language, "ar")) {
                    str = "(?<=[….!?؟])";
                } else if (Intrinsics.m151739e(language, "hi")) {
                    str = "(?<=[….!?।])";
                } else if (Intrinsics.m151739e(language, "en") && new Regex(Splitter.f117993f).m157915n("Test. Test", 0).size() == 2) {
                    str = Splitter.f117993f;
                } else {
                    String str2 = "(?<=[….!?][\"”»])|(?<=[….!?])[\\s\\n]";
                    if (new Regex("(?<=[….!?][\"”»])|(?<=[….!?])[\\s\\n]").m157915n("test. test", 0).size() == 2) {
                        str = str2;
                    } else {
                        str2 = "(?<=[….!?])[\\s\\n]";
                        if (new Regex("(?<=[….!?])[\\s\\n]").m157915n("test. test", 0).size() == 2) {
                            str = str2;
                        } else {
                            str = "(?<=[….!?])";
                        }
                    }
                }
                Splitter.f117994g.put(language, str);
            }
            return str;
        }

        /* JADX INFO: renamed from: d */
        public final List m108507d(String text, String regex) {
            List listM157915n;
            Intrinsics.m151744j(regex, "regex");
            if (text == null || (listM157915n = new Regex(regex).m157915n(text, 0)) == null) {
                return CollectionsKt.m151042n();
            }
            List list = listM157915n;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.m158044o1((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }
    }

    static {
        List<String> listQ = CollectionsKt.m151045q("mr", "mrs", "ms", "st", "jr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listQ, 10));
        for (String str : listQ) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            arrayList.add(CollectionsKt.m151045q(str, upperCase, StringExtensionsKt.m108767f(str)));
        }
        List<String> listA = CollectionsKt.m151054A(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listA, 10));
        for (String str2 : listA) {
            arrayList2.add(CollectionsKt.m151045q(" " + str2, "^" + str2));
        }
        String strE0 = CollectionsKt.m151091E0(CollectionsKt.m151107U0(CollectionsKt.m151054A(arrayList2), "\\d"), "|", "(?<!", ")", 0, null, null, 56, null);
        f117990c = strE0;
        String str3 = "(?<=" + strE0 + "\\.(?![….\"”»]))[\\s\\n]";
        f117991d = str3;
        String str4 = "(?<=" + strE0 + "\\.[\"”»])[\\s\\n]";
        f117992e = str4;
        f117993f = str4 + "|" + str3 + "|(?<=[!?][\"”»])|(?<=[!?](?![\"”»…!?]))";
        f117994g = new HashMap();
    }

    public Splitter(String regex) {
        Intrinsics.m151744j(regex, "regex");
        this.regex = regex;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }
}

package com.kursx.smartbook.shared.extensions;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.shared.Animator;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.Util;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\u0012*\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0012*\u00020\r¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u0015\u0010\u0018\u001a\u00020\u0017*\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a6\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\b*\u00020\u001a2\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0002\b\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001aI\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\b*\u00020\u001a2'\u0010\u001d\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0 ¢\u0006\u0002\b\u001cH\u0086@¢\u0006\u0004\b#\u0010$\u001a\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010&\u001a'\u0010+\u001a\u0004\u0018\u00010\u000f*\u00020'2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b+\u0010,\u001a+\u00100\u001a\u00020\u000f*\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b0\u00101\u001a\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104\u001a\r\u00105\u001a\u000202¢\u0006\u0004\b5\u00104¨\u00066"}, m150671d2 = {"", "Ljava/io/File;", "", "l", "([Ljava/io/File;)Ljava/util/List;", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Iterable;)Ljava/util/List;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Ljava/util/ArrayList;", C13832nb.f102296q, "(Ljava/util/Collection;)Ljava/util/ArrayList;", "Ljava/util/Date;", "date", "", "a", "(Ljava/util/Date;Ljava/util/Date;)I", "", "c", "(Ljava/util/Date;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "", "j", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V", "Landroid/database/Cursor;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroid/database/Cursor;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "m", "(Landroid/database/Cursor;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()Ljava/lang/String;", "Lcom/kursx/smartbook/common/StringUtil;", "Landroid/content/res/Resources;", "resources", "partOfSpeech", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/common/StringUtil;Landroid/content/res/Resources;Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/content/Context;", "context", "text", "f", "(Lcom/kursx/smartbook/common/StringUtil;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I", "", "h", "()Z", "g", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final int m108729a(Date date, Date date2) {
        Intrinsics.m151744j(date, "<this>");
        Intrinsics.m151744j(date2, "date");
        return (int) TimeUnit.DAYS.convert(Math.abs(date.getTime() - date2.getTime()), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: b */
    private static final Integer m108730b(StringUtil stringUtil, Resources resources, String str) {
        if (str != null && str.length() != 0) {
            String[] stringArray = resources.getStringArray(R.array.f117415d);
            Intrinsics.m151743i(stringArray, "getStringArray(...)");
            List<String> listY1 = ArraysKt.m151013y1(stringArray);
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listY1, 10));
            for (String str2 : listY1) {
                Intrinsics.m151741g(str2);
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            String lowerCase2 = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
            int iIndexOf = arrayList.indexOf(lowerCase2);
            if (iIndexOf > 0) {
                return Integer.valueOf(iIndexOf);
            }
            int i3 = 0;
            for (Object obj : arrayList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                Locale locale = Locale.ROOT;
                String lowerCase3 = str.toLowerCase(locale);
                Intrinsics.m151743i(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((String) obj).toLowerCase(locale);
                Intrinsics.m151743i(lowerCase4, "toLowerCase(...)");
                if (StringsKt.m158007W(lowerCase3, lowerCase4, false, 2, null)) {
                    return Integer.valueOf(i3);
                }
                i3 = i4;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m108731c(Date date) {
        Intrinsics.m151744j(date, "<this>");
        String str = DateTime.f117260a.m108205e().format(date);
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: d */
    public static final String m108732d(Date date) {
        Intrinsics.m151744j(date, "<this>");
        String str = DateTime.f117260a.m108207g().format(date);
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static final String m108733e() {
        FileSystemStateManager.Companion companion = FileSystemStateManager.INSTANCE;
        return companion.m108289b() + companion.m108289b().length() + KeyValue.INSTANCE.m104926z() + IFonts.INSTANCE.m108304a() + Animator.f117235a.m108174g() + TTS.INSTANCE.m108545a() + Util.f118038a.m108589d() + "y";
    }

    /* JADX INFO: renamed from: f */
    public static final int m108734f(StringUtil stringUtil, Context context, String text, String str) {
        Intrinsics.m151744j(stringUtil, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(text, "text");
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        Integer numM108730b = m108730b(stringUtil, resources, str);
        if (numM108730b != null) {
            return numM108730b.intValue();
        }
        for (Locale locale : StringUtil.f107087a.m101066i(context)) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(locale);
            Resources resources2 = context.createConfigurationContext(configuration).getResources();
            Intrinsics.m151743i(resources2, "getResources(...)");
            Integer numM108730b2 = m108730b(stringUtil, resources2, str);
            if (numM108730b2 != null) {
                return numM108730b2.intValue();
            }
        }
        return StringUtil.f107087a.m101065h(text) ? 13 : 0;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m108735g() {
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m108736h() {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final List m108737i(Cursor cursor, Function1 block) {
        Intrinsics.m151744j(cursor, "<this>");
        Intrinsics.m151744j(block, "block");
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                arrayList.add(block.invoke(cursor));
            } while (cursor.moveToNext());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static final void m108738j(RecyclerView.Adapter adapter) {
        Intrinsics.m151744j(adapter, "<this>");
        adapter.notifyItemInserted(adapter.getItemCount() - 1);
    }

    /* JADX INFO: renamed from: k */
    public static final List m108739k(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        return CollectionsKt.m151116d1(iterable, new Comparator() { // from class: com.kursx.smartbook.shared.extensions.ExtensionsKt$sortedChaptersFiles$$inlined$sortedBy$2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                String name = ((File) obj).getName();
                Intrinsics.m151743i(name, "getName(...)");
                Integer numN = StringsKt.m157950n(StringsKt.m158032i1(name, "#", null, 2, null));
                String name2 = ((File) obj2).getName();
                Intrinsics.m151743i(name2, "getName(...)");
                return ComparisonsKt.m151394d(numN, StringsKt.m157950n(StringsKt.m158032i1(name2, "#", null, 2, null)));
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static final List m108740l(File[] fileArr) {
        Intrinsics.m151744j(fileArr, "<this>");
        return ArraysKt.m150985k1(fileArr, new Comparator() { // from class: com.kursx.smartbook.shared.extensions.ExtensionsKt$sortedChaptersFiles$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                String name = ((File) obj).getName();
                Intrinsics.m151743i(name, "getName(...)");
                Integer numN = StringsKt.m157950n(StringsKt.m158032i1(name, "#", null, 2, null));
                String name2 = ((File) obj2).getName();
                Intrinsics.m151743i(name2, "getName(...)");
                return ComparisonsKt.m151394d(numN, StringsKt.m157950n(StringsKt.m158032i1(name2, "#", null, 2, null)));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0064 -> B:21:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: m */
    public static final java.lang.Object m108741m(android.database.Cursor r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.kursx.smartbook.shared.extensions.ExtensionsKt$suspendMap$1
            if (r0 == 0) goto L13
            r0 = r8
            com.kursx.smartbook.shared.extensions.ExtensionsKt$suspendMap$1 r0 = (com.kursx.smartbook.shared.extensions.ExtensionsKt$suspendMap$1) r0
            int r1 = r0.f118137q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f118137q = r1
            goto L18
        L13:
            com.kursx.smartbook.shared.extensions.ExtensionsKt$suspendMap$1 r0 = new com.kursx.smartbook.shared.extensions.ExtensionsKt$suspendMap$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f118136p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f118137q
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r6 = r0.f118135o
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r0.f118134n
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r2 = r0.f118133m
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r4 = r0.f118132l
            android.database.Cursor r4 = (android.database.Cursor) r4
            kotlin.ResultKt.m150695b(r8)
            goto L69
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.m150695b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            boolean r2 = r6.moveToFirst()
            if (r2 == 0) goto L78
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L53:
            r0.f118132l = r7
            r0.f118133m = r8
            r0.f118134n = r6
            r0.f118135o = r6
            r0.f118137q = r3
            java.lang.Object r2 = r8.invoke(r7, r0)
            if (r2 != r1) goto L64
            return r1
        L64:
            r4 = r7
            r7 = r6
            r5 = r2
            r2 = r8
            r8 = r5
        L69:
            r6.add(r8)
            boolean r6 = r4.moveToNext()
            if (r6 != 0) goto L74
            r8 = r7
            goto L78
        L74:
            r6 = r7
            r8 = r2
            r7 = r4
            goto L53
        L78:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.shared.extensions.ExtensionsKt.m108741m(android.database.Cursor, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: n */
    public static final ArrayList m108742n(Collection collection) {
        Intrinsics.m151744j(collection, "<this>");
        return collection instanceof ArrayList ? (ArrayList) collection : new ArrayList(collection);
    }
}

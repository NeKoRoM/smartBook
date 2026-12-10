package com.kursx.smartbook.translation.handler;

import android.content.Context;
import android.net.Uri;
import com.json.C14170v8;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.google.GoogleWordResponse;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.translation.context.ContextItem;
import com.kursx.smartbook.translation.handler.GoogleWordResponseHandler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u001b¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/translation/handler/GoogleWordResponseHandler;", "Lcom/kursx/smartbook/translation/handler/WordResponseHandler;", "<init>", "()V", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Landroid/content/Context;", "context", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/translation/GenController$Gender;", "Lkotlin/collections/ArrayList;", "j", "(Lcom/kursx/smartbook/server/ServerTranslation;Landroid/content/Context;)Ljava/util/ArrayList;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "text", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "", "Lcom/kursx/smartbook/translation/context/ContextItem;", "c", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/util/List;", "a", "(Lcom/kursx/smartbook/server/ServerTranslation;)Ljava/lang/String;", "excludedWords", "f", "(Lcom/kursx/smartbook/server/ServerTranslation;Ljava/util/List;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleWordResponseHandler extends WordResponseHandler {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final CharSequence m110463k(List it) {
        Intrinsics.m151744j(it, "it");
        return StringExtensionsKt.m108767f(CollectionsKt.m151091E0(it, ", ", null, null, 0, null, null, 62, null));
    }

    @Override // com.kursx.smartbook.translation.handler.WordResponseHandler, com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: a */
    public String mo110456a(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.google.GoogleWordResponse");
        GoogleWordResponse googleWordResponse = (GoogleWordResponse) translationResponseM106111b;
        if (googleWordResponse.getSimilar().size() == 1 && StringsKt.m157995O0((CharSequence) CollectionsKt.m151148u0(googleWordResponse.getSimilar()), new String[]{" "}, false, 0, 6, null).size() == 1) {
            return (String) CollectionsKt.m151148u0(googleWordResponse.getSimilar());
        }
        return null;
    }

    @Override // com.kursx.smartbook.translation.handler.WordResponseHandler, com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: b */
    public String mo110457b(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.google.GoogleWordResponse");
        String transcription = ((GoogleWordResponse) translationResponseM106111b).getTranscription();
        if (transcription == null) {
            return null;
        }
        return C14170v8.i.f104246d + transcription + C14170v8.i.f104248e;
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: c */
    public List mo110458c(ServerTranslation serverTranslation) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.google.GoogleWordResponse");
        List examples = ((GoogleWordResponse) translationResponseM106111b).getExamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(examples, 10));
        Iterator it = examples.iterator();
        while (it.hasNext()) {
            arrayList.add(new ContextItem((String) it.next(), "", false, 4, null));
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: d */
    public void mo110459d(Context context, Direction direction, String text, LanguageStorage languageStorage) throws UnsupportedEncodingException {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        String strEncode = URLEncoder.encode(text, C16907C.UTF8_NAME);
        Util.m108585l(Util.f118038a, context, Uri.parse("https://translate.google.com/?hl=" + context.getString(R.string.f117907x2) + "&sl=" + direction.getFrom() + "&tl=" + direction.getTo() + "&text=" + strEncode + "&op=translate"), null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    @Override // com.kursx.smartbook.translation.handler.WordResponseHandler, com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: f */
    public String mo110461f(ServerTranslation serverTranslation, List excludedWords) {
        List listMo106150a;
        String strE0;
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(excludedWords, "excludedWords");
        TranslationResponse translationResponseM106111b = serverTranslation.m106111b();
        Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.server.google.GoogleWordResponse");
        boolean z2 = false;
        int size = 0;
        for (GoogleWordResponse.GoogleWordTranslation googleWordTranslation : ((GoogleWordResponse) translationResponseM106111b).getTranslations()) {
            if (StringsKt.m157954A(googleWordTranslation.getWord(), serverTranslation.getText(), true)) {
                size += googleWordTranslation.getVariants().size();
            } else {
                z2 = true;
            }
        }
        HashSet hashSet = new HashSet(excludedWords);
        if (!z2 || size <= 1) {
            TranslationResponse translationResponseM106111b2 = serverTranslation.m106111b();
            listMo106150a = translationResponseM106111b2 != null ? translationResponseM106111b2.mo106150a() : null;
        } else {
            TranslationResponse translationResponseM106111b3 = serverTranslation.m106111b();
            Intrinsics.m151742h(translationResponseM106111b3, "null cannot be cast to non-null type com.kursx.smartbook.server.google.GoogleWordResponse");
            List translations = ((GoogleWordResponse) translationResponseM106111b3).getTranslations();
            ArrayList arrayList = new ArrayList();
            for (Object obj : translations) {
                if (StringsKt.m157954A(((GoogleWordResponse.GoogleWordTranslation) obj).getWord(), serverTranslation.getText(), true)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List listD1 = CollectionsKt.m151116d1(((GoogleWordResponse.GoogleWordTranslation) it.next()).getVariants(), new Comparator() { // from class: com.kursx.smartbook.translation.handler.GoogleWordResponseHandler$shortTranslation$lambda$7$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        Integer frequency = ((GoogleWordResponse.Variant) obj3).getFrequency();
                        Integer numValueOf = Integer.valueOf(frequency != null ? frequency.intValue() : 0);
                        Integer frequency2 = ((GoogleWordResponse.Variant) obj2).getFrequency();
                        return ComparisonsKt.m151394d(numValueOf, Integer.valueOf(frequency2 != null ? frequency2.intValue() : 0));
                    }
                });
                ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listD1, 10));
                Iterator it2 = listD1.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((GoogleWordResponse.Variant) it2.next()).getTranslation());
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (!hashSet.contains((String) obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                hashSet.addAll(arrayList4);
                arrayList2.add(ExtensionsKt.m108742n(arrayList4));
            }
            listMo106150a = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (!((ArrayList) obj3).isEmpty()) {
                    listMo106150a.add(obj3);
                }
            }
        }
        if (listMo106150a == null) {
            return null;
        }
        List<??> list = listMo106150a;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (?? U0 : list) {
            if (U0.size() > 10) {
                U0 = CollectionsKt.m151107U0(CollectionsKt.m151119f1(U0, 10), "…");
            }
            arrayList5.add(U0);
        }
        ArrayList arrayList6 = arrayList5.isEmpty() ? null : arrayList5;
        if (arrayList6 == null || (strE0 = CollectionsKt.m151091E0(arrayList6, ". ", null, null, 0, null, new Function1() { // from class: f1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return GoogleWordResponseHandler.m110463k((List) obj4);
            }
        }, 30, null)) == null) {
            return null;
        }
        return StringsKt.m157963J(strE0, "….", "…", false, 4, null);
    }

    @Override // com.kursx.smartbook.translation.handler.WordResponseHandler, com.kursx.smartbook.translation.handler.TranslationResponseHandler
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ArrayList mo110460e(ServerTranslation serverTranslation, Context context) {
        Intrinsics.m151744j(serverTranslation, "serverTranslation");
        Intrinsics.m151744j(context, "context");
        return new ArrayList();
    }
}

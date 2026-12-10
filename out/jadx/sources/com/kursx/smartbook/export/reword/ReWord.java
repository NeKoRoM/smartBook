package com.kursx.smartbook.export.reword;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.json.C12918ad;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.export.Export;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b&\u0010%J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010%R#\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\b0\u00101¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/ReWord;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/kursx/smartbook/db/model/EnWord;", "words", "Lkotlin/Function1;", "", "", "resultHandler", "Ljava/io/File;", "m", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/io/File;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "e", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/prefs/Preferences;Ljava/util/List;)V", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "", "c", "(Ljava/lang/String;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/StringResource;)Z", "l", "(Landroid/content/Context;)Z", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "g", "(Lcom/kursx/smartbook/db/dao/WordsDao;)Ljava/lang/String;", C12918ad.f95477p, "h", "(Ljava/lang/String;)Ljava/lang/String;", "j", "input", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/Map;", "map", "Ljava/util/List;", "i", "()Ljava/util/List;", "apps", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReWord {

    /* JADX INFO: renamed from: a */
    public static final ReWord f109353a = new ReWord();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Map map;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final List apps;

    static {
        Map mapO = MapsKt.m151210o(TuplesKt.m150704a("ru", "ru.poas.learn.russian.language.words.vocabulary"), TuplesKt.m150704a("pt", "ru.poas.learn.portuguese.language.words.vocabulary"), TuplesKt.m150704a("pt_br", "ru.poas.learn.portuguese.language.words.vocabulary"), TuplesKt.m150704a(TtmlNode.TAG_BR, "ru.poas.learn.portuguese.language.words.vocabulary"), TuplesKt.m150704a("nl", "ru.poas.learn.dutch.language.words.vocabulary"), TuplesKt.m150704a("cs", "ru.poas.czechwords"), TuplesKt.m150704a("en", "ru.poas.englishwords"), TuplesKt.m150704a(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "ru.poas.words_de_ru"), TuplesKt.m150704a("es", "ru.poas.spanishwords"), TuplesKt.m150704a("fi", "ru.poas.finnishwords"), TuplesKt.m150704a("fr", "ru.poas.frenchwords"), TuplesKt.m150704a("it", "ru.poas.italianwords"), TuplesKt.m150704a("ko", "ru.poas.koreanwords"), TuplesKt.m150704a("pl", "ru.poas.polishwords"), TuplesKt.m150704a("tr", "ru.poas.turkishwords"), TuplesKt.m150704a("zh", "ru.poas.chinesewords"), TuplesKt.m150704a("zhtw", "ru.poas.chinesewords"), TuplesKt.m150704a("ja", "ru.poas.learn.japanese.jlpt.katakana.kana.hiragana.kanji.romaji"));
        map = mapO;
        apps = CollectionsKt.m151130l0(mapO.values());
    }

    private ReWord() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m102741f(FragmentActivity fragmentActivity, Result result) throws Throwable {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            File file = (File) value;
            try {
                Intent intent = new Intent("ru.poas.reword.intent.action.IMPORT_CSV", FileExtensionsKt.m101104a(file, fragmentActivity));
                intent.addFlags(268468225);
                fragmentActivity.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Export.f109164a.m102646g(file, fragmentActivity);
            }
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e == null) {
            return Unit.f175455a;
        }
        throw thM150688e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final File m102742m(Context context, List words, Function1 resultHandler) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        for (Iterator it = words.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            EnWord enWord = (EnWord) next;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (PairWord pairWord : enWord.getWordPairs()) {
                arrayList.add(pairWord.getRussian().getWord());
                if (pairWord.getContext().length() > 0) {
                    arrayList2.add(pairWord.getContext());
                }
            }
            sb.append(Export.f109164a.m102645e(Word.TAGS_SPLITTER, enWord.getWord(), enWord.getTranscription(), CollectionsKt.m151091E0(arrayList, ", ", null, null, 0, null, null, 62, null), CollectionsKt.m151091E0(arrayList2, ", ", null, null, 0, null, null, 62, null), ""));
            sb.append("\n");
            resultHandler.invoke(Integer.valueOf((i3 * 100) / words.size()));
            i3 = i4;
        }
        return Files.m108807j(Files.f118226a, sb, "smart-book.csv", context, null, 8, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m102743c(String app2, Preferences prefs, StringResource stringResource) {
        String[] strArr;
        Intrinsics.m151744j(app2, "app");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(stringResource, "stringResource");
        if (Intrinsics.m151739e(app2, "ru.poas.learn.portuguese.language.words.vocabulary") || Intrinsics.m151739e(app2, "ru.poas.learn.dutch.language.words.vocabulary") || Intrinsics.m151739e(app2, "ru.poas.czechwords") || Intrinsics.m151739e(app2, "ru.poas.words_de_ru") || Intrinsics.m151739e(app2, "ru.poas.spanishwords") || Intrinsics.m151739e(app2, "ru.poas.finnishwords") || Intrinsics.m151739e(app2, "ru.poas.frenchwords") || Intrinsics.m151739e(app2, "ru.poas.italianwords") || Intrinsics.m151739e(app2, "ru.poas.koreanwords") || Intrinsics.m151739e(app2, "ru.poas.polishwords") || Intrinsics.m151739e(app2, "ru.poas.turkishwords") || Intrinsics.m151739e(app2, "ru.poas.chinesewords") || Intrinsics.m151739e(app2, "ru.poas.learn.japanese.jlpt.katakana.kana.hiragana.kanji.romaji")) {
            strArr = new String[]{"ru", "en"};
        } else if (Intrinsics.m151739e(app2, "ru.poas.learn.russian.language.words.vocabulary")) {
            strArr = new String[]{DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "en", "fr"};
        } else if (Intrinsics.m151739e(app2, "ru.poas.englishwords")) {
            strArr = new String[]{"ru", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "es", "fr", "it", "tr", "uk", "ko", "zh", "ja"};
        } else {
            if (!Intrinsics.m151739e(app2, stringResource.invoke(R.string.f117464A4, new Object[0]))) {
                return true;
            }
            strArr = new String[]{"ru", "uk", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR};
        }
        return ArraysKt.m150978h0(strArr, prefs.m104959v()) || ArraysKt.m150978h0(strArr, stringResource.invoke(R.string.f117907x2, new Object[0]));
    }

    /* JADX INFO: renamed from: d */
    public final String m102744d(String input) {
        ReWordNativeLanguage reWordNativeLanguage;
        String code3;
        Intrinsics.m151744j(input, "input");
        ReWordNativeLanguage[] reWordNativeLanguageArrValues = ReWordNativeLanguage.values();
        int length = reWordNativeLanguageArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                reWordNativeLanguage = null;
                break;
            }
            reWordNativeLanguage = reWordNativeLanguageArrValues[i3];
            if (Intrinsics.m151739e(reWordNativeLanguage.getLanguage(), input)) {
                break;
            }
            i3++;
        }
        return (reWordNativeLanguage == null || (code3 = reWordNativeLanguage.getCode3()) == null) ? "eng" : code3;
    }

    /* JADX INFO: renamed from: e */
    public final void m102745e(final FragmentActivity activity, Preferences prefs, List words) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(words, "words");
        if (m102751l(activity)) {
            ActivityExtensionsKt.m108695b(activity, new ReWord$export$1(activity, words, null), new Function1() { // from class: com.kursx.smartbook.export.reword.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReWord.m102741f(activity, (Result) obj);
                }
            }, true);
        } else {
            RewordPromoDialogFragment.INSTANCE.m102792a(activity, prefs, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m102746g(WordsDao wordsDao) {
        String strM102747h;
        Intrinsics.m151744j(wordsDao, "wordsDao");
        String strMo101488o = wordsDao.getLastLanguage();
        return (strMo101488o == null || (strM102747h = f109353a.m102747h(strMo101488o)) == null) ? "ru.poas.englishwords" : strM102747h;
    }

    /* JADX INFO: renamed from: h */
    public final String m102747h(String lang) {
        Intrinsics.m151744j(lang, "lang");
        return (String) map.get(lang);
    }

    /* JADX INFO: renamed from: i */
    public final List m102748i() {
        return apps;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public final String m102749j(String app2) {
        Intrinsics.m151744j(app2, "app");
        switch (app2) {
            case "ru.poas.learn.portuguese.language.words.vocabulary":
                return "pt";
            case "ru.poas.koreanwords":
                return "ko";
            case "ru.poas.chinesewords":
                return "zh";
            case "ru.poas.finnishwords":
                return "fi";
            case "ru.poas.words_de_ru":
                return DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
            case "ru.poas.englishwords":
                return "en";
            case "ru.poas.learn.japanese.jlpt.katakana.kana.hiragana.kanji.romaji":
                return "ja";
            case "ru.poas.spanishwords":
                return "es";
            case "ru.poas.learn.russian.language.words.vocabulary":
                return "ru";
            case "ru.poas.czechwords":
                return "cs";
            case "ru.poas.italianwords":
                return "it";
            case "ru.poas.frenchwords":
                return "fr";
            case "ru.poas.learn.dutch.language.words.vocabulary":
                return "nl";
            case "ru.poas.turkishwords":
                return "tr";
            case "ru.poas.polishwords":
                return "pl";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Map m102750k() {
        return map;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m102751l(Context context) {
        Intrinsics.m151744j(context, "context");
        for (String str : apps) {
            if (Util.f118038a.m108593h(context, str, "content://" + str + ".info/app_version")) {
                return true;
            }
        }
        return false;
    }
}

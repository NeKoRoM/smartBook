package com.kursx.smartbook.common;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C12918ad;
import com.json.C13474fc;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001dJ-\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0015j\b\u0012\u0004\u0012\u00020\u0004`\u00172\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J1\u0010&\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020$0#¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u001dJ\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0006¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0006¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b0\u0010.R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b2\u0010.R\u0017\u00108\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b9\u0010.¨\u0006;"}, m150671d2 = {"Lcom/kursx/smartbook/common/StringUtil;", "", "<init>", "()V", "", C13474fc.c.f100190b, CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "Ljava/util/Locale;", "i", "(Landroid/content/Context;)Ljava/util/List;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "list", "divider", "c", "(Ljava/util/Collection;Ljava/lang/String;)Ljava/lang/String;", "path", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "j", "(Ljava/lang/String;)Ljava/util/ArrayList;", "text", "", "h", "(Ljava/lang/String;)Z", "g", C12918ad.f95477p, "input", "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;", "Lkotlin/Function1;", "", "foundPartCallBack", "m", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "", "[Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()[Ljava/lang/String;", "hieroglyphLanguages", "getReplacers", "replacers", "getReplacers_", "replacers_", "Lkotlin/text/Regex;", "e", "Lkotlin/text/Regex;", "()Lkotlin/text/Regex;", "NOT_WORD_PATTERN", "getDelemiters", "delemiters", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringUtil {

    /* JADX INFO: renamed from: a */
    public static final StringUtil f107087a = new StringUtil();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String[] hieroglyphLanguages = {"zh", "zhtw", "ko", "ja"};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final String[] replacers = {"•", "$", "'", "‘", "’", "?", "+", "'", "#", "...", "(", ")", "«", "»", "\"", C14170v8.i.f104246d, C14170v8.i.f104248e, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, C14170v8.i.f104244c, "!", "~", ">", "<", "*", Word.TAGS_SPLITTER, "\\"};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final String[] replacers_ = {" ", "—", "\u3000", "–", "-", StringUtils.COMMA, " ", StringUtils.PROCESS_POSTFIX_DELIMITER, "__", ".", "\n"};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Regex NOT_WORD_PATTERN = new Regex("^.*(([\\s\\[\\].,!?<>+*=:;#$©@№\"”“&%)(»«…|\\\\{}^♦•~°]+)|([—\\d.,]+)).*$");

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final String[] delemiters = {" ", ".", StringUtils.COMMA};

    private StringUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m101058n(ArrayList arrayList, String word) {
        Intrinsics.m151744j(word, "word");
        arrayList.add(word);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public final String m101059b() {
        return "a";
    }

    /* JADX INFO: renamed from: c */
    public final String m101060c(Collection list, String divider) {
        Intrinsics.m151744j(list, "list");
        Intrinsics.m151744j(divider, "divider");
        return CollectionsKt.m151091E0(list, divider, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public final String[] m101061d() {
        return hieroglyphLanguages;
    }

    /* JADX INFO: renamed from: e */
    public final Regex m101062e() {
        return NOT_WORD_PATTERN;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m101063f(String fileName) {
        Intrinsics.m151744j(fileName, "fileName");
        return ArraysKt.m150978h0(new String[]{"112263", "charlie_and_the_chocolate_factory", "guns_of_avalon", "me_before_you", "the_queens_gambit", "airport", "dune", "harry_potter_and_the_deathly_hallows", "new_moon", "sign_of_the_nicorn", "the_voyage_of_the_‘dawn_treader", "altered_carbon", "eat_pray_love", "harry_potter_and_the_half_blood_prince", "paper_towns", "the_da_vinci_code", "the_wolf_of_wall_street", "atlas_shrugged", "eclipse", "harry_potter_and_the_order_of_the_phoenix", "pet_sematary", "thirteen_reasons_why", "breakfast_at_tiffanys", "good_omens", "howls_moving_castle", "rich_dad_poor_dad", "the_magicians_nephew", "drei_kameraden"}, StringsKt.m158040m1(fileName, ".", null, 2, null));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m101064g(String text) {
        Intrinsics.m151744j(text, "text");
        int size = StringsKt.m157995O0(text, new String[]{" "}, false, 0, 6, null).size();
        return 2 <= size && size < 6;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m101065h(String text) {
        Intrinsics.m151744j(text, "text");
        return StringExtensions_androidKt.m101054a(text);
    }

    /* JADX INFO: renamed from: i */
    public final List m101066i(Context context) {
        Object next;
        Intrinsics.m151744j(context, "context");
        List listQ = CollectionsKt.m151045q("be", "bg", "en", "fr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "iw", "it", "pl", "pt", "ru", "es", "tr", "uk", "zh", "ar", "hi");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(new Locale((String) it.next()));
        }
        List listR1 = CollectionsKt.m151143r1(arrayList);
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList locales = new Configuration(context.getResources().getConfiguration()).getLocales();
            int size = locales.size();
            for (int i3 = 0; i3 < size; i3++) {
                Locale locale = locales.get(i3);
                Iterator it2 = listR1.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.m151739e(((Locale) next).getLanguage(), locale.getLanguage()));
                if (next == null) {
                    Intrinsics.m151741g(locale);
                    listR1.add(locale);
                }
            }
        }
        return listR1;
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList m101067j(String path) {
        Intrinsics.m151744j(path, "path");
        List listM157915n = new Regex(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH).m157915n(path, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM157915n.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            } catch (Exception e3) {
                Expects_androidKt.m101040b(e3, "path: " + path);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final String m101068k(String fileName) {
        Intrinsics.m151744j(fileName, "fileName");
        String lowerCase = fileName.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        String strJ = lowerCase;
        for (String str : replacers) {
            strJ = StringsKt.m157963J(strJ, str, "", false, 4, null);
        }
        String strJ2 = strJ;
        for (String str2 : replacers_) {
            strJ2 = StringsKt.m157963J(strJ2, str2, "_", false, 4, null);
        }
        String lowerCase2 = strJ2.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
        String string = StringsKt.m158044o1(StringsKt.m157963J(StringsKt.m157963J(lowerCase2, " ", "_", false, 4, null), "'", "", false, 4, null)).toString();
        String strSubstring = string.substring(0, Math.min(string.length(), 100));
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m101069l(String lang, String input) {
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(input, "input");
        final ArrayList arrayList = new ArrayList();
        StringExtensions_androidKt.m101056c(lang, input, new Function1() { // from class: h0.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StringUtil.m101058n(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final void m101070m(String lang, String input, Function1 foundPartCallBack) {
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(foundPartCallBack, "foundPartCallBack");
        StringExtensions_androidKt.m101056c(lang, input, foundPartCallBack);
    }
}

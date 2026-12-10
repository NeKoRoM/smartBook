package com.kursx.smartbook.onboarding;

import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.EncrData;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.entities.Region;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001af\u0010\u0010\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"", "", "languages", "Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lkotlin/Function1;", "", "sendDataToServer", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/EncrData;", "encrData", "", "migrationVersion", "Lkotlin/Function0;", "saveAll", "c", "(Ljava/util/List;Lcom/kursx/smartbook/common/Analytics;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/EncrData;ILkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prefs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/common/EncrData;Lcom/kursx/smartbook/prefs/Preferences;ILkotlin/jvm/functions/Function0;)V", "interfaceLang", "Lcom/kursx/smartbook/common/RegionManager;", "regionManager", "Lcom/kursx/smartbook/strings/LanguageString;", "languageStorage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/RegionManager;Lcom/kursx/smartbook/strings/LanguageString;)V", "onboarding_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SharedMethods_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m104603b(EncrData encrData, Preferences preferences, int i3, Function0 function0) {
        if (encrData.mo101037a().length() == 0) {
            encrData.mo101038b(DateTime.f117260a.m108212m());
        }
        SBKey.INSTALL_DATE install_date = SBKey.INSTALL_DATE.f112606c;
        if (!preferences.mo104940a(install_date)) {
            preferences.m104931C(install_date, DateTime.f117260a.m108212m());
        }
        preferences.m104929A(SBKey.MIGRATION.f112616c, i3);
        function0.invoke();
    }

    /* JADX INFO: renamed from: c */
    public static final Object m104604c(List list, Analytics analytics, Function1 function1, Preferences preferences, EncrData encrData, int i3, Function0 function0, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new SharedMethods_androidKt$initData$2(list, analytics, function1, preferences, encrData, i3, function0, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public static final void m104605d(String interfaceLang, Preferences prefs, RegionManager regionManager, LanguageString languageStorage) {
        Intrinsics.m151744j(interfaceLang, "interfaceLang");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        SBKey.TO_LANGUAGE_NAME to_language_name = SBKey.TO_LANGUAGE_NAME.f112726c;
        if (prefs.m104958u(to_language_name) == null) {
            if (ArraysKt.m150978h0(new String[]{"bg", "fr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "iw", "it", "pl", "pt", "es", "tr", "uk", "zh", "ar", "hi"}, interfaceLang)) {
                prefs.m104931C(to_language_name, interfaceLang);
                return;
            }
            if (ArraysKt.m150978h0(new Region[]{Region.Russia, Region.Belarus}, regionManager.mo101050a())) {
                prefs.m104931C(to_language_name, "ru");
                return;
            }
            String language = Locale.getDefault().getLanguage();
            Intrinsics.m151743i(language, "getLanguage(...)");
            String lowerCase = language.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (languageStorage.getKeys().contains(lowerCase)) {
                prefs.m104931C(to_language_name, lowerCase);
            }
        }
    }
}

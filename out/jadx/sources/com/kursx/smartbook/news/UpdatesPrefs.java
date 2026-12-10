package com.kursx.smartbook.news;

import android.content.Context;
import android.content.SharedPreferences;
import com.json.C14170v8;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00120\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0004\b!\u0010\u001eJ\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0004\b\"\u0010\u001eJ\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0004\b#\u0010\u001eJ\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0004\b$\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010*R\u001c\u0010.\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010-R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00100¨\u00062"}, m150671d2 = {"Lcom/kursx/smartbook/news/UpdatesPrefs;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/common/PreferredLanguage;", "preferredLanguage", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/common/PreferredLanguage;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/db/dao/BooksDao;Lkotlinx/serialization/json/Json;)V", "", C14170v8.h.f104159W, "", "c", "(Ljava/lang/String;)V", "", "a", "(Ljava/lang/String;)Z", "", "Lkotlin/Pair;", "Lcom/kursx/smartbook/news/InnovationItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "h", "f", "e", "g", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "Lcom/kursx/smartbook/common/PreferredLanguage;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "Lkotlinx/serialization/json/Json;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "preferences", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "dates", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UpdatesPrefs {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PreferredLanguage preferredLanguage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SharedPreferences preferences;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final HashMap dates;

    /* JADX WARN: Code duplicated, block: B:6:0x0073  */
    public UpdatesPrefs(Context context, FirebaseRemoteConfig remoteConfig, RegionManagerImpl regionManager, PreferredLanguage preferredLanguage, PurchasesChecker purchasesChecker, BooksDao booksDao, Json json) {
        HashMap map;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(preferredLanguage, "preferredLanguage");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(json, "json");
        this.remoteConfig = remoteConfig;
        this.regionManager = regionManager;
        this.preferredLanguage = preferredLanguage;
        this.purchasesChecker = purchasesChecker;
        this.booksDao = booksDao;
        this.json = json;
        SharedPreferences sharedPreferences = context.getSharedPreferences("updates", 0);
        this.preferences = sharedPreferences;
        String string = sharedPreferences.getString("dates", null);
        if (string != null) {
            SerializersModule serializersModule = json.getSerializersModule();
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            KType kTypeM151780o = Reflection.m151780o(HashMap.class, companion.m151945d(Reflection.m151779n(String.class)), companion.m151945d(Reflection.m151779n(String.class)));
            MagicApiIntrinsics.m151764a("kotlinx.serialization.serializer.withModule");
            map = (HashMap) json.mo159885d(SerializersKt.m159857d(serializersModule, kTypeM151780o), string);
            map = map == null ? new HashMap() : map;
        }
        this.dates = map;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m104163a(String key) {
        Intrinsics.m151744j(key, "key");
        return this.preferences.getBoolean(key, false);
    }

    /* JADX INFO: renamed from: b */
    public final List m104164b() {
        List listT0 = CollectionsKt.m151106T0(m104169g(), m104170h());
        ArrayList<InnovationItem> arrayList = new ArrayList();
        for (Object obj : listT0) {
            if (!m104163a(((InnovationItem) obj).getUpdate().getValue())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (InnovationItem innovationItem : arrayList) {
            Object objM108731c = this.dates.get(innovationItem.getUpdate().getValue());
            if (objM108731c == null) {
                objM108731c = ExtensionsKt.m108731c(new Date());
                this.dates.put(innovationItem.getUpdate().getValue(), objM108731c);
                SharedPreferences.Editor editorEdit = this.preferences.edit();
                Json json = this.json;
                HashMap map = this.dates;
                SerializersModule serializersModule = json.getSerializersModule();
                KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
                KType kTypeM151780o = Reflection.m151780o(HashMap.class, companion.m151945d(Reflection.m151779n(String.class)), companion.m151945d(Reflection.m151779n(String.class)));
                MagicApiIntrinsics.m151764a("kotlinx.serialization.serializer.withModule");
                editorEdit.putString("dates", json.mo159884c(SerializersKt.m159857d(serializersModule, kTypeM151780o), map)).apply();
            }
            arrayList2.add(TuplesKt.m150704a(innovationItem, objM108731c));
        }
        return CollectionsKt.m151121g1(arrayList2, 3);
    }

    /* JADX INFO: renamed from: c */
    public final void m104165c(String key) {
        Intrinsics.m151744j(key, "key");
        this.preferences.edit().putBoolean(key, true).apply();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m104166d() {
        Iterator<E> it = Update.m104131b().iterator();
        while (it.hasNext()) {
            m104165c(((Update) it.next()).getValue());
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final List m104167e() {
        List listQ = CollectionsKt.m151045q(new InnovationItem(R.string.f111351W, Update.UpdateOxford, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/451"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/28"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1719235567710351434"))), new InnovationItem(R.string.f111360c0, Update.TranslatorsDisabling, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/455"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/29"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1719405745676931186"))), new InnovationItem(R.string.f111358b0, Update.TranslatorScreen, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/461"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/33"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1718359726432334213"))), new InnovationItem(R.string.f111355a, Update.BackButton, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/479"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/38"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1719722215392858509"))), new InnovationItem(R.string.f111361d, Update.Login, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/495"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/47"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1720062840642400408"))));
        if (this.remoteConfig.mo101053c("google_words_translator")) {
            listQ = CollectionsKt.m151107U0(listQ, new InnovationItem(R.string.f111359c, Update.GoogleInitial, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/485"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/42"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1720309863509581845"))));
        }
        return this.regionManager.m108431m() ? CollectionsKt.m151107U0(CollectionsKt.m151107U0(CollectionsKt.m151107U0(listQ, new InnovationItem(R.string.f111373o, Update.UkrainianReverso, MapsKt.m151206k())), new InnovationItem(R.string.f111372n, Update.UkrainianOffline, MapsKt.m151206k())), new InnovationItem(R.string.f111371m, Update.UkrainianDeepl, MapsKt.m151206k())) : listQ;
    }

    /* JADX INFO: renamed from: f */
    public final List m104168f() {
        Object obj;
        List listQ = CollectionsKt.m151045q(new InnovationItem(R.string.f111368j, Update.Top100, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/51"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/522"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1720554801929257261"))), new InnovationItem(R.string.f111367i, Update.Report, MapsKt.m151206k()), new InnovationItem(R.string.f111369k, Update.TranslationPronunciation, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/53"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/531"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1720713504586448923"))), new InnovationItem(R.string.f111363e, Update.ManyFonts, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/54"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/540"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1720804226681684143"))), new InnovationItem(R.string.f111365g, Update.OfflineServices, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/55"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/541"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1721547278597435766"))), new InnovationItem(R.string.f111357b, Update.ChatGptText, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/56"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/542"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1722115227787919643"))), new InnovationItem(com.kursx.smartbook.shared.R.string.f117929z6, Update.ChatGptWord, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/57"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/543"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1722314951979565119"))), new InnovationItem(com.kursx.smartbook.shared.R.string.f117601P6, Update.WordStatistics, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/58"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/547"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1722598802714943859"))), new InnovationItem(com.kursx.smartbook.shared.R.string.f117631T0, Update.ExportSelection, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/64"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/556"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1722869310299701535"))), new InnovationItem(R.string.f111348T, Update.LongClick, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/67"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/562"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1723226863244366255"))));
        List listMo101448n = this.booksDao.mo101448n();
        if (listMo101448n.contains("zh") || listMo101448n.contains("zhtw")) {
            listQ = CollectionsKt.m151107U0(listQ, new InnovationItem(R.string.f111366h, Update.Pinuin, MapsKt.m151206k()));
        }
        if (Intrinsics.m151739e(this.preferredLanguage.invoke(), "tg_en")) {
            obj = "x";
            listQ = CollectionsKt.m151107U0(listQ, new InnovationItem(R.string.f111364f, Update.Ngsl, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/65"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/559"), TuplesKt.m150704a(obj, "https://x.com/_kursx_/status/1723310957101764711"))));
        } else {
            obj = "x";
        }
        if (ExtensionsKt.m108735g() && this.remoteConfig.m108299i("comparing").contains(this.preferredLanguage.invoke())) {
            return CollectionsKt.m151107U0(listQ, new InnovationItem(R.string.f111341M, Update.Comparing, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/458"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/32"), TuplesKt.m150704a(obj, "https://x.com/_kursx_/status/1723977227199553890"))));
        }
        return listQ;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0215  */
    /* JADX WARN: Code duplicated, block: B:32:0x021a  */
    /* JADX INFO: renamed from: g */
    public final List m104169g() {
        boolean z2;
        boolean zAfter;
        boolean z3;
        String subscriptionEnd;
        String email;
        List listQ = CollectionsKt.m151045q(new InnovationItem(R.string.f111344P, Update.GPT4, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/565"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/69"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1724147929995182420"))), new InnovationItem(R.string.f111356a0, Update.Search, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/578"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/73"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1724299389416481032"))), new InnovationItem(R.string.f111362d0, Update.WordStatisticsFilter, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/580"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/75"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1724538198611624336"))), new InnovationItem(R.string.f111338J, Update.AutoPronunciation, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/598"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/78"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1725031851050348805"))), new InnovationItem(com.kursx.smartbook.shared.R.string.f117646U6, Update.OfflineParagraphs, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/610"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/80"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1725558277876949136"))), new InnovationItem(R.string.f111353Y, Update.Phrases, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/618"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/83"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1728103183233478778"))), new InnovationItem(R.string.f111347S, Update.Learnt, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/628"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/88"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1735938572287369727"))), new InnovationItem(R.string.f111370l, Update.TranslationSpeed, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/645"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/95"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1739909602043462110"))));
        if (this.regionManager.m108435q()) {
            z2 = false;
        } else {
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            Profile profile = purchasesChecker.getProfile();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z3 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.news.UpdatesPrefs$version3dot3$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.news.UpdatesPrefs$version3dot3$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.news.UpdatesPrefs$version3dot3$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.news.UpdatesPrefs$version3dot3$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (z3) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        return z2 ? CollectionsKt.m151107U0(listQ, new InnovationItem(R.string.f111354Z, Update.RestrictedAccess, MapsKt.m151210o(TuplesKt.m150704a("tg_ru", "https://t.me/kursx/579"), TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/74")))) : listQ;
    }

    /* JADX INFO: renamed from: h */
    public final List m104170h() {
        return CollectionsKt.m151045q(new InnovationItem(R.string.f111352X, Update.PageMode, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/99"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/660"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1758836775336743334"))), new InnovationItem(R.string.f111349U, Update.Offline, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/100"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/676"), TuplesKt.m150704a("x", "https://twitter.com/_kursx_/status/1761642446067249242?t=JaOuMe2ds3JPRmRLVPtQfg"))), new InnovationItem(com.kursx.smartbook.shared.R.string.f117486D, Update.Bionic, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/105"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/684"), TuplesKt.m150704a("x", "https://twitter.com/_kursx_/status/1768930227781013782?t=54BBrUpXsd7jU1_mtjc4nA"))), new InnovationItem(R.string.f111339K, Update.Backup, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/107"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/687"), TuplesKt.m150704a("x", "https://twitter.com/_kursx_/status/1774459723745513653?t=FP0VGjd8nErvEnUYSPM-jg"))), new InnovationItem(R.string.f111346R, Update.KnownWords, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/113"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/694"), TuplesKt.m150704a("x", "https://twitter.com/_kursx_/status/1783205144307315003?t=pz6pE408hlkcP7EoeuFg6A"))), new InnovationItem(R.string.f111337I, Update.AIs, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/118"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/701"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1796208767245091163?t=pVjRhamS_nEYDbE5Jqq2dw"))), new InnovationItem(R.string.f111343O, Update.Explanation, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/130"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/713"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1823409839566991681?t=N6wlgErBHpt-AukoXq6wwQ"))), new InnovationItem(R.string.f111345Q, Update.Grammar, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/132"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1829785820636520677?t=txZ2WfsX1ivUkYnJ8cOS2A"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/721"))), new InnovationItem(R.string.f111342N, Update.Etymology, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/134"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1837965132682477909"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/725"))), new InnovationItem(R.string.f111350V, Update.OpenRouter, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://youtube.com/shorts/uV9JaDdPBKI"), TuplesKt.m150704a("x", "https://youtube.com/shorts/uV9JaDdPBKI"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/746"))), new InnovationItem(R.string.f111340L, Update.BooksFilter, MapsKt.m151210o(TuplesKt.m150704a("tg_en", "https://t.me/kursx_en/148"), TuplesKt.m150704a("x", "https://x.com/_kursx_/status/1858092129345572989"), TuplesKt.m150704a("tg_ru", "https://t.me/kursx/753"))));
    }
}

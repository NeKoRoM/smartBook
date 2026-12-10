package com.kursx.smartbook.shared;

import android.content.Context;
import com.json.C13832nb;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.entities.Region;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\fJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\fJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\fJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R&\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00160%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0016\u0010*\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0014\u0010,\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010+¨\u0006-"}, m150671d2 = {"Lcom/kursx/smartbook/shared/RegionManagerImpl;", "Lcom/kursx/smartbook/common/RegionManager;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/InstalledFrom;)V", "", "l", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "h", "c", "g", "e", CampaignEx.JSON_KEY_AD_K, "f", "o", "Lcom/kursx/smartbook/entities/Region;", "a", "()Lcom/kursx/smartbook/entities/Region;", CampaignEx.JSON_KEY_AD_Q, "", TtmlNode.TAG_P, "()[Lcom/kursx/smartbook/entities/Region;", "m", "j", C13832nb.f102296q, "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/common/InstalledFrom;", "", "Lkotlin/Pair;", "", "Ljava/util/List;", "currencies", "Lcom/kursx/smartbook/entities/Region;", "regionByCurrency", "()Ljava/lang/String;", "interfaceLanguage", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RegionManagerImpl implements RegionManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List currencies;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Region regionByCurrency;

    public RegionManagerImpl(Context context, Preferences prefs, InstalledFrom installedFrom) {
        Object next;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        this.context = context;
        this.prefs = prefs;
        this.installedFrom = installedFrom;
        Region region = Region.Russia;
        Pair pairM150704a = TuplesKt.m150704a("₽", region);
        Pair pairM150704a2 = TuplesKt.m150704a("rub", region);
        Pair pairM150704a3 = TuplesKt.m150704a("uah", Region.Ukraine);
        Pair pairM150704a4 = TuplesKt.m150704a("pln", Region.Poland);
        Pair pairM150704a5 = TuplesKt.m150704a("amd", Region.Armenia);
        Pair pairM150704a6 = TuplesKt.m150704a("kgs", Region.Kyrgyzstan);
        Pair pairM150704a7 = TuplesKt.m150704a("kzt", Region.Kazakhstan);
        Region region2 = Region.Europe;
        List listQ = CollectionsKt.m151045q(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, pairM150704a6, pairM150704a7, TuplesKt.m150704a("eur", region2), TuplesKt.m150704a("€", region2), TuplesKt.m150704a("gbp", region2), TuplesKt.m150704a("bgn", region2), TuplesKt.m150704a("czk", region2), TuplesKt.m150704a("huf", region2), TuplesKt.m150704a("ron", region2), TuplesKt.m150704a("sek", region2), TuplesKt.m150704a("dkk", region2), TuplesKt.m150704a("nok", region2), TuplesKt.m150704a("rsd", region2), TuplesKt.m150704a("chf", region2));
        this.currencies = listQ;
        Iterator it = listQ.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.m158003U(this.prefs.m104946g(Product.SUBSCRIPTION.mo108385b()), (String) ((Pair) next).getFirst(), true));
        Pair pair = (Pair) next;
        this.regionByCurrency = pair != null ? (Region) pair.m150682f() : null;
    }

    /* JADX INFO: renamed from: b */
    private final String m108420b() {
        String string = this.context.getString(R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m108421c() {
        return Intrinsics.m151739e(this.prefs.m104959v(), "hy") || Intrinsics.m151739e(m108420b(), "hy") || Intrinsics.m151739e(TimeZone.getDefault().getID(), "Asia/Yerevan") || Intrinsics.m151739e(Locale.getDefault().getLanguage(), "hy") || Intrinsics.m151739e(Locale.getDefault().getCountry(), "AM");
    }

    /* JADX INFO: renamed from: d */
    private final boolean m108422d() {
        return Intrinsics.m151739e(m108420b(), "be") || Intrinsics.m151739e(this.prefs.m104959v(), "be") || Intrinsics.m151739e(TimeZone.getDefault().getID(), "Europe/Minsk") || Intrinsics.m151739e(Locale.getDefault().getCountry(), "BY");
    }

    /* JADX INFO: renamed from: e */
    private final boolean m108423e() {
        return Intrinsics.m151739e(this.prefs.m104959v(), "kk") || Intrinsics.m151739e(m108420b(), "kk") || m108424f() || Intrinsics.m151739e(Locale.getDefault().getLanguage(), "kk") || Intrinsics.m151739e(Locale.getDefault().getCountry(), "KZ");
    }

    /* JADX INFO: renamed from: f */
    private final boolean m108424f() {
        return ArraysKt.m150978h0(new String[]{"Asia/Aqtau", "Asia/Aqtobe", "Asia/Atyrau", "Asia/Oral", "Asia/Qyzylorda", "Asia/Almaty", "Asia/Qostanay"}, TimeZone.getDefault().getID());
    }

    /* JADX INFO: renamed from: g */
    private final boolean m108425g() {
        return Intrinsics.m151739e(this.prefs.m104959v(), "ky") || Intrinsics.m151739e(m108420b(), "ky") || Intrinsics.m151739e(TimeZone.getDefault().getID(), "Asia/Bishkek") || Intrinsics.m151739e(Locale.getDefault().getLanguage(), "ky") || Intrinsics.m151739e(Locale.getDefault().getCountry(), "KG");
    }

    /* JADX INFO: renamed from: h */
    private final boolean m108426h() {
        return Intrinsics.m151739e(this.prefs.m104959v(), "pl") || Intrinsics.m151739e(m108420b(), "pl") || Intrinsics.m151739e(TimeZone.getDefault().getID(), "Europe/Warsaw") || Intrinsics.m151739e(Locale.getDefault().getLanguage(), "pl") || Intrinsics.m151739e(Locale.getDefault().getCountry(), "PL");
    }

    /* JADX INFO: renamed from: i */
    private final boolean m108427i() {
        return m108428k() || Intrinsics.m151739e(Locale.getDefault().getCountry(), "RU");
    }

    /* JADX INFO: renamed from: k */
    private final boolean m108428k() {
        return ArraysKt.m150978h0(new String[]{"Europe/Kaliningrad", "Europe/Moscow", "Europe/Volgograd", "Europe/Samara", "Europe/Ulyanovsk", "Asia/Yekaterinburg", "Asia/Omsk", "Asia/Novosibirsk", "Asia/Novokuznetsk", "Asia/Krasnoyarsk", "Asia/Irkutsk", "Asia/Yakutsk", "Asia/Vladivostok", "Asia/Sakhalin", "Asia/Ust-Nera", "Asia/Magadan", "Asia/Srednekolymsk", "Asia/Kamchatka", "Asia/Anadyr", "Europe/Simferopol", "Europe/Kirov", "Europe/Astrakhan", "Europe/Saratov", "Asia/Barnaul", "Asia/Tomsk", "Asia/Chita", "Asia/Khandyga"}, TimeZone.getDefault().getID());
    }

    /* JADX INFO: renamed from: l */
    private final boolean m108429l() {
        return Intrinsics.m151739e(m108420b(), "uk") || Intrinsics.m151739e(this.prefs.m104959v(), "uk") || m108432n() || Intrinsics.m151739e(Locale.getDefault().getLanguage(), "uk") || Intrinsics.m151739e(Locale.getDefault().getCountry(), "UA");
    }

    @Override // com.kursx.smartbook.common.RegionManager
    /* JADX INFO: renamed from: a */
    public Region mo101050a() {
        Object next;
        Iterator<E> it = Region.m102617b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((Region) next).getId(), this.prefs.m104958u(SBKey.REGION.f112659c)));
        Region region = (Region) next;
        if (region != null) {
            return region;
        }
        Region region2 = this.regionByCurrency;
        if (region2 != null) {
            return region2;
        }
        if (m108426h()) {
            return Region.Poland;
        }
        if (m108422d()) {
            return Region.Belarus;
        }
        if (m108429l()) {
            return Region.Ukraine;
        }
        if (m108421c()) {
            return Region.Armenia;
        }
        if (m108425g()) {
            return Region.Kyrgyzstan;
        }
        if (m108423e()) {
            return Region.Kazakhstan;
        }
        return m108427i() ? Region.Russia : Region.Other;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m108430j() {
        return this.installedFrom.invoke() == InstalledFrom.Store.Rustore || mo101050a() == Region.Russia;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m108431m() {
        return mo101050a() == Region.Ukraine;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m108432n() {
        return ArraysKt.m150978h0(new String[]{"Europe/Kiev", "Europe/Kyiv", "Europe/Uzhgorod", "Europe/Zaporozhye"}, TimeZone.getDefault().getID());
    }

    /* JADX INFO: renamed from: o */
    public final boolean m108433o() {
        return ArraysKt.m150978h0(new String[]{"ru", "be"}, this.prefs.m104959v()) || ArraysKt.m150978h0(new String[]{"ru", "be"}, m108420b()) || ArraysKt.m150978h0(new Region[]{Region.Russia, Region.Belarus}, mo101050a()) || Intrinsics.m151739e(Locale.getDefault().getLanguage(), "ru");
    }

    /* JADX INFO: renamed from: p */
    public final Region[] m108434p() {
        return Region.values();
    }

    /* JADX INFO: renamed from: q */
    public final boolean m108435q() {
        if (Preferences.m104927l(this.prefs, SBKey.INSTALL_DATE.f112606c, null, 2, null).compareTo("2023-01-01") < 0) {
            return mo101050a() != Region.Poland;
        }
        return ArraysKt.m150978h0(new Region[]{Region.Ukraine, Region.Russia, Region.Belarus}, mo101050a());
    }
}

package com.kursx.smartbook.home.raffle;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/SavedRaffles;", "Lkotlin/Function0;", "", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "Lcom/kursx/smartbook/prefs/Preferences;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SavedRaffles implements Function0<List<? extends RaffleDto>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    public SavedRaffles(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List invoke() throws ParseException {
        Preferences preferences = this.prefs;
        SBKey.RAFFLES raffles = SBKey.RAFFLES.f112648c;
        Type typeM87432d = new TypeToken<List<? extends RaffleDto>>() { // from class: com.kursx.smartbook.home.raffle.SavedRaffles$invoke$$inlined$getJson$1
        }.m87432d();
        String strM104958u = preferences.m104958u(raffles);
        List listN = (List) (strM104958u != null ? new Gson().m87083n(strM104958u, typeM87432d) : null);
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            RaffleDto raffleDto = (RaffleDto) obj;
            if (raffleDto.getReceiveDate() != null) {
                Date dateM108210k = DateTime.f117260a.m108210k(raffleDto.getReceiveDate());
                Intrinsics.m151743i(dateM108210k, "parse(...)");
                if (ExtensionsKt.m108729a(dateM108210k, new Date()) <= 50) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}

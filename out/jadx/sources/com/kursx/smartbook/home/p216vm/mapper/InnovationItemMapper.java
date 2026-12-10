package com.kursx.smartbook.home.p216vm.mapper;

import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.p216vm.HomeViewModelEvent;
import com.kursx.smartbook.news.InnovationItem;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b0\u0001B!\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/mapper/InnovationItemMapper;", "Lkotlin/Function2;", "Lkotlin/Pair;", "Lcom/kursx/smartbook/news/InnovationItem;", "", "Lkotlin/Function1;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/prefs/Preferences;)V", "item", "sendEvent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;", "Lcom/kursx/smartbook/shared/StringResource;", "c", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class InnovationItemMapper implements Function2<Pair<? extends InnovationItem, ? extends String>, Function1<? super HomeViewModelEvent, ? extends Unit>, HomeAdapterItem.Innovation> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    public InnovationItemMapper(StringResource stringResource, RegionManagerImpl regionManager, Preferences prefs) {
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(prefs, "prefs");
        this.stringResource = stringResource;
        this.regionManager = regionManager;
        this.prefs = prefs;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HomeAdapterItem.Innovation invoke(Pair item, Function1 sendEvent) {
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(sendEvent, "sendEvent");
        return new HomeAdapterItem.Innovation(this.stringResource.invoke(((InnovationItem) item.m150681e()).getText(), new Object[0]), ((InnovationItem) item.m150681e()).getUpdate().getValue(), ((InnovationItem) item.m150681e()).m104129d(this.prefs, this.regionManager), (String) item.m150682f(), sendEvent);
    }
}

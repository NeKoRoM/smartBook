package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.sa */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0010\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R8\u0010\u001f\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00030\u00188&X¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/sa;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/hn;", "", "l", "", "h", "Lcom/ironsource/ic;", "c", "()Lcom/ironsource/ic;", C13474fc.c.f100189a, "Lcom/ironsource/zf;", "j", "()Lcom/ironsource/zf;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/ironsource/zf;)V", C14170v8.h.f104164b, "", "()Ljava/lang/String;", "destinationPath", "Lcom/ironsource/de;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/de;", "downloadManager", "Lkotlin/Function1;", "Lkotlin/Result;", "Lkotlin/ParameterName;", "name", "result", "i", "()Lkotlin/jvm/functions/Function1;", "onFinish", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC14016sa<T> extends InterfaceC13559hn {
    @NotNull
    /* JADX INFO: renamed from: b */
    String mo93777b();

    /* JADX INFO: renamed from: b */
    void mo93778b(@NotNull C14325zf c14325zf);

    @NotNull
    /* JADX INFO: renamed from: c */
    InterfaceC13585ic mo93779c();

    /* JADX INFO: renamed from: h */
    boolean mo93780h();

    @NotNull
    /* JADX INFO: renamed from: i */
    Function1<Result<? extends T>, Unit> mo93781i();

    @NotNull
    /* JADX INFO: renamed from: j */
    C14325zf mo93782j();

    @NotNull
    /* JADX INFO: renamed from: k */
    InterfaceC13395de mo93783k();

    /* JADX INFO: renamed from: l */
    void mo93784l();
}

package com.json.mediationsdk;

import android.content.Context;
import com.json.C12910a5;
import com.json.C13541h5;
import com.json.InterfaceC13687l4;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0007\u001a\u00020\u000bH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/mediationsdk/f;", "Lcom/ironsource/mediationsdk/g;", "Landroid/content/Context;", "context", "Lcom/ironsource/mediationsdk/i;", "auctionRequestParams", "Lorg/json/JSONObject;", "a", "Lcom/ironsource/l4;", "auctionListener", "Lcom/ironsource/mediationsdk/e$a;", "", "Lcom/ironsource/h5;", "Lcom/ironsource/h5;", "settings", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", JsonStorageKeyNames.SESSION_ID_KEY, "<init>", "(Lcom/ironsource/h5;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13768f implements InterfaceC13769g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13541h5 settings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String sessionId;

    public C13768f(@NotNull C13541h5 settings, @NotNull String sessionId) {
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(sessionId, "sessionId");
        this.settings = settings;
        this.sessionId = sessionId;
    }

    /* JADX INFO: renamed from: a */
    private final JSONObject m96400a(Context context, AuctionRequestParams auctionRequestParams) throws JSONException {
        JSONObject jSONObjectM96251a = C13748d.m96246b().m96251a(auctionRequestParams);
        Intrinsics.m151743i(jSONObjectM96251a, "getInstance().enrichToke…low(auctionRequestParams)");
        return jSONObjectM96251a;
    }

    @Override // com.json.mediationsdk.InterfaceC13769g
    @NotNull
    /* JADX INFO: renamed from: a */
    public C13767e.a mo96401a(@NotNull Context context, @NotNull AuctionRequestParams auctionRequestParams, @NotNull InterfaceC13687l4 auctionListener) throws JSONException {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(auctionRequestParams, "auctionRequestParams");
        Intrinsics.m151744j(auctionListener, "auctionListener");
        JSONObject jSONObjectM96400a = m96400a(context, auctionRequestParams);
        String strM94979a = this.settings.m94979a(auctionRequestParams.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DEMAND_ONLY java.lang.String());
        return auctionRequestParams.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DEMAND_ONLY java.lang.String() ? new C12910a5(auctionListener, new URL(strM94979a), jSONObjectM96400a, auctionRequestParams.getIsEncryptedResponse(), this.settings.m94986g(), this.settings.m94992m(), this.settings.m94993n(), this.settings.m94994o(), this.settings.m94983d()) : new C13767e.a(auctionListener, new URL(strM94979a), jSONObjectM96400a, auctionRequestParams.getIsEncryptedResponse(), this.settings.m94986g(), this.settings.m94992m(), this.settings.m94993n(), this.settings.m94994o(), this.settings.m94983d());
    }

    @Override // com.json.mediationsdk.InterfaceC13769g
    /* JADX INFO: renamed from: a */
    public boolean mo96402a() {
        return this.settings.m94986g() > 0;
    }
}

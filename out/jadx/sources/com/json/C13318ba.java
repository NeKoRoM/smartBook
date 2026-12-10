package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ba */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016J:\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/ba;", "Lcom/ironsource/wd;", "Lcom/ironsource/wd$a;", "", "Lcom/ironsource/services/capping/Identifier;", "identifier", "Lcom/ironsource/f8;", "a", "Lcom/ironsource/h8;", "cappingType", "Lcom/ironsource/ud;", "cappingConfig", "Lkotlin/Result;", "", "(Ljava/lang/String;Lcom/ironsource/h8;Lcom/ironsource/ud;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ironsource/y9;", "Ljava/util/concurrent/ConcurrentHashMap;", "deliveryConfigs", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13318ba implements InterfaceC14212wd, InterfaceC14212wd.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ConcurrentHashMap<String, C14282y9> deliveryConfigs = new ConcurrentHashMap<>();

    @Override // com.json.InterfaceC14212wd
    @NotNull
    /* JADX INFO: renamed from: a */
    public CappingStatus mo93663a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        C14282y9 c14282y9 = this.deliveryConfigs.get(identifier);
        return (c14282y9 == null || c14282y9.getEnabled()) ? new CappingStatus(false, null, 2, null) : new CappingStatus(true, EnumC13544h8.Delivery);
    }

    @Override // com.json.InterfaceC14212wd.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public Object mo93664a(@NotNull String identifier, @NotNull EnumC13544h8 cappingType, @NotNull InterfaceC14138ud cappingConfig) {
        Object objM150694a;
        Intrinsics.m151744j(identifier, "identifier");
        Intrinsics.m151744j(cappingType, "cappingType");
        Intrinsics.m151744j(cappingConfig, "cappingConfig");
        Object objMo98515a = cappingConfig.mo98515a();
        if (!Result.m150691i(objMo98515a)) {
            Throwable thM150688e = Result.m150688e(objMo98515a);
            if (thM150688e != null) {
                objM150694a = ResultKt.m150694a(thM150688e);
            }
            return Result.m150685b(objM150694a);
        }
        C14282y9 c14282y9 = (C14282y9) objMo98515a;
        if (c14282y9 != null) {
            this.deliveryConfigs.put(identifier, c14282y9);
        }
        objM150694a = Unit.f175455a;
        return Result.m150685b(objM150694a);
    }

    @Override // com.json.InterfaceC14212wd.a
    /* JADX INFO: renamed from: b */
    public void mo93665b(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
    }
}

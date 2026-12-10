package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.qn */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\b\u001a\u00020\n2\n\u0010\u0006\u001a\u00060\u0005j\u0002`\tH\u0016J:\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\u0010\u0006\u001a\u00060\u0005j\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\b\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00102\n\u0010\u0006\u001a\u00060\u0005j\u0002`\tH\u0016R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\b\u0010\u001c\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006 "}, m150671d2 = {"Lcom/ironsource/qn;", "Lcom/ironsource/wd;", "Lcom/ironsource/wd$a;", "Lcom/ironsource/pn;", "config", "", "identifier", "", "a", "Lcom/ironsource/services/capping/Identifier;", "Lcom/ironsource/f8;", "Lcom/ironsource/h8;", "cappingType", "Lcom/ironsource/ud;", "cappingConfig", "Lkotlin/Result;", "", "(Ljava/lang/String;Lcom/ironsource/h8;Lcom/ironsource/ud;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "currentTimeProvider", "Lcom/ironsource/ne;", "Lcom/ironsource/ne;", "repository", "", "c", "Ljava/util/Map;", "()Ljava/util/Map;", C13588if.f100694p, "<init>", "(Lcom/ironsource/k9;Lcom/ironsource/ne;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13955qn implements InterfaceC14212wd, InterfaceC14212wd.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13835ne repository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<String, PacingCappingConfig> configs;

    public C13955qn(@NotNull InterfaceC13655k9 currentTimeProvider, @NotNull InterfaceC13835ne repository) {
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        Intrinsics.m151744j(repository, "repository");
        this.currentTimeProvider = currentTimeProvider;
        this.repository = repository;
        this.configs = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m97642a(PacingCappingConfig config, String identifier) {
        Long lMo97099a = this.repository.mo97099a(identifier);
        return lMo97099a != null && this.currentTimeProvider.mo95675a() - lMo97099a.longValue() < config.getTimeInterval();
    }

    @Override // com.json.InterfaceC14212wd
    @NotNull
    /* JADX INFO: renamed from: a */
    public CappingStatus mo93663a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        PacingCappingConfig pacingCappingConfig = this.configs.get(identifier);
        if (pacingCappingConfig != null && m97642a(pacingCappingConfig, identifier)) {
            return new CappingStatus(true, EnumC13544h8.Pacing);
        }
        return new CappingStatus(false, null, 2, null);
    }

    @Override // com.json.InterfaceC14212wd.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public Object mo93664a(@NotNull String identifier, @NotNull EnumC13544h8 cappingType, @NotNull InterfaceC14138ud cappingConfig) {
        Object objM150694a;
        Intrinsics.m151744j(identifier, "identifier");
        Intrinsics.m151744j(cappingType, "cappingType");
        Intrinsics.m151744j(cappingConfig, "cappingConfig");
        Object objMo98516b = cappingConfig.mo98516b();
        if (!Result.m150691i(objMo98516b)) {
            Throwable thM150688e = Result.m150688e(objMo98516b);
            if (thM150688e != null) {
                objM150694a = ResultKt.m150694a(thM150688e);
            }
            return Result.m150685b(objM150694a);
        }
        PacingCappingConfig pacingCappingConfig = (PacingCappingConfig) objMo98516b;
        if (pacingCappingConfig != null) {
            this.configs.put(identifier, pacingCappingConfig);
        }
        objM150694a = Unit.f175455a;
        return Result.m150685b(objM150694a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, PacingCappingConfig> m97643a() {
        return this.configs;
    }

    @Override // com.json.InterfaceC14212wd.a
    /* JADX INFO: renamed from: b */
    public void mo93665b(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        if (this.configs.get(identifier) == null) {
            return;
        }
        this.repository.mo97100a(this.currentTimeProvider.mo95675a(), identifier);
    }
}

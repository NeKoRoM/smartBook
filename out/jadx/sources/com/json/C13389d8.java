package com.json;

import android.content.Context;
import com.json.environment.ContextProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d8 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016J:\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lcom/ironsource/d8;", "Lcom/ironsource/wd;", "Lcom/ironsource/wd$a;", "", "Lcom/ironsource/services/capping/Identifier;", "identifier", "Lcom/ironsource/f8;", "a", "Lcom/ironsource/h8;", "cappingType", "Lcom/ironsource/ud;", "cappingConfig", "Lkotlin/Result;", "", "(Ljava/lang/String;Lcom/ironsource/h8;Lcom/ironsource/ud;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/qn;", "Lcom/ironsource/qn;", "pacingHandler", "Lcom/ironsource/cs;", "Lcom/ironsource/cs;", "showCountHandler", "Lcom/ironsource/k9;", "currentTimeProvider", "Lcom/ironsource/ne;", "pacingDataRepository", "Lcom/ironsource/og;", "showCountDataRepository", "<init>", "(Lcom/ironsource/k9;Lcom/ironsource/ne;Lcom/ironsource/og;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13389d8 implements InterfaceC14212wd, InterfaceC14212wd.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13955qn pacingHandler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13372cs showCountHandler;

    /* JADX INFO: renamed from: com.ironsource.d8$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f99848a;

        static {
            int[] iArr = new int[EnumC13544h8.values().length];
            try {
                iArr[EnumC13544h8.Pacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13544h8.ShowCount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13544h8.Delivery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99848a = iArr;
        }
    }

    public C13389d8() {
        this(null, null, null, 7, null);
    }

    public C13389d8(@NotNull InterfaceC13655k9 currentTimeProvider, @NotNull InterfaceC13835ne pacingDataRepository, @NotNull InterfaceC13874og showCountDataRepository) {
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        Intrinsics.m151744j(pacingDataRepository, "pacingDataRepository");
        Intrinsics.m151744j(showCountDataRepository, "showCountDataRepository");
        this.pacingHandler = new C13955qn(currentTimeProvider, pacingDataRepository);
        this.showCountHandler = new C13372cs(currentTimeProvider, showCountDataRepository);
    }

    public /* synthetic */ C13389d8(InterfaceC13655k9 interfaceC13655k9, InterfaceC13835ne interfaceC13835ne, InterfaceC13874og interfaceC13874og, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        interfaceC13655k9 = (i3 & 1) != 0 ? new InterfaceC13655k9.a() : interfaceC13655k9;
        if ((i3 & 2) != 0) {
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getInstance().applicationContext");
            interfaceC13835ne = new C13992rn(new C14263xr(applicationContext, "pacing_service", null, 4, null));
        }
        if ((i3 & 4) != 0) {
            Context applicationContext2 = ContextProvider.getInstance().getApplicationContext();
            Intrinsics.m151743i(applicationContext2, "getInstance().applicationContext");
            interfaceC13874og = new C13299as(new C14263xr(applicationContext2, "capping_service", null, 4, null));
        }
        this(interfaceC13655k9, interfaceC13835ne, interfaceC13874og);
    }

    @Override // com.json.InterfaceC14212wd
    @NotNull
    /* JADX INFO: renamed from: a */
    public synchronized CappingStatus mo93663a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        CappingStatus cappingStatusMo93663a = this.pacingHandler.mo93663a(identifier);
        if (cappingStatusMo93663a.m94641d()) {
            return cappingStatusMo93663a;
        }
        return this.showCountHandler.mo93663a(identifier);
    }

    @Override // com.json.InterfaceC14212wd.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public synchronized Object mo93664a(@NotNull String identifier, @NotNull EnumC13544h8 cappingType, @NotNull InterfaceC14138ud cappingConfig) {
        Object objMo93664a;
        try {
            Intrinsics.m151744j(identifier, "identifier");
            Intrinsics.m151744j(cappingType, "cappingType");
            Intrinsics.m151744j(cappingConfig, "cappingConfig");
            int i3 = a.f99848a[cappingType.ordinal()];
            if (i3 == 1) {
                objMo93664a = this.pacingHandler.mo93664a(identifier, cappingType, cappingConfig);
            } else if (i3 == 2) {
                objMo93664a = this.showCountHandler.mo93664a(identifier, cappingType, cappingConfig);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Companion companion = Result.INSTANCE;
                objMo93664a = Result.m150685b(Unit.f175455a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objMo93664a;
    }

    @Override // com.json.InterfaceC14212wd.a
    /* JADX INFO: renamed from: b */
    public synchronized void mo93665b(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        this.pacingHandler.mo93665b(identifier);
        this.showCountHandler.mo93665b(identifier);
    }
}

package com.json;

import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.do */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016JB\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/do;", "Lcom/ironsource/oe;", "Lcom/ironsource/oe$a;", "", "Lcom/ironsource/services/capping/PlacementName;", C13633jo.f100855d, "Lcom/unity3d/mediation/LevelPlay$AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/f8;", "a", "Lcom/ironsource/h8;", "cappingType", "Lcom/ironsource/ud;", "cappingConfig", "Lkotlin/Result;", "", "(Ljava/lang/String;Lcom/unity3d/mediation/LevelPlay$AdFormat;Lcom/ironsource/h8;Lcom/ironsource/ud;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/d8;", "Lcom/ironsource/d8;", "cappingService", "Lcom/ironsource/ba;", "Lcom/ironsource/ba;", "deliveryHandler", "<init>", "(Lcom/ironsource/d8;Lcom/ironsource/ba;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13405do implements InterfaceC13872oe, InterfaceC13872oe.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13389d8 cappingService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13318ba deliveryHandler;

    /* JADX INFO: renamed from: com.ironsource.do$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f99926a;

        static {
            int[] iArr = new int[EnumC13544h8.values().length];
            try {
                iArr[EnumC13544h8.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13544h8.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13544h8.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99926a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13405do() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public C13405do(@NotNull C13389d8 cappingService, @NotNull C13318ba deliveryHandler) {
        Intrinsics.m151744j(cappingService, "cappingService");
        Intrinsics.m151744j(deliveryHandler, "deliveryHandler");
        this.cappingService = cappingService;
        this.deliveryHandler = deliveryHandler;
    }

    public /* synthetic */ C13405do(C13389d8 c13389d8, C13318ba c13318ba, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            c13389d8 = new C13389d8(null, null, null, 7, null);
        }
        this(c13389d8, (i3 & 2) != 0 ? new C13318ba() : c13318ba);
    }

    @Override // com.json.InterfaceC13872oe
    @NotNull
    /* JADX INFO: renamed from: a */
    public synchronized CappingStatus mo94311a(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.m151744j(placementName, "placementName");
        Intrinsics.m151744j(adFormat, "adFormat");
        String strM95386a = new C13597io(placementName, adFormat).m95386a();
        CappingStatus cappingStatusMo93663a = this.deliveryHandler.mo93663a(strM95386a);
        if (cappingStatusMo93663a.m94641d()) {
            return cappingStatusMo93663a;
        }
        return this.cappingService.mo93663a(strM95386a);
    }

    @Override // com.json.InterfaceC13872oe.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public synchronized Object mo94312a(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat, @NotNull EnumC13544h8 cappingType, @NotNull InterfaceC14138ud cappingConfig) {
        Object objMo93664a;
        try {
            Intrinsics.m151744j(placementName, "placementName");
            Intrinsics.m151744j(adFormat, "adFormat");
            Intrinsics.m151744j(cappingType, "cappingType");
            Intrinsics.m151744j(cappingConfig, "cappingConfig");
            String strM95386a = new C13597io(placementName, adFormat).m95386a();
            int i3 = a.f99926a[cappingType.ordinal()];
            if (i3 != 1) {
                if (i3 != 2 && i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                objMo93664a = this.cappingService.mo93664a(strM95386a, cappingType, cappingConfig);
            } else {
                objMo93664a = this.deliveryHandler.mo93664a(strM95386a, cappingType, cappingConfig);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objMo93664a;
    }

    @Override // com.json.InterfaceC13872oe.a
    /* JADX INFO: renamed from: b */
    public synchronized void mo94313b(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.m151744j(placementName, "placementName");
        Intrinsics.m151744j(adFormat, "adFormat");
        String strM95386a = new C13597io(placementName, adFormat).m95386a();
        if (!this.deliveryHandler.mo93663a(strM95386a).m94641d()) {
            this.cappingService.mo93665b(strM95386a);
        }
    }
}

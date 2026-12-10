package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.y7 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\f\u0010\nJ \u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\nR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/y7;", "Lcom/ironsource/ud;", "Lcom/ironsource/g8;", "unit", "Lkotlin/Result;", "", "a", "(Lcom/ironsource/g8;)Ljava/lang/Object;", "Lcom/ironsource/zr;", "c", "()Ljava/lang/Object;", "Lcom/ironsource/pn;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/y9;", "Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Boolean;", "enabled", "", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "limit", "Lcom/ironsource/g8;", "f", "()Lcom/ironsource/g8;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/ironsource/g8;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14280y7 implements InterfaceC14138ud {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Integer limit;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final EnumC13507g8 unit;

    public C14280y7(@Nullable Boolean bool, @Nullable Integer num, @Nullable EnumC13507g8 enumC13507g8) {
        this.enabled = bool;
        this.limit = num;
        this.unit = enumC13507g8;
    }

    public /* synthetic */ C14280y7(Boolean bool, Integer num, EnumC13507g8 enumC13507g8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? null : enumC13507g8);
    }

    /* JADX INFO: renamed from: a */
    private final Object m99030a(EnumC13507g8 unit) {
        return new C14317z7(this.enabled, this.limit, unit).mo98647a();
    }

    @Override // com.json.InterfaceC14138ud
    @NotNull
    /* JADX INFO: renamed from: a */
    public Object mo98515a() {
        Throwable thM150688e = Result.m150688e(new C14319z9(this.enabled).mo98647a());
        if (thM150688e != null) {
            return Result.m150685b(ResultKt.m150694a(thM150688e));
        }
        Boolean bool = this.enabled;
        return Result.m150685b(bool != null ? new C14282y9(bool.booleanValue()) : null);
    }

    @Override // com.json.InterfaceC14138ud
    @NotNull
    /* JADX INFO: renamed from: b */
    public Object mo98516b() {
        Integer num;
        EnumC13507g8 enumC13507g8 = EnumC13507g8.Second;
        Throwable thM150688e = Result.m150688e(m99030a(enumC13507g8));
        if (thM150688e != null) {
            return Result.m150685b(ResultKt.m150694a(thM150688e));
        }
        return Result.m150685b((!Intrinsics.m151739e(this.enabled, Boolean.TRUE) || (num = this.limit) == null) ? null : new PacingCappingConfig(enumC13507g8.m94802a(num), null, 2, null));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // com.json.InterfaceC14138ud
    @NotNull
    /* JADX INFO: renamed from: c */
    public Object mo98517c() {
        ShowCountCappingConfig showCountCappingConfig;
        Integer num;
        Throwable thM150688e = Result.m150688e(m99030a(this.unit));
        if (thM150688e != null) {
            return Result.m150685b(ResultKt.m150694a(thM150688e));
        }
        if (!Intrinsics.m151739e(this.enabled, Boolean.TRUE) || (num = this.limit) == null) {
            showCountCappingConfig = null;
        } else {
            int iIntValue = num.intValue();
            EnumC13507g8 enumC13507g8 = this.unit;
            if (enumC13507g8 != null) {
                showCountCappingConfig = new ShowCountCappingConfig(iIntValue, enumC13507g8);
            } else {
                showCountCappingConfig = null;
            }
        }
        return Result.m150685b(showCountCappingConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final EnumC13507g8 getUnit() {
        return this.unit;
    }
}

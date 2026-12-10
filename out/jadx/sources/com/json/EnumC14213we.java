package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.we */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/we;", "", "", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "id", "<init>", "(Ljava/lang/String;II)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public enum EnumC14213we {
    UnknownProvider(0),
    DeliverySonic(1),
    MarketPlaceISX(3);


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: com.ironsource.we$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/we$a;", "", "", "value", "Lcom/ironsource/we;", "a", "(Ljava/lang/Integer;)Lcom/ironsource/we;", "", "dynamicDemandSourceId", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001e  */
        /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
        @NotNull
        /* JADX INFO: renamed from: a */
        public final EnumC14213we m98768a(@Nullable Integer value) {
            for (EnumC14213we enumC14213we : EnumC14213we.values()) {
                int id = enumC14213we.getId();
                if (value != null && id == value.intValue()) {
                    if (enumC14213we == null) {
                        return EnumC14213we.UnknownProvider;
                    }
                    return enumC14213we;
                }
            }
            enumC14213we = null;
            if (enumC14213we == null) {
                return EnumC14213we.UnknownProvider;
            }
            return enumC14213we;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final EnumC14213we m98769a(@NotNull String dynamicDemandSourceId) {
            Intrinsics.m151744j(dynamicDemandSourceId, "dynamicDemandSourceId");
            List listO0 = StringsKt.m157995O0(dynamicDemandSourceId, new String[]{"_"}, false, 0, 6, null);
            return listO0.size() < 2 ? EnumC14213we.UnknownProvider : m98768a(StringsKt.m157950n((String) listO0.get(1)));
        }
    }

    EnumC14213we(int i3) {
        this.id = i3;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }
}

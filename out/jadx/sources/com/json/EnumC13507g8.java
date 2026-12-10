package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.g8 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0019\b\u0002\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/g8;", "", "", IronSourceConstants.EVENTS_DURATION, "", "a", "(Ljava/lang/Integer;)J", "", "Ljava/lang/String;", "unit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "millis", "<init>", "(Ljava/lang/String;ILjava/lang/String;J)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public enum EnumC13507g8 {
    Day(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, 86400000),
    Hour("h", 3600000),
    Second("s", 1000);


    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String unit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long millis;

    /* JADX INFO: renamed from: com.ironsource.g8$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/g8$a;", "", "", "value", "Lcom/ironsource/g8;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final EnumC13507g8 m94803a(@Nullable String value) {
            for (EnumC13507g8 enumC13507g8 : EnumC13507g8.values()) {
                if (Intrinsics.m151739e(enumC13507g8.unit, value)) {
                    return enumC13507g8;
                }
            }
            return null;
        }
    }

    EnumC13507g8(String str, long j3) {
        this.unit = str;
        this.millis = j3;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ long m94799a(EnumC13507g8 enumC13507g8, Integer num, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inMilliseconds");
        }
        if ((i3 & 1) != 0) {
            num = 1;
        }
        return enumC13507g8.m94802a(num);
    }

    /* JADX INFO: renamed from: a */
    public final long m94802a(@Nullable Integer duration) {
        return ((long) (duration != null ? duration.intValue() : 1)) * this.millis;
    }
}

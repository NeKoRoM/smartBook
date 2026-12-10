package ru.yoomoney.sdk.yoopinning;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/KidType;", "", "int", "", "(Ljava/lang/String;ILjava/lang/String;)V", "PRIMARY", "SECONDARY", "Companion", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public enum KidType {
    PRIMARY("1"),
    SECONDARY("2");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/KidType$Companion;", "", "()V", "fromString", "Lru/yoomoney/sdk/yoopinning/KidType;", "value", "", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KidType fromString(@NotNull String value) throws PinningException.KeyTypeException {
            Intrinsics.m151744j(value, "value");
            if (Intrinsics.m151739e(value, "1")) {
                return KidType.PRIMARY;
            }
            if (Intrinsics.m151739e(value, "2")) {
                return KidType.SECONDARY;
            }
            throw new PinningException.KeyTypeException(value);
        }
    }

    KidType(String str) {
    }
}

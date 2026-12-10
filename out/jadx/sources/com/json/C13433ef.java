package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ef */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/ef;", "", "", "other", "", "equals", "", "hashCode", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "()Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "<init>", "(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13433ef extends Throwable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final IronSourceError error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13433ef(@NotNull IronSourceError error) {
        super(error.getErrorMessage());
        Intrinsics.m151744j(error, "error");
        this.error = error;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final IronSourceError getError() {
        return this.error;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.m151739e(C13433ef.class, other.getClass())) {
            return false;
        }
        C13433ef c13433ef = (C13433ef) other;
        if (this.error.getErrorCode() != c13433ef.error.getErrorCode()) {
            return false;
        }
        return Intrinsics.m151739e(this.error.getErrorMessage(), c13433ef.error.getErrorMessage());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.error.getErrorCode()), this.error.getErrorMessage());
    }
}

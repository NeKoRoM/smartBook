package ru.yoomoney.sdk.auth.api;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.model.Failure;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002:\u0002\u000e\u000fB\u0007\b\u0004¢\u0006\u0002\u0010\u0003J?\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0000\"\b\b\u0001\u0010\u0005*\u00020\u00022'\u0010\u0006\u001a#\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00050\u00000\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0002\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/Result;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "()V", "ifSuccessful", "O", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "isSuccessful", "", "value", "Fail", "Success", "Lru/yoomoney/sdk/auth/api/Result$Fail;", "Lru/yoomoney/sdk/auth/api/Result$Success;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class Result<T> {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/Result$Fail;", "Lru/yoomoney/sdk/auth/api/Result;", "", "value", "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getValue", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final /* data */ class Fail extends Result {

        @NotNull
        private final Failure value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fail(@NotNull Failure value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        public static /* synthetic */ Fail copy$default(Fail fail, Failure failure, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                failure = fail.value;
            }
            return fail.copy(failure);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Failure getValue() {
            return this.value;
        }

        @NotNull
        public final Fail copy(@NotNull Failure value) {
            Intrinsics.m151744j(value, "value");
            return new Fail(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fail) && Intrinsics.m151739e(this.value, ((Fail) other).value);
        }

        @NotNull
        public final Failure getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Fail(value=" + this.value + ")";
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\n\b\u0001\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0004\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/Result$Success;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lru/yoomoney/sdk/auth/api/Result;", "value", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lru/yoomoney/sdk/auth/api/Result$Success;", "equals", "", "other", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final /* data */ class Success<T> extends Result<T> {

        @NotNull
        private final T value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull T value) {
            super(null);
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                obj = success.value;
            }
            return success.copy(obj);
        }

        @NotNull
        public final T component1() {
            return this.value;
        }

        @NotNull
        public final Success<T> copy(@NotNull T value) {
            Intrinsics.m151744j(value, "value");
            return new Success<>(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m151739e(this.value, ((Success) other).value);
        }

        @NotNull
        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(value=" + this.value + ")";
        }
    }

    private Result() {
    }

    public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final <O> Result<O> ifSuccessful(@NotNull Function1<? super T, ? extends Result<? extends O>> block) {
        Intrinsics.m151744j(block, "block");
        if (this instanceof Success) {
            return (Result) block.invoke(((Success) this).getValue());
        }
        if (this instanceof Fail) {
            return new Fail(((Fail) this).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isSuccessful() {
        return Intrinsics.m151739e(getClass(), Success.class);
    }

    @NotNull
    public final Object value() {
        if (this instanceof Success) {
            return ((Success) this).getValue();
        }
        if (this instanceof Fail) {
            return ((Fail) this).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }
}

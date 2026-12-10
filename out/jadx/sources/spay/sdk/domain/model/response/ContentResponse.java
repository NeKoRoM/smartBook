package spay.sdk.domain.model.response;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001f"}, m150671d2 = {"Lspay/sdk/domain/model/response/ContentResponse;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "content", "errorResponse", "Lspay/sdk/domain/model/response/SPayApiError;", "code", "", "(Ljava/lang/Object;Lspay/sdk/domain/model/response/SPayApiError;I)V", "getCode", "()I", "getContent", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getErrorResponse", "()Lspay/sdk/domain/model/response/SPayApiError;", "isContentSuccess", "", "()Z", "isError", "isSuccess", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Lspay/sdk/domain/model/response/SPayApiError;I)Lspay/sdk/domain/model/response/ContentResponse;", "equals", "other", "hashCode", "toString", "", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ContentResponse<T> {
    private final int code;

    @Nullable
    private final T content;

    @Nullable
    private final SPayApiError errorResponse;

    public ContentResponse() {
        this(null, null, 0, 7, null);
    }

    public ContentResponse(@Nullable T t2, @Nullable SPayApiError sPayApiError, int i3) {
        this.content = t2;
        this.errorResponse = sPayApiError;
        this.code = i3;
    }

    public /* synthetic */ ContentResponse(Object obj, SPayApiError sPayApiError, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : obj, (i4 & 2) != 0 ? null : sPayApiError, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentResponse copy$default(ContentResponse contentResponse, Object obj, SPayApiError sPayApiError, int i3, int i4, Object obj2) {
        if ((i4 & 1) != 0) {
            obj = contentResponse.content;
        }
        if ((i4 & 2) != 0) {
            sPayApiError = contentResponse.errorResponse;
        }
        if ((i4 & 4) != 0) {
            i3 = contentResponse.code;
        }
        return contentResponse.copy(obj, sPayApiError, i3);
    }

    @Nullable
    public final T component1() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SPayApiError getErrorResponse() {
        return this.errorResponse;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final ContentResponse<T> copy(@Nullable T content, @Nullable SPayApiError errorResponse, int code) {
        return new ContentResponse<>(content, errorResponse, code);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentResponse)) {
            return false;
        }
        ContentResponse contentResponse = (ContentResponse) other;
        return Intrinsics.m151739e(this.content, contentResponse.content) && Intrinsics.m151739e(this.errorResponse, contentResponse.errorResponse) && this.code == contentResponse.code;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final T getContent() {
        return this.content;
    }

    @Nullable
    public final SPayApiError getErrorResponse() {
        return this.errorResponse;
    }

    public int hashCode() {
        T t2 = this.content;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        SPayApiError sPayApiError = this.errorResponse;
        return this.code + ((iHashCode + (sPayApiError != null ? sPayApiError.hashCode() : 0)) * 31);
    }

    public final boolean isContentSuccess() {
        return isSuccess() && this.content != null;
    }

    public final boolean isError() {
        return (this.errorResponse == null || ContentResponseKt.success(this.code)) ? false : true;
    }

    public final boolean isSuccess() {
        return ContentResponseKt.success(this.code) && this.errorResponse == null;
    }

    @NotNull
    public String toString() {
        return "ContentResponse(content=" + this.content + ", errorResponse=" + this.errorResponse + ", code=" + this.code + ')';
    }
}

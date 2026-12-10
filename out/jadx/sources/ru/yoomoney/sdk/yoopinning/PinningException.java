package ru.yoomoney.sdk.yoopinning;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0005\u000b\f\r\u000e\u000fB\u0013\b\u0004\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "CertificateNotModified", "GetCertificateRequestError", "KeyInBlackListException", "KeyTypeException", "SignatureNotVerifyException", "Lru/yoomoney/sdk/yoopinning/PinningException$CertificateNotModified;", "Lru/yoomoney/sdk/yoopinning/PinningException$GetCertificateRequestError;", "Lru/yoomoney/sdk/yoopinning/PinningException$KeyInBlackListException;", "Lru/yoomoney/sdk/yoopinning/PinningException$SignatureNotVerifyException;", "Lru/yoomoney/sdk/yoopinning/PinningException$KeyTypeException;", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class PinningException extends Exception {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String message;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningException$CertificateNotModified;", "Lru/yoomoney/sdk/yoopinning/PinningException;", "()V", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class CertificateNotModified extends PinningException {

        @NotNull
        public static final CertificateNotModified INSTANCE = new CertificateNotModified();

        private CertificateNotModified() {
            super("CertificateNotModified", null);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningException$GetCertificateRequestError;", "Lru/yoomoney/sdk/yoopinning/PinningException;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lru/yoomoney/sdk/yoopinning/PinningException$GetCertificateRequestError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "getMessage", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class GetCertificateRequestError extends PinningException {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String message;

        public GetCertificateRequestError(@Nullable String str) {
            super(str, null);
            this.message = str;
        }

        public static /* synthetic */ GetCertificateRequestError copy$default(GetCertificateRequestError getCertificateRequestError, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = getCertificateRequestError.getMessage();
            }
            return getCertificateRequestError.copy(str);
        }

        @Nullable
        public final String component1() {
            return getMessage();
        }

        @NotNull
        public final GetCertificateRequestError copy(@Nullable String message) {
            return new GetCertificateRequestError(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetCertificateRequestError) && Intrinsics.m151739e(getMessage(), ((GetCertificateRequestError) other).getMessage());
        }

        @Override // ru.yoomoney.sdk.yoopinning.PinningException, java.lang.Throwable
        @Nullable
        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            if (getMessage() == null) {
                return 0;
            }
            return getMessage().hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "GetCertificateRequestError(message=" + getMessage() + ")";
        }
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningException$KeyInBlackListException;", "Lru/yoomoney/sdk/yoopinning/PinningException;", "()V", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class KeyInBlackListException extends PinningException {

        @NotNull
        public static final KeyInBlackListException INSTANCE = new KeyInBlackListException();

        private KeyInBlackListException() {
            super("Key in Black list", null);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningException$KeyTypeException;", "Lru/yoomoney/sdk/yoopinning/PinningException;", "", "type", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lru/yoomoney/sdk/yoopinning/PinningException$KeyTypeException;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "getType", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class KeyTypeException extends PinningException {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeyTypeException(@NotNull String type) {
            super("Invalid keyType = " + type, null);
            Intrinsics.m151744j(type, "type");
            this.type = type;
        }

        public static /* synthetic */ KeyTypeException copy$default(KeyTypeException keyTypeException, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = keyTypeException.type;
            }
            return keyTypeException.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final KeyTypeException copy(@NotNull String type) {
            Intrinsics.m151744j(type, "type");
            return new KeyTypeException(type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof KeyTypeException) && Intrinsics.m151739e(this.type, ((KeyTypeException) other).type);
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @Override // java.lang.Throwable
        @NotNull
        public String toString() {
            return "KeyTypeException(type=" + this.type + ")";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/PinningException$SignatureNotVerifyException;", "Lru/yoomoney/sdk/yoopinning/PinningException;", "()V", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class SignatureNotVerifyException extends PinningException {

        @NotNull
        public static final SignatureNotVerifyException INSTANCE = new SignatureNotVerifyException();

        private SignatureNotVerifyException() {
            super("Verify signature failure", null);
        }
    }

    private PinningException(String str) {
        super(str);
        this.message = str;
    }

    public /* synthetic */ PinningException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        return this.message;
    }
}

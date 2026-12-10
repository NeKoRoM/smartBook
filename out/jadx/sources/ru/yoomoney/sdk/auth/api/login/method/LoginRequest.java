package ru.yoomoney.sdk.auth.api.login.method;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.login.serializer.LoginRequestSerializer;

/* JADX INFO: loaded from: classes5.dex */
@JsonAdapter(LoginRequestSerializer.class)
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/method/LoginRequest;", "", "type", "Lru/yoomoney/sdk/auth/api/login/method/LoginRequest$Type;", "(Lru/yoomoney/sdk/auth/api/login/method/LoginRequest$Type;)V", "getType", "()Lru/yoomoney/sdk/auth/api/login/method/LoginRequest$Type;", "Type", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnrollmentRequest;", "Lru/yoomoney/sdk/auth/api/login/method/LoginIdentifierRequest;", "Lru/yoomoney/sdk/auth/api/login/method/LoginOauthRequest;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class LoginRequest {

    @SerializedName("type")
    @NotNull
    private final Type type;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/method/LoginRequest$Type;", "", "(Ljava/lang/String;I)V", "IDENTIFIER", "ENROLLMENT", "OAUTH", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public enum Type {
        IDENTIFIER,
        ENROLLMENT,
        OAUTH
    }

    private LoginRequest(Type type) {
        this.type = type;
    }

    public /* synthetic */ LoginRequest(Type type, DefaultConstructorMarker defaultConstructorMarker) {
        this(type);
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }
}

package ru.yoomoney.sdk.auth.api.migration.method;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.migration.model.InputType;
import ru.yoomoney.sdk.auth.api.migration.serializer.MigrationSetEmailRequestSerializer;

/* JADX INFO: loaded from: classes6.dex */
@JsonAdapter(MigrationSetEmailRequestSerializer.class)
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailRequest;", "", "type", "Lru/yoomoney/sdk/auth/api/migration/model/InputType;", "(Lru/yoomoney/sdk/auth/api/migration/model/InputType;)V", "getType", "()Lru/yoomoney/sdk/auth/api/migration/model/InputType;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailRawRequest;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailSuggestionRequest;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class MigrationSetEmailRequest {

    @SerializedName("type")
    @NotNull
    private final InputType type;

    private MigrationSetEmailRequest(InputType inputType) {
        this.type = inputType;
    }

    public /* synthetic */ MigrationSetEmailRequest(InputType inputType, DefaultConstructorMarker defaultConstructorMarker) {
        this(inputType);
    }

    @NotNull
    public final InputType getType() {
        return this.type;
    }
}

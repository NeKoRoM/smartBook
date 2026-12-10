package ru.yoomoney.sdk.auth.api;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J=\u0010\u0007\u001a\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/EnumRetrofitConverterFactory;", "Lretrofit2/Converter$Factory;", "()V", "getSerializedNameValue", "", "e", "", "stringConverter", "Lretrofit2/Converter;", "type", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnumRetrofitConverterFactory extends Converter.Factory {
    private final String getSerializedNameValue(Enum<?> e3) {
        try {
            SerializedName serializedName = (SerializedName) e3.getClass().getField(e3.name()).getAnnotation(SerializedName.class);
            if (serializedName != null) {
                return serializedName.value();
            }
            return null;
        } catch (Exception unused) {
            return e3.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: stringConverter$lambda-0, reason: not valid java name */
    public static final String m168764stringConverter$lambda0(EnumRetrofitConverterFactory this$0, Enum value) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151743i(value, "value");
        return this$0.getSerializedNameValue(value);
    }

    @Override // retrofit2.Converter.Factory
    @Nullable
    public Converter<?, String> stringConverter(@Nullable Type type, @Nullable Annotation[] annotations, @Nullable Retrofit retrofit) {
        if ((type instanceof Class) && ((Class) type).isEnum()) {
            return new Converter() { // from class: ru.yoomoney.sdk.auth.api.a
                @Override // retrofit2.Converter
                public final Object convert(Object obj) {
                    return EnumRetrofitConverterFactory.m168764stringConverter$lambda0(this.f188176a, (Enum) obj);
                }
            };
        }
        return null;
    }
}

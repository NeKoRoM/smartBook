package com.jakewharton.retrofit2.converter.kotlinx.serialization;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.StringFormat;
import okhttp3.MediaType;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lkotlinx/serialization/StringFormat;", "Lokhttp3/MediaType;", "contentType", "Lretrofit2/Converter$Factory;", "a", "(Lkotlinx/serialization/StringFormat;Lokhttp3/MediaType;)Lretrofit2/Converter$Factory;", "retrofit2-kotlinx-serialization-converter"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
public final class KotlinSerializationConverterFactory {
    /* JADX INFO: renamed from: a */
    public static final Converter.Factory m99265a(StringFormat stringFormat, MediaType contentType) {
        Intrinsics.m151744j(stringFormat, "<this>");
        Intrinsics.m151744j(contentType, "contentType");
        return new Factory(contentType, new Serializer.FromString(stringFormat));
    }
}

package io.ktor.util.converters;

import io.ktor.util.KtorDsl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Lio/ktor/util/converters/DataConversion;", "Lio/ktor/util/converters/ConversionService;", "Lio/ktor/util/converters/DataConversion$Configuration;", "configuration", "<init>", "(Lio/ktor/util/converters/DataConversion$Configuration;)V", "", "Lkotlin/reflect/KClass;", "a", "Ljava/util/Map;", "converters", "Configuration", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DataConversion implements ConversionService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map converters;

    /* JADX INFO: loaded from: classes9.dex */
    @KtorDsl
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lio/ktor/util/converters/DataConversion$Configuration;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "Lio/ktor/util/converters/ConversionService;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "converters", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Map converters = new LinkedHashMap();

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Map getConverters() {
            return this.converters;
        }
    }

    public DataConversion(Configuration configuration) {
        Intrinsics.m151744j(configuration, "configuration");
        this.converters = MapsKt.m151201B(configuration.getConverters());
    }
}

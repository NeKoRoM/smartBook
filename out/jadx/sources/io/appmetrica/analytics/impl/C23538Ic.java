package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigExtensionConfiguration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ic */
/* JADX INFO: loaded from: classes8.dex */
public final class C23538Ic implements JsonParser, Converter {

    /* JADX INFO: renamed from: a */
    public final RemoteConfigExtensionConfiguration f163377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JsonParser f163378b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Converter f163379c;

    public C23538Ic(@NotNull RemoteConfigExtensionConfiguration<Object> remoteConfigExtensionConfiguration) {
        this.f163377a = remoteConfigExtensionConfiguration;
        this.f163378b = remoteConfigExtensionConfiguration.getJsonParser();
        this.f163379c = remoteConfigExtensionConfiguration.getProtobufConverter();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final RemoteConfigExtensionConfiguration<Object> m144249a() {
        return this.f163377a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object m144250a(@NotNull JSONObject jSONObject) {
        return this.f163378b.parse(jSONObject);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object m144251a(@NotNull byte[] bArr) {
        return this.f163379c.toModel(bArr);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m144252a(@NotNull Object obj) {
        return (byte[]) this.f163379c.fromModel(obj);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object m144253b(@NotNull JSONObject jSONObject) {
        return this.f163378b.parseOrNull(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return (byte[]) this.f163379c.fromModel(obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parse(JSONObject jSONObject) {
        return this.f163378b.parse(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return this.f163378b.parseOrNull(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return this.f163379c.toModel((byte[]) obj);
    }
}

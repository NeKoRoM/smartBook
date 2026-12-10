package com.google.protobuf;

import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ProtoDslMarker;
import com.json.C14170v8;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m150671d2 = {"Lcom/google/protobuf/StructKt;", "", "()V", "Dsl", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class StructKt {

    @NotNull
    public static final StructKt INSTANCE = new StructKt();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0001J#\u0010\u000e\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0002\b\u0010J3\u0010\u0011\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\bH\u0007¢\u0006\u0002\b\u0014J7\u0010\u0015\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0017H\u0007¢\u0006\u0002\b\u0018J+\u0010\u0019\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0012\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u001aJ4\u0010\u001b\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\bH\u0087\n¢\u0006\u0002\b\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00068G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, m150671d2 = {"Lcom/google/protobuf/StructKt$Dsl;", "", "_builder", "Lcom/google/protobuf/Struct$Builder;", "(Lcom/google/protobuf/Struct$Builder;)V", "fields", "Lcom/google/protobuf/kotlin/DslMap;", "", "Lcom/google/protobuf/Value;", "Lcom/google/protobuf/StructKt$Dsl$FieldsProxy;", "getFieldsMap", "()Lcom/google/protobuf/kotlin/DslMap;", "_build", "Lcom/google/protobuf/Struct;", "clear", "", "clearFields", "put", C14170v8.h.f104159W, "value", "putFields", "putAll", "map", "", "putAllFields", "remove", "removeFields", "set", "setFields", "Companion", "FieldsProxy", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Struct.Builder _builder;

        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, m150671d2 = {"Lcom/google/protobuf/StructKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/StructKt$Dsl;", "builder", "Lcom/google/protobuf/Struct$Builder;", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Struct.Builder builder) {
                Intrinsics.m151744j(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/google/protobuf/StructKt$Dsl$FieldsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
        public static final class FieldsProxy extends DslProxy {
            private FieldsProxy() {
            }
        }

        private Dsl(Struct.Builder builder) {
            this._builder = builder;
        }

        public /* synthetic */ Dsl(Struct.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        @PublishedApi
        public final /* synthetic */ Struct _build() {
            Struct structBuild = this._builder.build();
            Intrinsics.m151743i(structBuild, "_builder.build()");
            return structBuild;
        }

        @JvmName
        public final /* synthetic */ void clearFields(DslMap dslMap) {
            Intrinsics.m151744j(dslMap, "<this>");
            this._builder.clearFields();
        }

        @JvmName
        public final /* synthetic */ DslMap getFieldsMap() {
            Map<String, Value> fieldsMap = this._builder.getFieldsMap();
            Intrinsics.m151743i(fieldsMap, "_builder.getFieldsMap()");
            return new DslMap(fieldsMap);
        }

        @JvmName
        public final /* synthetic */ void putAllFields(DslMap dslMap, Map map) {
            Intrinsics.m151744j(dslMap, "<this>");
            Intrinsics.m151744j(map, "map");
            this._builder.putAllFields(map);
        }

        @JvmName
        public final void putFields(@NotNull DslMap<String, Value, FieldsProxy> dslMap, @NotNull String key, @NotNull Value value) {
            Intrinsics.m151744j(dslMap, "<this>");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(value, "value");
            this._builder.putFields(key, value);
        }

        @JvmName
        public final /* synthetic */ void removeFields(DslMap dslMap, String key) {
            Intrinsics.m151744j(dslMap, "<this>");
            Intrinsics.m151744j(key, "key");
            this._builder.removeFields(key);
        }

        @JvmName
        public final /* synthetic */ void setFields(DslMap<String, Value, FieldsProxy> dslMap, String key, Value value) {
            Intrinsics.m151744j(dslMap, "<this>");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(value, "value");
            putFields(dslMap, key, value);
        }
    }

    private StructKt() {
    }
}

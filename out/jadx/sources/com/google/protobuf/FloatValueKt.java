package com.google.protobuf;

import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m150671d2 = {"Lcom/google/protobuf/FloatValueKt;", "", "()V", "Dsl", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class FloatValueKt {

    @NotNull
    public static final FloatValueKt INSTANCE = new FloatValueKt();

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0001J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, m150671d2 = {"Lcom/google/protobuf/FloatValueKt$Dsl;", "", "_builder", "Lcom/google/protobuf/FloatValue$Builder;", "(Lcom/google/protobuf/FloatValue$Builder;)V", "value", "", "getValue", "()F", "setValue", "(F)V", "_build", "Lcom/google/protobuf/FloatValue;", "clearValue", "", "Companion", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final FloatValue.Builder _builder;

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, m150671d2 = {"Lcom/google/protobuf/FloatValueKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FloatValueKt$Dsl;", "builder", "Lcom/google/protobuf/FloatValue$Builder;", "protobuf-kotlin-lite"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(FloatValue.Builder builder) {
                Intrinsics.m151744j(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        private Dsl(FloatValue.Builder builder) {
            this._builder = builder;
        }

        public /* synthetic */ Dsl(FloatValue.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        @PublishedApi
        public final /* synthetic */ FloatValue _build() {
            FloatValue floatValueBuild = this._builder.build();
            Intrinsics.m151743i(floatValueBuild, "_builder.build()");
            return floatValueBuild;
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        @JvmName
        public final float getValue() {
            return this._builder.getValue();
        }

        @JvmName
        public final void setValue(float f3) {
            this._builder.setValue(f3);
        }
    }

    private FloatValueKt() {
    }
}

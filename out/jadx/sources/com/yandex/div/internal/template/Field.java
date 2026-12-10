package com.yandex.div.internal.template;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0005\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/internal/template/Field;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "overridable", "<init>", "(Z)V", "a", "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Null", "Placeholder", "Reference", "Value", "Lcom/yandex/div/internal/template/Field$Null;", "Lcom/yandex/div/internal/template/Field$Placeholder;", "Lcom/yandex/div/internal/template/Field$Reference;", "Lcom/yandex/div/internal/template/Field$Value;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class Field<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean overridable;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/internal/template/Field$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "overridable", "Lcom/yandex/div/internal/template/Field;", "a", "(Z)Lcom/yandex/div/internal/template/Field;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Field m123508a(boolean overridable) {
            Field field = overridable ? Placeholder.f135689c : Null.f135688c;
            Intrinsics.m151742h(field, "null cannot be cast to non-null type com.yandex.div.internal.template.Field<T of com.yandex.div.internal.template.Field.Companion.nullField>");
            return field;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/internal/template/Field$Null;", "Lcom/yandex/div/internal/template/Field;", "", "()V", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Null extends Field<Object> {

        /* JADX INFO: renamed from: c */
        public static final Null f135688c = new Null();

        private Null() {
            super(false, null);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/internal/template/Field$Placeholder;", "Lcom/yandex/div/internal/template/Field;", "", "()V", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Placeholder extends Field<Object> {

        /* JADX INFO: renamed from: c */
        public static final Placeholder f135689c = new Placeholder();

        private Placeholder() {
            super(true, null);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/internal/template/Field$Reference;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/internal/template/Field;", "", "overridable", "", "reference", "<init>", "(ZLjava/lang/String;)V", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Reference<T> extends Field<T> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String reference;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reference(boolean z2, String reference) {
            super(z2, null);
            Intrinsics.m151744j(reference, "reference");
            this.reference = reference;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getReference() {
            return this.reference;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/internal/template/Field$Value;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/internal/template/Field;", "", "overridable", "value", "<init>", "(ZLjava/lang/Object;)V", "c", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Value<T> extends Field<T> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Object value;

        public Value(boolean z2, Object obj) {
            super(z2, null);
            this.value = obj;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getValue() {
            return this.value;
        }
    }

    private Field(boolean z2) {
        this.overridable = z2;
    }

    public /* synthetic */ Field(boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getOverridable() {
        return this.overridable;
    }
}

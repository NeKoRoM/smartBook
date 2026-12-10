package ru.yoomoney.sdk.kassa.payments.api.config;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.a */
/* JADX INFO: loaded from: classes7.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "SyntaxError", value = c.class), @JsonSubTypes.Type(name = "IllegalParameters", value = b.class), @JsonSubTypes.Type(name = "IllegalHeaders", value = a.class)})
@JsonTypeInfo(defaultImpl = d.class, include = JsonTypeInfo.EnumC9477As.PROPERTY, property = "type", use = JsonTypeInfo.EnumC9478Id.NAME)
public interface InterfaceC27005a {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.a$a */
    public static final class a implements InterfaceC27005a {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            return Intrinsics.m151739e(null, null);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "ArgumentsHeadersError(headerNames=null)";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.a$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b implements InterfaceC27005a {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return Intrinsics.m151739e(null, null);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "ArgumentsParametersError(parameterNames=null)";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.a$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c implements InterfaceC27005a {
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.config.a$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class d implements InterfaceC27005a {
    }
}

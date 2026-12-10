package io.ktor.util;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004*J\b\u0007\u0010\u000f\u001a\u0004\b\u0000\u0010\u0005\"\b\u0012\u0004\u0012\u00028\u00000\u00062\b\u0012\u0004\u0012\u00028\u00000\u0006B*\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u001c\b\n\u0012\u0018\b\u000bB\u0014\b\u000b\u0012\u0006\b\f\u0012\u0002\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/util/Attributes;", "other", "", "a", "(Lio/ktor/util/Attributes;Lio/ktor/util/Attributes;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/util/AttributeKey;", "Lkotlin/Deprecated;", PglCryptUtils.KEY_MESSAGE, "Please use `AttributeKey` class instead", "replaceWith", "Lkotlin/ReplaceWith;", "imports", "expression", "AttributeKey", "EquatableAttributeKey", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AttributesKt {
    /* JADX INFO: renamed from: a */
    public static final void m148048a(Attributes attributes, Attributes other) {
        Intrinsics.m151744j(attributes, "<this>");
        Intrinsics.m151744j(other, "other");
        for (AttributeKey attributeKey : other.mo148039b()) {
            Intrinsics.m151742h(attributeKey, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
            attributes.mo148038a(attributeKey, other.mo148043f(attributeKey));
        }
    }
}

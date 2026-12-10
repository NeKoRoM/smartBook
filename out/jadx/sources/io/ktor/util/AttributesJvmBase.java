package io.ktor.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u000e\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0016\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00138$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lio/ktor/util/AttributesJvmBase;", "Lio/ktor/util/Attributes;", "<init>", "()V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/util/AttributeKey;", C14170v8.h.f104159W, "e", "(Lio/ktor/util/AttributeKey;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/util/AttributeKey;)Z", "value", "", "a", "(Lio/ktor/util/AttributeKey;Ljava/lang/Object;)V", "c", "(Lio/ktor/util/AttributeKey;)V", "", "h", "()Ljava/util/Map;", "map", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "allKeys", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
abstract class AttributesJvmBase implements Attributes {
    @Override // io.ktor.util.Attributes
    /* JADX INFO: renamed from: a */
    public final void mo148038a(AttributeKey key, Object value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        getMap().put(key, value);
    }

    @Override // io.ktor.util.Attributes
    /* JADX INFO: renamed from: b */
    public final List mo148039b() {
        return kotlin.collections.CollectionsKt.m151137o1(getMap().keySet());
    }

    @Override // io.ktor.util.Attributes
    /* JADX INFO: renamed from: c */
    public final void mo148040c(AttributeKey key) {
        Intrinsics.m151744j(key, "key");
        getMap().remove(key);
    }

    @Override // io.ktor.util.Attributes
    /* JADX INFO: renamed from: d */
    public final boolean mo148041d(AttributeKey key) {
        Intrinsics.m151744j(key, "key");
        return getMap().containsKey(key);
    }

    @Override // io.ktor.util.Attributes
    /* JADX INFO: renamed from: e */
    public final Object mo148042e(AttributeKey key) {
        Intrinsics.m151744j(key, "key");
        return getMap().get(key);
    }

    @Override // io.ktor.util.Attributes
    /* JADX INFO: renamed from: f */
    public Object mo148043f(AttributeKey attributeKey) {
        return Attributes.DefaultImpls.m148045a(this, attributeKey);
    }

    /* JADX INFO: renamed from: h */
    protected abstract Map getMap();
}

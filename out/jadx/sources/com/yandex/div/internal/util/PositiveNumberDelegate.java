package com.yandex.div.internal.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.Number;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u00028\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0004\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0005\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/internal/util/PositiveNumberDelegate;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "value", "fallbackValue", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "a", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Number;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Number;)V", "Ljava/lang/Number;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PositiveNumberDelegate<T extends Number> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Number value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Number fallbackValue;

    public PositiveNumberDelegate(Number value, Number fallbackValue) {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(fallbackValue, "fallbackValue");
        this.value = value;
        this.fallbackValue = fallbackValue;
    }

    public /* synthetic */ PositiveNumberDelegate(Number number, Number number2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(number, (i3 & 2) != 0 ? 1 : number2);
    }

    /* JADX INFO: renamed from: a */
    public final Number m123549a(Object thisRef, KProperty property) {
        Intrinsics.m151744j(property, "property");
        return this.value;
    }

    /* JADX INFO: renamed from: b */
    public final void m123550b(Object thisRef, KProperty property, Number value) {
        Intrinsics.m151744j(property, "property");
        Intrinsics.m151744j(value, "value");
        if (value.doubleValue() <= 0.0d) {
            value = this.fallbackValue;
        }
        this.value = value;
    }
}

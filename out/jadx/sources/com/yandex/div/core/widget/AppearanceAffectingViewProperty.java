package com.yandex.div.core.widget;

import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u00032\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00032\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/widget/AppearanceAffectingViewProperty;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/properties/ReadWriteProperty;", "Landroid/view/View;", "propertyValue", "Lkotlin/Function1;", "modifier", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "a", "(Landroid/view/View;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class AppearanceAffectingViewProperty<T> implements ReadWriteProperty<View, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object propertyValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 modifier;

    public AppearanceAffectingViewProperty(Object obj, Function1 function1) {
        this.propertyValue = obj;
        this.modifier = function1;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object getValue(View thisRef, KProperty property) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        return this.propertyValue;
    }

    @Override // kotlin.properties.ReadWriteProperty
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void setValue(View thisRef, KProperty property, Object value) {
        Object objInvoke;
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        Function1 function1 = this.modifier;
        if (function1 != null && (objInvoke = function1.invoke(value)) != null) {
            value = objInvoke;
        }
        if (Intrinsics.m151739e(this.propertyValue, value)) {
            return;
        }
        this.propertyValue = value;
        thisRef.invalidate();
    }
}

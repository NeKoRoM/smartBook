package com.kursx.smartbook.shared.extensions;

import androidx.p504lifecycle.SavedStateHandle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"com/kursx/smartbook/shared/extensions/BundleExtensionsKt$notNullDelegate$1", "Lkotlin/properties/ReadWriteProperty;", "", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class BundleExtensionsKt$notNullDelegate$1 implements ReadWriteProperty<Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f118127a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ SavedStateHandle f118128b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Object f118129c;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public Object getValue(Object thisRef, KProperty property) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        String name = this.f118127a;
        if (name == null) {
            name = property.getName();
        }
        Object objM31433f = this.f118128b.m31433f(name);
        if (objM31433f != null) {
            return objM31433f;
        }
        this.f118128b.m31436j(name, this.f118129c);
        return this.f118129c;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void setValue(Object thisRef, KProperty property, Object value) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        String name = this.f118127a;
        if (name == null) {
            name = property.getName();
        }
        this.f118128b.m31436j(name, value);
    }
}

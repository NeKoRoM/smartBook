package com.yandex.div.core.resources;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.view.ContextThemeWrapper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/resources/ContextThemeWrapperWithResourceCache;", "Landroidx/appcompat/view/ContextThemeWrapper;", "Landroid/content/Context;", "baseContext", "", "themeResId", "<init>", "(Landroid/content/Context;I)V", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "g", "Lkotlin/Lazy;", "h", "resourceCache", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ContextThemeWrapperWithResourceCache extends ContextThemeWrapper {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy resourceCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextThemeWrapperWithResourceCache(Context baseContext, int i3) {
        super(baseContext, i3);
        Intrinsics.m151744j(baseContext, "baseContext");
        this.resourceCache = LazyKt.m150666b(new Function0<PrimitiveResourceCache>() { // from class: com.yandex.div.core.resources.ContextThemeWrapperWithResourceCache$resourceCache$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PrimitiveResourceCache invoke() {
                Resources resources = super/*androidx.appcompat.view.ContextThemeWrapper*/.getResources();
                Intrinsics.m151743i(resources, "super.getResources()");
                return new PrimitiveResourceCache(resources);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private final Resources m120543h() {
        return (Resources) this.resourceCache.getValue();
    }

    @Override // androidx.appcompat.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m120543h();
    }
}

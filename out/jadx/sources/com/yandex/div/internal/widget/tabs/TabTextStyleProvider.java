package com.yandex.div.internal.widget.tabs;

import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.font.DivTypefaceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/internal/widget/tabs/TabTextStyleProvider;", "", "Lcom/yandex/div/core/font/DivTypefaceProvider;", "typefaceProvider", "<init>", "(Lcom/yandex/div/core/font/DivTypefaceProvider;)V", "a", "()Lcom/yandex/div/core/font/DivTypefaceProvider;", "Lcom/yandex/div/core/font/DivTypefaceProvider;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public final class TabTextStyleProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivTypefaceProvider typefaceProvider;

    public TabTextStyleProvider(DivTypefaceProvider typefaceProvider) {
        Intrinsics.m151744j(typefaceProvider, "typefaceProvider");
        this.typefaceProvider = typefaceProvider;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DivTypefaceProvider getTypefaceProvider() {
        return this.typefaceProvider;
    }
}

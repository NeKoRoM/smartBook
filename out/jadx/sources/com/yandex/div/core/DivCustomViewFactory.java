package com.yandex.div.core;

import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface DivCustomViewFactory {

    /* JADX INFO: renamed from: a */
    public static final DivCustomViewFactory f131779a = new DivCustomViewFactory() { // from class: com.yandex.div.core.f
        @Override // com.yandex.div.core.DivCustomViewFactory
        /* JADX INFO: renamed from: a */
        public final void mo120017a(DivCustom divCustom, Div2View div2View, DivCustomViewFactory.OnViewCreatedListener onViewCreatedListener) {
            AbstractC18887g.m120514a(divCustom, div2View, onViewCreatedListener);
        }
    };

    public interface OnViewCreatedListener {
    }

    /* JADX INFO: renamed from: a */
    void mo120017a(DivCustom divCustom, Div2View div2View, OnViewCreatedListener onViewCreatedListener);
}

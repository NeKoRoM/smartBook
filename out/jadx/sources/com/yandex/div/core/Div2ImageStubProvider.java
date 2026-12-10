package com.yandex.div.core;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.yandex.div.core.annotations.PublicApi;

/* JADX INFO: loaded from: classes4.dex */
@PublicApi
public interface Div2ImageStubProvider {

    /* JADX INFO: renamed from: a */
    public static final Div2ImageStubProvider f131689a = new Div2ImageStubProvider() { // from class: com.yandex.div.core.c
        @Override // com.yandex.div.core.Div2ImageStubProvider
        /* JADX INFO: renamed from: a */
        public final Drawable mo119944a(int i3) {
            return new ColorDrawable(i3);
        }
    };

    /* JADX INFO: renamed from: a */
    Drawable mo119944a(int i3);
}

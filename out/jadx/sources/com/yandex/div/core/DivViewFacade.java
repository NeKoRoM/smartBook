package com.yandex.div.core;

import android.view.View;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.json.expressions.ExpressionResolver;

/* JADX INFO: loaded from: classes6.dex */
@PublicApi
public interface DivViewFacade {
    /* JADX INFO: renamed from: a */
    void mo120085a(String str, boolean z2);

    /* JADX INFO: renamed from: d */
    void mo120086d(String str);

    /* JADX INFO: renamed from: g */
    void mo120087g(DivStatePath divStatePath, boolean z2);

    ExpressionResolver getExpressionResolver();

    View getView();
}

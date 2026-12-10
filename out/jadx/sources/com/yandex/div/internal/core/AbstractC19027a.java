package com.yandex.div.internal.core;

import com.yandex.div.core.Disposable;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.div.internal.core.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC19027a {
    /* JADX INFO: renamed from: a */
    public static void m123293a(ExpressionSubscriber expressionSubscriber, Disposable disposable) {
        if (disposable == null || disposable == Disposable.f131685v8) {
            return;
        }
        expressionSubscriber.getSubscriptions().add(disposable);
    }

    /* JADX INFO: renamed from: b */
    public static void m123294b(ExpressionSubscriber expressionSubscriber) {
        Iterator it = expressionSubscriber.getSubscriptions().iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).close();
        }
        expressionSubscriber.getSubscriptions().clear();
    }

    /* JADX INFO: renamed from: c */
    public static void m123295c(ExpressionSubscriber expressionSubscriber) {
        expressionSubscriber.mo120777f();
    }
}
